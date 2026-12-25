package com.android.wm.shell.dagger.pip;

import android.content.Context;
import com.android.wm.shell.common.pip.LegacySizeSpecSource;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import com.android.wm.shell.pip.tv.TvPipBoundsState;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class TvPip1Module_ProvideTvPipBoundsStateFactory implements Factory {
    private final Provider contextProvider;
    private final Provider pipDisplayLayoutStateProvider;
    private final Provider sizeSpecSourceProvider;

    private TvPip1Module_ProvideTvPipBoundsStateFactory(Provider provider, Provider provider2, Provider provider3) {
        this.contextProvider = provider;
        this.sizeSpecSourceProvider = provider2;
        this.pipDisplayLayoutStateProvider = provider3;
    }

    public static TvPip1Module_ProvideTvPipBoundsStateFactory create(Provider provider, Provider provider2, Provider provider3) {
        return new TvPip1Module_ProvideTvPipBoundsStateFactory(provider, provider2, provider3);
    }

    public static TvPipBoundsState provideTvPipBoundsState(Context context, LegacySizeSpecSource legacySizeSpecSource, PipDisplayLayoutState pipDisplayLayoutState) {
        TvPipBoundsState tvPipBoundsStateProvideTvPipBoundsState = TvPip1Module.provideTvPipBoundsState(context, legacySizeSpecSource, pipDisplayLayoutState);
        tvPipBoundsStateProvideTvPipBoundsState.getClass();
        return tvPipBoundsStateProvideTvPipBoundsState;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public TvPipBoundsState get() {
        return provideTvPipBoundsState((Context) this.contextProvider.get(), (LegacySizeSpecSource) this.sizeSpecSourceProvider.get(), (PipDisplayLayoutState) this.pipDisplayLayoutStateProvider.get());
    }
}
