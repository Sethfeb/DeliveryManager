# PLAN: 배달 수입·이동거리 정리 앱

## 1. 아키텍처
- **단일 Activity** (MainActivity) + Jetpack Compose.
- **화면**: 대시보드 / 기록 목록 / 기록 추가 (하단 내비게이션).
- **데이터**: Room DB (로컬만), Repository → ViewModel → UI.

## 2. 데이터 모델
- `DeliveryRecord`: id, platform(BAEMIN/COUPANG), dateMillis, incomeWon, distanceKm, deliveryCount, memo.
- `PlatformSumRow`: 플랫폼별 수입 집계용.

## 3. 주요 흐름
- **추가**: AddRecordScreen에서 플랫폼·날짜·수입·거리·건수·메모 입력 → ViewModel.addRecord → Repository.insert → DB.
- **목록**: RecordListScreen에서 Flow 수집 → LazyColumn 표시. 삭제 시 ViewModel.deleteRecord.
- **대시보드**: 이번 달 기간(from/to)으로 총 수입·총 거리·총 건수·플랫폼별 수입 조회 후 표시.

## 4. 버전
- `app/build.gradle.kts`의 versionCode/versionName 및 루트 `VERSION` 파일로 관리. 기능 추가/삭제 시 수동 갱신.
