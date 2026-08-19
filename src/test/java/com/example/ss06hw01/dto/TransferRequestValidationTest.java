package com.example.ss06hw01.dto;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TransferRequestValidationTest {

    @Test
    void shouldRejectInvalidTransferRequest() {
        TransferRequest invalidRequest = new TransferRequest(
                123L,
                "",
                "XYZ",
                new BigDecimal("10000"),
                "Thanh toan hoa don"
        );

        try (ValidatorFactory factory = Validation.buildDefaultValidatorFactory()) {
            Validator validator = factory.getValidator();
            Set<ConstraintViolation<TransferRequest>> violations = validator.validate(invalidRequest);

            System.out.println("=== KET QUA VALIDATION ===");
            violations.stream()
                    .sorted(Comparator.comparing(v -> v.getPropertyPath().toString()))
                    .forEach(violation -> System.out.printf(
                            "REJECTED | field=%s | invalidValue=%s | message=%s%n",
                            violation.getPropertyPath(),
                            violation.getInvalidValue(),
                            violation.getMessage()
                    ));
            System.out.printf("Request bi chan voi %d loi validation.%n", violations.size());

            assertEquals(4, violations.size());
        }
    }
}
