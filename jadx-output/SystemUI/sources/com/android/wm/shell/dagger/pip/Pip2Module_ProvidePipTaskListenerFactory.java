package com.android.wm.shell.dagger.pip;

import android.content.Context;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.pip.PipBoundsAlgorithm;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.pip2.PipSurfaceTransactionHelper;
import com.android.wm.shell.pip2.phone.PipScheduler;
import com.android.wm.shell.pip2.phone.PipTaskListener;
import com.android.wm.shell.pip2.phone.PipTransitionState;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class Pip2Module_ProvidePipTaskListenerFactory implements Factory {
    private final Provider contextProvider;
    private final Provider mainExecutorProvider;
    private final Provider pipBoundsAlgorithmProvider;
    private final Provider pipBoundsStateProvider;
    private final Provider pipSchedulerProvider;
    private final Provider pipSurfaceTransactionHelperProvider;
    private final Provider pipTransitionStateProvider;
    private final Provider shellTaskOrganizerProvider;

    private Pip2Module_ProvidePipTaskListenerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8) {
        this.contextProvider = provider;
        this.pipSurfaceTransactionHelperProvider = provider2;
        this.shellTaskOrganizerProvider = provider3;
        this.pipTransitionStateProvider = provider4;
        this.pipSchedulerProvider = provider5;
        this.pipBoundsStateProvider = provider6;
        this.pipBoundsAlgorithmProvider = provider7;
        this.mainExecutorProvider = provider8;
    }

    public static Pip2Module_ProvidePipTaskListenerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8) {
        return new Pip2Module_ProvidePipTaskListenerFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8);
    }

    public static PipTaskListener providePipTaskListener(Context context, PipSurfaceTransactionHelper pipSurfaceTransactionHelper, ShellTaskOrganizer shellTaskOrganizer, PipTransitionState pipTransitionState, PipScheduler pipScheduler, PipBoundsState pipBoundsState, PipBoundsAlgorithm pipBoundsAlgorithm, ShellExecutor shellExecutor) {
        PipTaskListener pipTaskListenerProvidePipTaskListener = Pip2Module.providePipTaskListener(context, pipSurfaceTransactionHelper, shellTaskOrganizer, pipTransitionState, pipScheduler, pipBoundsState, pipBoundsAlgorithm, shellExecutor);
        pipTaskListenerProvidePipTaskListener.getClass();
        return pipTaskListenerProvidePipTaskListener;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public PipTaskListener get() {
        return providePipTaskListener((Context) this.contextProvider.get(), (PipSurfaceTransactionHelper) this.pipSurfaceTransactionHelperProvider.get(), (ShellTaskOrganizer) this.shellTaskOrganizerProvider.get(), (PipTransitionState) this.pipTransitionStateProvider.get(), (PipScheduler) this.pipSchedulerProvider.get(), (PipBoundsState) this.pipBoundsStateProvider.get(), (PipBoundsAlgorithm) this.pipBoundsAlgorithmProvider.get(), (ShellExecutor) this.mainExecutorProvider.get());
    }
}
