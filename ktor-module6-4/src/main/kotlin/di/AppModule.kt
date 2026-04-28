package com.example.di

import com.example.data.repository.FavoriteRepositoryImpl
import com.example.data.repository.PrizeRepositoryImpl
import com.example.data.repository.UserRepositoryImpl
import com.example.domain.repository.FavoriteRepository
import com.example.domain.repository.PrizeRepository
import com.example.domain.repository.UserRepository
import com.example.domain.usecase.AddFavoriteUseCase
import com.example.domain.usecase.GetFavoritesUseCase
import com.example.domain.usecase.GetLaureatesByPrizeUseCase
import com.example.domain.usecase.GetPrizeByYearAndCategoryUseCase
import com.example.domain.usecase.GetPrizesUseCase
import com.example.domain.usecase.GetUserProfileUseCase
import com.example.domain.usecase.LoginUseCase
import com.example.domain.usecase.RemoveFavoriteUseCase
import com.example.domain.usecase.SyncPrizesUseCase
import com.example.presentation.controller.AuthController
import com.example.presentation.controller.PrizeController
import com.example.presentation.controller.UserController

object AppModule {

    val userRepository: UserRepository = UserRepositoryImpl()
    val prizeRepository: PrizeRepository = PrizeRepositoryImpl()
    val favoriteRepository: FavoriteRepository = FavoriteRepositoryImpl(prizeRepository)

    val loginUseCase = LoginUseCase(userRepository)
    val getPrizesUseCase = GetPrizesUseCase(prizeRepository)
    val syncPrizesUseCase = SyncPrizesUseCase(prizeRepository)
    val getUserProfileUseCase = GetUserProfileUseCase(userRepository)
    val getFavoritesUseCase = GetFavoritesUseCase(favoriteRepository)
    val addFavoriteUseCase = AddFavoriteUseCase(favoriteRepository)
    val removeFavoriteUseCase = RemoveFavoriteUseCase(favoriteRepository)
    val getPrizeByYearAndCategoryUseCase = GetPrizeByYearAndCategoryUseCase(prizeRepository)
    val getLaureatesByPrizeUseCase = GetLaureatesByPrizeUseCase(prizeRepository)

    val authController = AuthController(loginUseCase)
    val prizeController = PrizeController(
        getPrizesUseCase,
        getPrizeByYearAndCategoryUseCase,
        getLaureatesByPrizeUseCase
    )
    val userController = UserController(
        getUserProfileUseCase,
        getFavoritesUseCase,
        addFavoriteUseCase,
        removeFavoriteUseCase
    )

    suspend fun syncPrizes() {
        syncPrizesUseCase()
    }
}