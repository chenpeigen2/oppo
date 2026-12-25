package com.android.wm.shell.dagger.pip;

import android.content.Context;
import android.os.Handler;
import com.android.wm.shell.WindowManagerShellWrapper;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayInsetsController;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.TabletopModeController;
import com.android.wm.shell.common.TaskStackListenerImpl;
import com.android.wm.shell.common.pip.PhonePipKeepClearAlgorithm;
import com.android.wm.shell.common.pip.PipAppOpsListener;
import com.android.wm.shell.common.pip.PipBoundsAlgorithm;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import com.android.wm.shell.common.pip.PipMediaController;
import com.android.wm.shell.onehanded.OneHandedController;
import com.android.wm.shell.pip.PipAnimationController;
import com.android.wm.shell.pip.PipParamsChangedForwarder;
import com.android.wm.shell.pip.PipSurfaceTransactionHelper;
import com.android.wm.shell.pip.PipTaskOrganizer;
import com.android.wm.shell.pip.PipTransitionController;
import com.android.wm.shell.pip.PipTransitionState;
import com.android.wm.shell.pip.phone.PhonePipMenuController;
import com.android.wm.shell.pip.phone.PipController;
import com.android.wm.shell.pip.phone.PipMotionHelper;
import com.android.wm.shell.pip.phone.PipTouchHandler;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class Pip1Module_ProvidePip1Factory implements Factory {
    private final Provider contextProvider;
    private final Provider displayControllerProvider;
    private final Provider displayInsetsControllerProvider;
    private final Provider handlerProvider;
    private final Provider mainExecutorProvider;
    private final Provider oneHandedControllerProvider;
    private final Provider phonePipMenuControllerProvider;
    private final Provider pipAnimationControllerProvider;
    private final Provider pipAppOpsListenerProvider;
    private final Provider pipBoundsAlgorithmProvider;
    private final Provider pipBoundsStateProvider;
    private final Provider pipDisplayLayoutStateProvider;
    private final Provider pipKeepClearAlgorithmProvider;
    private final Provider pipMediaControllerProvider;
    private final Provider pipMotionHelperProvider;
    private final Provider pipParamsChangedForwarderProvider;
    private final Provider pipSurfaceTransactionHelperProvider;
    private final Provider pipTabletopControllerProvider;
    private final Provider pipTaskOrganizerProvider;
    private final Provider pipTouchHandlerProvider;
    private final Provider pipTransitionControllerProvider;
    private final Provider pipTransitionStateProvider;
    private final Provider shellCommandHandlerProvider;
    private final Provider shellControllerProvider;
    private final Provider shellInitProvider;
    private final Provider taskStackListenerProvider;
    private final Provider windowManagerShellWrapperProvider;

    private Pip1Module_ProvidePip1Factory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10, Provider provider11, Provider provider12, Provider provider13, Provider provider14, Provider provider15, Provider provider16, Provider provider17, Provider provider18, Provider provider19, Provider provider20, Provider provider21, Provider provider22, Provider provider23, Provider provider24, Provider provider25, Provider provider26, Provider provider27) {
        this.contextProvider = provider;
        this.shellInitProvider = provider2;
        this.shellCommandHandlerProvider = provider3;
        this.shellControllerProvider = provider4;
        this.displayControllerProvider = provider5;
        this.pipAnimationControllerProvider = provider6;
        this.pipAppOpsListenerProvider = provider7;
        this.pipBoundsAlgorithmProvider = provider8;
        this.pipKeepClearAlgorithmProvider = provider9;
        this.pipBoundsStateProvider = provider10;
        this.pipDisplayLayoutStateProvider = provider11;
        this.pipMotionHelperProvider = provider12;
        this.pipMediaControllerProvider = provider13;
        this.phonePipMenuControllerProvider = provider14;
        this.pipTaskOrganizerProvider = provider15;
        this.pipTransitionStateProvider = provider16;
        this.pipTouchHandlerProvider = provider17;
        this.pipTransitionControllerProvider = provider18;
        this.windowManagerShellWrapperProvider = provider19;
        this.taskStackListenerProvider = provider20;
        this.pipParamsChangedForwarderProvider = provider21;
        this.displayInsetsControllerProvider = provider22;
        this.pipTabletopControllerProvider = provider23;
        this.oneHandedControllerProvider = provider24;
        this.mainExecutorProvider = provider25;
        this.handlerProvider = provider26;
        this.pipSurfaceTransactionHelperProvider = provider27;
    }

    public static Pip1Module_ProvidePip1Factory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10, Provider provider11, Provider provider12, Provider provider13, Provider provider14, Provider provider15, Provider provider16, Provider provider17, Provider provider18, Provider provider19, Provider provider20, Provider provider21, Provider provider22, Provider provider23, Provider provider24, Provider provider25, Provider provider26, Provider provider27) {
        return new Pip1Module_ProvidePip1Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12, provider13, provider14, provider15, provider16, provider17, provider18, provider19, provider20, provider21, provider22, provider23, provider24, provider25, provider26, provider27);
    }

    public static Optional<PipController.PipImpl> providePip1(Context context, ShellInit shellInit, ShellCommandHandler shellCommandHandler, ShellController shellController, DisplayController displayController, PipAnimationController pipAnimationController, PipAppOpsListener pipAppOpsListener, PipBoundsAlgorithm pipBoundsAlgorithm, PhonePipKeepClearAlgorithm phonePipKeepClearAlgorithm, PipBoundsState pipBoundsState, PipDisplayLayoutState pipDisplayLayoutState, PipMotionHelper pipMotionHelper, PipMediaController pipMediaController, PhonePipMenuController phonePipMenuController, PipTaskOrganizer pipTaskOrganizer, PipTransitionState pipTransitionState, PipTouchHandler pipTouchHandler, PipTransitionController pipTransitionController, WindowManagerShellWrapper windowManagerShellWrapper, TaskStackListenerImpl taskStackListenerImpl, PipParamsChangedForwarder pipParamsChangedForwarder, DisplayInsetsController displayInsetsController, TabletopModeController tabletopModeController, Optional<OneHandedController> optional, ShellExecutor shellExecutor, Handler handler, PipSurfaceTransactionHelper pipSurfaceTransactionHelper) {
        Optional<PipController.PipImpl> optionalProvidePip1 = Pip1Module.providePip1(context, shellInit, shellCommandHandler, shellController, displayController, pipAnimationController, pipAppOpsListener, pipBoundsAlgorithm, phonePipKeepClearAlgorithm, pipBoundsState, pipDisplayLayoutState, pipMotionHelper, pipMediaController, phonePipMenuController, pipTaskOrganizer, pipTransitionState, pipTouchHandler, pipTransitionController, windowManagerShellWrapper, taskStackListenerImpl, pipParamsChangedForwarder, displayInsetsController, tabletopModeController, optional, shellExecutor, handler, pipSurfaceTransactionHelper);
        optionalProvidePip1.getClass();
        return optionalProvidePip1;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Optional<PipController.PipImpl> get() {
        return providePip1((Context) this.contextProvider.get(), (ShellInit) this.shellInitProvider.get(), (ShellCommandHandler) this.shellCommandHandlerProvider.get(), (ShellController) this.shellControllerProvider.get(), (DisplayController) this.displayControllerProvider.get(), (PipAnimationController) this.pipAnimationControllerProvider.get(), (PipAppOpsListener) this.pipAppOpsListenerProvider.get(), (PipBoundsAlgorithm) this.pipBoundsAlgorithmProvider.get(), (PhonePipKeepClearAlgorithm) this.pipKeepClearAlgorithmProvider.get(), (PipBoundsState) this.pipBoundsStateProvider.get(), (PipDisplayLayoutState) this.pipDisplayLayoutStateProvider.get(), (PipMotionHelper) this.pipMotionHelperProvider.get(), (PipMediaController) this.pipMediaControllerProvider.get(), (PhonePipMenuController) this.phonePipMenuControllerProvider.get(), (PipTaskOrganizer) this.pipTaskOrganizerProvider.get(), (PipTransitionState) this.pipTransitionStateProvider.get(), (PipTouchHandler) this.pipTouchHandlerProvider.get(), (PipTransitionController) this.pipTransitionControllerProvider.get(), (WindowManagerShellWrapper) this.windowManagerShellWrapperProvider.get(), (TaskStackListenerImpl) this.taskStackListenerProvider.get(), (PipParamsChangedForwarder) this.pipParamsChangedForwarderProvider.get(), (DisplayInsetsController) this.displayInsetsControllerProvider.get(), (TabletopModeController) this.pipTabletopControllerProvider.get(), (Optional) this.oneHandedControllerProvider.get(), (ShellExecutor) this.mainExecutorProvider.get(), (Handler) this.handlerProvider.get(), (PipSurfaceTransactionHelper) this.pipSurfaceTransactionHelperProvider.get());
    }
}
