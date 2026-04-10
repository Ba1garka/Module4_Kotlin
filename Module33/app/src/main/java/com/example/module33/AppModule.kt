package com.example.module33

import android.content.Context
import com.example.module33.data.local.PreferencesDataStore
import com.example.module33.data.local.TodoJsonDataSource
import com.example.module33.data.repository.TodoRepositoryImpl
import com.example.module33.domain.repository.TodoRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideTodoJsonDataSource(
        @ApplicationContext context: Context
    ): TodoJsonDataSource {
        return TodoJsonDataSource(context)
    }

    @Provides
    @Singleton
    fun provideTodoRepository(
        @ApplicationContext context: Context,
        dataSource: TodoJsonDataSource
    ): TodoRepository {
        return TodoRepositoryImpl(context, dataSource)
    }

    @Provides
    @Singleton
    fun providePreferencesDataStore(
        @ApplicationContext context: Context
    ): PreferencesDataStore {
        return PreferencesDataStore(context)
    }

}