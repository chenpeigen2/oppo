package com.android.wm.shell.dagger.pip;

import android.content.Context;
import android.os.Handler;
import com.android.wm.shell.pip.tv.TvPipBoundsAlgorithm;
import com.android.wm.shell.pip.tv.TvPipBoundsController;
import com.android.wm.shell.pip.tv.TvPipBoundsState;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class TvPip1Module_ProvideTvPipBoundsControllerFactory implements Factory {
    private final Provider contextProvider;
    private final Provider mainHandlerProvider;
    private final Provider tvPipBoundsAlgorithmProvider;
    private final Provider tvPipBoundsStateProvider;

    private TvPip1Module_ProvideTvPipBoundsControllerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        this.contextProvider = provider;
        this.mainHandlerProvider = provider2;
        this.tvPipBoundsStateProvider = provider3;
        this.tvPipBoundsAlgorithmProvider = provider4;
    }

    public static TvPip1Module_ProvideTvPipBoundsControllerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        return new TvPip1Module_ProvideTvPipBoundsControllerFactory(provider, provider2, provider3, provider4);
    }

    public static TvPipBoundsController provideTvPipBoundsController(Context context, Handler handler, TvPipBoundsState tvPipBoundsState, TvPipBoundsAlgorithm tvPipBoundsAlgorithm) {
        TvPipBoundsController tvPipBoundsControllerProvideTvPipBoundsController = TvPip1Module.provideTvPipBoundsController(context, handler, tvPipBoundsState, tvPipBoundsAlgorithm);
        tvPipBoundsControllerProvideTvPipBoundsController.getClass();
        return tvPipBoundsControllerProvideTvPipBoundsController;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public TvPipBoundsController get() {
        return provideTvPipBoundsController((Context) this.contextProvider.get(), (Handler) this.mainHandlerProvider.get(), (TvPipBoundsState) this.tvPipBoundsStateProvider.get(), (TvPipBoundsAlgorithm) this.tvPipBoundsAlgorithmProvider.get());
    }
}
