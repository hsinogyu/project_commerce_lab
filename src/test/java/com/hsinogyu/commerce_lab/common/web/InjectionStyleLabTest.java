package com.hsinogyu.commerce_lab.common.web;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class InjectionStyleLabTest {

    static class FieldInjectedPing {
//        @Autowired
        private Clock clock;

        PingResponse ping() {
            return new PingResponse("ok", Instant.now(clock));
        }
    }

    @Test
    void 필드_주입_객체는_시계_없이_만들어지고_부를_때_깨진다() {
        FieldInjectedPing ping = new FieldInjectedPing();   // 컴파일도 되고 객체도 생긴다

        assertThatThrownBy(ping::ping).isInstanceOf(NullPointerException.class);
    }

    @Test
    void 생성자_주입_객체는_고정된_시계를_넣어_바로_검증한다() {
        Instant fixed = Instant.parse("2026-01-01T00:00:00Z");
        PingController controller = new PingController(Clock.fixed(fixed, ZoneOffset.UTC));
        // new PingController();   <- 주석을 풀면 컴파일 에러

        assertThat(controller.ping().serverTime()).isEqualTo(fixed);
    }
}
