package com.google.samples.apps.nowinandroid.core.ads.di

import android.content.Context
import com.google.samples.apps.nowinandroid.core.ads.AdAdapter
import com.google.samples.apps.nowinandroid.core.ads.BuildConfig
import com.google.samples.apps.nowinandroid.core.ads.appodeal.AppodealAdapter
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AdsModule {

    @Provides
    @Singleton
    fun provideAdAdapter(
        @ApplicationContext context: Context
    ): AdAdapter {
        return AppodealAdapter(context, BuildConfig.APPODEAL_KEY)
    }
}