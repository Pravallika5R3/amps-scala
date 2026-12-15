

  package json

  import com.fasterxml.jackson.databind.ObjectMapper
  import com.fasterxml.jackson.module.scala.DefaultScalaModule
  import model.{Trade, TradeResponse}

  object JsonUtil {

    private val mapper = new ObjectMapper()
//jacson is for java so use DefaultscalaModule soobject mapper read scala
    mapper.registerModule(DefaultScalaModule)
//deserialze
    def jsonToTrade(json: String): Trade = {
      mapper.readValue(json, classOf[Trade])
    }
//serialize
    def responseToJson(response: TradeResponse): String = {
      mapper.writeValueAsString(response)
    }
  }
