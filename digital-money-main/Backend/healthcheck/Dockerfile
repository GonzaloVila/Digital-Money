FROM golang:1.19-alpine AS build
COPY . /src/
WORKDIR /src/
RUN --mount=type=cache,target=/go/pkg/mod --mount=type=cache,target=/root/.cache/go-build CGO_ENABLED=0 go build -o /bin/healthcheck ./main.go

FROM scratch
COPY --from=build /bin/healthcheck /bin/healthcheck
ENTRYPOINT ["/bin/healthcheck"]
