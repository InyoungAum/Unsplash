# Unsplash

Unsplash API를 사용한 사진 탐색 / 좋아요 안드로이드 앱. Clean Architecture 기반 멀티 모듈 + Jetpack Compose 단일 Activity 구조.

## 기술 스택

| 카테고리 | 라이브러리 |
|---|---|
| 언어 / 빌드 | Kotlin 2.0.21, AGP 8.7.3, Gradle Version Catalog, KSP |
| UI | Jetpack Compose (BOM 2024.12.01), Material 3, Navigation Compose 2.8.5, Core SplashScreen API |
| 비동기 | Coroutines 1.8.1, Flow / StateFlow, Channel |
| 페이징 | Paging 3.3.4 (Compose 연동) |
| 네트워킹 | Retrofit 2.11.0, OkHttp 4.12.0, Kotlinx Serialization 1.7.3 |
| 이미지 로딩 | Coil 3.0.4 (OkHttp + 메모리/디스크 캐시 명시) |
| 영속성 | Room 2.6.1 (KSP) |
| DI | Hilt 2.52, Hilt Navigation Compose |
| 최소/타깃 SDK | min 24 / target 35 / compile 35, Java 21 |

## 아키텍처

Clean Architecture를 모듈 단위로 강제합니다. **presentation → domain ← data** 의존 방향, 도메인 모듈은 안드로이드 의존성을 갖지 않는 순수 Kotlin 모듈입니다.

```
                ┌──────────────┐
                │     app      │  ── 단일 Activity, NavHost, Hilt 애플리케이션
                └──────┬───────┘
        ┌──────────────┼──────────────┐
        ▼              ▼              ▼
 presentation-list  presentation-detail
        │              │
        ▼              ▼
   domain-list     domain-detail
        ▲              ▲
        │              │
   data-list       data-detail
        └──────┬───────┘
               ▼
   ┌────────────────────────────────┐
   │ common-presentation            │  공용 Compose 테마, strings.xml, UI 컴포넌트
   │ common-domain                  │  공용 도메인 타입 (DomainError 등)
   │ common-data                    │  Retrofit/OkHttp/Room/Coil/Hilt 모듈, 좋아요 저장소
   │ core                           │  공통 유틸
   └────────────────────────────────┘
```

### 모듈 책임

- **app** — `Application`(Hilt), 단일 `MainActivity`, `NavHost`로 list/detail 라우팅, SplashScreen API 적용.
- **presentation-\*** — Compose 화면 + ViewModel. `UiState` / `UiAction` / `UiEvent`(일회성 이벤트는 Channel) 패턴 사용. `Route` 컴포저블이 ViewModel을 주입받고 `Screen`은 상태/액션만 받는 stateless 형태.
- **domain-\*** — Repository 인터페이스, UseCase, 도메인 모델. 안드로이드 의존성 없음.
- **data-\*** — Retrofit DTO, Room Entity, Mapper, Repository 구현, Paging `PagingSource`.
- **common-data** — 인증/비인증 두 종류의 OkHttp 클라이언트(Hilt Qualifier로 구분), Coil 인스턴스, Room DB(`LikedPhotoDatabase`), 좋아요 사진 파일 저장(`ImageDownloader`), `LikedPhotoRepository`.
- **common-domain** — 공용 타입. 예: `DomainError`(Network / Unknown 등 sealed로 정의)로 raw exception 노출을 차단.
- **common-presentation** — Material 3 테마, 모든 사용자 노출 문자열의 단일 출처(`strings.xml`), 재사용 컴포저블.
- **core** — 모듈 간 공유되는 유틸.

### 데이터 흐름

1. `presentation-*`의 ViewModel이 UseCase를 호출.
2. UseCase가 도메인 Repository 인터페이스를 호출.
3. `data-*` Repository 구현이 Retrofit(원격) + Room/파일(로컬)을 조합.
4. 네트워크 예외는 Repository 경계에서 `DomainError`로 매핑되어 상위로 전달.
5. UI는 `StateFlow`(상태) + `Channel`(스낵바 등 일회성 이벤트)로 갱신.

### 좋아요 동기화

- 토글 시 Room INSERT/DELETE와 이미지 파일 쓰기/삭제를 `NonCancellable` 컨텍스트에서 원자적으로 처리, 실패 시 파일 정리.
- 상세 화면은 네트워크 실패 시 캐시된 `LikedPhoto`로 폴백하여 오프라인 열람을 지원.

## 빌드

`local.properties`에 Unsplash Access Key 설정 후 빌드합니다.

```properties
UNSPLASH_ACCESS_KEY=your_access_key_here
```

```bash
./gradlew :app:assembleDebug
```