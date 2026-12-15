package messaging

import com.crankuptheamps.client.Client

object TradePublisher {
  def publish(): Unit = {
    val client = new Client("TradePublisher")
    try {

      client.connect("tcp://localhost:9007/amps/json")
      client.logon()//Authenticate and register session withAmps

      val tradeJson =
        List(
          """{"tradeId":"TRD10009","symbol":"AAPL","quantity":10,"price":150,"side":"BUY","status":"NEW"}""",
          """{"tradeId":"TRD10008","symbol":"MSFT","quantity":6,"price":250,"side":"SELL","status":"NEW"}""",
          """{"tradeId":"TRD10004","symbol":"GOOG","quantity":10,"price":120,"side":"BUY","status":"NEW"}"""
        )
tradeJson.foreach {eachtrade=>
  client.publish(
    "trade-topic",
    eachtrade
  )
  //println(s"Published: $eachtrade")
}

    }catch{
      case e:Exception=>println(s"Publishing Failed: ${e.getMessage}")
    } finally {

      client.close()

    }
  }
}
