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
    infos.filter(_.tags.contains(tag))//<==>I==>I.TAGS.CONTAIns(tag)
  // informationTagOneOf qui permet de connaître les informations contenant un ou plusieurs tags pris dans une liste
  def informationTagOneOf(tags: List[String])(infos: List[Information]): List[Information] =
    infos.filter(info => info.tags.exists(tags.contains))
       // ou le faire comme ca  def informationTAGOneOf(tag: String)(information:List[Information]):List[Information]={
        //informations.filtre(.tags.contains(tag))}

  // informationMessageSuchThat qui permet de connaître les informations qui satisfont une condition donnée portant sur le message
  def informationMessageSuchThat(condition: String => Boolean)(infos: List[Information]): List[Information] =
    infos.filter(info => condition(info.message))

  // informationCountry qui permet de connaître les informations d’un pays donné
  def informationCountry(country: String)(infos: List[Information]): List[Information] =
    infos.filter(_.country == country)


    //patie 1.b
    // la partie la plus difficile du td
    def selection[T](x:Information=>T)(y:T=>Boolean)(is:List[Information]):List[Information]={
      is.filter(x.andThen(y)(_))

      //ou
      is.filter(i=>y(x(i)))
    }
    
    def génèrePaire[T,U](f:Int=>T)(g:Int=>U)(x:Int):(T,U)=(f(x),g(x))

    }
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
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        
val messageSelecteur=selecteur(i=>i.mesage)
val tagSelecteur=selection(_.tag)
val countrySelecteur=selection(_.timestamp)
println(messageSelecteur(_.contains("newer"))(information))
println(messageSelecteur(_.startsWith("This"))(information))
println(messageSelecteur(_.contains("Tags1"))(information))
println(tagSelecteur)
//f;g ==>i=>f(g(i)) la sortie de g c'est f
//le type de ; ((A=>B),(c==>D))-->(E==>F)
//le type de i c'est I 
//f=(A=>B)
//g=(c==>D)


////f;g ==>i=>f(g(i)) la sortie de g c'est f
//donc ((A==>B),(C==>A))

//
//; :(A->B,(I->A))->(I->B)
//;(f,g)(i)
