package com.android.wm.shell.dagger.pip;

import android.content.Context;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.pip.PipTransitionController;
import com.android.wm.shell.pip.tv.TvPipBoundsState;
import com.android.wm.shell.pip2.phone.PipTransitionState;
import com.android.wm.shell.pip2.tv.TvPipScheduler;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class TvPip2Module_ProvideTvPipSchedulerFactory implements Factory {
    private final Provider contextProvider;
    private final Provider mainExecutorProvider;
    private final Provider pipTransitionControllerProvider;
    private final Provider pipTransitionStateProvider;
    private final Provider tvPipBoundsStateProvider;

    private TvPip2Module_ProvideTvPipSchedulerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        this.contextProvider = provider;
        this.pipTransitionStateProvider = provider2;
        this.pipTransitionControllerProvider = provider3;
        this.tvPipBoundsStateProvider = provider4;
        this.mainExecutorProvider = provider5;
    }

    public static TvPip2Module_ProvideTvPipSchedulerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        return new TvPip2Module_ProvideTvPipSchedulerFactory(provider, provider2, provider3, provider4, provider5);
    }

    public static TvPipScheduler provideTvPipScheduler(Context context, PipTransitionState pipTransitionState, PipTransitionController pipTransitionController, TvPipBoundsState tvPipBoundsState, ShellExecutor shellExecutor) {
        TvPipScheduler tvPipSchedulerProvideTvPipScheduler = TvPip2Module.provideTvPipScheduler(context, pipTransitionState, pipTransitionController, tvPipBoundsState, shellExecutor);
        tvPipSchedulerProvideTvPipScheduler.getClass();
        return tvPipSchedulerProvideTvPipScheduler;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public TvPipScheduler get() {
        return provideTvPipScheduler((Context) this.contextProvider.get(), (PipTransitionState) this.pipTransitionStateProvider.get(), (PipTransitionController) this.pipTransitionControllerProvider.get(), (TvPipBoundsState) this.tvPipBoundsStateProvider.get(), (ShellExecutor) this.mainExecutorProvider.get());
    }
}
