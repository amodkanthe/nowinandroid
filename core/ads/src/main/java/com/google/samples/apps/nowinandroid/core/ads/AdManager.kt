/*
 * Copyright 2025 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.google.samples.apps.nowinandroid.core.ads

import android.app.Activity
import android.content.Context
import android.view.ViewGroup
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
public class AdManager @Inject constructor(private val adapter: AdAdapter) {

    fun init(context: Context, initCallback: AdInitCallback?) = adapter.initialize(context, initCallback)

    fun loadBanner(activity: Activity?) = adapter.loadBanner(activity)

    fun showBanner(container: ViewGroup) = adapter.showBanner(container)

    fun loadInterstitial(activity: Activity?) = adapter.loadInterstitial(activity)

    fun showInterstitial(activity: Activity?) =
        adapter.showInterstitial(activity)

    fun destroy() = adapter.destroy()
}
