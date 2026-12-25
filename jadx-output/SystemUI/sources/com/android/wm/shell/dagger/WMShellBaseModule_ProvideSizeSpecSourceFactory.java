package com.android.wm.shell.dagger;

import android.content.Context;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import com.android.wm.shell.common.pip.SizeSpecSource;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvideSizeSpecSourceFactory implements Factory {
    private final Provider contextProvider;
    private final Provider pipDisplayLayoutStateProvider;

    private WMShellBaseModule_ProvideSizeSpecSourceFactory(Provider provider, Provider provider2) {
        this.contextProvider = provider;
        this.pipDisplayLayoutStateProvider = provider2;
    }

    public static WMShellBaseModule_ProvideSizeSpecSourceFactory create(Provider provider, Provider provider2) {
        return new WMShellBaseModule_ProvideSizeSpecSourceFactory(provider, provider2);
    }

    public static SizeSpecSource provideSizeSpecSource(Context context, PipDisplayLayoutState pipDisplayLayoutState) {
        SizeSpecSource sizeSpecSourceProvideSizeSpecSource = WMShellBaseModule.provideSizeSpecSource(context, pipDisplayLayoutState);
        sizeSpecSourceProvideSizeSpecSource.getClass();
        return sizeSpecSourceProvideSizeSpecSource;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public SizeSpecSource get() {
        return provideSizeSpecSource((Context) this.contextProvider.get(), (PipDisplayLayoutState) this.pipDisplayLayoutStateProvider.get());
    }
}
