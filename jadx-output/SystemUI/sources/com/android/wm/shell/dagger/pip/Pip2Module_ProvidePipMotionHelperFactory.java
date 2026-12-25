package com.android.wm.shell.dagger.pip;

import android.content.Context;
import com.android.wm.shell.common.FloatingContentCoordinator;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.common.pip.PipDesktopState;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import com.android.wm.shell.common.pip.PipPerfHintController;
import com.android.wm.shell.common.pip.PipSnapAlgorithm;
import com.android.wm.shell.common.pip.PipUiEventLogger;
import com.android.wm.shell.pip2.PipSurfaceTransactionHelper;
import com.android.wm.shell.pip2.phone.PhonePipMenuController;
import com.android.wm.shell.pip2.phone.PipInteractionHandler;
import com.android.wm.shell.pip2.phone.PipMotionHelper;
import com.android.wm.shell.pip2.phone.PipScheduler;
import com.android.wm.shell.pip2.phone.PipTransitionState;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class Pip2Module_ProvidePipMotionHelperFactory implements Factory {
    private final Provider contextProvider;
    private final Provider floatingContentCoordinatorProvider;
    private final Provider menuControllerProvider;
    private final Provider pipBoundsStateProvider;
    private final Provider pipDesktopStateProvider;
    private final Provider pipDisplayLayoutStateProvider;
    private final Provider pipInteractionHandlerProvider;
    private final Provider pipPerfHintControllerOptionalProvider;
    private final Provider pipSchedulerProvider;
    private final Provider pipSnapAlgorithmProvider;
    private final Provider pipSurfaceTransactionHelperProvider;
    private final Provider pipTransitionStateProvider;
    private final Provider pipUiEventLoggerProvider;

    private Pip2Module_ProvidePipMotionHelperFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10, Provider provider11, Provider provider12, Provider provider13) {
        this.contextProvider = provider;
        this.pipBoundsStateProvider = provider2;
        this.menuControllerProvider = provider3;
        this.pipSnapAlgorithmProvider = provider4;
        this.floatingContentCoordinatorProvider = provider5;
        this.pipSchedulerProvider = provider6;
        this.pipPerfHintControllerOptionalProvider = provider7;
        this.pipTransitionStateProvider = provider8;
        this.pipSurfaceTransactionHelperProvider = provider9;
        this.pipDesktopStateProvider = provider10;
        this.pipUiEventLoggerProvider = provider11;
        this.pipDisplayLayoutStateProvider = provider12;
        this.pipInteractionHandlerProvider = provider13;
    }

    public static Pip2Module_ProvidePipMotionHelperFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10, Provider provider11, Provider provider12, Provider provider13) {
        return new Pip2Module_ProvidePipMotionHelperFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12, provider13);
    }

    public static PipMotionHelper providePipMotionHelper(Context context, PipBoundsState pipBoundsState, PhonePipMenuController phonePipMenuController, PipSnapAlgorithm pipSnapAlgorithm, FloatingContentCoordinator floatingContentCoordinator, PipScheduler pipScheduler, Optional<PipPerfHintController> optional, PipTransitionState pipTransitionState, PipSurfaceTransactionHelper pipSurfaceTransactionHelper, PipDesktopState pipDesktopState, PipUiEventLogger pipUiEventLogger, PipDisplayLayoutState pipDisplayLayoutState, PipInteractionHandler pipInteractionHandler) {
        PipMotionHelper pipMotionHelperProvidePipMotionHelper = Pip2Module.providePipMotionHelper(context, pipBoundsState, phonePipMenuController, pipSnapAlgorithm, floatingContentCoordinator, pipScheduler, optional, pipTransitionState, pipSurfaceTransactionHelper, pipDesktopState, pipUiEventLogger, pipDisplayLayoutState, pipInteractionHandler);
        pipMotionHelperProvidePipMotionHelper.getClass();
        return pipMotionHelperProvidePipMotionHelper;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public PipMotionHelper get() {
        return providePipMotionHelper((Context) this.contextProvider.get(), (PipBoundsState) this.pipBoundsStateProvider.get(), (PhonePipMenuController) this.menuControllerProvider.get(), (PipSnapAlgorithm) this.pipSnapAlgorithmProvider.get(), (FloatingContentCoordinator) this.floatingContentCoordinatorProvider.get(), (PipScheduler) this.pipSchedulerProvider.get(), (Optional) this.pipPerfHintControllerOptionalProvider.get(), (PipTransitionState) this.pipTransitionStateProvider.get(), (PipSurfaceTransactionHelper) this.pipSurfaceTransactionHelperProvider.get(), (PipDesktopState) this.pipDesktopStateProvider.get(), (PipUiEventLogger) this.pipUiEventLoggerProvider.get(), (PipDisplayLayoutState) this.pipDisplayLayoutStateProvider.get(), (PipInteractionHandler) this.pipInteractionHandlerProvider.get());
    }
}
