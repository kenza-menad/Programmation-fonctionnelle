import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

object Td1 {

  case class Information(
    message: String,
    country: String,
    timestamp: LocalDateTime,
    tags: List[String],
    price: Int
  )

  def parseInformation(line: String): Information = {
    val parts = line.split("--")
    val timestamp = parts(0).trim
    val country = parts(1).trim
    val message = parts(2).trim
    val tags = parts(3).split(",").map(_.trim).toList
    val price = parts(4).split("€")(0).trim.toInt
    Information(message, country, LocalDateTime.parse(timestamp, DateTimeFormatter.ISO_LOCAL_DATE_TIME), tags, price)
  }

  // qui permet d’avoir la liste des timestamps des informations
  def informationTimestamps(infos: List[Information]): List[LocalDateTime] =
    infos.map(_.timestamp)

  // informationTag qui permet de connaître les informations contenant un tag
  def informationTag(tag: String)(infos: List[Information]): List[Information] =
    infos.filter(_.tags.contains(tag))

  // informationTagOneOf qui permet de connaître les informations contenant un ou plusieurs tags pris dans une liste
  def informationTagOneOf(tags: List[String])(infos: List[Information]): List[Information] =
    infos.filter(info => info.tags.exists(tags.contains))

  // informationMessageSuchThat qui permet de connaître les informations qui satisfont une condition donnée portant sur le message
  def informationMessageSuchThat(condition: String => Boolean)(infos: List[Information]): List[Information] =
    infos.filter(info => condition(info.message))

  // informationCountry qui permet de connaître les informations d’un pays donné
  def informationCountry(country: String)(infos: List[Information]): List[Information] =
    infos.filter(_.country == country)

  @main def test(): Unit = {
    val rawInformation = List(
      "2017-05-08T14:39:06 -- France -- This is an information -- tag1 -- 2€",
      "2017-05-08T14:49:06 -- UK -- This is another information -- tag1,tag2 -- 4€",
      "2018-05-10T14:39:06 -- France -- This is a newer information -- tag3 -- 8€"
    )

    val information = rawInformation.map(parseInformation)

    println("Timestamps :")
    println(informationTimestamps(information))

    println("\nInformations avec le tag 'tag1' :")
    println(informationTag("tag1")(information))

    println("\nInformations dont le message commence par 'This' :")
    println(informationMessageSuchThat(_.startsWith("This"))(information))

    println("\nInformations avec le tag 'tag1' :")
    println(informationTag("tag1")(information))

    println("\nInformations avec les tags 'tag2' ou 'tag3' :")
    println(informationTagOneOf(List("tag2", "tag3"))(information))

    println("\nPrix total des informations concernant la France :")
    val totalPrice = informationCountry("France")(information).map(_.price).sum
    println(totalPrice)
  }
}                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           
