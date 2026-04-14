//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    //task1
    class User (var username: String, var email: String, var password: String, var dateOfRegistration: String)
        val testUser = User("","","","")
        testUser.apply {
            this.username = "Ilya"
            this.email = "test@mail.com"
            this.password = "12345"
            this.dateOfRegistration = "01.02.1990"
        }

    //task2
    class Order (var status : String, var comment : String, var cost : Int, var items : List<Int>)
      /** Если используешь именованые параметры в классе, лучше их все указывать */
      /** Почему название переменной order1, в не order123? подходи серьезней к использованию имен даже в тестовых заданиях */
      //Не совсем понял что плохого в названии переменной Order1 - как бы заказ 1.
      val firstBookOrder  = Order("new","SDEK delivery", cost = 23, items = listOf(34,55))
      val result = with(firstBookOrder) {
          status = "Processed"
          comment = "Test delivery"
          items.sum()
          /** Тут ты вообще что делаешь? вместо списка исходного присваиваешь список из одного элемента, в который все суммируешь, какая логика? */
      }
    println("${firstBookOrder.status}")
    println("${firstBookOrder.comment}")
    println("$result")

    //task3
    class ApiResponse (var code : Int, var apiError : String)
    fun processResponse (response: ApiResponse?): String? {
        return response?.let {
            "Response is successful: Code -  ${it.code} , Error - ${it.apiError}"
        } ?: "Response is NULL" /** В задании написано вернуть "Данные не получены" */
    }
    /** В задании которое ты отправляешь, не должно быть закоменченых кусков кода, пиши чище*/
    val nullValue: ApiResponse? = null
    println(processResponse(nullValue))

    //task4
    class UserCreate (var login : String)
    class Request (var sendRequest : String, var checkResponse : String)
    val testUser1 = UserCreate("")
    testUser1.apply {
        login = "Nest24"
    }
    testUser1.also {
        println("User created: ${testUser1.login}")
    }
    val request1 = Request ("", "")
    request1.apply {
        sendRequest = "Request - success"
        checkResponse = "Response - success"
    }
    request1.also {
        println("RequestInfo: ${request1.sendRequest} ${request1.checkResponse}")
    }
}




