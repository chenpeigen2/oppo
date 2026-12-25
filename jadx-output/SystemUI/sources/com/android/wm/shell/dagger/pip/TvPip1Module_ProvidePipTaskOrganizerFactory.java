package com.android.wm.shell.dagger.pip;

import android.content.Context;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import com.android.wm.shell.common.pip.PipPerfHintController;
import com.android.wm.shell.common.pip.PipUiEventLogger;
import com.android.wm.shell.pip.PipAnimationController;
import com.android.wm.shell.pip.PipParamsChangedForwarder;
import com.android.wm.shell.pip.PipSurfaceTransactionHelper;
import com.android.wm.shell.pip.PipTaskOrganizer;
import com.android.wm.shell.pip.PipTransitionController;
import com.android.wm.shell.pip.PipTransitionState;
import com.android.wm.shell.pip.tv.TvPipBoundsAlgorithm;
import com.android.wm.shell.pip.tv.TvPipBoundsState;
import com.android.wm.shell.pip.tv.TvPipMenuController;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.android.wm.shell.sysui.ShellInit;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class TvPip1Module_ProvidePipTaskOrganizerFactory implements Factory {
    private final Provider contextProvider;
    private final Provider displayControllerProvider;
    private final Provider mainExecutorProvider;
    private final Provider pipAnimationControllerProvider;
    private final Provider pipDisplayLayoutStateProvider;
    private final Provider pipParamsChangedForwarderProvider;
    private final Provider pipPerfHintControllerOptionalProvider;
    private final Provider pipSurfaceTransactionHelperProvider;
    private final Provider pipTransitionControllerProvider;
    private final Provider pipTransitionStateProvider;
    private final Provider pipUiEventLoggerProvider;
    private final Provider rootTaskDisplayAreaOrganizerProvider;
    private final Provider shellInitProvider;
    private final Provider shellTaskOrganizerProvider;
    private final Provider splitScreenControllerOptionalProvider;
    private final Provider syncTransactionQueueProvider;
    private final Provider tvPipBoundsAlgorithmProvider;
    private final Provider tvPipBoundsStateProvider;
    private final Provider tvPipMenuControllerProvider;

    private TvPip1Module_ProvidePipTaskOrganizerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10, Provider provider11, Provider provider12, Provider provider13, Provider provider14, Provider provider15, Provider provider16, Provider provider17, Provider provider18, Provider provider19) {
        this.contextProvider = provider;
        this.shellInitProvider = provider2;
        this.tvPipMenuControllerProvider = provider3;
        this.syncTransactionQueueProvider = provider4;
        this.tvPipBoundsStateProvider = provider5;
        this.pipDisplayLayoutStateProvider = provider6;
        this.pipTransitionStateProvider = provider7;
        this.tvPipBoundsAlgorithmProvider = provider8;
        this.pipAnimationControllerProvider = provider9;
        this.pipTransitionControllerProvider = provider10;
        this.pipParamsChangedForwarderProvider = provider11;
        this.pipSurfaceTransactionHelperProvider = provider12;
        this.splitScreenControllerOptionalProvider = provider13;
        this.pipPerfHintControllerOptionalProvider = provider14;
        this.rootTaskDisplayAreaOrganizerProvider = provider15;
        this.displayControllerProvider = provider16;
        this.pipUiEventLoggerProvider = provider17;
        this.shellTaskOrganizerProvider = provider18;
        this.mainExecutorProvider = provider19;
    }

    public static TvPip1Module_ProvidePipTaskOrganizerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10, Provider provider11, Provider provider12, Provider provider13, Provider provider14, Provider provider15, Provider provider16, Provider provider17, Provider provider18, Provider provider19) {
        return new TvPip1Module_ProvidePipTaskOrganizerFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12, provider13, provider14, provider15, provider16, provider17, provider18, provider19);
    }

    public static PipTaskOrganizer providePipTaskOrganizer(Context context, ShellInit shellInit, TvPipMenuController tvPipMenuController, SyncTransactionQueue syncTransactionQueue, TvPipBoundsState tvPipBoundsState, PipDisplayLayoutState pipDisplayLayoutState, PipTransitionState pipTransitionState, TvPipBoundsAlgorithm tvPipBoundsAlgorithm, PipAnimationController pipAnimationController, PipTransitionController pipTransitionController, PipParamsChangedForwarder pipParamsChangedForwarder, PipSurfaceTransactionHelper pipSurfaceTransactionHelper, Optional<SplitScreenController> optional, Optional<PipPerfHintController> optional2, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, DisplayController displayController, PipUiEventLogger pipUiEventLogger, ShellTaskOrganizer shellTaskOrganizer, ShellExecutor shellExecutor) {
        PipTaskOrganizer pipTaskOrganizerProvidePipTaskOrganizer = TvPip1Module.providePipTaskOrganizer(context, shellInit, tvPipMenuController, syncTransactionQueue, tvPipBoundsState, pipDisplayLayoutState, pipTransitionState, tvPipBoundsAlgorithm, pipAnimationController, pipTransitionController, pipParamsChangedForwarder, pipSurfaceTransactionHelper, optional, optional2, rootTaskDisplayAreaOrganizer, displayController, pipUiEventLogger, shellTaskOrganizer, shellExecutor);
        pipTaskOrganizerProvidePipTaskOrganizer.getClass();
        return pipTaskOrganizerProvidePipTaskOrganizer;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public PipTaskOrganizer get() {
        return providePipTaskOrganizer((Context) this.contextProvider.get(), (ShellInit) this.shellInitProvider.get(), (TvPipMenuController) this.tvPipMenuControllerProvider.get(), (SyncTransactionQueue) this.syncTransactionQueueProvider.get(), (TvPipBoundsState) this.tvPipBoundsStateProvider.get(), (PipDisplayLayoutState) this.pipDisplayLayoutStateProvider.get(), (PipTransitionState) this.pipTransitionStateProvider.get(), (TvPipBoundsAlgorithm) this.tvPipBoundsAlgorithmProvider.get(), (PipAnimationController) this.pipAnimationControllerProvider.get(), (PipTransitionController) this.pipTransitionControllerProvider.get(), (PipParamsChangedForwarder) this.pipParamsChangedForwarderProvider.get(), (PipSurfaceTransactionHelper) this.pipSurfaceTransactionHelperProvider.get(), (Optional) this.splitScreenControllerOptionalProvider.get(), (Optional) this.pipPerfHintControllerOptionalProvider.get(), (RootTaskDisplayAreaOrganizer) this.rootTaskDisplayAreaOrganizerProvider.get(), (DisplayController) this.displayControllerProvider.get(), (PipUiEventLogger) this.pipUiEventLoggerProvider.get(), (ShellTaskOrganizer) this.shellTaskOrganizerProvider.get(), (ShellExecutor) this.mainExecutorProvider.get());
    }
}
