package com.hsinogyu.commerce_lab.common.web;

import java.time.Instant;

public record PingResponse(
        String status,
        Instant serverTime
) {
}
