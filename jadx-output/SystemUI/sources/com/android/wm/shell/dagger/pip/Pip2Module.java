package com.android.wm.shell.dagger.pip;

import android.annotation.NonNull;
import android.content.Context;
import android.os.Handler;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayInsetsController;
import com.android.wm.shell.common.FloatingContentCoordinator;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SystemWindows;
import com.android.wm.shell.common.TabletopModeController;
import com.android.wm.shell.common.TaskStackListenerImpl;
import com.android.wm.shell.common.pip.PhonePipKeepClearAlgorithm;
import com.android.wm.shell.common.pip.PipAppOpsListener;
import com.android.wm.shell.common.pip.PipBoundsAlgorithm;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.common.pip.PipDesktopState;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import com.android.wm.shell.common.pip.PipMediaController;
import com.android.wm.shell.common.pip.PipPerfHintController;
import com.android.wm.shell.common.pip.PipSnapAlgorithm;
import com.android.wm.shell.common.pip.PipUiEventLogger;
import com.android.wm.shell.common.pip.SizeSpecSource;
import com.android.wm.shell.dagger.WMSingleton;
import com.android.wm.shell.desktopmode.DesktopPipTransitionController;
import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler;
import com.android.wm.shell.desktopmode.desktoptaskshandlers.DesktopTasksTransitionHandler;
import com.android.wm.shell.pip2.PipSurfaceTransactionHelper;
import com.android.wm.shell.pip2.phone.PhonePipMenuController;
import com.android.wm.shell.pip2.phone.PipController;
import com.android.wm.shell.pip2.phone.PipDisplayTransferHandler;
import com.android.wm.shell.pip2.phone.PipInteractionHandler;
import com.android.wm.shell.pip2.phone.PipMotionHelper;
import com.android.wm.shell.pip2.phone.PipScheduler;
import com.android.wm.shell.pip2.phone.PipTaskListener;
import com.android.wm.shell.pip2.phone.PipTouchHandler;
import com.android.wm.shell.pip2.phone.PipTransition;
import com.android.wm.shell.pip2.phone.PipTransitionState;
import com.android.wm.shell.pip2.phone.PipUiStateChangeController;
import com.android.wm.shell.recents.RecentsTransitionHandler;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.shared.pip.PipFlags;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class Pip2Module {
    @WMSingleton
    public static Optional<DesktopPipTransitionController> provideDesktopPipTransitionController(Context context, ShellTaskOrganizer shellTaskOrganizer, Optional<DesktopTasksController> optional, Optional<DesktopUserRepositories> optional2, PipDesktopState pipDesktopState, DesktopState desktopState, DisplayController displayController) {
        return desktopState.canEnterDesktopMode() ? Optional.of(new DesktopPipTransitionController(shellTaskOrganizer, optional.get(), optional2.get(), pipDesktopState, displayController)) : Optional.empty();
    }

    @WMSingleton
    public static Optional<PipController.PipImpl> providePip2(Optional<PipController> optional) {
        return optional.isEmpty() ? Optional.empty() : Optional.ofNullable(optional.get().getPipImpl());
    }

    @WMSingleton
    public static Optional<PipController> providePipController(Context context, ShellInit shellInit, ShellCommandHandler shellCommandHandler, ShellController shellController, DisplayController displayController, DisplayInsetsController displayInsetsController, PipBoundsState pipBoundsState, PipBoundsAlgorithm pipBoundsAlgorithm, PipDisplayLayoutState pipDisplayLayoutState, PipScheduler pipScheduler, TaskStackListenerImpl taskStackListenerImpl, ShellTaskOrganizer shellTaskOrganizer, PipTransitionState pipTransitionState, PipTouchHandler pipTouchHandler, PipAppOpsListener pipAppOpsListener, PhonePipMenuController phonePipMenuController, PipUiEventLogger pipUiEventLogger, PipMediaController pipMediaController, TabletopModeController tabletopModeController, PhonePipKeepClearAlgorithm phonePipKeepClearAlgorithm, PipSurfaceTransactionHelper pipSurfaceTransactionHelper, PipDesktopState pipDesktopState, @ShellMainThread ShellExecutor shellExecutor) {
        return !PipFlags.isPip2ExperimentEnabled() ? Optional.empty() : Optional.ofNullable(PipController.create(context, shellInit, shellCommandHandler, shellController, displayController, displayInsetsController, pipBoundsState, pipBoundsAlgorithm, pipDisplayLayoutState, pipScheduler, taskStackListenerImpl, shellTaskOrganizer, pipTransitionState, pipTouchHandler, pipAppOpsListener, phonePipMenuController, pipUiEventLogger, pipMediaController, tabletopModeController, phonePipKeepClearAlgorithm, pipSurfaceTransactionHelper, pipDesktopState, shellExecutor));
    }

    @WMSingleton
    public static PipDesktopState providePipDesktopState(PipDisplayLayoutState pipDisplayLayoutState, RecentsTransitionHandler recentsTransitionHandler, Optional<DesktopUserRepositories> optional, Optional<DragToDesktopTransitionHandler> optional2, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer) {
        return new PipDesktopState(pipDisplayLayoutState, recentsTransitionHandler, optional, optional2, rootTaskDisplayAreaOrganizer);
    }

    @WMSingleton
    public static PipDisplayTransferHandler providePipDisplayTransferHandler(Context context, PipTransitionState pipTransitionState, PipScheduler pipScheduler, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, PipBoundsState pipBoundsState, DisplayController displayController, PipDisplayLayoutState pipDisplayLayoutState, PipBoundsAlgorithm pipBoundsAlgorithm, PipSurfaceTransactionHelper pipSurfaceTransactionHelper, PipDesktopState pipDesktopState) {
        return new PipDisplayTransferHandler(context, pipTransitionState, pipScheduler, rootTaskDisplayAreaOrganizer, pipBoundsState, displayController, pipDisplayLayoutState, pipBoundsAlgorithm, pipSurfaceTransactionHelper, pipDesktopState);
    }

    @WMSingleton
    public static PipInteractionHandler providePipInteractionHandler(Context context, @ShellMainThread Handler handler) {
        return new PipInteractionHandler(context, handler, InteractionJankMonitor.getInstance());
    }

    @WMSingleton
    public static PipMotionHelper providePipMotionHelper(Context context, PipBoundsState pipBoundsState, PhonePipMenuController phonePipMenuController, PipSnapAlgorithm pipSnapAlgorithm, FloatingContentCoordinator floatingContentCoordinator, PipScheduler pipScheduler, Optional<PipPerfHintController> optional, PipTransitionState pipTransitionState, PipSurfaceTransactionHelper pipSurfaceTransactionHelper, PipDesktopState pipDesktopState, PipUiEventLogger pipUiEventLogger, PipDisplayLayoutState pipDisplayLayoutState, PipInteractionHandler pipInteractionHandler) {
        return new PipMotionHelper(context, pipBoundsState, phonePipMenuController, pipSnapAlgorithm, floatingContentCoordinator, pipScheduler, optional, pipTransitionState, pipSurfaceTransactionHelper, pipDesktopState, pipUiEventLogger, pipDisplayLayoutState, pipInteractionHandler);
    }

    @WMSingleton
    public static PhonePipMenuController providePipPhoneMenuController(Context context, PipBoundsState pipBoundsState, PipMediaController pipMediaController, SystemWindows systemWindows, PipUiEventLogger pipUiEventLogger, PipTaskListener pipTaskListener, @NonNull PipTransitionState pipTransitionState, @NonNull DisplayController displayController, @NonNull DisplayInsetsController displayInsetsController, @NonNull PipDisplayLayoutState pipDisplayLayoutState, @ShellMainThread ShellExecutor shellExecutor, @ShellMainThread Handler handler) {
        return new PhonePipMenuController(context, pipBoundsState, pipMediaController, systemWindows, pipUiEventLogger, pipTaskListener, pipTransitionState, displayController, displayInsetsController, pipDisplayLayoutState, shellExecutor, handler);
    }

    @WMSingleton
    public static PipScheduler providePipScheduler(Context context, @NonNull PipSurfaceTransactionHelper pipSurfaceTransactionHelper, PipBoundsState pipBoundsState, @ShellMainThread ShellExecutor shellExecutor, PipTransitionState pipTransitionState, Optional<SplitScreenController> optional, Optional<DesktopPipTransitionController> optional2, PipDesktopState pipDesktopState, DisplayController displayController, PipDisplayLayoutState pipDisplayLayoutState) {
        return new PipScheduler(context, pipSurfaceTransactionHelper, pipBoundsState, shellExecutor, pipTransitionState, optional, optional2, pipDesktopState, displayController, pipDisplayLayoutState);
    }

    @WMSingleton
    public static PipSurfaceTransactionHelper providePipSurfaceTransactionHelper(Context context, @NonNull ShellInit shellInit, PipDisplayLayoutState pipDisplayLayoutState) {
        return new PipSurfaceTransactionHelper(context, shellInit, pipDisplayLayoutState);
    }

    @WMSingleton
    public static PipTaskListener providePipTaskListener(Context context, @NonNull PipSurfaceTransactionHelper pipSurfaceTransactionHelper, ShellTaskOrganizer shellTaskOrganizer, PipTransitionState pipTransitionState, PipScheduler pipScheduler, PipBoundsState pipBoundsState, PipBoundsAlgorithm pipBoundsAlgorithm, @ShellMainThread ShellExecutor shellExecutor) {
        return new PipTaskListener(context, pipSurfaceTransactionHelper, shellTaskOrganizer, pipTransitionState, pipScheduler, pipBoundsState, pipBoundsAlgorithm, shellExecutor);
    }

    @WMSingleton
    public static PipTouchHandler providePipTouchHandler(Context context, @NonNull PipSurfaceTransactionHelper pipSurfaceTransactionHelper, ShellInit shellInit, ShellCommandHandler shellCommandHandler, PhonePipMenuController phonePipMenuController, PipBoundsAlgorithm pipBoundsAlgorithm, @NonNull PipBoundsState pipBoundsState, @NonNull PipTransitionState pipTransitionState, @NonNull PipScheduler pipScheduler, @NonNull SizeSpecSource sizeSpecSource, @NonNull PipDisplayLayoutState pipDisplayLayoutState, PipDesktopState pipDesktopState, DisplayController displayController, PipMotionHelper pipMotionHelper, FloatingContentCoordinator floatingContentCoordinator, PipUiEventLogger pipUiEventLogger, @ShellMainThread ShellExecutor shellExecutor, Optional<PipPerfHintController> optional, PipDisplayTransferHandler pipDisplayTransferHandler, PipInteractionHandler pipInteractionHandler) {
        return new PipTouchHandler(context, pipSurfaceTransactionHelper, shellInit, shellCommandHandler, phonePipMenuController, pipBoundsAlgorithm, pipBoundsState, pipTransitionState, pipScheduler, sizeSpecSource, pipDisplayLayoutState, pipDesktopState, displayController, pipMotionHelper, floatingContentCoordinator, pipUiEventLogger, shellExecutor, optional, pipDisplayTransferHandler, pipInteractionHandler);
    }

    @WMSingleton
    public static PipTransition providePipTransition(Context context, @NonNull PipSurfaceTransactionHelper pipSurfaceTransactionHelper, @NonNull ShellInit shellInit, @NonNull ShellTaskOrganizer shellTaskOrganizer, @NonNull Transitions transitions, PipBoundsState pipBoundsState, PipBoundsAlgorithm pipBoundsAlgorithm, PipTaskListener pipTaskListener, @NonNull PipScheduler pipScheduler, @NonNull PipTransitionState pipTransitionState, @NonNull PipDisplayLayoutState pipDisplayLayoutState, @NonNull PipUiStateChangeController pipUiStateChangeController, DisplayController displayController, Optional<SplitScreenController> optional, PipDesktopState pipDesktopState, DesktopTasksTransitionHandler desktopTasksTransitionHandler, PipInteractionHandler pipInteractionHandler, PipDisplayTransferHandler pipDisplayTransferHandler) {
        return new PipTransition(context, pipSurfaceTransactionHelper, shellInit, shellTaskOrganizer, transitions, pipBoundsState, null, pipBoundsAlgorithm, pipTaskListener, pipScheduler, pipTransitionState, pipDisplayLayoutState, pipUiStateChangeController, displayController, optional, pipDesktopState, desktopTasksTransitionHandler, pipInteractionHandler, pipDisplayTransferHandler);
    }

    @WMSingleton
    public static PipTransitionState providePipTransitionState(@ShellMainThread Handler handler, PipDesktopState pipDesktopState) {
        return new PipTransitionState(handler, pipDesktopState);
    }

    @WMSingleton
    public static PipUiStateChangeController providePipUiStateChangeController(PipTransitionState pipTransitionState, PipDisplayLayoutState pipDisplayLayoutState) {
        return new PipUiStateChangeController(pipTransitionState, pipDisplayLayoutState);
    }

    public abstract DragToDesktopTransitionHandler optionalDragToDesktopTransitionHandler();
}
