package com.android.wm.shell.dagger.pinnedlayer;

import android.content.Context;
import android.view.SurfaceControl;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.MultiDisplayDragMoveIndicatorController;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.dagger.WMSingleton;
import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.NormalAppLayerController;
import com.android.wm.shell.desktopmode.ShellDesktopState;
import com.android.wm.shell.desktopmode.WindowDragTransitionHandler;
import com.android.wm.shell.pinnedlayer.phone.PinnedLayerController;
import com.android.wm.shell.pinnedlayer.phone.PinnedLayerFlags;
import com.android.wm.shell.pinnedlayer.phone.PinnedLayerHandler;
import com.android.wm.shell.pinnedlayer.phone.PinnedLayerPermissionObserver;
import com.android.wm.shell.pinnedlayer.phone.PinnedLayerPresentationController;
import com.android.wm.shell.pinnedlayer.phone.PinnedLayerUiState;
import com.android.wm.shell.pinnedlayer.phone.PinnedWindowRepositionAnimationHandler;
import com.android.wm.shell.pinnedlayer.phone.PinnedWindowRepositionAnimator;
import com.android.wm.shell.shared.TransactionPool;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import java.util.Optional;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class PinnedLayerModule {
    public static final PinnedLayerModule INSTANCE = new PinnedLayerModule();

    private PinnedLayerModule() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SurfaceControl.Transaction providePinnedWindowRepositionAnimator$lambda$0() {
        return new SurfaceControl.Transaction();
    }

    @WMSingleton
    public final Optional<PinnedLayerController> providePinnedLayerController(Context context, ShellInit shellInit, Transitions transitions, DisplayController displayController, ShellTaskOrganizer shellTaskOrganizer, ShellDesktopState shellDesktopState, WindowDragTransitionHandler windowDragTransitionHandler, PinnedWindowRepositionAnimationHandler pinnedWindowRepositionAnimationHandler, PinnedWindowRepositionAnimator pinnedWindowRepositionAnimator, TransactionPool transactionPool, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, MultiDisplayDragMoveIndicatorController multiDisplayDragMoveIndicatorController) {
        return PinnedLayerFlags.isPinnedLayerEnabled() ? Optional.of(new PinnedLayerController(shellInit, transitions, shellDesktopState, rootTaskDisplayAreaOrganizer, shellTaskOrganizer, new PinnedLayerPresentationController(context, displayController, shellDesktopState), windowDragTransitionHandler, pinnedWindowRepositionAnimationHandler, pinnedWindowRepositionAnimator, transactionPool, multiDisplayDragMoveIndicatorController)) : Optional.empty();
    }

    @WMSingleton
    public final Optional<PinnedLayerHandler> providePinnedLayerHandler(ShellInit shellInit, Transitions transitions, Optional<PinnedLayerController> optional, Optional<PinnedLayerUiState> optional2, Optional<PinnedLayerPermissionObserver> optional3, Optional<NormalAppLayerController> optional4, Optional<DesktopTasksController> optional5, Optional<DesktopUserRepositories> optional6) {
        return PinnedLayerFlags.isPinnedLayerEnabled() ? Optional.of(new PinnedLayerHandler(shellInit, transitions, optional.get(), optional2.get(), optional4.get(), optional6.orElse(null), optional5.orElse(null))) : Optional.empty();
    }

    @WMSingleton
    public final Optional<PinnedLayerPermissionObserver> providePinnedLayerPermissionObserver(final Context context, @ShellMainThread final ShellExecutor shellExecutor, Optional<PinnedLayerController> optional) {
        return optional.map(new Function() { // from class: com.android.wm.shell.dagger.pinnedlayer.PinnedLayerModule.providePinnedLayerPermissionObserver.1
            @Override // java.util.function.Function
            public final PinnedLayerPermissionObserver apply(PinnedLayerController pinnedLayerController) {
                Context context2 = context;
                ShellExecutor shellExecutor2 = shellExecutor;
                pinnedLayerController.getClass();
                return new PinnedLayerPermissionObserver(context2, shellExecutor2, pinnedLayerController);
            }
        });
    }

    @WMSingleton
    public final Optional<PinnedLayerUiState> providePinnedLayerUiState() {
        return PinnedLayerFlags.isPinnedLayerEnabled() ? Optional.of(new PinnedLayerUiState()) : Optional.empty();
    }

    @WMSingleton
    public final PinnedWindowRepositionAnimationHandler providePinnedWindowRepositionAnimationHandler(Transitions transitions, PinnedWindowRepositionAnimator pinnedWindowRepositionAnimator) {
        return new PinnedWindowRepositionAnimationHandler(transitions, pinnedWindowRepositionAnimator);
    }

    @WMSingleton
    public final PinnedWindowRepositionAnimator providePinnedWindowRepositionAnimator() {
        return new PinnedWindowRepositionAnimator(new PinnedLayerModule$$ExternalSyntheticLambda0());
    }
}
