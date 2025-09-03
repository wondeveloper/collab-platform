# Getting Started

### Reference Documentation
For further reference, please consider the following sections:

* [Official Apache Maven documentation](https://maven.apache.org/guides/index.html)
* [Spring Boot Maven Plugin Reference Guide](https://docs.spring.io/spring-boot/3.5.5/maven-plugin)
* [Create an OCI image](https://docs.spring.io/spring-boot/3.5.5/maven-plugin/build-image.html)
* [Spring Reactive Web](https://docs.spring.io/spring-boot/3.5.5/reference/web/reactive.html)
* [Cloud Stream](https://docs.spring.io/spring-cloud-stream/reference/)
* [Spring for Apache Kafka](https://docs.spring.io/spring-boot/3.5.5/reference/messaging/kafka.html)
* [RSocket](https://rsocket.io/)
* [Spring gRPC](https://docs.spring.io/spring-grpc/reference/index.html)
* [Spring Data R2DBC](https://docs.spring.io/spring-boot/3.5.5/reference/data/sql.html#data.sql.r2dbc)
* [Spring for GraphQL](https://docs.spring.io/spring-boot/3.5.5/reference/web/spring-graphql.html)
* [Spring Data Reactive Redis](https://docs.spring.io/spring-boot/3.5.5/reference/data/nosql.html#data.nosql.redis)
* [Docker Compose Support](https://docs.spring.io/spring-boot/3.5.5/reference/features/dev-services.html#features.dev-services.docker-compose)

### Guides
The following guides illustrate how to use some features concretely:

* [Building a Reactive RESTful Web Service](https://spring.io/guides/gs/reactive-rest-com.wondeveloper.collabservice.service/)
* [Accessing data with R2DBC](https://spring.io/guides/gs/accessing-data-r2dbc/)
* [Building a GraphQL com.wondeveloper.collabservice.service](https://spring.io/guides/gs/graphql-server/)
* [Messaging with Redis](https://spring.io/guides/gs/messaging-redis/)

### Additional Links
These additional references should also help you:

* [Various sample apps using Spring gRPC](https://github.com/spring-projects/spring-grpc/tree/main/samples)
* [R2DBC Homepage](https://r2dbc.io)

### Docker Compose support
This project contains a Docker Compose file named `compose.yaml`.
In this file, the following services have been defined:

* postgres: [`postgres:latest`](https://hub.docker.com/_/postgres)
* redis: [`redis:latest`](https://hub.docker.com/_/redis)

Please review the tags of the used images and set them to the same as you're running in production.

### Maven Parent overrides

Due to Maven's design, elements are inherited from the parent POM to the project POM.
While most of the inheritance is fine, it also inherits unwanted elements like `<license>` and `<developers>` from the parent.
To prevent this, the project POM contains empty overrides for these elements.
If you manually switch to a different parent and actually want the inheritance, you need to remove those overrides.

