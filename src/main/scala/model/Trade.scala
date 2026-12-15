package model
//business data
case class Trade (
  tradeId:String,
  symbol :String,
  quantity :Int,
  price:Double,
  side :String,
  status:String

  )