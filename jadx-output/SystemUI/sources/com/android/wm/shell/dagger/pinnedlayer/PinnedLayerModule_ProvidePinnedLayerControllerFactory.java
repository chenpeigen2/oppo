package com.android.wm.shell.dagger.pinnedlayer;

import android.content.Context;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.MultiDisplayDragMoveIndicatorController;
import com.android.wm.shell.desktopmode.ShellDesktopState;
import com.android.wm.shell.desktopmode.WindowDragTransitionHandler;
import com.android.wm.shell.pinnedlayer.phone.PinnedLayerController;
import com.android.wm.shell.pinnedlayer.phone.PinnedWindowRepositionAnimationHandler;
import com.android.wm.shell.pinnedlayer.phone.PinnedWindowRepositionAnimator;
import com.android.wm.shell.shared.TransactionPool;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class PinnedLayerModule_ProvidePinnedLayerControllerFactory implements Factory {
    private final Provider contextProvider;
    private final Provider desktopStateProvider;
    private final Provider displayControllerProvider;
    private final Provider multiDisplayDragMoveIndicatorControllerProvider;
    private final Provider rootTaskDisplayAreaOrganizerProvider;
    private final Provider shellInitProvider;
    private final Provider shellTaskOrganizerProvider;
    private final Provider transactionPoolProvider;
    private final Provider transitionsProvider;
    private final Provider windowDragTransitionHandlerProvider;
    private final Provider windowRepositionAnimationHandlerProvider;
    private final Provider windowRepositionAnimatorProvider;

    private PinnedLayerModule_ProvidePinnedLayerControllerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10, Provider provider11, Provider provider12) {
        this.contextProvider = provider;
        this.shellInitProvider = provider2;
        this.transitionsProvider = provider3;
        this.displayControllerProvider = provider4;
        this.shellTaskOrganizerProvider = provider5;
        this.desktopStateProvider = provider6;
        this.windowDragTransitionHandlerProvider = provider7;
        this.windowRepositionAnimationHandlerProvider = provider8;
        this.windowRepositionAnimatorProvider = provider9;
        this.transactionPoolProvider = provider10;
        this.rootTaskDisplayAreaOrganizerProvider = provider11;
        this.multiDisplayDragMoveIndicatorControllerProvider = provider12;
    }

    public static PinnedLayerModule_ProvidePinnedLayerControllerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10, Provider provider11, Provider provider12) {
        return new PinnedLayerModule_ProvidePinnedLayerControllerFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12);
    }

    public static Optional<PinnedLayerController> providePinnedLayerController(Context context, ShellInit shellInit, Transitions transitions, DisplayController displayController, ShellTaskOrganizer shellTaskOrganizer, ShellDesktopState shellDesktopState, WindowDragTransitionHandler windowDragTransitionHandler, PinnedWindowRepositionAnimationHandler pinnedWindowRepositionAnimationHandler, PinnedWindowRepositionAnimator pinnedWindowRepositionAnimator, TransactionPool transactionPool, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, MultiDisplayDragMoveIndicatorController multiDisplayDragMoveIndicatorController) {
        Optional<PinnedLayerController> optionalProvidePinnedLayerController = PinnedLayerModule.INSTANCE.providePinnedLayerController(context, shellInit, transitions, displayController, shellTaskOrganizer, shellDesktopState, windowDragTransitionHandler, pinnedWindowRepositionAnimationHandler, pinnedWindowRepositionAnimator, transactionPool, rootTaskDisplayAreaOrganizer, multiDisplayDragMoveIndicatorController);
        optionalProvidePinnedLayerController.getClass();
        return optionalProvidePinnedLayerController;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Optional<PinnedLayerController> get() {
        return providePinnedLayerController((Context) this.contextProvider.get(), (ShellInit) this.shellInitProvider.get(), (Transitions) this.transitionsProvider.get(), (DisplayController) this.displayControllerProvider.get(), (ShellTaskOrganizer) this.shellTaskOrganizerProvider.get(), (ShellDesktopState) this.desktopStateProvider.get(), (WindowDragTransitionHandler) this.windowDragTransitionHandlerProvider.get(), (PinnedWindowRepositionAnimationHandler) this.windowRepositionAnimationHandlerProvider.get(), (PinnedWindowRepositionAnimator) this.windowRepositionAnimatorProvider.get(), (TransactionPool) this.transactionPoolProvider.get(), (RootTaskDisplayAreaOrganizer) this.rootTaskDisplayAreaOrganizerProvider.get(), (MultiDisplayDragMoveIndicatorController) this.multiDisplayDragMoveIndicatorControllerProvider.get());
    }
}
