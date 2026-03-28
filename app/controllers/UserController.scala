package controllers

import javax.inject._
import play.api.mvc._
import play.api.libs.json._
import models.User
import services.UserService
import scala.concurrent.{ExecutionContext, Future}

@Singleton
class UserController @Inject()(
                                cc: ControllerComponents,
                                service: UserService
                              )(implicit ec: ExecutionContext)
  extends AbstractController(cc) {

  def create: Action[JsValue] = Action(parse.json).async { request =>
    request.body.validate[User].fold(
      errors =>
        Future.successful(
          BadRequest(Json.obj("error" -> JsError.toJson(errors)))
        ),
      user =>
        service.create(user).map { id =>
          Ok(Json.obj("id" -> id))
        }
    )
  }

  def getAll: Action[AnyContent] = Action.async {
    service.findAll().map { users =>
      Ok(Json.toJson(users))
    }
  }

  def update(id: String): Action[JsValue] = Action(parse.json).async { request =>
    request.body.validate[User].fold(
      errors =>
        Future.successful(
          BadRequest(Json.obj("error" -> JsError.toJson(errors)))
        ),
      user =>
        service.update(id, user).map {
          case true  => Ok("Updated")
          case false => NotFound(Json.obj("error" -> "User not found"))
        }
    )
  }

  def delete(id: String): Action[AnyContent] = Action.async {
    service.delete(id).map {
      case true  => Ok("Deleted")
      case false => NotFound(Json.obj("error" -> "User not found"))
    }
  }

  def health: Action[AnyContent] = Action {
    Ok("UP")
  }
}