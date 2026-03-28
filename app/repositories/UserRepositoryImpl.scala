package repositories

import javax.inject._
import config.MongoModule
import models.User
import scala.concurrent.{ExecutionContext, Future}

import org.mongodb.scala._
import org.mongodb.scala.model.Filters._
import org.mongodb.scala.model.Updates._
import org.bson.types.ObjectId

@Singleton
class UserRepositoryImpl @Inject()(
                                    mongo: MongoModule
                                  )(implicit ec: ExecutionContext)
  extends UserRepository {

  private val collection =
    mongo.database.getCollection("users")

  override def create(user: User): Future[String] = {

    val doc = Document(
      "name" -> user.name,
      "age" -> user.age
    )

    collection.insertOne(doc).toFuture().map { result =>
      result.getInsertedId.asObjectId().getValue.toHexString
    }
  }

  override def findAll(): Future[Seq[User]] = {

    collection.find().toFuture().map { docs =>
      docs.map { doc =>
        User(
          Some(doc.getObjectId("_id").toHexString),
          doc.getString("name"),
          doc.getInteger("age")
        )
      }
    }
  }

  override def update(id: String, user: User): Future[Boolean] = {

    collection.updateOne(
      equal("_id", new ObjectId(id)),
      combine(
        set("name", user.name),
        set("age", user.age)
      )
    ).toFuture().map(_.getModifiedCount > 0)
  }

  override def delete(id: String): Future[Boolean] = {

    collection.deleteOne(
      equal("_id", new ObjectId(id))
    ).toFuture().map(_.getDeletedCount > 0)
  }
}