# Reproducer for HotswapAgent issue #639

Minimal Spring Boot + Vaadin application reproducing the binding problem from:
https://github.com/HotswapProjects/HotswapAgent/issues/639

## Stack

- Java 17+ (tested on Java 25)
- Spring Boot 3.4.2
- Vaadin 24.6.5
- Apache Tika `MediaType`
- HotswapAgent 2.0.2

## What this app does

`application.yml` contains:

```yaml
my.property.upload.allowed-media-types:
  - text/plain
```

It binds this config to:

```java
record UploadProperties(List<org.apache.tika.mime.MediaType> allowedMediaTypes)
```

Conversion is provided by `StringToTikaMediaTypeConverter`.

## Run without HotswapAgent (baseline)

```bash
mvn -q -DskipTests spring-boot:run -Dspring-boot.run.arguments=--server.port=0
```

Expected: application starts and logs `Allowed media types: [text/plain]`.

## Run with HotswapAgent 2.0.2

```bash
mvn -q -DskipTests spring-boot:run \
  -Dspring-boot.run.arguments=--server.port=0 \
  -Dspring-boot.run.jvmArguments='-javaagent:$HOME/.m2/repository/org/hotswapagent/hotswap-agent-core/2.0.2/hotswap-agent-core-2.0.2.jar'
```

On affected setups this should fail during startup with:

`ConverterNotFoundException: No converter found capable of converting from type [java.lang.String] to type [org.apache.tika.mime.MediaType]`

## Relevant files

- `src/main/java/com/example/reproducer/Issue639ReproducerApplication.java`
- `src/main/java/com/example/reproducer/UploadProperties.java`
- `src/main/java/com/example/reproducer/StringToTikaMediaTypeConverter.java`
- `src/main/resources/application.yml`
