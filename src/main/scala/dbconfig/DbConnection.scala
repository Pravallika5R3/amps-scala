package dbconfig

import java.util.Properties//to load properties from application.properties
import java.sql.{Connection, DriverManager}//from jdbc allowmssql diver to connect

object DbConnection {
  private val props = new Properties()
  private val stream = getClass.getResourceAsStream("/application.properties")
  require(stream != null, "application.properties not found in src/main/resources!")
  props.load(stream)

  private val host = props.getProperty("db.host")
  private val port = props.getProperty("db.port")
  private val dbName = props.getProperty("db.name")
  private val user = props.getProperty("db.user")
  private val password = props.getProperty("db.password")

  private val url = s"jdbc:sqlserver://$host:$port;databaseName=$dbName;encrypt=true;trustServerCertificate=true;"

  def getConnection: Connection = {
    Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver")
    DriverManager.getConnection(url, user, password)
  }
}
