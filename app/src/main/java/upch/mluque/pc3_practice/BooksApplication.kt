package upch.mluque.pc3_practice

import android.app.Application
import upch.mluque.pc3_practice.data.AppContainer
import upch.mluque.pc3_practice.data.DefaultAppContainer

class BooksApplication : Application() {
    lateinit var container: AppContainer
    override fun onCreate() {
        super.onCreate()
        container = DefaultAppContainer()
    }
}
