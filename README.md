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

### 에뮬레이터에서 실행 (권장)
1. **Android Studio** 실행 → **File → Open** → `D:\Seth Development\DeliveryTracker` 선택
2. **Sync Project with Gradle Files** 완료 대기
3. 상단 **Run** 버튼(▶) 클릭 또는 **Run → Run 'app'**
4. 기기 선택: **Medium_Phone_API_36.1** 등 사용 중인 AVD 선택

에뮬레이터가 꺼져 있으면 **Tools → Device Manager**에서 AVD를 먼저 실행할 수 있습니다.

### 커맨드라인 (Windows)
```bat
cd "D:\Seth Development\DeliveryTracker"
set JAVA_HOME=C:\Program Files\Android\Android Studio\jbr
gradlew.bat installDebug
```
- JDK 21 사용 시 일부 환경에서 `JdkImageTransform`/jlink 오류가 나올 수 있음. 이 경우 위처럼 **Android Studio에서 Run**으로 실행하면 됨.
- APK만 빌드: `gradlew.bat assembleDebug` → `app\build\outputs\apk\debug\app-debug.apk`

## 테스트
```bash
./gradlew connectedAndroidTest
```
(에뮬레이터 또는 연결된 기기 필요)

## 버전
- `VERSION` 파일 및 `app/build.gradle.kts`의 `versionCode`/`versionName` 참고.
