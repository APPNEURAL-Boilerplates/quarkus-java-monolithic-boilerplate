.PHONY: dev test build docker-up

dev:
	./mvnw quarkus:dev

test:
	./mvnw test

build:
	./mvnw package

docker-up:
	docker compose up --build
