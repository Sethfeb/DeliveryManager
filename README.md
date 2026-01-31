# 배달 정산 (DeliveryTracker)

배민커넥트·쿠팡 배달의 **수입·이동거리·건수**를 수동 입력하여 한곳에서 정리·집계하는 안드로이드 전용 앱입니다.

## 제한사항
- **배민커넥트·쿠팡**에서 배달원용 공식 API·정산 CSV 내보내기는 제공되지 않는 것으로 확인됨.  
  따라서 **자동 연동 없음**. 앱에서 **수동 입력**만 지원합니다.

## 기능
- **기록 추가**: 플랫폼(배민/쿠팡), 날짜, 수입(원), 이동거리(km), 배달 건수, 메모.
- **기록 목록**: 날짜 내림차순 목록, 삭제.
- **대시보드**: 이번 달 총 수입·총 이동거리·총 건수·플랫폼별 수입.

## 환경
- **OS**: Android (minSdk 24, targetSdk 34)
- **언어**: Kotlin 1.9, UI: Jetpack Compose, DB: Room

## 빌드·실행
```bash
cd "D:\Seth Development\DeliveryTracker"
./gradlew assembleDebug
# APK: app/build/outputs/apk/debug/app-debug.apk
```
Android Studio에서 프로젝트 열고 Run으로 에뮬레이터/기기 실행.

## 테스트
```bash
./gradlew connectedAndroidTest
```
(에뮬레이터 또는 연결된 기기 필요)

## 버전
- `VERSION` 파일 및 `app/build.gradle.kts`의 `versionCode`/`versionName` 참고.
