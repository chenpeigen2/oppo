package com.android.wm.shell.splitscreen;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.app.ActivityManager;
import android.app.IActivityTaskManager;
import android.app.PendingIntent;
import android.app.TaskInfo;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ShortcutInfo;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.UserHandle;
import android.view.RemoteAnimationTarget;
import android.view.SurfaceControl;
import android.window.RemoteTransition;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.logging.InstanceId;
import com.android.launcher3.icons.IconProvider;
import com.android.wm.shell.RootDisplayAreaOrganizer;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.bubbles.BubbleController;
import com.android.wm.shell.common.DisplayChangeController;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayImeController;
import com.android.wm.shell.common.DisplayInsetsController;
import com.android.wm.shell.common.LaunchAdjacentController;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.common.split.SplitLayout;
import com.android.wm.shell.common.split.SplitState;
import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.packageupdate.PackageUpdateController;
import com.android.wm.shell.recents.RecentTasksController;
import com.android.wm.shell.shared.TransactionPool;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.shared.split.SplitScreenConstants;
import com.android.wm.shell.splitscreen.SplitScreen;
import com.android.wm.shell.splitscreen.StageTaskListener;
import com.android.wm.shell.transition.DefaultMixedHandler;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.WindowDecorViewModel;
import com.google.android.msdl.domain.MSDLPlayer;
import java.io.PrintWriter;
import java.util.Optional;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class StageCoordinatorAbstract implements SplitLayout.SplitLayoutHandler, DisplayController.OnDisplaysChangedListener, DisplayChangeController.OnDisplayChangingListener, Transitions.TransitionHandler, ShellTaskOrganizer.TaskListener, StageTaskListener.StageListenerCallbacks, SplitMultiDisplayProvider {
    public static StageCoordinator createStageCoordinator(Context context, int i, SyncTransactionQueue syncTransactionQueue, ShellTaskOrganizer shellTaskOrganizer, DisplayController displayController, DisplayImeController displayImeController, DisplayInsetsController displayInsetsController, Transitions transitions, TransactionPool transactionPool, IconProvider iconProvider, ShellExecutor shellExecutor, Handler handler, Optional<RecentTasksController> optional, LaunchAdjacentController launchAdjacentController, Optional<WindowDecorViewModel> optional2, SplitState splitState, Optional<DesktopTasksController> optional3, Optional<DesktopUserRepositories> optional4, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, RootDisplayAreaOrganizer rootDisplayAreaOrganizer, DesktopState desktopState, IActivityTaskManager iActivityTaskManager, MSDLPlayer mSDLPlayer, Optional<BubbleController> optional5, Optional<PackageUpdateController> optional6) {
        return new StageCoordinator(context, i, syncTransactionQueue, shellTaskOrganizer, displayController, displayImeController, displayInsetsController, transitions, transactionPool, iconProvider, shellExecutor, handler, optional, launchAdjacentController, optional2, splitState, optional3, optional4, rootTaskDisplayAreaOrganizer, rootDisplayAreaOrganizer, desktopState, iActivityTaskManager, mSDLPlayer, optional5, optional6);
    }

    public abstract void addEnterOrExitForPipIfNeeded(@Nullable TransitionRequestInfo transitionRequestInfo, @NonNull WindowContainerTransaction windowContainerTransaction);

    public abstract void addExitForBubblesIfNeeded(@Nullable TransitionRequestInfo transitionRequestInfo, @NonNull WindowContainerTransaction windowContainerTransaction);

    @SplitScreenConstants.SnapPosition
    public abstract int calculateCurrentSnapPosition();

    public abstract void clearSplitPairedInRecents(int i);

    public abstract void dismissSplitInBackground(int i);

    public abstract void dismissSplitScreen(int i, int i2);

    public abstract void dump(@NonNull PrintWriter printWriter, String str);

    public abstract boolean end();

    public abstract void exitSplitScreenOnHide(boolean z);

    public abstract void finishEnterSplitScreen(SurfaceControl.Transaction transaction);

    public abstract int getActivateSplitPosition(TaskInfo taskInfo);

    @SplitScreen.StageType
    public abstract int getCurrentStageTypeOfTask(int i);

    @SplitScreen.StageType
    public abstract int getLastActiveStage();

    public abstract SplitscreenEventLogger getLogger();

    @SplitScreenConstants.SplitPosition
    public abstract int getMainStagePosition();

    public abstract void getRefStageBounds(Rect rect, Rect rect2);

    @SplitScreenConstants.SplitPosition
    public abstract int getSideStagePosition();

    @SplitScreen.StageType
    public abstract int getSplitItemStage(@Nullable WindowContainerToken windowContainerToken);

    @SplitScreenConstants.SplitPosition
    public abstract int getSplitPosition(int i);

    public abstract SplitScreenTransitions getSplitTransitions();

    public abstract void getStageBounds(Rect rect, Rect rect2);

    public abstract int getTaskId(@SplitScreenConstants.SplitPosition int i);

    public abstract void goToFullscreenFromSplit();

    public abstract void grantFocusToPosition(boolean z);

    public abstract void handleUnsupportedSplitStart();

    public abstract boolean hasEmptyStage();

    public abstract boolean isLaunchToSplit(TaskInfo taskInfo);

    public abstract boolean isLeftRightSplit();

    public abstract boolean isPendingEnter(IBinder iBinder);

    public abstract boolean isRootOrStageRoot(int i);

    public abstract boolean isSplitActive();

    public abstract boolean isSplitScreenVisible();

    public abstract boolean isStatusBarImmersive();

    public abstract boolean isTaskOnSplitDisplay(@NonNull TaskInfo taskInfo);

    public abstract void moveTaskToFullscreen(int i, int i2);

    public abstract boolean moveToStage(ActivityManager.RunningTaskInfo runningTaskInfo, @SplitScreenConstants.SplitPosition int i, WindowContainerTransaction windowContainerTransaction);

    public abstract void notifySplitAnimationStatus(boolean z);

    public abstract void onDroppedToSplit(@SplitScreenConstants.SplitPosition int i, InstanceId instanceId);

    public abstract void onExitingSplit();

    public abstract void onFoldedStateChanged(boolean z);

    public abstract void onKeyguardStateChanged(boolean z, boolean z2);

    public abstract void onPipExpandToSplit(WindowContainerTransaction windowContainerTransaction, ActivityManager.RunningTaskInfo runningTaskInfo);

    public abstract void onRecentsInSplitAnimationCanceled();

    public abstract void onRecentsInSplitAnimationFinishing(boolean z, @NonNull WindowContainerTransaction windowContainerTransaction, @NonNull SurfaceControl.Transaction transaction);

    public abstract void onRecentsInSplitAnimationStart(TransitionInfo transitionInfo);

    public abstract void onRecentsPairToPairAnimationFinish(WindowContainerTransaction windowContainerTransaction);

    public abstract void onStartedGoingToSleep();

    public abstract void onStartedWakingUp();

    public abstract void onTransitionAnimationComplete();

    public abstract void prepareDismissAnimation(@SplitScreen.StageType int i, int i2, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2);

    public abstract void prepareEnterSplitScreen(WindowContainerTransaction windowContainerTransaction, @Nullable ActivityManager.RunningTaskInfo runningTaskInfo, @SplitScreenConstants.SplitPosition int i, boolean z, @SplitScreenConstants.SplitIndex int i2);

    public abstract void prepareEvictInvisibleChildTasks(WindowContainerTransaction windowContainerTransaction);

    public abstract void prepareEvictNonOpeningChildTasks(@SplitScreenConstants.SplitPosition int i, RemoteAnimationTarget[] remoteAnimationTargetArr, WindowContainerTransaction windowContainerTransaction);

    public abstract void prepareExitSplitScreen(@SplitScreen.StageType int i, @NonNull WindowContainerTransaction windowContainerTransaction, int i2);

    public abstract void registerSplitAnimationListener(@NonNull SplitScreen.SplitInvocationListener splitInvocationListener, @NonNull Executor executor);

    public abstract void registerSplitScreenListener(SplitScreen.SplitScreenListener splitScreenListener);

    public abstract void registerSplitSelectListener(SplitScreen.SplitSelectListener splitSelectListener);

    public abstract void removePipFromSplitIfNeeded(@NonNull TransitionRequestInfo transitionRequestInfo, @NonNull WindowContainerTransaction windowContainerTransaction);

    public abstract boolean requestEnterSplitSelect(ActivityManager.RunningTaskInfo runningTaskInfo, int i, Rect rect, boolean z, @Nullable WindowContainerTransaction windowContainerTransaction);

    public abstract boolean requestImpliesSplitToBubble(TaskInfo taskInfo);

    public abstract Bundle resolveStartStage(@SplitScreen.StageType int i, @SplitScreenConstants.SplitPosition int i2, @Nullable Bundle bundle, @Nullable WindowContainerTransaction windowContainerTransaction);

    public abstract void sendStatusToListener(SplitScreen.SplitScreenListener splitScreenListener);

    public abstract void setDividerVisibility(boolean z, @Nullable SurfaceControl.Transaction transaction);

    public abstract void setFullscreenRequestAllowMode(int i);

    public abstract void setMixedHandler(DefaultMixedHandler defaultMixedHandler);

    public abstract void setSideStagePosition(@SplitScreenConstants.SplitPosition int i, @Nullable WindowContainerTransaction windowContainerTransaction);

    @VisibleForTesting
    public abstract void setSplitTransitions(SplitScreenTransitions splitScreenTransitions);

    public abstract void startIntent(PendingIntent pendingIntent, Intent intent, @SplitScreenConstants.SplitPosition int i, @Nullable Bundle bundle, @Nullable WindowContainerToken windowContainerToken, @Nullable WindowContainerTransaction windowContainerTransaction, @SplitScreenConstants.SplitIndex int i2, int i3);

    public abstract void startIntentAndTask(PendingIntent pendingIntent, Intent intent, @Nullable Bundle bundle, int i, @Nullable Bundle bundle2, @SplitScreenConstants.SplitPosition int i2, @SplitScreenConstants.PersistentSnapPosition int i3, @Nullable RemoteTransition remoteTransition, InstanceId instanceId);

    public abstract void startIntents(PendingIntent pendingIntent, Intent intent, @Nullable ShortcutInfo shortcutInfo, @Nullable Bundle bundle, @Nullable PendingIntent pendingIntent2, Intent intent2, @Nullable ShortcutInfo shortcutInfo2, @Nullable Bundle bundle2, @SplitScreenConstants.SplitPosition int i, @SplitScreenConstants.PersistentSnapPosition int i2, @Nullable RemoteTransition remoteTransition, InstanceId instanceId);

    public abstract boolean startPendingAnimation(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback);

    public abstract void startShortcut(String str, String str2, @SplitScreenConstants.SplitPosition int i, Bundle bundle, UserHandle userHandle);

    public abstract void startShortcutAndTask(ShortcutInfo shortcutInfo, @Nullable Bundle bundle, int i, @Nullable Bundle bundle2, @SplitScreenConstants.SplitPosition int i2, @SplitScreenConstants.PersistentSnapPosition int i3, @Nullable RemoteTransition remoteTransition, InstanceId instanceId);

    public abstract void startTask(int i, @SplitScreenConstants.SplitPosition int i2, @Nullable Bundle bundle, @Nullable WindowContainerToken windowContainerToken, @SplitScreenConstants.SplitIndex int i3);

    public abstract void startTasks(int i, @Nullable Bundle bundle, int i2, @Nullable Bundle bundle2, @SplitScreenConstants.SplitPosition int i3, @SplitScreenConstants.PersistentSnapPosition int i4, @Nullable RemoteTransition remoteTransition, InstanceId instanceId);

    public abstract void startTasksWithExistingTransition(@NonNull IBinder iBinder, @NonNull WindowContainerTransaction windowContainerTransaction, int i, @Nullable Bundle bundle, int i2, @Nullable Bundle bundle2, @SplitScreenConstants.SplitPosition int i3, @SplitScreenConstants.PersistentSnapPosition int i4);

    public abstract void switchSplitPosition(String str);

    public abstract boolean transitionImpliesSplitToFullscreen(TransitionInfo transitionInfo);

    public abstract void unregisterSplitScreenListener(SplitScreen.SplitScreenListener splitScreenListener);

    public abstract void unregisterSplitSelectListener(SplitScreen.SplitSelectListener splitSelectListener);

    public abstract void updateSurfaces(SurfaceControl.Transaction transaction);

    public abstract boolean wctIsReorderingSplitToTop(@NonNull WindowContainerTransaction windowContainerTransaction);

    public abstract boolean willSleepOnFold();
}
