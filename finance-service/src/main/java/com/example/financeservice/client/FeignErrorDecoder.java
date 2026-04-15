package com.example.financeservice.client;

import feign.Response;
import feign.codec.ErrorDecoder;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

@Component
public class FeignErrorDecoder implements ErrorDecoder {

    @Override
    public Exception decode(String methodKey, Response response) {
        HttpStatus status = HttpStatus.valueOf(response.status());

        return switch (status) {
            case NOT_FOUND -> new ResponseStatusException(status, "Resurs nije pronadjen u booking-service");
            case BAD_REQUEST -> new ResponseStatusException(status, "Neispravan zahtev ka booking-service");
            case FORBIDDEN -> new ResponseStatusException(status, "Pristup odbijen");
            case UNAUTHORIZED -> new ResponseStatusException(status, "Neautorizovan pristup");
            default -> new ResponseStatusException(status, "Greska u komunikaciji sa booking-service: " + status);
        };
    }
}
