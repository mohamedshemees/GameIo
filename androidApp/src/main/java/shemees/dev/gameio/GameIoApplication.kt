package shemees.dev.gameio

import android.app.Application
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.GlobalContext.startKoin
import shemees.dev.gameio.di.appModule


class GameIoApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@GameIoApplication)
            androidLogger()
            modules(appModule)
        }
    }
}
