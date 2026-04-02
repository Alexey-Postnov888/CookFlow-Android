package ru.alexeypostnov.cookflow.core.data.di

import okhttp3.OkHttpClient
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.create
import ru.alexeypostnov.cookflow.core.data.AuthInterceptor
import ru.alexeypostnov.cookflow.core.domain.SessionManager
import ru.alexeypostnov.cookflow.core.data.repository.RecipeRepositoryImpl
import ru.alexeypostnov.cookflow.core.data.service.CookFlowService
import ru.alexeypostnov.cookflow.core.domain.repository.RecipesRepository
import ru.alexeypostnov.cookflow.core.domain.usecase.DeleteFavouriteUseCase
import ru.alexeypostnov.cookflow.core.domain.usecase.DeleteFavouriteUseCaseImpl
import ru.alexeypostnov.cookflow.core.domain.usecase.PostFavouriteUseCase
import ru.alexeypostnov.cookflow.core.domain.usecase.PostFavouriteUseCaseImpl
import java.util.concurrent.TimeUnit

private val networkModule = module {
    single { SessionManager(get()) }
    single { AuthInterceptor(get()) }
    single {
        Retrofit.Builder()
            .baseUrl("http://109.191.237.209:8549/api/")
            .client(get())
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create<CookFlowService>()
    } bind CookFlowService::class

    single {
        OkHttpClient.Builder()
            .addInterceptor(get<AuthInterceptor>())
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .writeTimeout(30, TimeUnit.SECONDS)
            .build()
    } bind OkHttpClient::class
}

private val repositoryModule = module {
    singleOf(::RecipeRepositoryImpl) bind RecipesRepository::class
}

private val usecaseModule = module {
    singleOf(::PostFavouriteUseCaseImpl) bind PostFavouriteUseCase::class
    singleOf(::DeleteFavouriteUseCaseImpl) bind DeleteFavouriteUseCase::class
}

val coreDataModule = module {
    includes(
        networkModule,
        repositoryModule,
        usecaseModule
    )
}