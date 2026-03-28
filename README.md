# Play Framework Scala CRUD API with MongoDB

A production-style CRUD API built using Play Framework (Scala) with MongoDB as backend storage.

## Tech Stack

* Scala
* Play Framework
* MongoDB
* Docker
* SBT

---

# Project Structure

```text
play-mongo-crud/
├── app/
│   ├── config/
│   │   └── MongoModule.scala
│   ├── controllers/
│   │   └── UserController.scala
│   ├── models/
│   │   └── User.scala
│   ├── repositories/
│   │   ├── UserRepository.scala
│   │   └── UserRepositoryImpl.scala
│   ├── services/
│   │   ├── UserService.scala
│   │   └── UserServiceImpl.scala
│   └── Module.scala
│
├── conf/
│   ├── application.conf
│   └── routes
│
├── build.sbt
└── docker-compose.yml
```

---

# Create Play Project

Install giter8 if not already available:

```bash
sbt new playframework/play-scala-seed.g8
```

Project name:

```bash
play-mongo-crud
```

Move into project:

```bash
cd play-mongo-crud
```

---

# Add Dependencies

Update `build.sbt`

```scala
libraryDependencies ++= Seq(
  guice,
  "org.mongodb.scala" %% "mongo-scala-driver" % "5.6.4",
  "com.typesafe.play" %% "play-json" % "2.10.8"
)
```

Reload project:

```bash
sbt reload
sbt compile
```

---

# Run MongoDB using Docker

Start MongoDB with minimal resource usage:

```bash
docker run -d \
  --name mongodb \
  -p 27017:27017 \
  --memory="256m" \
  --cpus="0.5" \
  -e MONGO_INITDB_ROOT_USERNAME=admin \
  -e MONGO_INITDB_ROOT_PASSWORD=admin \
  mongo:7
```

Check container:

```bash
docker ps
```

---

# Alternative: Docker Compose

Create `docker-compose.yml`

```yaml
version: '3.8'

services:
  mongo:
    image: mongo:7
    container_name: mongo
    ports:
      - "27017:27017"
    mem_limit: 256m
    cpus: 0.5
    environment:
      MONGO_INITDB_ROOT_USERNAME: admin
      MONGO_INITDB_ROOT_PASSWORD: admin
```

Run:

```bash
docker compose up -d
```

---

# Application Configuration

Update `conf/application.conf`

```hocon
mongodb.uri = "mongodb://admin:admin@localhost:27017"
mongodb.database = "playcrud"
mongodb.collection = "users"
```

---

# Run Application

Start Play server:

```bash
sbt run
```

Application starts at:

```text
http://localhost:9000
```

Health check:

```text
GET /health
```

---

# API Endpoints

## Create User

```bash
curl -X POST http://localhost:9000/users \
-H "Content-Type: application/json" \
-d '{"name":"John","age":30}'
```

---

## Get All Users

```bash
curl http://localhost:9000/users
```

---

## Update User

```bash
curl -X PUT http://localhost:9000/users/{id} \
-H "Content-Type: application/json" \
-d '{"name":"Updated","age":35}'
```

---

## Delete User

```bash
curl -X DELETE http://localhost:9000/users/{id}
```

---

# Routes

Defined in `conf/routes`

```scala
POST    /users       controllers.UserController.create
GET     /users       controllers.UserController.getAll
PUT     /users/:id   controllers.UserController.update(id: String)
DELETE  /users/:id   controllers.UserController.delete(id: String)
GET     /health      controllers.UserController.health
```

---

# Production Improvements Included

* Dependency Injection
* Repository Pattern
* Service Layer
* Config-based Mongo connection
* Typed Mongo repository
* Health endpoint

---

# Recommended Next Enhancements

* Pagination
* Filtering
* PATCH support
* Global exception handler
* Logging
* Unit tests
* Swagger/OpenAPI

```
```
