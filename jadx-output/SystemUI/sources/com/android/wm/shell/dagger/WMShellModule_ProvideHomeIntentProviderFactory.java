package com.android.wm.shell.dagger;

import android.content.Context;
import com.android.wm.shell.common.HomeIntentProvider;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideHomeIntentProviderFactory implements Factory {
    private final Provider contextProvider;

    private WMShellModule_ProvideHomeIntentProviderFactory(Provider provider) {
        this.contextProvider = provider;
    }

    public static WMShellModule_ProvideHomeIntentProviderFactory create(Provider provider) {
        return new WMShellModule_ProvideHomeIntentProviderFactory(provider);
    }

    public static HomeIntentProvider provideHomeIntentProvider(Context context) {
        HomeIntentProvider homeIntentProviderProvideHomeIntentProvider = WMShellModule.provideHomeIntentProvider(context);
        homeIntentProviderProvideHomeIntentProvider.getClass();
        return homeIntentProviderProvideHomeIntentProvider;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public HomeIntentProvider get() {
        return provideHomeIntentProvider((Context) this.contextProvider.get());
    }
}
