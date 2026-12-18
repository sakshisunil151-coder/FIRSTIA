package com.example.average;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.Objects;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api")
public class AverageController {

    @PostMapping("/average")
    public AverageResponse average(@RequestBody AverageRequest request) {
        if (request.numbers() == null
                || (request.numbers().size() != 2 && request.numbers().size() != 3)
                || request.numbers().stream().anyMatch(Objects::isNull)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Provide exactly two or three numbers.");
        }

        BigDecimal sum = request.numbers().stream()
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal average = sum.divide(
                BigDecimal.valueOf(request.numbers().size()), MathContext.DECIMAL128);
        return new AverageResponse(average);
    }
}
