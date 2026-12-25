package com.android.wm.shell.dagger.pip;

import android.content.Context;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.pip.PipParamsChangedForwarder;
import com.android.wm.shell.pip.tv.TvPipBoundsAlgorithm;
import com.android.wm.shell.pip.tv.TvPipBoundsState;
import com.android.wm.shell.pip2.phone.PipTransitionState;
import com.android.wm.shell.pip2.tv.TvPipTaskListener;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class TvPip2Module_ProvideTvPipTaskListenerFactory implements Factory {
    private final Provider contextProvider;
    private final Provider mainExecutorProvider;
    private final Provider pipParamsChangedForwarderProvider;
    private final Provider pipTransitionStateProvider;
    private final Provider shellTaskOrganizerProvider;
    private final Provider tvPipBoundsAlgorithmProvider;
    private final Provider tvPipBoundsStateProvider;

    private TvPip2Module_ProvideTvPipTaskListenerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7) {
        this.contextProvider = provider;
        this.shellTaskOrganizerProvider = provider2;
        this.pipTransitionStateProvider = provider3;
        this.tvPipBoundsStateProvider = provider4;
        this.tvPipBoundsAlgorithmProvider = provider5;
        this.pipParamsChangedForwarderProvider = provider6;
        this.mainExecutorProvider = provider7;
    }

    public static TvPip2Module_ProvideTvPipTaskListenerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7) {
        return new TvPip2Module_ProvideTvPipTaskListenerFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static TvPipTaskListener provideTvPipTaskListener(Context context, ShellTaskOrganizer shellTaskOrganizer, PipTransitionState pipTransitionState, TvPipBoundsState tvPipBoundsState, TvPipBoundsAlgorithm tvPipBoundsAlgorithm, PipParamsChangedForwarder pipParamsChangedForwarder, ShellExecutor shellExecutor) {
        TvPipTaskListener tvPipTaskListenerProvideTvPipTaskListener = TvPip2Module.provideTvPipTaskListener(context, shellTaskOrganizer, pipTransitionState, tvPipBoundsState, tvPipBoundsAlgorithm, pipParamsChangedForwarder, shellExecutor);
        tvPipTaskListenerProvideTvPipTaskListener.getClass();
        return tvPipTaskListenerProvideTvPipTaskListener;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public TvPipTaskListener get() {
        return provideTvPipTaskListener((Context) this.contextProvider.get(), (ShellTaskOrganizer) this.shellTaskOrganizerProvider.get(), (PipTransitionState) this.pipTransitionStateProvider.get(), (TvPipBoundsState) this.tvPipBoundsStateProvider.get(), (TvPipBoundsAlgorithm) this.tvPipBoundsAlgorithmProvider.get(), (PipParamsChangedForwarder) this.pipParamsChangedForwarderProvider.get(), (ShellExecutor) this.mainExecutorProvider.get());
    }
}
