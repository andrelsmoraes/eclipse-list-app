package andrelsmoraes.eclipselist.app.network.data.mapper

import retrofit2.Response
import timber.log.Timber

fun <T> Response<T>.getData(): T? {
    return if (this.isSuccessful) {
        this.body()
    } else {
        Timber.e("The response is not successful: ${this.code()} - ${this.message()}")
        null
    }
}
