package com.google.samples.apps.nowinandroid.core.ads.appodeal

import android.app.Activity
import android.content.Context
import android.util.Log
import android.view.ViewGroup
import android.widget.FrameLayout
import com.appodeal.ads.Appodeal
import com.appodeal.ads.BannerCallbacks
import com.appodeal.ads.BannerView
import com.appodeal.ads.initializing.ApdInitializationCallback
import com.appodeal.ads.initializing.ApdInitializationError
import com.google.samples.apps.nowinandroid.core.ads.AdAdapter
import com.google.samples.apps.nowinandroid.core.ads.AdInitCallback
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Named

class AppodealAdapter @Inject constructor(
    @ApplicationContext private val appContext: Context,
    @Named("appodeal_key") private val appKey: String,
) : AdAdapter {

    private var initialized = false

    override fun initialize(context: Context, callback: AdInitCallback?) {
        if (initialized) {
            callback?.onSuccess()
            return
        }

        Appodeal.setTesting(true)
        Appodeal.setLogLevel(com.appodeal.ads.utils.Log.LogLevel.verbose)

        Appodeal.initialize(
            context,
            appKey,
            Appodeal.BANNER or Appodeal.INTERSTITIAL,
            object : ApdInitializationCallback {
                override fun onInitializationFinished(
                    errors: List<ApdInitializationError>?,
                ) {
                    //callback?.onSuccess()
                    if (errors.isNullOrEmpty()) {
                        initialized = true
                        callback?.onSuccess()
                    } else {

                        errors.forEach {
                            println("amod-------" + it)
                            Log.e("Appodeal", it.message ?: "Init error with empty message")
                        }

                        callback?.onFailure(
                            errors.map {
                                it.message ?: "Unknown Appodeal initialization error"
                            },
                        )
                    }
                }
            },
        )
    }

    /**
     * Appodeal does not require explicit banner loading.
     * Keeping this for API symmetry.
     */
    override fun loadBanner(activity: Activity?) {
        if (!initialized) return
        activity?.let {
            if (Appodeal.isLoaded(Appodeal.INTERSTITIAL)) {
                Appodeal.show(it, Appodeal.INTERSTITIAL)
            }
        }
    }

    /**
     * Attach banner to a container (Compose AndroidView or XML)
     */
    override fun showBanner(container: ViewGroup) {
        container.addView(Appodeal.getBannerView(container.context))
        Appodeal.show(container.context as Activity, Appodeal.BANNER_VIEW)
    }

    /**
     * Interstitials are auto-loaded by Appodeal
     */
    override fun loadInterstitial(activity: Activity?) {
        activity?.let {
            if (Appodeal.isLoaded(Appodeal.INTERSTITIAL)) {
                Appodeal.cache(it, Appodeal.INTERSTITIAL)
            }
        }
    }

    override fun showInterstitial(activity: Activity?) {
        if (!initialized) return
        activity?.let {
            if (Appodeal.isLoaded(Appodeal.INTERSTITIAL)) {
                Appodeal.show(it, Appodeal.INTERSTITIAL)
            }
        }
    }

    override fun destroy() {
        // Appodeal handles lifecycle internally
    }
}
