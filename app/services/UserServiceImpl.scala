package services

import javax.inject._
import repositories.UserRepository
import models.User

import scala.concurrent.Future

@Singleton
class UserServiceImpl @Inject()(
                                 repo: UserRepository
                               ) extends UserService {

  override def create(user: User): Future[String] =
    repo.create(user)

  override def findAll(): Future[Seq[User]] =
    repo.findAll()

  override def update(id: String, user: User): Future[Boolean] =
    repo.update(id, user)

  override def delete(id: String): Future[Boolean] =
    repo.delete(id)
}