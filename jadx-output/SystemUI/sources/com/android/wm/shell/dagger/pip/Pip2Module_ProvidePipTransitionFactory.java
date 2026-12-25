package com.android.wm.shell.dagger.pip;

import android.content.Context;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.pip.PipBoundsAlgorithm;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.common.pip.PipDesktopState;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import com.android.wm.shell.desktopmode.desktoptaskshandlers.DesktopTasksTransitionHandler;
import com.android.wm.shell.pip2.PipSurfaceTransactionHelper;
import com.android.wm.shell.pip2.phone.PipDisplayTransferHandler;
import com.android.wm.shell.pip2.phone.PipInteractionHandler;
import com.android.wm.shell.pip2.phone.PipScheduler;
import com.android.wm.shell.pip2.phone.PipTaskListener;
import com.android.wm.shell.pip2.phone.PipTransition;
import com.android.wm.shell.pip2.phone.PipTransitionState;
import com.android.wm.shell.pip2.phone.PipUiStateChangeController;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class Pip2Module_ProvidePipTransitionFactory implements Factory {
    private final Provider contextProvider;
    private final Provider desktopTasksTransitionHandlerProvider;
    private final Provider displayControllerProvider;
    private final Provider pipBoundsAlgorithmProvider;
    private final Provider pipBoundsStateProvider;
    private final Provider pipDesktopStateProvider;
    private final Provider pipDisplayLayoutStateProvider;
    private final Provider pipDisplayTransferHandlerProvider;
    private final Provider pipInteractionHandlerProvider;
    private final Provider pipSchedulerProvider;
    private final Provider pipStackListenerControllerProvider;
    private final Provider pipSurfaceTransactionHelperProvider;
    private final Provider pipTaskListenerProvider;
    private final Provider pipUiStateChangeControllerProvider;
    private final Provider shellInitProvider;
    private final Provider shellTaskOrganizerProvider;
    private final Provider splitScreenControllerOptionalProvider;
    private final Provider transitionsProvider;

    private Pip2Module_ProvidePipTransitionFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10, Provider provider11, Provider provider12, Provider provider13, Provider provider14, Provider provider15, Provider provider16, Provider provider17, Provider provider18) {
        this.contextProvider = provider;
        this.pipSurfaceTransactionHelperProvider = provider2;
        this.shellInitProvider = provider3;
        this.shellTaskOrganizerProvider = provider4;
        this.transitionsProvider = provider5;
        this.pipBoundsStateProvider = provider6;
        this.pipBoundsAlgorithmProvider = provider7;
        this.pipTaskListenerProvider = provider8;
        this.pipSchedulerProvider = provider9;
        this.pipStackListenerControllerProvider = provider10;
        this.pipDisplayLayoutStateProvider = provider11;
        this.pipUiStateChangeControllerProvider = provider12;
        this.displayControllerProvider = provider13;
        this.splitScreenControllerOptionalProvider = provider14;
        this.pipDesktopStateProvider = provider15;
        this.desktopTasksTransitionHandlerProvider = provider16;
        this.pipInteractionHandlerProvider = provider17;
        this.pipDisplayTransferHandlerProvider = provider18;
    }

    public static Pip2Module_ProvidePipTransitionFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10, Provider provider11, Provider provider12, Provider provider13, Provider provider14, Provider provider15, Provider provider16, Provider provider17, Provider provider18) {
        return new Pip2Module_ProvidePipTransitionFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12, provider13, provider14, provider15, provider16, provider17, provider18);
    }

    public static PipTransition providePipTransition(Context context, PipSurfaceTransactionHelper pipSurfaceTransactionHelper, ShellInit shellInit, ShellTaskOrganizer shellTaskOrganizer, Transitions transitions, PipBoundsState pipBoundsState, PipBoundsAlgorithm pipBoundsAlgorithm, PipTaskListener pipTaskListener, PipScheduler pipScheduler, PipTransitionState pipTransitionState, PipDisplayLayoutState pipDisplayLayoutState, PipUiStateChangeController pipUiStateChangeController, DisplayController displayController, Optional<SplitScreenController> optional, PipDesktopState pipDesktopState, DesktopTasksTransitionHandler desktopTasksTransitionHandler, PipInteractionHandler pipInteractionHandler, PipDisplayTransferHandler pipDisplayTransferHandler) {
        PipTransition pipTransitionProvidePipTransition = Pip2Module.providePipTransition(context, pipSurfaceTransactionHelper, shellInit, shellTaskOrganizer, transitions, pipBoundsState, pipBoundsAlgorithm, pipTaskListener, pipScheduler, pipTransitionState, pipDisplayLayoutState, pipUiStateChangeController, displayController, optional, pipDesktopState, desktopTasksTransitionHandler, pipInteractionHandler, pipDisplayTransferHandler);
        pipTransitionProvidePipTransition.getClass();
        return pipTransitionProvidePipTransition;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public PipTransition get() {
        return providePipTransition((Context) this.contextProvider.get(), (PipSurfaceTransactionHelper) this.pipSurfaceTransactionHelperProvider.get(), (ShellInit) this.shellInitProvider.get(), (ShellTaskOrganizer) this.shellTaskOrganizerProvider.get(), (Transitions) this.transitionsProvider.get(), (PipBoundsState) this.pipBoundsStateProvider.get(), (PipBoundsAlgorithm) this.pipBoundsAlgorithmProvider.get(), (PipTaskListener) this.pipTaskListenerProvider.get(), (PipScheduler) this.pipSchedulerProvider.get(), (PipTransitionState) this.pipStackListenerControllerProvider.get(), (PipDisplayLayoutState) this.pipDisplayLayoutStateProvider.get(), (PipUiStateChangeController) this.pipUiStateChangeControllerProvider.get(), (DisplayController) this.displayControllerProvider.get(), (Optional) this.splitScreenControllerOptionalProvider.get(), (PipDesktopState) this.pipDesktopStateProvider.get(), (DesktopTasksTransitionHandler) this.desktopTasksTransitionHandlerProvider.get(), (PipInteractionHandler) this.pipInteractionHandlerProvider.get(), (PipDisplayTransferHandler) this.pipDisplayTransferHandlerProvider.get());
    }
}
