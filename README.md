# Orbit

Orbit provides variable-length ObjectIds for distributed Java services.

Each ObjectId contains a 14-character creation timestamp and a Base62 random value. Environment, server information, and origin service code can be included as optional components. The total ObjectId length can be configured from 24 to 64 characters.

## Installation with JitPack

Add the JitPack repository:

```groovy
repositories {
    maven { url = uri('https://jitpack.io') }
}
```

Add Orbit using a Git tag such as `v0.1.1`:

```groovy
dependencies {
    implementation 'com.github.universe-labs-oss:Orbit:v0.1.1'
}
```

## Usage

```java
ObjectIdFactory factory = new ObjectIdFactory(new ServerInfo("A01"), 32);

ObjectId objectId = factory.create(
        Environment.PRODUCTION,
        new OriginServiceCode("ORDR")
);

System.out.println(objectId);
```

The factory keeps the server information and ObjectId length, while environment and origin service code can be supplied for each generated ObjectId.

## Build

```shell
./gradlew clean build publishToMavenLocal
```

The JitPack build is configured in `jitpack.yml` and uses Java 21.

## Test coverage

JaCoCo enforces 100% instruction, branch, line, complexity, method, and class coverage during the Gradle `check` task:

```shell
./gradlew clean check jacocoTestReport
```

The HTML coverage report is generated at `build/reports/jacoco/test/html/index.html`. The build fails when any enforced coverage metric falls below 100%.
