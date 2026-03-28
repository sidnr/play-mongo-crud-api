package repositories

import models.User
import scala.concurrent.Future

trait UserRepository {
  def create(user: User): Future[String]
  def findAll(): Future[Seq[User]]
  def update(id: String, user: User): Future[Boolean]
  def delete(id: String): Future[Boolean]
}