# Orbit

<p align="center">
  <img src="docs/orbit-readme-banner.png" alt="Orbit 프로젝트 대표 이미지">
</p>

[English](README.md)

## 1. 개요

Orbit는 분산 시스템에서 가변 길이 ObjectId를 생성하기 위한 경량 Java 라이브러리입니다.

모든 ObjectId에는 다음 필수 구성 요소가 포함됩니다.

- `yyyyMMddHHmmss` 형식의 14자리 생성일시
- 최소 10자리 이상의 암호학적으로 안전한 Base62 랜덤 값

다음 구성 요소는 선택적으로 포함할 수 있습니다.

- 환경: 운영 (`P`), 검증 (`S`), 개발 (`D`)
- 서버 정보
- ObjectId를 최초로 생성한 서비스 코드

ObjectId 길이는 24자부터 64자까지 설정할 수 있습니다. 생성일시와 선택 구성 요소를 추가한 후 남은 길이는 랜덤 값으로 자동 채워집니다.

ObjectId 예시:

```text
20261221213045PA01ORDRa8Zk21PxQ7
```

| 구성 요소        | 예시             | 필수 여부 |
|------------------|------------------|-----------|
| 생성일시         | `20261221213045` | 필수      |
| 환경             | `P`              | 선택      |
| 서버 정보        | `A01`            | 선택      |
| 최초 서비스 코드 | `ORDR`           | 선택      |
| Base62 랜덤 값   | `a8Zk21PxQ7`     | 필수      |

### 요구 사항

- Java 21 이상
- ObjectId 길이 24자 이상 64자 이하
- 서버 정보와 최초 서비스 코드는 Base62 문자 (`0-9`, `A-Z`, `a-z`)만 사용 가능

## 2. 설치법

Orbit는 [JitPack](https://jitpack.io)을 통해 배포됩니다.

### Gradle (Groovy DSL)

JitPack 저장소를 추가합니다.

```groovy
repositories {
    mavenCentral()
    maven { url = uri('https://jitpack.io') }
}
```

Orbit 의존성을 추가합니다.

```groovy
dependencies {
    implementation 'com.github.universe-labs-oss:Orbit:v0.1.1'
}
```

### Gradle (Kotlin DSL)

```kotlin
repositories {
    mavenCentral()
    maven("https://jitpack.io")
}

dependencies {
    implementation("com.github.universe-labs-oss:Orbit:v0.1.1")
}
```

### Maven

```xml

<repositories>
    <repository>
        <id>jitpack.io</id>
        <url>https://jitpack.io</url>
    </repository>
</repositories>

<dependency>
<groupId>com.github.universe-labs-oss</groupId>
<artifactId>Orbit</artifactId>
<version>v0.1.1</version>
</dependency>
```

## 3. 사용법

### ObjectIdFactory 생성

`ObjectIdFactory`는 서버 정보와 생성할 ObjectId 길이를 보관합니다. 동일한 서버에서 생성하는 ID에는 하나의 Factory를 재사용할 수 있습니다.

```java
import lab.universe.orbit.ObjectId;
import lab.universe.orbit.ObjectIdFactory;
import lab.universe.orbit.ServerInfo;

ObjectIdFactory factory = new ObjectIdFactory(
	new ServerInfo("A01"),
	32
);

ObjectId objectId = factory.create();

System.out.

println(objectId);
```

### 환경과 최초 서비스 정보 포함

```java
import lab.universe.orbit.Environment;
import lab.universe.orbit.ObjectId;
import lab.universe.orbit.ObjectIdFactory;
import lab.universe.orbit.OriginServiceCode;
import lab.universe.orbit.ServerInfo;

ObjectIdFactory factory = new ObjectIdFactory(
	new ServerInfo("A01"),
	32
);

ObjectId objectId = factory.create(
	Environment.PRODUCTION,
	new OriginServiceCode("ORDR")
);

System.out.

println(objectId);
```

사용 가능한 환경 값:

```java
Environment.PRODUCTION   // 운영: P
Environment.STAGING      // 검증: S
Environment.DEVELOPMENT  // 개발: D
```

### ObjectId 직접 생성

ObjectId마다 서로 다른 설정이 필요한 경우 Builder를 사용할 수 있습니다.

```java
ObjectId objectId = ObjectId.builder()
	.length(40)
	.environment(Environment.DEVELOPMENT)
	.serverInfo(new ServerInfo("DEV01"))
	.originServiceCode(new OriginServiceCode("PAY"))
	.build();
```

생성일시와 랜덤 값만 포함하는 최소 구성도 가능합니다.

```java
ObjectId objectId = ObjectId.create(24);
```

### ObjectId 정보 조회

```java
String value = objectId.getValue();
int length = objectId.length();
String randomValue = objectId.getRandomValue();

objectId.

getEnvironment().

ifPresent(System.out::println);
objectId.

getServerInfo().

ifPresent(System.out::println);
objectId.

getOriginServiceCode().

ifPresent(System.out::println);
```

### 빌드 및 테스트

```shell
./gradlew clean check
```

JaCoCo는 instruction, branch, line, complexity, method, class 커버리지 100%를 강제합니다. HTML 리포트는
`build/reports/jacoco/test/html/index.html`에 생성됩니다.
