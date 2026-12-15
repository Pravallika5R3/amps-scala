//package validation
//
//import model.Trade
//
//object TradeValidator {
//
//  private val AllowedSides = Set("BUY", "SELL")
//
//  private def nonEmptyTrimmed(s: String, field: String): Either[String, String] =
//    Option(s).map(_.trim).filter(_.nonEmpty).toRight(s"$field must not be empty")
//
//  def validate(trade: Trade): Either[String, Trade] =
//    for {
//      id     <- nonEmptyTrimmed(trade.tradeId, "tradeId")
//      symbol <- nonEmptyTrimmed(trade.symbol, "symbol")
//      _      <- Either.cond(trade.quantity > 0, (), "quantity must be greater than 0")
//      _      <- Either.cond(trade.price > 0.0, (), "price must be greater than 0")
//      side   <- Option(trade.side).map(_.trim.toUpperCase).filter(AllowedSides.contains)
//        .toRight("side must be BUY or SELL")
//      status <- Option(trade.status).map(_.trim.toUpperCase).filter(_ == "NEW")
//        .toRight("status must be NEW")
//    } yield trade.copy(
//      tradeId = id,
//      symbol = symbol.toUpperCase,
//      side = side,
//      status = status
//    )
//
//  def validateBatch(trades: Seq[Trade]): Seq[Either[String, Trade]] =
//    trades.map(validate)
//}
package validation

import model.Trade

object TradeValidator {

  def validate(trade: Trade): Option[String] = {

    trade match {

      case t if t.tradeId.isEmpty =>
        Some("Trade ID cannot be empty")

      case t if t.symbol.isEmpty =>
        Some("Symbol cannot be empty")

      case t if t.quantity <= 0 =>
        Some("Quantity must be greater than zero")

      case t if t.price <= 0 =>
        Some("Price must be greater than zero")

      case t if t.side != "BUY" &&
        t.side != "SELL" =>
        Some("Side must be BUY or SELL")

      case t if t.status != "NEW" =>
        Some("Status must be NEW")

      case _ =>
        None
    }
  }
}