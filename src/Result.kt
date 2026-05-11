sealed class Result{
    data class Success(
        val message: String = "Operação realizada com sucesso"
    ) : Result()

    data class Error(
        val message: String,
        val exception: Throwable? = null
    ) : Result()
}