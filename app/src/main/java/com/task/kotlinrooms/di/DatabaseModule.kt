package com.task.kotlinrooms.di

import android.content.Context
import androidx.room.Room
import com.task.kotlinrooms.data.datasources.locale.TodoDao
import com.task.kotlinrooms.data.datasources.locale.TodoDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    private const val TODO_DATABASE_NAME = "todo_database"

    @Provides
    @Singleton
    fun provideTodoDatabase(
        @ApplicationContext context: Context
    ) : TodoDatabase {
        return Room.databaseBuilder(
            context,
            klass = TodoDatabase::class.java,
            TODO_DATABASE_NAME
        ).build()
    }

    @Provides
    fun provideTodoDao(
        database: TodoDatabase
    ): TodoDao {
        return database.todoDao()
    }
}