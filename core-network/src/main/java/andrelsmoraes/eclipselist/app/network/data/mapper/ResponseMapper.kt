package andrelsmoraes.eclipselist.app.network.data.mapper

import retrofit2.Response
import timber.log.Timber

/**
 * Extension function to safely extract the body from a Retrofit [Response].
 * Logs an error if the response is not successful.
 *
 * @return The body of the response if successful, otherwise null.
 */
fun <T> Response<T>.getData(): T? {
    return if (this.isSuccessful) {
        this.body()
    } else {
        Timber.e("The response is not successful: ${this.code()} - ${this.message()}")
        null
    }
}
