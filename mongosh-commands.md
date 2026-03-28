# MongoDB Setup (Docker)

Start MongoDB locally using Docker:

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

## Connect to MongoDB shell

```bash
docker exec -it mongodb mongosh
```

## Authenticate

```text id="m2c9vn"
db.auth("admin", "admin")
```

## Switch to application database

```text
use playcrud
```

## View collections

```text
show collections
```

## Query documents

```text
db.users.find().pretty()
```
