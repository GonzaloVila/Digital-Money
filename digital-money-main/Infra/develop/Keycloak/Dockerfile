# Este código genera una imagen de keycloak optimizada para conectar a mysql, habilita endpoints para métricas y healtcheks
# Mayor información en el siguiente link
# Building your optimized Keycloak docker image
# https://www.keycloak.org/server/containers

FROM quay.io/keycloak/keycloak:19.0.3 as builder

ENV KC_HEALTH_ENABLED=true
ENV KC_METRICS_ENABLED=true
ENV KC_DB=mysql
# Install custom providers
RUN curl -sL https://github.com/aerogear/keycloak-metrics-spi/releases/download/2.5.3/keycloak-metrics-spi-2.5.3.jar -o /opt/keycloak/providers/keycloak-metrics-spi-2.5.3.jar
RUN /opt/keycloak/bin/kc.sh build

FROM quay.io/keycloak/keycloak:19.0.3
COPY --from=builder /opt/keycloak/ /opt/keycloak/
WORKDIR /opt/keycloak
ENV KC_PROXY edge
ENV KC_HOSTNAME_STRICT_HTTPS=false
ENTRYPOINT ["/opt/keycloak/bin/kc.sh"]