import messaging.TradeSubscriber

object Main {

  def main(args: Array[String]): Unit = {

    println(
      "Starting Trade Subscriber..."
    )

    TradeSubscriber.start()

  }
}