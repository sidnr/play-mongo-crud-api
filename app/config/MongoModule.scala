package config

import javax.inject._
import com.typesafe.config.Config
import org.mongodb.scala._

@Singleton
class MongoModule @Inject()(config: Config) {

  private val uri = config.getString("mongodb.uri")
  private val dbName = config.getString("mongodb.database")

  private val client: MongoClient = MongoClient(uri)

  val database: MongoDatabase = client.getDatabase(dbName)
}