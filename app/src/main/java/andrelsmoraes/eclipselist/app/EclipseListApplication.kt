package andrelsmoraes.eclipselist.app

import android.app.Application
import dagger.hilt.android.HiltAndroidApp
import timber.log.Timber

/**
 * Application class for the Eclipse List app.
 *
 * This class serves as the entry point of the application and is annotated with
 * `@HiltAndroidApp` to enable dependency injection using Dagger Hilt.
 */
@HiltAndroidApp
class EclipseListApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        initializeTimber()
    }

    /**
     * Initializes Timber for logging in debug builds.
     */
    private fun initializeTimber() {
        if (BuildConfig.DEBUG) {
            Timber.plant(tree = Timber.DebugTree())
        }
    }
}
