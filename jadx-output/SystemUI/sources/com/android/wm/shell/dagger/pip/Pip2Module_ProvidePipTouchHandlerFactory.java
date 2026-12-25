package com.android.wm.shell.dagger.pip;

import android.content.Context;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.FloatingContentCoordinator;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.pip.PipBoundsAlgorithm;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.common.pip.PipDesktopState;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import com.android.wm.shell.common.pip.PipPerfHintController;
import com.android.wm.shell.common.pip.PipUiEventLogger;
import com.android.wm.shell.common.pip.SizeSpecSource;
import com.android.wm.shell.pip2.PipSurfaceTransactionHelper;
import com.android.wm.shell.pip2.phone.PhonePipMenuController;
import com.android.wm.shell.pip2.phone.PipDisplayTransferHandler;
import com.android.wm.shell.pip2.phone.PipInteractionHandler;
import com.android.wm.shell.pip2.phone.PipMotionHelper;
import com.android.wm.shell.pip2.phone.PipScheduler;
import com.android.wm.shell.pip2.phone.PipTouchHandler;
import com.android.wm.shell.pip2.phone.PipTransitionState;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellInit;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class Pip2Module_ProvidePipTouchHandlerFactory implements Factory {
    private final Provider contextProvider;
    private final Provider displayControllerProvider;
    private final Provider floatingContentCoordinatorProvider;
    private final Provider mainExecutorProvider;
    private final Provider menuPhoneControllerProvider;
    private final Provider pipBoundsAlgorithmProvider;
    private final Provider pipBoundsStateProvider;
    private final Provider pipDesktopStateProvider;
    private final Provider pipDisplayLayoutStateProvider;
    private final Provider pipDisplayTransferHandlerProvider;
    private final Provider pipInteractionHandlerProvider;
    private final Provider pipMotionHelperProvider;
    private final Provider pipPerfHintControllerOptionalProvider;
    private final Provider pipSchedulerProvider;
    private final Provider pipSurfaceTransactionHelperProvider;
    private final Provider pipTransitionStateProvider;
    private final Provider pipUiEventLoggerProvider;
    private final Provider shellCommandHandlerProvider;
    private final Provider shellInitProvider;
    private final Provider sizeSpecSourceProvider;

    private Pip2Module_ProvidePipTouchHandlerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10, Provider provider11, Provider provider12, Provider provider13, Provider provider14, Provider provider15, Provider provider16, Provider provider17, Provider provider18, Provider provider19, Provider provider20) {
        this.contextProvider = provider;
        this.pipSurfaceTransactionHelperProvider = provider2;
        this.shellInitProvider = provider3;
        this.shellCommandHandlerProvider = provider4;
        this.menuPhoneControllerProvider = provider5;
        this.pipBoundsAlgorithmProvider = provider6;
        this.pipBoundsStateProvider = provider7;
        this.pipTransitionStateProvider = provider8;
        this.pipSchedulerProvider = provider9;
        this.sizeSpecSourceProvider = provider10;
        this.pipDisplayLayoutStateProvider = provider11;
        this.pipDesktopStateProvider = provider12;
        this.displayControllerProvider = provider13;
        this.pipMotionHelperProvider = provider14;
        this.floatingContentCoordinatorProvider = provider15;
        this.pipUiEventLoggerProvider = provider16;
        this.mainExecutorProvider = provider17;
        this.pipPerfHintControllerOptionalProvider = provider18;
        this.pipDisplayTransferHandlerProvider = provider19;
        this.pipInteractionHandlerProvider = provider20;
    }

    public static Pip2Module_ProvidePipTouchHandlerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10, Provider provider11, Provider provider12, Provider provider13, Provider provider14, Provider provider15, Provider provider16, Provider provider17, Provider provider18, Provider provider19, Provider provider20) {
        return new Pip2Module_ProvidePipTouchHandlerFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12, provider13, provider14, provider15, provider16, provider17, provider18, provider19, provider20);
    }

    public static PipTouchHandler providePipTouchHandler(Context context, PipSurfaceTransactionHelper pipSurfaceTransactionHelper, ShellInit shellInit, ShellCommandHandler shellCommandHandler, PhonePipMenuController phonePipMenuController, PipBoundsAlgorithm pipBoundsAlgorithm, PipBoundsState pipBoundsState, PipTransitionState pipTransitionState, PipScheduler pipScheduler, SizeSpecSource sizeSpecSource, PipDisplayLayoutState pipDisplayLayoutState, PipDesktopState pipDesktopState, DisplayController displayController, PipMotionHelper pipMotionHelper, FloatingContentCoordinator floatingContentCoordinator, PipUiEventLogger pipUiEventLogger, ShellExecutor shellExecutor, Optional<PipPerfHintController> optional, PipDisplayTransferHandler pipDisplayTransferHandler, PipInteractionHandler pipInteractionHandler) {
        PipTouchHandler pipTouchHandlerProvidePipTouchHandler = Pip2Module.providePipTouchHandler(context, pipSurfaceTransactionHelper, shellInit, shellCommandHandler, phonePipMenuController, pipBoundsAlgorithm, pipBoundsState, pipTransitionState, pipScheduler, sizeSpecSource, pipDisplayLayoutState, pipDesktopState, displayController, pipMotionHelper, floatingContentCoordinator, pipUiEventLogger, shellExecutor, optional, pipDisplayTransferHandler, pipInteractionHandler);
        pipTouchHandlerProvidePipTouchHandler.getClass();
        return pipTouchHandlerProvidePipTouchHandler;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public PipTouchHandler get() {
        return providePipTouchHandler((Context) this.contextProvider.get(), (PipSurfaceTransactionHelper) this.pipSurfaceTransactionHelperProvider.get(), (ShellInit) this.shellInitProvider.get(), (ShellCommandHandler) this.shellCommandHandlerProvider.get(), (PhonePipMenuController) this.menuPhoneControllerProvider.get(), (PipBoundsAlgorithm) this.pipBoundsAlgorithmProvider.get(), (PipBoundsState) this.pipBoundsStateProvider.get(), (PipTransitionState) this.pipTransitionStateProvider.get(), (PipScheduler) this.pipSchedulerProvider.get(), (SizeSpecSource) this.sizeSpecSourceProvider.get(), (PipDisplayLayoutState) this.pipDisplayLayoutStateProvider.get(), (PipDesktopState) this.pipDesktopStateProvider.get(), (DisplayController) this.displayControllerProvider.get(), (PipMotionHelper) this.pipMotionHelperProvider.get(), (FloatingContentCoordinator) this.floatingContentCoordinatorProvider.get(), (PipUiEventLogger) this.pipUiEventLoggerProvider.get(), (ShellExecutor) this.mainExecutorProvider.get(), (Optional) this.pipPerfHintControllerOptionalProvider.get(), (PipDisplayTransferHandler) this.pipDisplayTransferHandlerProvider.get(), (PipInteractionHandler) this.pipInteractionHandlerProvider.get());
    }
}
