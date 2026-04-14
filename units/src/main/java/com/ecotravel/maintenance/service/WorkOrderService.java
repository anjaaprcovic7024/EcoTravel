package com.ecotravel.maintenance.service;

import com.ecotravel.maintenance.dto.request.WorkOrderRequestDTO;
import com.ecotravel.maintenance.dto.request.WorkOrderStatusUpdateDTO;
import com.ecotravel.maintenance.dto.response.WorkOrderResponseDTO;
import com.ecotravel.maintenance.model.MaintenanceTask;
import com.ecotravel.maintenance.model.WorkOrder;
import com.ecotravel.maintenance.model.Worker;
import com.ecotravel.maintenance.repository.WorkOrderRepository;
import com.ecotravel.maintenance.repository.WorkerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class WorkOrderService {

    private final WorkOrderRepository workOrderRepository;
    private final WorkerRepository workerRepository;
    private final MaintenanceTaskService maintenanceTaskService;
    private final WorkerService workerService;

    public List<WorkOrderResponseDTO> getAll() {
        return workOrderRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public WorkOrderResponseDTO getById(Long id) {
        return convertToDTO(findOrderById(id));
    }

    public List<WorkOrderResponseDTO> getByUnitId(Long unitId) {
        return workOrderRepository.findByUnitId(unitId)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<WorkOrderResponseDTO> getByStatus(String status) {
        return workOrderRepository.findByStatus(status.toUpperCase())
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public WorkOrderResponseDTO create(WorkOrderRequestDTO dto) {
        Worker worker = workerRepository.findById(dto.getWorkerId())
                .orElseThrow(() -> new RuntimeException("Radnik sa ID " + dto.getWorkerId() + " nije pronadjen"));

        MaintenanceTask task = maintenanceTaskService.findTaskById(dto.getTaskId());

        WorkOrder order = new WorkOrder();
        order.setUnitId(dto.getUnitId());
        order.setWorker(worker);
        order.setTask(task);
        order.setStatus("PENDING");
        order.setScheduledFor(dto.getScheduledFor());

        return convertToDTO(workOrderRepository.save(order));
    }

    /**
     * Logicka provjera: status moze ici samo naprijed (PENDING -> IN_PROGRESS -> COMPLETED)
     * Kada se postavi COMPLETED, automatski se upisuje trenutno vrijeme kao completedAt
     */
    public WorkOrderResponseDTO updateStatus(Long id, WorkOrderStatusUpdateDTO dto) {
        WorkOrder order = findOrderById(id);
        String newStatus = dto.getStatus().toUpperCase();

        validateStatusTransition(order.getStatus(), newStatus);

        order.setStatus(newStatus);

        if ("COMPLETED".equals(newStatus)) {
            order.setCompletedAt(LocalDateTime.now());
        }

        return convertToDTO(workOrderRepository.save(order));
    }

    public void delete(Long id) {
        if (!workOrderRepository.existsById(id)) {
            throw new RuntimeException("Radni nalog sa ID " + id + " nije pronadjen");
        }
        workOrderRepository.deleteById(id);
    }

    /**
     * Validacija prijelaza statusa - status moze ici samo unaprijed
     */
    private void validateStatusTransition(String currentStatus, String newStatus) {
        if (currentStatus.equals(newStatus)) {
            throw new IllegalArgumentException("Radni nalog je vec u statusu: " + currentStatus);
        }
        if ("COMPLETED".equals(currentStatus)) {
            throw new IllegalArgumentException("Zavrseni radni nalog ne moze mijenjati status");
        }
        if ("IN_PROGRESS".equals(currentStatus) && "PENDING".equals(newStatus)) {
            throw new IllegalArgumentException("Status ne moze ici unazad (IN_PROGRESS -> PENDING nije dozvoljeno)");
        }
        List<String> validStatuses = List.of("PENDING", "IN_PROGRESS", "COMPLETED");
        if (!validStatuses.contains(newStatus)) {
            throw new IllegalArgumentException("Nevalidan status: " + newStatus + ". Dozvoljeni statusi: PENDING, IN_PROGRESS, COMPLETED");
        }
    }

    private WorkOrder findOrderById(Long id) {
        return workOrderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Radni nalog sa ID " + id + " nije pronadjen"));
    }

    public WorkOrderResponseDTO convertToDTO(WorkOrder order) {
        WorkOrderResponseDTO dto = new WorkOrderResponseDTO();
        dto.setId(order.getId());
        dto.setUnitId(order.getUnitId());
        dto.setWorker(workerService.convertToDTO(order.getWorker()));
        dto.setTask(maintenanceTaskService.convertToDTO(order.getTask()));
        dto.setStatus(order.getStatus());
        dto.setScheduledFor(order.getScheduledFor());
        dto.setCompletedAt(order.getCompletedAt());
        dto.setEstimatedDurationHours(order.getTask().getEstimatedDurationHours());
        return dto;
    }
}