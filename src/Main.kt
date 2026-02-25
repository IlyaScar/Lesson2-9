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
    class Order (var status : String, var comment : String, val cost : Int, var items : List<Int>)
      /** Если используешь именованые параметры в классе, лучше их все указывать */
      /** Почему название переменной order1, в не order123? подходи серьезней к использованию имен даже в тестовых заданиях */
      val order1 = Order("","", cost = 23, listOf(23,23,44))
      val result = with(order1) {
          status = "Processed"
          comment = "TestOrder"
          items = listOf(items.sum()) /** Тут ты вообще что делаешь? вместо списка исходного присваиваешь список из одного элемента, в который все суммируешь, какая логика? */
          "Status = $status, Comment = $comment,TotalSum = $items"
      }
    println("$result")

    //task3
    class ApiResponse (var code : Int, var apiError : String)

    fun processResponse (response: ApiResponse?): String? {

        return response?.let {
            "Response is successful: Code -  ${it.code} , Error - ${it.apiError}"
        } ?: "Response is NULL" /** В задании написано вернуть "Данные не получены" */
    }
    /** В задании которое ты отправляешь, не должно быть закоменченых кусков кода, пиши чище*/
   // val success = ApiResponse (23,"Error 4500")
   // println(processResponse(success))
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

