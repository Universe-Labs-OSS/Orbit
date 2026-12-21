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

Add Orbit using a Git tag such as `v0.1.0`:

```groovy
dependencies {
    implementation 'com.github.Universe-Labs-OSS:Orbit:v0.1.0'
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
