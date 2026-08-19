FROM golang:1.19-alpine AS build
COPY . /src/
WORKDIR /src/
RUN go mod download
RUN CGO_ENABLED=0 go build -o /bin/api-accounts ./cmd/server/main.go

FROM scratch
COPY --from=build /bin/api-accounts /bin/api-accounts
COPY --from=dedosmedia/healthcheck:v1 /bin/healthcheck /bin/healthcheck
ENV CONFIG_SERVER http://config-server:9999
ENV SERVER_PORT 9092
EXPOSE $SERVER_PORT

ENTRYPOINT ["/bin/api-accounts"]
# Esta imagen no tiene  shell, y por lo tanto al nmo invocar el comando con sh, no podemos mapear variables como ${SERVER_PORT}
HEALTHCHECK --interval=5s --timeout=5s --retries=5 CMD ["/bin/healthcheck","http://localhost:9092/accounts/health"] 

