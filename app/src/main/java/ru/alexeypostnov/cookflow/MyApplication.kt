package ru.alexeypostnov.cookflow

import android.app.Application
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin
import ru.alexeypostnov.cookflow.core.data.di.coreDataModule
import ru.alexeypostnov.cookflow.di.appModule
import ru.alexeypostnov.cookflow.feature.account.di.featureAccountModule
import ru.alexeypostnov.cookflow.feature.favourites.di.featureFavouritesModule
import ru.alexeypostnov.cookflow.feature.home.di.featureHomeModule
import ru.alexeypostnov.cookflow.feature.login.di.featureLoginModule
import ru.alexeypostnov.cookflow.feature.recipe.di.featureRecipeModule

class MyApplication: Application() {
    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidContext(this@MyApplication)
            modules(
                appModule,
                coreDataModule,
                featureHomeModule,
                featureFavouritesModule,
                featureAccountModule,
                featureRecipeModule,
                featureLoginModule
            )
        }
    }
}