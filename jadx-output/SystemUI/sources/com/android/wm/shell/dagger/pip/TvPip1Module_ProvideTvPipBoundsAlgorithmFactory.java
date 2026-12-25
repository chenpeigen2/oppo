package com.android.wm.shell.dagger.pip;

import android.content.Context;
import com.android.wm.shell.common.pip.LegacySizeSpecSource;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import com.android.wm.shell.common.pip.PipSnapAlgorithm;
import com.android.wm.shell.pip.tv.TvPipBoundsAlgorithm;
import com.android.wm.shell.pip.tv.TvPipBoundsState;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class TvPip1Module_ProvideTvPipBoundsAlgorithmFactory implements Factory {
    private final Provider contextProvider;
    private final Provider pipDisplayLayoutStateProvider;
    private final Provider pipSnapAlgorithmProvider;
    private final Provider sizeSpecSourceProvider;
    private final Provider tvPipBoundsStateProvider;

    private TvPip1Module_ProvideTvPipBoundsAlgorithmFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        this.contextProvider = provider;
        this.tvPipBoundsStateProvider = provider2;
        this.pipSnapAlgorithmProvider = provider3;
        this.pipDisplayLayoutStateProvider = provider4;
        this.sizeSpecSourceProvider = provider5;
    }

    public static TvPip1Module_ProvideTvPipBoundsAlgorithmFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        return new TvPip1Module_ProvideTvPipBoundsAlgorithmFactory(provider, provider2, provider3, provider4, provider5);
    }

    public static TvPipBoundsAlgorithm provideTvPipBoundsAlgorithm(Context context, TvPipBoundsState tvPipBoundsState, PipSnapAlgorithm pipSnapAlgorithm, PipDisplayLayoutState pipDisplayLayoutState, LegacySizeSpecSource legacySizeSpecSource) {
        TvPipBoundsAlgorithm tvPipBoundsAlgorithmProvideTvPipBoundsAlgorithm = TvPip1Module.provideTvPipBoundsAlgorithm(context, tvPipBoundsState, pipSnapAlgorithm, pipDisplayLayoutState, legacySizeSpecSource);
        tvPipBoundsAlgorithmProvideTvPipBoundsAlgorithm.getClass();
        return tvPipBoundsAlgorithmProvideTvPipBoundsAlgorithm;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public TvPipBoundsAlgorithm get() {
        return provideTvPipBoundsAlgorithm((Context) this.contextProvider.get(), (TvPipBoundsState) this.tvPipBoundsStateProvider.get(), (PipSnapAlgorithm) this.pipSnapAlgorithmProvider.get(), (PipDisplayLayoutState) this.pipDisplayLayoutStateProvider.get(), (LegacySizeSpecSource) this.sizeSpecSourceProvider.get());
    }
}
