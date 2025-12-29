package com.example.socket.restpolling.status;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * 서버의 "상태"를 표현하는 클래스
 *
 * 중요 포인트:
 * - static 사용 → 서버 전체에서 공유되는 상태
 * - 실제 서비스에서는 DB나 Redis를 쓰겠지만
 *   지금은 "상태 개념 체감"이 목적이므로 메모리 사용
 */
public class ServerStatus {

    /**
     * 현재 접속자 수 (가짜 접속)
     *
     * AtomicInteger 이유:
     * - 여러 요청이 동시에 와도 안전하게 증가/조회
     * - REST 요청은 동시에 여러 쓰레드에서 처리됨
     */
    private static final AtomicInteger connectedUsers = new AtomicInteger(0);

    /**
     * status API가 몇 번 호출되었는지 확인용
     * → Polling의 낭비를 체감하기 위한 변수
     */
    private static final AtomicInteger requestCount = new AtomicInteger(0);

    /**
     * 사용자가 "접속했다"고 가정
     */
    public static void userConnected() {
        connectedUsers.incrementAndGet();
    }

    /**
     * 현재 접속자 수 조회
     */
    public static int getConnectedUsers() {
        return connectedUsers.get();
    }

    /**
     * status 요청 횟수 증가
     *
     * 이 숫자가 빠르게 증가하는 걸 보고
     * "이게 맞나?"라는 생각이 드는 게 목적
     */
    public static int increaseRequestCount() {
        return requestCount.incrementAndGet();
    }
}
