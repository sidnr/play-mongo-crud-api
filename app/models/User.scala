package models

import play.api.libs.json._

case class User(
                 _id: Option[String],
                 name: String,
                 age: Int
               )

object User {
  implicit val format: OFormat[User] = Json.format[User]
}