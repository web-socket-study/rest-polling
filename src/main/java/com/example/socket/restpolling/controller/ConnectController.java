package com.example.socket.restpolling.controller;

import com.example.socket.restpolling.status.ServerStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * "가짜 접속"을 흉내 내는 컨트롤러
 *
 * 실제로는:
 * - 로그인
 * - 소켓 연결
 * 같은 걸 하겠지만
 *
 * 지금은:
 * - 접속 개념만 체감하면 됨
 */
@RestController
public class ConnectController {

    /**
     * 접속 API
     *
     * 호출될 때마다:
     * - 서버의 접속자 수가 증가한다
     *
     * 이게 REST의 한계:
     * - 접속했다고 해서 연결이 유지되지는 않는다
     * - 그냥 "한 번의 요청"일 뿐
     */
    @PostMapping("/connect")
    public String connect() {
        ServerStatus.userConnected();
        return "connected";
    }
}
