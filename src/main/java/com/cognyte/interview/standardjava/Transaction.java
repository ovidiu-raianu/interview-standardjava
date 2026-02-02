package com.cognyte.interview.standardjava;

import java.math.BigDecimal;
import java.time.Instant;

record Transaction(

        String id,
        String userId,
        BigDecimal amount,
        Instant timestamp
) {
}
