# JWT Key Generator

JWT 서명 및 검증에 사용할 RSA 공개키/개인키를 생성하는 도구입니다.

생성된 키는 Spring Security OAuth2 Resource Server에서 JWT 발급 및 검증에 사용할 수 있습니다.

## 요구 사항

* Java 21 이상

## 빌드

```bash
./gradlew bootJar
```

빌드가 완료되면 다음 파일이 생성됩니다.

```text
build/libs/jwt-keygen.jar
```

## 사용 방법

### 기본 실행

```bash
java -jar jwt-keygen.jar
```

기본 설정:

* 출력 경로: `${user.home}/.jwt`
* 키 크기: `2048`

생성 결과:

```text
${user.home}/.jwt/
 ├─ app.key
 └─ app.pub
```

예시:

```text
C:\Users\kim\.jwt\app.key
C:\Users\kim\.jwt\app.pub
```

또는

```text
/home/kim/.jwt/app.key
/home/kim/.jwt/app.pub
```

---

### 출력 경로 지정

```bash
java -jar jwt-keygen.jar --output=D:/keys
```

또는

```bash
java -jar jwt-keygen.jar --o=D:/keys
```

생성 결과:

```text
D:/keys/app.key
D:/keys/app.pub
```

---

### 키 크기 지정

```bash
java -jar jwt-keygen.jar --size=4096
```

또는

```bash
java -jar jwt-keygen.jar --s=4096
```

지원 값:

* 2048 (기본값)
* 3072
* 4096

---

### 출력 경로와 키 크기 함께 지정

```bash
java -jar jwt-keygen.jar \
  --output=D:/keys \
  --size=4096
```

또는

```bash
java -jar jwt-keygen.jar \
  --o=D:/keys \
  --s=4096
```

## 생성되는 파일

### app.key

RSA 개인키(Private Key)

```text
-----BEGIN PRIVATE KEY-----
...
-----END PRIVATE KEY-----
```

JWT Access Token 서명에 사용됩니다.

### app.pub

RSA 공개키(Public Key)

```text
-----BEGIN PUBLIC KEY-----
...
-----END PUBLIC KEY-----
```

JWT 검증에 사용됩니다.

## Spring Security 설정

application.properties

```properties
jwt.private.key=file:${user.home}/.jwt/app.key
jwt.public.key=file:${user.home}/.jwt/app.pub
```

또는

```properties
jwt.private.key=file:D:/keys/app.key
jwt.public.key=file:D:/keys/app.pub
```

## 참고

* 개인키(`app.key`)는 절대 외부에 공개하면 안 됩니다.
* 공개키(`app.pub`)는 JWT 검증이 필요한 서비스에 배포할 수 있습니다.
* 생성되는 키는 PEM 형식의 RSA Key Pair입니다.
* 기본 키 크기인 2048bit를 권장합니다.
