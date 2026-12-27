# syntax=docker/dockerfile:1

FROM eclipse-temurin:27-jdk-resolute AS jdk
FROM postgres:18.6 AS build
COPY --from=jdk /opt/java/openjdk /opt/java/openjdk
ENV JAVA_HOME=/opt/java/openjdk
ENV PATH="${JAVA_HOME}/bin:${PATH}"
WORKDIR /build

COPY gradlew build.gradle settings.gradle ./
COPY gradle/ gradle/
COPY config/ config/
COPY src/main/ src/main/

RUN --mount=type=cache,target=/root/.gradle \
    mkdir -p /tmp/jooq-postgres && chown postgres:postgres /tmp/jooq-postgres && \
    gosu postgres initdb -D /tmp/jooq-postgres --auth=trust && \
    gosu postgres pg_ctl -D /tmp/jooq-postgres -l /tmp/jooq-postgres/log -o '-h 127.0.0.1' start && \
    JOOQ_BUILD_DATABASE=1 ./gradlew --no-daemon bootJar && \
    gosu postgres pg_ctl -D /tmp/jooq-postgres stop

FROM eclipse-temurin:27-jre-resolute AS runtime
WORKDIR /app

RUN groupadd --gid 10001 app \
    && useradd \
        --uid 10001 \
        --gid app \
        --no-create-home \
        --no-log-init \
        --shell /usr/sbin/nologin \
        app

COPY --from=build /build/build/libs/*.jar /app/application.jar

USER 10001:10001
ENTRYPOINT ["java", "-jar", "/app/application.jar"]
