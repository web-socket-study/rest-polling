# REST Polling 예제

이 프로젝트는 **REST Polling**을 가장 단순하게 체감하기 위한 Spring Boot 예제입니다.  
클라이언트가 주기적으로 서버에 상태를 물어보고, 서버는 그때그때 현재 값을 돌려주는 흐름을 보여줍니다.

## 일상 비유로 이해하기

- **Polling은 “편의점 재고 확인 전화”**와 비슷합니다.  
  “지금 컵라면 있나요?”를 **1초마다 전화**해서 확인하는 방식이죠.  
  가게(서버)는 매번 “있어요/없어요”라고 현재 상태를 말해줍니다.
- **Long Polling/Push가 아니라 “짧은 반복 확인”**이라서  
  전화가 자주 오면 가게 직원도 피곤해집니다.  
  그래서 “요청이 많아질 수 있다”는 점을 감각적으로 이해하기 좋습니다.

## 프로젝트 구성

- `src/main/java/.../controller/ConnectController.java`  
  “사용자가 접속했다”는 이벤트를 흉내 내는 API.
- `src/main/java/.../controller/StatusController.java`  
  현재 접속자 수, 서버 시간, 요청 횟수를 돌려주는 API.
- `src/main/java/.../status/ServerStatus.java`  
  간단한 **메모리 상태 저장소** (AtomicInteger 사용).
- `src/main/resources/templates/polling-test.html`  
  1초마다 `/status`를 호출하는 간단한 테스트 페이지.

## 실행 방법

```bash
./gradlew bootRun
```

서버가 뜨면 기본 포트는 `http://localhost:8080` 입니다.

## API

### POST `/connect`

“사용자 접속”을 가정하고 접속자 수를 1 증가시킵니다.

```bash
curl -X POST http://localhost:8080/connect
```

### GET `/status`

서버 상태를 조회합니다.

```bash
curl http://localhost:8080/status
```

응답 예시:

```json
{
  "connectedUsers": 3,
  "serverTime": "2025-01-01T12:00:00.000",
  "requestCount": 42
}
```

## 간단한 폴링 테스트

`src/main/resources/templates/polling-test.html`에는  
1초마다 `/status`를 호출하는 스크립트가 들어 있습니다.

브라우저로 열어두고 개발자 콘솔을 보면  
매초 상태가 출력되는 것을 확인할 수 있습니다.

## 왜 이 예제가 유용한가

- **Polling의 비용**(요청 수 증가)을 눈으로 확인 가능
- **서버가 “상태를 그때그때 전달”한다**는 감각을 빠르게 이해
- WebSocket 같은 실시간 기술을 배우기 전에  
  “가장 단순한 방식”부터 비교/체험하기 좋음
