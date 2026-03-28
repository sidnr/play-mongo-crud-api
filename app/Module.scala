import com.google.inject.AbstractModule
import repositories._
import services._

class Module extends AbstractModule {

  override def configure(): Unit = {

    bind(classOf[UserRepository])
      .to(classOf[UserRepositoryImpl])

    bind(classOf[UserService])
      .to(classOf[UserServiceImpl])
  }
}