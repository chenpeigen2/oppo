package com.android.wm.shell.dagger.pip;

import android.content.Context;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.pip.tv.TvPipBoundsAlgorithm;
import com.android.wm.shell.pip.tv.TvPipBoundsState;
import com.android.wm.shell.pip.tv.TvPipMenuController;
import com.android.wm.shell.pip2.PipSurfaceTransactionHelper;
import com.android.wm.shell.pip2.phone.PipTransitionState;
import com.android.wm.shell.pip2.tv.TvPipTaskListener;
import com.android.wm.shell.pip2.tv.TvPipTransition;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class TvPip2Module_ProvideTvPipTransitionFactory implements Factory {
    private final Provider contextProvider;
    private final Provider pipSurfaceTransactionHelperProvider;
    private final Provider pipTransitionStateProvider;
    private final Provider shellInitProvider;
    private final Provider shellTaskOrganizerProvider;
    private final Provider transitionsProvider;
    private final Provider tvPipBoundsAlgorithmProvider;
    private final Provider tvPipBoundsStateProvider;
    private final Provider tvPipMenuControllerProvider;
    private final Provider tvPipTaskListenerProvider;

    private TvPip2Module_ProvideTvPipTransitionFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10) {
        this.contextProvider = provider;
        this.pipSurfaceTransactionHelperProvider = provider2;
        this.shellInitProvider = provider3;
        this.shellTaskOrganizerProvider = provider4;
        this.transitionsProvider = provider5;
        this.tvPipBoundsStateProvider = provider6;
        this.tvPipMenuControllerProvider = provider7;
        this.tvPipBoundsAlgorithmProvider = provider8;
        this.tvPipTaskListenerProvider = provider9;
        this.pipTransitionStateProvider = provider10;
    }

    public static TvPip2Module_ProvideTvPipTransitionFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10) {
        return new TvPip2Module_ProvideTvPipTransitionFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10);
    }

    public static TvPipTransition provideTvPipTransition(Context context, PipSurfaceTransactionHelper pipSurfaceTransactionHelper, ShellInit shellInit, ShellTaskOrganizer shellTaskOrganizer, Transitions transitions, TvPipBoundsState tvPipBoundsState, TvPipMenuController tvPipMenuController, TvPipBoundsAlgorithm tvPipBoundsAlgorithm, TvPipTaskListener tvPipTaskListener, PipTransitionState pipTransitionState) {
        TvPipTransition tvPipTransitionProvideTvPipTransition = TvPip2Module.provideTvPipTransition(context, pipSurfaceTransactionHelper, shellInit, shellTaskOrganizer, transitions, tvPipBoundsState, tvPipMenuController, tvPipBoundsAlgorithm, tvPipTaskListener, pipTransitionState);
        tvPipTransitionProvideTvPipTransition.getClass();
        return tvPipTransitionProvideTvPipTransition;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public TvPipTransition get() {
        return provideTvPipTransition((Context) this.contextProvider.get(), (PipSurfaceTransactionHelper) this.pipSurfaceTransactionHelperProvider.get(), (ShellInit) this.shellInitProvider.get(), (ShellTaskOrganizer) this.shellTaskOrganizerProvider.get(), (Transitions) this.transitionsProvider.get(), (TvPipBoundsState) this.tvPipBoundsStateProvider.get(), (TvPipMenuController) this.tvPipMenuControllerProvider.get(), (TvPipBoundsAlgorithm) this.tvPipBoundsAlgorithmProvider.get(), (TvPipTaskListener) this.tvPipTaskListenerProvider.get(), (PipTransitionState) this.pipTransitionStateProvider.get());
    }
}
