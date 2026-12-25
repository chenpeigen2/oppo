package com.android.wm.shell.dagger.pip;

import android.content.Context;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.common.pip.PipBoundsAlgorithm;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import com.android.wm.shell.common.pip.PipPerfHintController;
import com.android.wm.shell.common.pip.PipUiEventLogger;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.pip.PipAnimationController;
import com.android.wm.shell.pip.PipParamsChangedForwarder;
import com.android.wm.shell.pip.PipSurfaceTransactionHelper;
import com.android.wm.shell.pip.PipTaskOrganizer;
import com.android.wm.shell.pip.PipTransitionController;
import com.android.wm.shell.pip.PipTransitionState;
import com.android.wm.shell.pip.phone.PhonePipMenuController;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.android.wm.shell.sysui.ShellInit;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class Pip1Module_ProvidePipTaskOrganizerFactory implements Factory {
    private final Provider contextProvider;
    private final Provider desktopUserRepositoriesOptionalProvider;
    private final Provider displayControllerProvider;
    private final Provider mainExecutorProvider;
    private final Provider menuPhoneControllerProvider;
    private final Provider pipAnimationControllerProvider;
    private final Provider pipBoundsAlgorithmProvider;
    private final Provider pipBoundsStateProvider;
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

    private Pip1Module_ProvidePipTaskOrganizerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10, Provider provider11, Provider provider12, Provider provider13, Provider provider14, Provider provider15, Provider provider16, Provider provider17, Provider provider18, Provider provider19, Provider provider20) {
        this.contextProvider = provider;
        this.shellInitProvider = provider2;
        this.syncTransactionQueueProvider = provider3;
        this.pipTransitionStateProvider = provider4;
        this.pipBoundsStateProvider = provider5;
        this.pipDisplayLayoutStateProvider = provider6;
        this.pipBoundsAlgorithmProvider = provider7;
        this.menuPhoneControllerProvider = provider8;
        this.pipAnimationControllerProvider = provider9;
        this.pipSurfaceTransactionHelperProvider = provider10;
        this.pipTransitionControllerProvider = provider11;
        this.pipParamsChangedForwarderProvider = provider12;
        this.splitScreenControllerOptionalProvider = provider13;
        this.pipPerfHintControllerOptionalProvider = provider14;
        this.desktopUserRepositoriesOptionalProvider = provider15;
        this.rootTaskDisplayAreaOrganizerProvider = provider16;
        this.displayControllerProvider = provider17;
        this.pipUiEventLoggerProvider = provider18;
        this.shellTaskOrganizerProvider = provider19;
        this.mainExecutorProvider = provider20;
    }

    public static Pip1Module_ProvidePipTaskOrganizerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10, Provider provider11, Provider provider12, Provider provider13, Provider provider14, Provider provider15, Provider provider16, Provider provider17, Provider provider18, Provider provider19, Provider provider20) {
        return new Pip1Module_ProvidePipTaskOrganizerFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12, provider13, provider14, provider15, provider16, provider17, provider18, provider19, provider20);
    }

    public static PipTaskOrganizer providePipTaskOrganizer(Context context, ShellInit shellInit, SyncTransactionQueue syncTransactionQueue, PipTransitionState pipTransitionState, PipBoundsState pipBoundsState, PipDisplayLayoutState pipDisplayLayoutState, PipBoundsAlgorithm pipBoundsAlgorithm, PhonePipMenuController phonePipMenuController, PipAnimationController pipAnimationController, PipSurfaceTransactionHelper pipSurfaceTransactionHelper, PipTransitionController pipTransitionController, PipParamsChangedForwarder pipParamsChangedForwarder, Optional<SplitScreenController> optional, Optional<PipPerfHintController> optional2, Optional<DesktopUserRepositories> optional3, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, DisplayController displayController, PipUiEventLogger pipUiEventLogger, ShellTaskOrganizer shellTaskOrganizer, ShellExecutor shellExecutor) {
        PipTaskOrganizer pipTaskOrganizerProvidePipTaskOrganizer = Pip1Module.providePipTaskOrganizer(context, shellInit, syncTransactionQueue, pipTransitionState, pipBoundsState, pipDisplayLayoutState, pipBoundsAlgorithm, phonePipMenuController, pipAnimationController, pipSurfaceTransactionHelper, pipTransitionController, pipParamsChangedForwarder, optional, optional2, optional3, rootTaskDisplayAreaOrganizer, displayController, pipUiEventLogger, shellTaskOrganizer, shellExecutor);
        pipTaskOrganizerProvidePipTaskOrganizer.getClass();
        return pipTaskOrganizerProvidePipTaskOrganizer;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public PipTaskOrganizer get() {
        return providePipTaskOrganizer((Context) this.contextProvider.get(), (ShellInit) this.shellInitProvider.get(), (SyncTransactionQueue) this.syncTransactionQueueProvider.get(), (PipTransitionState) this.pipTransitionStateProvider.get(), (PipBoundsState) this.pipBoundsStateProvider.get(), (PipDisplayLayoutState) this.pipDisplayLayoutStateProvider.get(), (PipBoundsAlgorithm) this.pipBoundsAlgorithmProvider.get(), (PhonePipMenuController) this.menuPhoneControllerProvider.get(), (PipAnimationController) this.pipAnimationControllerProvider.get(), (PipSurfaceTransactionHelper) this.pipSurfaceTransactionHelperProvider.get(), (PipTransitionController) this.pipTransitionControllerProvider.get(), (PipParamsChangedForwarder) this.pipParamsChangedForwarderProvider.get(), (Optional) this.splitScreenControllerOptionalProvider.get(), (Optional) this.pipPerfHintControllerOptionalProvider.get(), (Optional) this.desktopUserRepositoriesOptionalProvider.get(), (RootTaskDisplayAreaOrganizer) this.rootTaskDisplayAreaOrganizerProvider.get(), (DisplayController) this.displayControllerProvider.get(), (PipUiEventLogger) this.pipUiEventLoggerProvider.get(), (ShellTaskOrganizer) this.shellTaskOrganizerProvider.get(), (ShellExecutor) this.mainExecutorProvider.get());
    }
}
