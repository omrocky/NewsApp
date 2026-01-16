package `in`.appworkd.rakeshdemo.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import `in`.appworkd.rakeshdemo.data.repository.NewsRepositoryImpl
import `in`.appworkd.rakeshdemo.domain.repo.NewsRepository

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    abstract fun bindRepository(
        impl: NewsRepositoryImpl
    ): NewsRepository
}
