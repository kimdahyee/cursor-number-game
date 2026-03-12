# Number Game (Jetpack Compose)

1부터 100 사이의 숫자를 맞추는 간단한 게임 앱입니다.

## 실행
- Android Studio에서 이 폴더를 Open
- (권장) JDK 17 설정
- `app` 실행

## 터미널에서 Gradle로 빌드(선택)
JDK 17이 설치되어 있고, `JAVA_HOME`이 설정되어 있어야 합니다.

```bash
./gradlew assembleDebug
```

## 구조
- `settings.gradle.kts`, `build.gradle.kts`: 루트 Gradle 설정
- `app/build.gradle.kts`: 앱 모듈(Compose Material3)
- `app/src/main/java/.../MainActivity.kt`: 게임 UI/로직

## 패키지명
- `com.example.numbergame`

