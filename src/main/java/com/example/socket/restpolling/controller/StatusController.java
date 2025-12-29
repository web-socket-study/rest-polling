package com.example.socket.restpolling.controller;

import com.example.socket.restpolling.status.ServerStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.Map;

/**
 * 서버 상태 조회 컨트롤러
 *
 * 이 클래스가 프로젝트의 핵심이다
 */
@RestController
public class StatusController {

    /**
     * 상태 조회 API
     *
     * 클라이언트는:
     * - 서버 상태를 알고 싶으면
     * - 무조건 이 API를 호출해야 한다
     *
     * 서버는:
     * - 요청이 오기 전까지 아무것도 하지 않는다
     */
    @GetMapping("/status")
    public Map<String, Object> status() {

        // status 요청 횟수 증가
        int requestNo = ServerStatus.increaseRequestCount();

        // 콘솔 로그 출력
        // → Polling으로 요청이 얼마나 쌓이는지 체감 포인트
        System.out.println("📡 /status 요청 #" + requestNo);

        // 상태 응답
        return Map.of(
                // 현재 접속자 수
                "connectedUsers", ServerStatus.getConnectedUsers(),

                // 서버 현재 시간
                // (값이 계속 바뀌는 것처럼 보이게 하기 위한 장치)
                "serverTime", LocalDateTime.now().toString(),

                // 지금까지 들어온 status 요청 수
                "requestCount", requestNo
        );
    }
}
