package `in`.appworkd.rakeshdemo.di

import android.content.Context
import androidx.room.Room
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import `in`.appworkd.rakeshdemo.data.localdb.BookmarkDao
import `in`.appworkd.rakeshdemo.data.localdb.NewsDatabase
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(
        @ApplicationContext context: Context
    ): NewsDatabase =
        Room.databaseBuilder(
            context,
            NewsDatabase::class.java,
            "news_db"
        )
            .addMigrations(NewsDatabase.MIGRATION_1_2) //migration wired
            .build()

    @Provides
    fun provideBookmarkDao(
        database: NewsDatabase
    ): BookmarkDao = database.bookmarkDao()
}

