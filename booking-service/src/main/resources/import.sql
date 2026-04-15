
INSERT INTO guests (first_name, last_name, email, phone_number, guest_type, company_name, tax_id) VALUES ('John', 'Doe', 'john.doe@example.com', '+381641234567', 'REGULAR', NULL, NULL);
INSERT INTO guests (first_name, last_name, email, phone_number, guest_type, company_name, tax_id) VALUES ('Jane', 'Smith', 'jane.smith@example.com', '+381641234568', 'REGULAR', NULL, NULL);
INSERT INTO guests (first_name, last_name, email, phone_number, guest_type, company_name, tax_id) VALUES ('Bob', 'Johnson', 'bob.johnson@techcorp.com', '+381641234569', 'CORPORATE', 'Tech Corp d.o.o.', '123456789');
INSERT INTO guests (first_name, last_name, email, phone_number, guest_type, company_name, tax_id) VALUES ('Alice', 'Williams', 'alice.williams@globalsolutions.com', '+381641234570', 'CORPORATE', 'Global Solutions d.o.o.', '987654321');

INSERT INTO cancellation_policies (policy_name, refund_percentage) VALUES ('Free cancellation (48h before)', 100.00);
INSERT INTO cancellation_policies (policy_name, refund_percentage) VALUES ('Partial refund (50%)', 50.00);
INSERT INTO cancellation_policies (policy_name, refund_percentage) VALUES ('No refund', 0.00);

INSERT INTO bookings (unit_id, unit_type, guest_id, policy_id, start_date, end_date, total_price, status) VALUES (1, 'ECO_FRIENDLY', 1, 1, '2025-06-01', '2025-06-07', 500.00, 'CONFIRMED');
INSERT INTO bookings (unit_id, unit_type, guest_id, policy_id, start_date, end_date, total_price, status) VALUES (2, 'ECO_FRIENDLY', 2, 2, '2025-06-15', '2025-06-20', 350.00, 'PENDING');
INSERT INTO bookings (unit_id, unit_type, guest_id, policy_id, start_date, end_date, total_price, status) VALUES (1, 'ECO_FRIENDLY', 3, 1, '2025-07-01', '2025-07-10', 750.00, 'CONFIRMED');
INSERT INTO bookings (unit_id, unit_type, guest_id, policy_id, start_date, end_date, total_price, status) VALUES (3, 'TOURISM', 4, 3, '2025-07-15', '2025-07-22', 600.00, 'PENDING');
INSERT INTO bookings (unit_id, unit_type, guest_id, policy_id, start_date, end_date, total_price, status) VALUES (4, 'STANDARD', 1, 2, '2025-08-01', '2025-08-05', 400.00, 'CANCELLED');

INSERT INTO add_on_items (booking_id, service_name, price) VALUES (1, 'Breakfast', 15.00);
INSERT INTO add_on_items (booking_id, service_name, price) VALUES (1, 'Airport Transfer', 30.00);
INSERT INTO add_on_items (booking_id, service_name, price) VALUES (2, 'Spa Access', 25.00);
INSERT INTO add_on_items (booking_id, service_name, price) VALUES (3, 'Breakfast', 15.00);
INSERT INTO add_on_items (booking_id, service_name, price) VALUES (3, 'Bike Rental', 20.00);

INSERT INTO booking_status_logs (booking_id, old_status, new_status, changed_at) VALUES (1, NULL, 'PENDING', '2025-05-01 10:00:00');
INSERT INTO booking_status_logs (booking_id, old_status, new_status, changed_at) VALUES (1, 'PENDING', 'CONFIRMED', '2025-05-02 14:30:00');
INSERT INTO booking_status_logs (booking_id, old_status, new_status, changed_at) VALUES (2, NULL, 'PENDING', '2025-05-10 09:15:00');
INSERT INTO booking_status_logs (booking_id, old_status, new_status, changed_at) VALUES (3, NULL, 'PENDING', '2025-05-15 11:00:00');
INSERT INTO booking_status_logs (booking_id, old_status, new_status, changed_at) VALUES (3, 'PENDING', 'CONFIRMED', '2025-05-16 10:00:00');
INSERT INTO booking_status_logs (booking_id, old_status, new_status, changed_at) VALUES (4, NULL, 'PENDING', '2025-05-20 16:45:00');
INSERT INTO booking_status_logs (booking_id, old_status, new_status, changed_at) VALUES (5, NULL, 'PENDING', '2025-05-25 08:00:00');
INSERT INTO booking_status_logs (booking_id, old_status, new_status, changed_at) VALUES (5, 'PENDING', 'CANCELLED', '2025-05-26 12:00:00');
