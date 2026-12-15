package messaging
import scala.util.Try
import service.TradeService
import model.TradeResponse
import com.crankuptheamps.client.Client
import scala.jdk.CollectionConverters._
import json.JsonUtil
//import repository.TradeRepository
object TradeSubscriber {
  def start(): Unit = {
    val client =
      new Client("TradeSubscriber")
    try {
      client.connect("tcp://localhost:9007/amps/json")
      client.logon()
      println("Waiting For Messages...")
      val stream = client.subscribe("trade-topic")
      try {
        for (message <- stream.iterator().asScala) { //It keeps listening forever and processes one message at a time.
//message not just contain trade so extract only payload
          val json = message.getData

          println("Received:")
          println(json)

          val response =

            Try {

              val trade =
                JsonUtil.jsonToTrade(json)

              println(trade)

              TradeService.processTrade(trade)

            }.getOrElse(

              TradeResponse(
                "UNKNOWN",
                "FAILED",
                "Invalid JSON Message"
              )
            )

          val responseJson = JsonUtil.responseToJson(response)

          println("Response JSON:")
          println(responseJson)
          client.publish(
            "trade-output",
            responseJson
          )

          println("Response Published")
        }
      }
      finally {
        stream.close()

      }

    } finally {

      client.close()

    }
  }
}