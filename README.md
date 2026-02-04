# 커뮤니티 서버 프로젝트 (Community Server Project)

**Spring Boot** (백엔드)와 **Next.js** (프론트엔드)로 구축된 커뮤니티 구독 관리 풀스택 애플리케이션입니다.

## 주요 기능
- **구독 관리**: 서비스 목록, 비용, 결제 주기 관리.
- **알림 서비스**: 갱신일 임박 시 이메일 알림 발송.
- **통계 대시보드**: 월별 지출 내역 시각화 (Chart.js 활용).
- **환율 계산**: 실시간 환율(KRW/USD) 연동 및 자동 계산.
- **OAuth 2.0**: 구글(Google) 및 카카오(Kakao) 로그인 지원.

---

## 사전 요구 사항 (Prerequisites)
- **Java 17** 이상
- **Node.js 18** 이상
- **Git**

---

## 🚀 실행 방법 (How to Run)

### 1. 백엔드 (Backend - Spring Boot)

백엔드 서버는 `8080` 포트에서 실행됩니다.

1. 터미널을 열고 `backend` 폴더로 이동합니다.
2. Gradle Wrapper를 사용하여 서버를 실행합니다:

   **윈도우 (PowerShell):**
   ```powershell
   cd backend
   .\gradlew bootRun --args='--spring.profiles.active=dev'
   ```

   **맥/리눅스 (Mac/Linux):**
   ```bash
   cd backend
   ./gradlew bootRun --args='--spring.profiles.active=dev'
   ```

   - **H2 콘솔 (DB 접속)**: [http://localhost:8080/h2-console](http://localhost:8080/h2-console)
   - **API 기본 주소**: `http://localhost:8080/api`

   > **참고**: 실제 소셜 로그인을 사용하려면 `src/main/resources/application.yml` 파일에서 Google/Kakao Client ID를 본인의 키로 변경해야 합니다.

### 2. 프론트엔드 (Frontend - Next.js)

프론트엔드 서버는 `3000` 포트에서 실행됩니다.

1. 새 터미널을 열고 `frontend` 폴더로 이동합니다.
2. 의존성 패키지를 설치합니다 (최초 1회):
   ```bash
   cd frontend
   npm install
   ```
3. 개발 서버를 실행합니다:
   ```bash
   npm run dev
   ```

   - **접속 주소**: [http://localhost:3000](http://localhost:3000)

---

## 프로젝트 구조

```
├── backend/            # Spring Boot 백엔드 애플리케이션
│   ├── src/            # Java 소스 코드
│   ├── build.gradle    # 백엔드 빌드 설정
│   └── ...
├── frontend/           # Next.js 프론트엔드 애플리케이션
│   ├── src/            # React 컴포넌트 및 페이지
│   ├── package.json    # 프론트엔드 의존성 설정
│   └── ...
└── README.md           # 프로젝트 문서
```
