package com.android.wm.shell.dagger.pip;

import android.content.Context;
import com.android.wm.shell.common.pip.LegacySizeSpecSource;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class TvPip1Module_ProvideSizeSpecSourceFactory implements Factory {
    private final Provider contextProvider;
    private final Provider pipDisplayLayoutStateProvider;

    private TvPip1Module_ProvideSizeSpecSourceFactory(Provider provider, Provider provider2) {
        this.contextProvider = provider;
        this.pipDisplayLayoutStateProvider = provider2;
    }

    public static TvPip1Module_ProvideSizeSpecSourceFactory create(Provider provider, Provider provider2) {
        return new TvPip1Module_ProvideSizeSpecSourceFactory(provider, provider2);
    }

    public static LegacySizeSpecSource provideSizeSpecSource(Context context, PipDisplayLayoutState pipDisplayLayoutState) {
        LegacySizeSpecSource legacySizeSpecSourceProvideSizeSpecSource = TvPip1Module.provideSizeSpecSource(context, pipDisplayLayoutState);
        legacySizeSpecSourceProvideSizeSpecSource.getClass();
        return legacySizeSpecSourceProvideSizeSpecSource;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public LegacySizeSpecSource get() {
        return provideSizeSpecSource((Context) this.contextProvider.get(), (PipDisplayLayoutState) this.pipDisplayLayoutStateProvider.get());
    }
}
