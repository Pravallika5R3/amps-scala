//
//package repository
//
//import dbconfig.DbConnection
//import model.Trade
//import java.sql.{BatchUpdateException, SQLException}
//
//sealed trait InsertOutcome
//case object Inserted extends InsertOutcome
//case object Duplicate extends InsertOutcome
//case class Failed(reason: String) extends InsertOutcome
//
//object TradeRepository {
//
//  private val InsertSql =
//    """INSERT INTO Trade (tradeId, symbol, quantity, price, side, status)
//      |VALUES (?, ?, ?, ?, ?, ?)""".stripMargin
//
//  private def isDuplicateSqlError(ex: SQLException): Boolean =
//    ex.getErrorCode == 2627 || ex.getErrorCode == 2601
//
//  private def bindTrade(ps: java.sql.PreparedStatement, t: Trade): Unit = {
//    ps.setString(1, t.tradeId)
//    ps.setString(2, t.symbol)
//    ps.setInt(3, t.quantity)
//    ps.setDouble(4, t.price)
//    ps.setString(5, t.side)
//    ps.setString(6, t.status)
//  }
//
//  def insertTrade(trade: Trade): InsertOutcome =
//    insertBatch(Seq(trade)).headOption.getOrElse(Failed("Empty result"))
//
//  /** Processes trades in chunks (default 500) so 1 lakh CSV rows won't blow memory or transaction logs. */
//  def insertBatch(trades: Seq[Trade], chunkSize: Int = 500): Seq[InsertOutcome] = {
//    if (trades.isEmpty) return Seq.empty
//
//    val conn = DbConnection.getConnection
//    try {
//      conn.setAutoCommit(false)
//      val results = scala.collection.mutable.ListBuffer.empty[InsertOutcome]
//
//      trades.grouped(chunkSize).foreach { chunk =>
//        val ps = conn.prepareStatement(InsertSql)
//        try {
//          chunk.foreach { t =>
//            bindTrade(ps, t)
//            ps.addBatch()
//          }
//          ps.executeBatch()
//          conn.commit()
//          results ++= Seq.fill(chunk.size)(Inserted)
//        } catch {
//          case bue: BatchUpdateException =>
//            conn.rollback()
//            val msg = Option(bue.getNextException).map(_.getMessage).getOrElse(bue.getMessage)
//            val outcome = if (isDupl icateSqlError(bue) || Option(bue.getNextException).exists(isDuplicateSqlError))
//              Duplicate
//            else
//              Failed(msg)
//            results ++= Seq.fill(chunk.size)(outcome)
//          case ex: SQLException =>
//            conn.rollback()
//            results ++= Seq.fill(chunk.size)(if (isDuplicateSqlError(ex)) Duplicate else Failed(ex.getMessage))
//          case ex: Exception =>
//            conn.rollback()
//            results ++= Seq.fill(chunk.size)(Failed(ex.getMessage))
//        } finally {
//          ps.close()
//        }
//      }
//
//      results.toSeq
//    } finally {
//      conn.setAutoCommit(true)
//      conn.close()
//    }
//  }
//}

















package repository

import dbconfig.DbConnection
import model.Trade

object TradeRepository {

  def insertTrade(trade: Trade): Unit = {

    val connection = DbConnection.getConnection

    val query =
      //multiline string
      """
        INSERT INTO Trade
        (tradeId, symbol, quantity, price, side, status)
        VALUES (?, ?, ?, ?, ?, ?)
      """

    val statement =
      connection.prepareStatement(query)

    statement.setString(1, trade.tradeId)//jdbc parameter indexing starts with 1
    statement.setString(2, trade.symbol)
    statement.setInt(3, trade.quantity)
    statement.setDouble(4, trade.price)
    statement.setString(5, trade.side)
    statement.setString(6, trade.status)

    statement.executeUpdate()//use to modify data not for read data like select

    statement.close()
    connection.close()
  }
  def tradeExists(tradeId: String): Boolean = {

    val connection =
      DbConnection.getConnection

    val query =
      """
        SELECT COUNT(*)
        FROM Trade
        WHERE tradeId = ?
      """

    val statement =
      connection.prepareStatement(query)

    statement.setString(1, tradeId)

    val result =
      statement.executeQuery()

    result.next()

    val exists =
      result.getInt(1) > 0

    result.close()
    statement.close()
    connection.close()

    exists
  }
}