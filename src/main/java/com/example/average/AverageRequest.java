package com.example.average;

import java.math.BigDecimal;
import java.util.List;

public record AverageRequest(List<BigDecimal> numbers) {
}
