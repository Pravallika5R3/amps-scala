package service
import scala.util.{Failure, Try,Success}
import model.{Trade, TradeResponse}
import repository.TradeRepository
import validation.TradeValidator

object TradeService {
//makes business decisions business logic-rules
  def processTrade(trade: Trade): TradeResponse = {
    TradeValidator.validate(trade) match {

      case Some(errorMessage) =>

        TradeResponse(
          trade.tradeId,
          "REJECTED",
          errorMessage
        )

      case None =>

        if (
          TradeRepository.tradeExists(
            trade.tradeId
          )
        ) {

          TradeResponse(
            trade.tradeId,
            "DUPLICATE",
            "Trade ID already exists"
          )

        } else {

          Try {

            TradeRepository.insertTrade(trade)

          } match {

            case Success(_) =>
              TradeResponse(
                trade.tradeId,
                "SUCCESS",
                "Trade inserted successfully"
              )

            case Failure(ex) =>

              TradeResponse(
                trade.tradeId,
                "FAILED",
                ex.getMessage
              )
          }
        }
        //    if (!TradeValidator.validate(trade)) {
        //
        //      TradeResponse(
        //        trade.tradeId,
        //        "REJECTED",
        //        "Invalid trade details"
        //      )
        //
        //    } else if (TradeRepository.tradeExists(trade.tradeId)) {
        //
        //      TradeResponse(
        //        trade.tradeId,
        //        "DUPLICATE",
        //        "Trade ID already exists"
        //      )
        //
        //    } else {
        //
        //      try {
        //
        //        TradeRepository.insertTrade(trade)
        //
        //        TradeResponse(
        //          trade.tradeId,
        //          "SUCCESS",
        //          "Trade inserted successfully"
        //        )
        //
        //      } catch {
        //
        //        case _: Exception =>
        //
        //          TradeResponse(
        //            trade.tradeId,
        //            "FAILED",
        //            "Database processing failed"
        //          )
        //      }
        //    }

    }
  }
}

