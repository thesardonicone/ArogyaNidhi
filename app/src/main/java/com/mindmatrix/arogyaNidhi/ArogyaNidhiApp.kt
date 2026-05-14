package com.mindmatrix.arogyaNidhi

import android.app.Application
import dagger.hilt.android.HiltAndroidApp
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import com.mindmatrix.arogyaNidhi.data.repository.ArogyaRepository
import javax.inject.Inject

@HiltAndroidApp
class ArogyaNidhiApp : Application() {

    @Inject
    lateinit var repository: ArogyaRepository

    override fun onCreate() {
        super.onCreate()
        CoroutineScope(Dispatchers.IO).launch {
            repository.initializeData()
        }
    }
}
