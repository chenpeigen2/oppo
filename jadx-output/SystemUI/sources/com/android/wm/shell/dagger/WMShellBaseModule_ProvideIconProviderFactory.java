package com.android.wm.shell.dagger;

import android.content.Context;
import com.android.launcher3.icons.IconProvider;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvideIconProviderFactory implements Factory {
    private final Provider contextProvider;

    private WMShellBaseModule_ProvideIconProviderFactory(Provider provider) {
        this.contextProvider = provider;
    }

    public static WMShellBaseModule_ProvideIconProviderFactory create(Provider provider) {
        return new WMShellBaseModule_ProvideIconProviderFactory(provider);
    }

    public static IconProvider provideIconProvider(Context context) {
        IconProvider iconProviderProvideIconProvider = WMShellBaseModule.provideIconProvider(context);
        iconProviderProvideIconProvider.getClass();
        return iconProviderProvideIconProvider;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public IconProvider get() {
        return provideIconProvider((Context) this.contextProvider.get());
    }
}
