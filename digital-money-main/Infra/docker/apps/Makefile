docker-img-java:
	@mvn -f ../../../Backend/${SERVICE}/pom.xml clean install -Dmaven.test.skip=true
	DOCKER_BUILDKIT=0 docker buildx build --platform linux/amd64 -t ${SERVICE}:latest ../../../Backend/${SERVICE}
	@mvn -f ../../../Backend/${SERVICE}/pom.xml clean
	@echo -e '\n############################################################################## ${SERVICE} SUCCESS #############################################################################\n'

docker-img-go:
	DOCKER_BUILDKIT=1 docker build -t ${SERVICE}:latest ../../../Backend/${SERVICE}
	@echo -e '\n############################################################################## ${SERVICE} SUCCESS #############################################################################\n'

docker-img:
	@docker build -t ${SERVICE}:latest ../../../Backend/${SERVICE}
	@echo -e '\n############################################################################## ${SERVICE} SUCCESS #############################################################################\n'

docker-rmi:
	@docker rmi ${SERVICE}:latest && echo "$(SERVICE) image deleted" || echo "$(SERVICE) image not exists"

up: 
	@make docker-img-go SERVICE=api-accounts
	@make docker-img-java SERVICE=config-server
	@make docker-img-java SERVICE=eureka-server
	@make docker-img-java SERVICE=gateway-server
	@make docker-img-java SERVICE=api-cards
	@make docker-img-java SERVICE=api-users
	@make docker-img-java SERVICE=api-transactions
	@echo -e '\n############################################################################## INICIANDO DOCKER COMPOSE ##############################################################################\n'
	@docker compose --env-file variables.env up -d --build --force-recreate --remove-orphans

down:
	@docker compose down

kill:
	@docker compose down -v --rmi all

clean-images:
	@make docker-rmi SERVICE=api-accounts
	@make docker-rmi SERVICE=config-server
	@make docker-rmi SERVICE=eureka-server
	@make docker-rmi SERVICE=gateway-server
	@make docker-rmi SERVICE=api-cards
	@make docker-rmi SERVICE=api-users
	@make docker-rmi SERVICE=api-users
	@make docker-rmi SERVICE=api-transactions

deploy:
	@curl -I -X POST -H "Jenkins-Crump:111834aedea0bd5c1f4132bae6cde6e37d" http://digital-money:111834aedea0bd5c1f4132bae6cde6e37d@backend.digitalmoney.click:8080/job/digital-money-backend/buildWithParameters?token=benjhaski-tolot&branch=${branch}

deploy-clean:
	@curl -I -X POST http://digital-money:111834aedea0bd5c1f4132bae6cde6e37d@backend.digitalmoney.click:8080/job/digital-money-backend-clean/build?token=benjhaski-tolot -H "Jenkins-Crump:111834aedea0bd5c1f4132bae6cde6e37d"
