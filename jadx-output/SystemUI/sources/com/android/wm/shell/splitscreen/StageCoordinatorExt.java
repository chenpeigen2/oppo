package com.android.wm.shell.splitscreen;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.NonNull;
import android.annotation.Nullable;
import android.app.ActivityManager;
import android.app.ActivityOptions;
import android.app.ActivityTaskManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.ContentObserver;
import android.graphics.ColorSpace;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.hardware.HardwareBuffer;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.Debug;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.PowerManager;
import android.os.RemoteException;
import android.os.SystemClock;
import android.os.SystemProperties;
import android.os.UserHandle;
import android.provider.Settings;
import android.util.Log;
import android.util.Pair;
import android.util.Slog;
import android.util.SparseArray;
import android.view.IRemoteAnimationFinishedCallback;
import android.view.IRemoteAnimationRunner;
import android.view.LayoutInflater;
import android.view.RemoteAnimationAdapter;
import android.view.RemoteAnimationTarget;
import android.view.SurfaceControl;
import android.view.SurfaceSession;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.widget.TextView;
import android.widget.Toast;
import android.window.RemoteTransition;
import android.window.ScreenCaptureInternal;
import android.window.StartingWindowInfo;
import android.window.StartingWindowRemovalInfo;
import android.window.TaskAppearedInfo;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.slice.widget.RowView$$ExternalSyntheticOutline0;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0;
import com.android.systemui.authentication.shared.model.AuthenticationResultModel$$ExternalSyntheticOutline0;
import com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0;
import com.android.systemui.people.PeopleBackupFollowUpJob$$ExternalSyntheticOutline0;
import com.android.wm.shell.R;
import com.android.wm.shell.ShellAnimThread;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.ShellTaskOrganizerExt;
import com.android.wm.shell.common.DisplayImeController;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.common.split.SplitLayout;
import com.android.wm.shell.common.split.SplitScreenConstants;
import com.android.wm.shell.common.split.SplitWindowManager;
import com.android.wm.shell.recents.RecentTasksController;
import com.android.wm.shell.shared.TransactionPool;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.splitscreen.DividerOrientation;
import com.android.wm.shell.splitscreen.SplitControlBarManager;
import com.android.wm.shell.splitscreen.SplitScreen;
import com.android.wm.shell.splitscreen.SplitScreenTransitions;
import com.android.wm.shell.splitscreen.SplitStageDragPolicy;
import com.android.wm.shell.splitscreen.animation.AnimationRunner;
import com.android.wm.shell.splitscreen.animation.ChangeAnimationSpec;
import com.android.wm.shell.splitscreen.animation.SurfaceAnimator;
import com.android.wm.shell.splitscreen.tips.GestureGuideManager;
import com.android.wm.shell.splitscreen.tips.SplitTipsManager;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.FullScreenCornerGuideTipManager;
import com.coui.appcompat.poplist.COUIPopupWindow;
import com.coui.appcompat.poplist.PopupListItem;
import com.oplus.app.OPlusAccessControlManager;
import com.oplus.compatui.FastClickUtil;
import com.oplus.content.OplusIntent;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplus.multiapp.OplusMultiAppManager;
import com.oplus.splitscreen.DividerConstant;
import com.oplus.splitscreen.DividerMenu;
import com.oplus.splitscreen.DividerMenuPopupListWindow;
import com.oplus.splitscreen.DividerUtils;
import com.oplus.splitscreen.OplusAmEncryptionUtils;
import com.oplus.splitscreen.ReflectionHelper;
import com.oplus.splitscreen.SplitControlBarMenu;
import com.oplus.splitscreen.SplitControlBarMenu$$ExternalSyntheticLambda0;
import com.oplus.splitscreen.SplitControlBarMenu$$ExternalSyntheticLambda2;
import com.oplus.splitscreen.SplitControlBarMenu$$ExternalSyntheticLambda3;
import com.oplus.splitscreen.SplitControlBarMenu.AppIconListAdapter;
import com.oplus.splitscreen.SplitScreenDefer;
import com.oplus.splitscreen.SplitScreenStateChangedDispatcher;
import com.oplus.splitscreen.SplitToggleHelper;
import com.oplus.splitscreen.applock.AppLockManager;
import com.oplus.splitscreen.applock.PendingStartInfo;
import com.oplus.splitscreen.observer.CloseSystemDialogObserver;
import com.oplus.splitscreen.observer.DisplayConfigurationObserver;
import com.oplus.splitscreen.observer.DisplayFoldObserver;
import com.oplus.splitscreen.observer.OplusZoomStateObserver;
import com.oplus.splitscreen.util.LogUtil;
import com.oplus.splitscreen.util.SplitScreenCombinationIconUtil;
import com.oplus.splitscreen.util.SplitScreenUtils;
import com.oplus.splitscreen.util.StackDividerStatisticUtils;
import com.oplus.transition.OplusAnimationController;
import com.oplus.transition.ShellContinuousTransitionController;
import com.oplus.util.OplusTrackProxyUtil;
import com.oplus.view.inputmethod.OplusInputMethodManager;
import com.oplus.zoomwindow.IOplusZoomWindowObserver;
import com.oplus.zoomwindow.OplusZoomWindowInfo;
import com.oplus.zoomwindow.OplusZoomWindowManager;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.function.Supplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class StageCoordinatorExt implements SplitStageDragPolicy.SplitDragHandler, ShellTaskOrganizerExt.StartingWindowStateChangeListener, OplusZoomStateObserver.ZoomWindowObserver {
    private static final long FORCE_ENTER_NORMAL_DELAY = 800;
    public static final String KEY_IS_ENCRYPTAPP = "EncryptApp";
    public static final int MAIN_TASK_LAYER = 0;
    public static final int MIRAGE_ID_BASE = 10000;
    private static final int MULTI_APP_USER_ID = 999;
    private static final String PRIMARY_APP_NAME_KEY = "primaryAppName";
    public static final int PROMOTE_LAYER_FOR_ENTER_NORMAL_STATE = 2;
    public static final int RECENTS_APP_NUMS = 4;
    private static final int RESET_ENTER_NORMAL_TIMEOUT = 1000;
    private static final int RESET_IS_ENTERING_MINIMIZED_TIMEOUT = 600;
    private static final int RESET_ORIENTATION_TIMEOUT = 1000;
    private static final String SECONDARY_APP_NAME_KEY = "secondaryAppName";
    public static final int SIDE_TASK_LAYER = 1;
    private static final String TAG = "StageCoordinatorExt";
    private static final int TIMEOUT = 400;
    public static final int WINDOWING_MODE_COMPACTWINDOW = 120;
    public static final int WINDOWING_MODE_ZOOM = 100;
    private static volatile Field sDividerRemoteAnimatingField;
    private static volatile Field sShouldUpdateRecentsField;
    private static volatile Field sSplitWindowManagerField;
    private final SplitScreenDefer mApplyDividerVisibilityDefer;
    private final Context mContext;
    private SplitControlBarMenu mControlBarMenu;
    private List<String> mCtsPkgList;
    private final int mDisplayId;
    private final DisplayImeController mDisplayImeController;
    private DividerMenu mDividerMenu;
    private final DividerOrientationController mDividerOrientationController;
    private boolean mDividerShown;
    private final boolean mEnable;
    private final boolean mEnableControlBarMenu;
    private final boolean mEnableFakeSplitMode;
    private final boolean mEnableMinimizedSplit;
    private final boolean mEnableSplitTips;
    public List<String> mExcludeStartingWindowPkgList;
    private final Runnable mExitSplitForOneSideVisible;
    private boolean mExiting;
    private boolean mFakeSplitMode;
    private boolean mFoldedStateChange;
    private boolean mInGestureAnimation;
    private boolean mIsChangingFocusedTask;
    private boolean mIsTargetStartingWindowOnTop;
    private Boolean mIsUnfold;
    private boolean mKeyguardShowing;
    private final Rect mMainControlBarGlobalBounds;
    private final ControlBarListenerImpl mMainControlBarListener;
    private final ShellExecutor mMainExecutor;
    private final StageTaskListener mMainStage;
    private MinimizedSplitManager mMinimizedSplitManager;
    private boolean mNeedEnterMinimizedSplit;
    private boolean mNeedEnterSplitScreen;
    private boolean mNeedRestoreMinimizedState;
    private ArrayList<OnStageHasChildrenChangeListener> mOnStageHasChildrenChangeListeners;
    private boolean mPerformingSwapAnimation;
    private PowerManager mPowerManager;
    private final Optional<RecentTasksController> mRecentTasks;
    private final Runnable mResetEnterNormalType;
    private final Runnable mResetIsEnteringMinimized;
    private final Runnable mResetOrientation;
    private final Rect mSideControlBarGlobalBounds;
    private final ControlBarListenerImpl mSideControlBarListener;
    private final StageTaskListener mSideStage;
    private final Supplier<SplitLayout> mSplitLayoutSupplier;
    private final SplitScreenAnimator mSplitScreenAnimator;
    private final SplitScreenTransitions mSplitTransitions;
    private final StageCoordinator mStageCoordinator;
    private SplitStageDragPolicy mStageDragPolicy;
    private final SyncTransactionQueue mSyncQueue;
    private int mTargetStartingWindowTaskId;
    private final ShellTaskOrganizer mTaskOrganizer;
    private SplitTipsManager mTipsManager;
    private SurfaceControl mToDismissLeash;
    private final TransactionPool mTransactionPool;
    private IBinder mTransitionBinder;
    private TransitionFinishCallback mTransitionFinishCallback;
    private final Transitions.TransitionObserver mTransitionObserver;
    private final Transitions mTransitions;
    private int mUiMode;
    private final SplitScreenDefer mUpdateSurfaceBoundsDefer;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.splitscreen.StageCoordinatorExt$4, reason: invalid class name */
    /* loaded from: classes7.dex */
    class AnonymousClass4 implements SplitControlBarMenu.SplitControlBarMenuHandler {
        public AnonymousClass4() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onAppIconClick$0(boolean z) {
            StageCoordinatorExt stageCoordinatorExt = StageCoordinatorExt.this;
            if (ReflectionHelper.OplusSplitScreenManager_moveChildrenTaskToBack((z ? stageCoordinatorExt.mMainStage : stageCoordinatorExt.mSideStage).mRootTaskInfo.taskId)) {
                StageCoordinatorExt.this.setNeedEnterMinimizedSplit();
                StageCoordinator stageCoordinator = StageCoordinatorExt.this.mStageCoordinator;
                SplitToggleHelper.getInstance().setEnterMinimizedType((z ? stageCoordinator.getSideStagePosition() : stageCoordinator.getMainStagePosition()) == 0 ? 7 : 8);
            }
        }

        @Override // com.oplus.splitscreen.SplitControlBarMenu.SplitControlBarMenuHandler
        public void onAppIconClick(String str, boolean z) {
            Context context = StageCoordinatorExt.this.mContext;
            String stagePackageName = StageCoordinatorExt.this.getStagePackageName(z);
            StackDividerStatisticUtils.SplitScreenMenuOperationInfo splitScreenMenuOperationInfo = StackDividerStatisticUtils.sSplitScreenMenuOperationInfo;
            if ("allApps".equals(str)) {
                StackDividerStatisticUtils.onSplitScreenControlBar(context, "apps", stagePackageName);
            } else {
                StackDividerStatisticUtils.onSplitScreenControlBar(context, OplusAmEncryptionUtils.getPackageNameHash(str), stagePackageName);
            }
            if (!"allApps".equals(str)) {
                SplitScreenController splitScreenController = SplitToggleHelper.getInstance().mDivider;
                Intent launchIntentForPackage = StageCoordinatorExt.this.mContext.getPackageManager().getLaunchIntentForPackage(str);
                if (launchIntentForPackage != null) {
                    int currentUser = ActivityManager.getCurrentUser();
                    PendingIntent activityAsUser = PendingIntent.getActivityAsUser(StageCoordinatorExt.this.mContext, 0, launchIntentForPackage, 1140850688, null, UserHandle.of(currentUser));
                    StageCoordinator stageCoordinator = StageCoordinatorExt.this.mStageCoordinator;
                    splitScreenController.startIntent(activityAsUser, currentUser, null, z ? stageCoordinator.getMainStagePosition() : stageCoordinator.getSideStagePosition(), null, null, -1);
                    return;
                }
                return;
            }
            StageCoordinatorExt$4$$ExternalSyntheticLambda0 stageCoordinatorExt$4$$ExternalSyntheticLambda0 = new StageCoordinatorExt$4$$ExternalSyntheticLambda0();
            stageCoordinatorExt$4$$ExternalSyntheticLambda0.f$0 = this;
            stageCoordinatorExt$4$$ExternalSyntheticLambda0.f$1 = z;
            VarHandle.storeStoreFence();
            if (!DividerOrientation.isForceDivision() || DividerOrientation.isForceVerticalDivision()) {
                stageCoordinatorExt$4$$ExternalSyntheticLambda0.run();
            } else {
                Toast.makeText(StageCoordinatorExt.this.mContext, R.string.oplus_split_screen_vertical_orientation_unsupport, 0).show();
                StageCoordinatorExt.this.mDividerOrientationController.toggleDividerOrientation(stageCoordinatorExt$4$$ExternalSyntheticLambda0);
            }
        }

        @Override // com.oplus.splitscreen.SplitControlBarMenu.SplitControlBarMenuHandler
        public void onControlBarClicked(boolean z) {
            StackDividerStatisticUtils.onSplitScreenControlBar(StageCoordinatorExt.this.mContext, "bar", StageCoordinatorExt.this.getStagePackageName(z));
        }

        @Override // com.oplus.splitscreen.SplitControlBarMenu.SplitControlBarMenuHandler
        public void onFullscreenClick(boolean z) {
            StackDividerStatisticUtils.onSplitScreenControlBar(StageCoordinatorExt.this.mContext, "fullscreen", StageCoordinatorExt.this.getStagePackageName(z));
            OplusInputMethodManager.getInstance().hideCurrentInputMethod();
            StageCoordinatorExt stageCoordinatorExt = StageCoordinatorExt.this;
            stageCoordinatorExt.exitSplitScreenByType((z ? stageCoordinatorExt.mMainStage : stageCoordinatorExt.mSideStage).getTopVisibleChildTaskId(), 201);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.splitscreen.StageCoordinatorExt$6, reason: invalid class name */
    /* loaded from: classes7.dex */
    class AnonymousClass6 extends IRemoteAnimationRunner.Stub {
        private final AnimationRunner mAnimRunner;
        final /* synthetic */ Runnable val$finishCB;
        final /* synthetic */ SurfaceControl val$screenshot;
        final /* synthetic */ ActivityManager.RunningTaskInfo val$sideTaskInfo;
        final /* synthetic */ ScreenCaptureInternal.ScreenshotHardwareBuffer val$sideTaskScreenshotBuffer;

        public AnonymousClass6(SurfaceControl surfaceControl, Runnable runnable, ActivityManager.RunningTaskInfo runningTaskInfo, ScreenCaptureInternal.ScreenshotHardwareBuffer screenshotHardwareBuffer) {
            this.val$screenshot = surfaceControl;
            this.val$finishCB = runnable;
            this.val$sideTaskInfo = runningTaskInfo;
            this.val$sideTaskScreenshotBuffer = screenshotHardwareBuffer;
            this.mAnimRunner = new AnimationRunner(StageCoordinatorExt.this.mMainExecutor, ShellAnimThread.getExecutor());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onAnimationCancelled$0() {
            StageCoordinatorExt.this.continueApplyDividerVisibility(null);
        }

        public void onAnimationCancelled() {
            ShellExecutor shellExecutor = StageCoordinatorExt.this.mMainExecutor;
            StageCoordinatorExt$6$$ExternalSyntheticLambda0 stageCoordinatorExt$6$$ExternalSyntheticLambda0 = new StageCoordinatorExt$6$$ExternalSyntheticLambda0(0);
            stageCoordinatorExt$6$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            shellExecutor.execute(stageCoordinatorExt$6$$ExternalSyntheticLambda0);
            SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
            SurfaceControl surfaceControl = this.val$screenshot;
            if (surfaceControl == null || !surfaceControl.isValid()) {
                return;
            }
            transaction.hide(this.val$screenshot);
            transaction.remove(this.val$screenshot);
        }

        public void onAnimationStart(int i, RemoteAnimationTarget[] remoteAnimationTargetArr, RemoteAnimationTarget[] remoteAnimationTargetArr2, RemoteAnimationTarget[] remoteAnimationTargetArr3, final IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
            SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
            if (remoteAnimationTargetArr == null || remoteAnimationTargetArr.length == 0) {
                SurfaceControl surfaceControl = this.val$screenshot;
                if (surfaceControl != null && surfaceControl.isValid()) {
                    transaction.hide(this.val$screenshot);
                    transaction.remove(this.val$screenshot);
                }
                transaction.apply();
                if (this.mAnimRunner.isStarted()) {
                    return;
                }
                StageCoordinatorExt.this.mMainExecutor.execute(this.val$finishCB);
                return;
            }
            transaction.setAlpha(StageCoordinatorExt.this.mStageCoordinator.getSplitContainerLayer(), 1.0f);
            transaction.show(StageCoordinatorExt.this.mStageCoordinator.getSplitContainerLayer());
            transaction.setLayer(StageCoordinatorExt.this.mStageCoordinator.getSplitContainerLayer(), Integer.MAX_VALUE);
            for (RemoteAnimationTarget remoteAnimationTarget : remoteAnimationTargetArr) {
                if (remoteAnimationTarget.mode != 1) {
                    StageTaskListener stageOfTask = StageCoordinatorExt.this.getStageOfTask(remoteAnimationTarget.taskInfo);
                    LogUtil.debugD(StageCoordinatorExt.TAG, "startIntentAndTaskWithSlideAnim, taskId=" + remoteAnimationTarget.taskId + ", stage=" + stageOfTask);
                    if (stageOfTask != null) {
                        transaction.reparent(remoteAnimationTarget.leash, stageOfTask.mRootLeash);
                        transaction.setPosition(remoteAnimationTarget.leash, 0.0f, 0.0f);
                        transaction.show(stageOfTask.mRootLeash);
                        transaction.setAlpha(stageOfTask.mRootLeash, 1.0f);
                        transaction.setAlpha(remoteAnimationTarget.leash, 1.0f);
                    }
                }
            }
            SurfaceAnimator surfaceAnimator = new SurfaceAnimator(new StageTaskAnimatable(StageCoordinatorExt.this.mSideStage, false, StageCoordinatorExt.this.mStageCoordinator));
            Rect bounds = this.val$sideTaskInfo.configuration.windowConfiguration.getBounds();
            Rect rect = new Rect();
            Rect rootBounds = StageCoordinatorExt.this.getRootBounds();
            surfaceAnimator.startAnimation(transaction, this.val$sideTaskScreenshotBuffer, new ChangeAnimationSpec(bounds, rect, rootBounds, false), new ChangeAnimationSpec(bounds, rect, rootBounds, true), this.mAnimRunner);
            SurfaceControl surfaceControl2 = this.val$screenshot;
            if (surfaceControl2 != null && surfaceControl2.isValid()) {
                transaction.hide(this.val$screenshot);
                transaction.remove(this.val$screenshot);
            }
            transaction.apply();
            StageCoordinatorExt.this.deferUpdateSurfaceBounds();
            this.mAnimRunner.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.splitscreen.StageCoordinatorExt.6.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    StageCoordinatorExt.this.continueUpdateSurfaceBounds();
                    StageCoordinatorExt.this.mMainExecutor.execute(AnonymousClass6.this.val$finishCB);
                    IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback2 = iRemoteAnimationFinishedCallback;
                    if (iRemoteAnimationFinishedCallback2 != null) {
                        try {
                            iRemoteAnimationFinishedCallback2.onAnimationFinished();
                        } catch (Exception unused) {
                        }
                    }
                }
            });
            this.mAnimRunner.start();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.splitscreen.StageCoordinatorExt$8, reason: invalid class name */
    /* loaded from: classes7.dex */
    class AnonymousClass8 implements OnStageHasChildrenChangeListener {
        final /* synthetic */ PendingIntent val$intent;
        final /* synthetic */ boolean val$isNeedToMini;

        public AnonymousClass8(boolean z, PendingIntent pendingIntent) {
            this.val$isNeedToMini = z;
            this.val$intent = pendingIntent;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onStageHasChildrenChanged$0(OnStageHasChildrenChangeListener onStageHasChildrenChangeListener, boolean z, PendingIntent pendingIntent) {
            StageCoordinatorExt.this.removeOnStageHasChildrenChangeListener(onStageHasChildrenChangeListener);
            if (z) {
                StageCoordinatorExt.this.setNeedEnterMinimizedSplit();
            }
            if (pendingIntent != null) {
                ActivityManager.getCurrentUser();
            }
        }

        @Override // com.android.wm.shell.splitscreen.StageCoordinatorExt.OnStageHasChildrenChangeListener
        public void onStageHasChildrenChanged(boolean z) {
            if (StageCoordinatorExt.this.mMainStage.mHasChildren || StageCoordinatorExt.this.mSideStage.mHasChildren) {
                return;
            }
            ShellExecutor shellExecutor = StageCoordinatorExt.this.mMainExecutor;
            boolean z2 = this.val$isNeedToMini;
            PendingIntent pendingIntent = this.val$intent;
            StageCoordinatorExt$8$$ExternalSyntheticLambda0 stageCoordinatorExt$8$$ExternalSyntheticLambda0 = new StageCoordinatorExt$8$$ExternalSyntheticLambda0();
            stageCoordinatorExt$8$$ExternalSyntheticLambda0.f$0 = this;
            stageCoordinatorExt$8$$ExternalSyntheticLambda0.f$1 = this;
            stageCoordinatorExt$8$$ExternalSyntheticLambda0.f$2 = z2;
            stageCoordinatorExt$8$$ExternalSyntheticLambda0.f$3 = pendingIntent;
            VarHandle.storeStoreFence();
            shellExecutor.executeDelayed(stageCoordinatorExt$8$$ExternalSyntheticLambda0, 1L);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    interface OnStageHasChildrenChangeListener {
        void onStageHasChildrenChanged(boolean z);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    class TransitionFinishCallback {
        Transitions.TransitionFinishCallback mFinishedCallback;
        IBinder mTransition;

        public TransitionFinishCallback(IBinder iBinder, Transitions.TransitionFinishCallback transitionFinishCallback) {
            this.mFinishedCallback = transitionFinishCallback;
            this.mTransition = iBinder;
        }

        public boolean isTarget(IBinder iBinder) {
            return iBinder == this.mTransition;
        }

        public void onFinished(IBinder iBinder) {
            if (iBinder == this.mTransition) {
                LogUtil.debugD(StageCoordinatorExt.TAG, "onFinished. transiton:" + this.mTransition + ", mFinishedCallback:" + this.mFinishedCallback + ", mTransitionFinishCallback:" + StageCoordinatorExt.this.mTransitionFinishCallback);
                Transitions.TransitionFinishCallback transitionFinishCallback = this.mFinishedCallback;
                if (transitionFinishCallback != null) {
                    transitionFinishCallback.onTransitionFinished(null);
                    StageCoordinatorExt.this.mTransitionFinishCallback = null;
                }
            }
        }

        public void update(IBinder iBinder, IBinder iBinder2) {
            if (this.mTransition == iBinder) {
                this.mTransition = iBinder2;
                LogUtil.debugD(StageCoordinatorExt.TAG, "update transition for transitionFinishCallback, merge=" + iBinder + ", playing=" + iBinder2);
            }
        }
    }

    public StageCoordinatorExt(Context context, StageCoordinator stageCoordinator, Supplier<SplitLayout> supplier, ShellTaskOrganizer shellTaskOrganizer, SyncTransactionQueue syncTransactionQueue, TransactionPool transactionPool, StageTaskListener stageTaskListener, StageTaskListener stageTaskListener2, SurfaceSession surfaceSession, ShellExecutor shellExecutor, Optional<RecentTasksController> optional, DisplayImeController displayImeController, int i, SplitScreenTransitions splitScreenTransitions, Transitions transitions) {
        ShellTaskOrganizer shellTaskOrganizer2;
        boolean z = SystemProperties.getBoolean("persist.sys.minimized_split_feature_enable", true);
        this.mEnableMinimizedSplit = z;
        this.mSplitScreenAnimator = new SplitScreenAnimator();
        int i2 = 0;
        this.mMainControlBarListener = new ControlBarListenerImpl(this, i2);
        this.mSideControlBarListener = new ControlBarListenerImpl(this, i2);
        this.mPerformingSwapAnimation = false;
        this.mNeedEnterSplitScreen = false;
        this.mNeedEnterMinimizedSplit = false;
        this.mApplyDividerVisibilityDefer = new SplitScreenDefer();
        this.mUpdateSurfaceBoundsDefer = new SplitScreenDefer();
        this.mMainControlBarGlobalBounds = new Rect();
        this.mSideControlBarGlobalBounds = new Rect();
        this.mIsUnfold = null;
        this.mFakeSplitMode = false;
        this.mOnStageHasChildrenChangeListeners = null;
        this.mExiting = false;
        this.mDividerShown = true;
        this.mFoldedStateChange = false;
        this.mInGestureAnimation = false;
        StageCoordinatorExt$$ExternalSyntheticLambda2 stageCoordinatorExt$$ExternalSyntheticLambda2 = new StageCoordinatorExt$$ExternalSyntheticLambda2(i2);
        stageCoordinatorExt$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        this.mExitSplitForOneSideVisible = stageCoordinatorExt$$ExternalSyntheticLambda2;
        StageCoordinatorExt$$ExternalSyntheticLambda2 stageCoordinatorExt$$ExternalSyntheticLambda22 = new StageCoordinatorExt$$ExternalSyntheticLambda2(1);
        stageCoordinatorExt$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        this.mResetOrientation = stageCoordinatorExt$$ExternalSyntheticLambda22;
        StageCoordinatorExt$$ExternalSyntheticLambda2 stageCoordinatorExt$$ExternalSyntheticLambda23 = new StageCoordinatorExt$$ExternalSyntheticLambda2(2);
        stageCoordinatorExt$$ExternalSyntheticLambda23.f$0 = this;
        VarHandle.storeStoreFence();
        this.mResetEnterNormalType = stageCoordinatorExt$$ExternalSyntheticLambda23;
        StageCoordinatorExt$$ExternalSyntheticLambda2 stageCoordinatorExt$$ExternalSyntheticLambda24 = new StageCoordinatorExt$$ExternalSyntheticLambda2(3);
        stageCoordinatorExt$$ExternalSyntheticLambda24.f$0 = this;
        VarHandle.storeStoreFence();
        this.mResetIsEnteringMinimized = stageCoordinatorExt$$ExternalSyntheticLambda24;
        this.mUiMode = -1;
        this.mKeyguardShowing = false;
        this.mNeedRestoreMinimizedState = false;
        this.mIsTargetStartingWindowOnTop = false;
        this.mTargetStartingWindowTaskId = -1;
        Transitions.TransitionObserver transitionObserver = new Transitions.TransitionObserver() { // from class: com.android.wm.shell.splitscreen.StageCoordinatorExt.1
            @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
            public void onTransitionFinished(@NonNull IBinder iBinder, boolean z2) {
                LogUtil.debugD(StageCoordinatorExt.TAG, "onTransitionFinished, transition=" + iBinder + ", aborted=" + z2);
                if (iBinder != null && iBinder.equals(StageCoordinatorExt.this.mTransitionBinder) && SplitToggleHelper.getInstance().mIsOpeningFullApp) {
                    SplitToggleHelper splitToggleHelper = SplitToggleHelper.getInstance();
                    splitToggleHelper.mIsOpeningFullApp = false;
                    splitToggleHelper.mOpeningTaskId = -1;
                }
                StageCoordinatorExt.this.onTransitionFinished(iBinder, z2);
            }

            @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
            public void onTransitionMerged(@NonNull IBinder iBinder, @NonNull IBinder iBinder2) {
                LogUtil.debugD(StageCoordinatorExt.TAG, "onTransitionMerged, merged=" + iBinder + ", playing=" + iBinder2);
                StageCoordinatorExt.this.mTransitionBinder = iBinder2;
                StageCoordinatorExt.this.onTransitionMerged(iBinder, iBinder2);
            }

            @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
            public void onTransitionReady(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2) {
                boolean z2 = LogUtil.DEBUG;
                if (z2) {
                    String str = StageCoordinatorExt.TAG;
                    String str2 = "onTransitionReady, transition=" + iBinder;
                    if (z2 && z2) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(str2);
                        sb.append("\ntransitionInfo=");
                        sb.append(transitionInfo);
                        for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM >= 0; iM--) {
                            ActivityManager.RunningTaskInfo taskInfo = ((TransitionInfo.Change) transitionInfo.getChanges().get(iM)).getTaskInfo();
                            if (taskInfo != null) {
                                sb.append("\ntaskId=");
                                sb.append(taskInfo.taskId);
                                sb.append(", taskInfo=");
                                sb.append(taskInfo);
                            }
                        }
                        LogUtil.debugD(str, sb.toString(), false);
                    }
                }
                StageCoordinatorExt.this.mTransitionBinder = iBinder;
                SplitToggleHelper.getInstance().setAppReLaunchRequest(false);
                StageCoordinatorExt.this.onTransitionReady(iBinder, transitionInfo, transaction, transaction2);
            }

            @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
            public void onTransitionStarting(@NonNull IBinder iBinder) {
                LogUtil.debugD(StageCoordinatorExt.TAG, "onTransitionStarting, transition=" + iBinder);
                StageCoordinatorExt.this.onTransitionStarting(iBinder);
            }
        };
        this.mTransitionObserver = transitionObserver;
        this.mCtsPkgList = Arrays.asList("android.view.inputmethod.cts");
        this.mExcludeStartingWindowPkgList = Arrays.asList("com.taobao.taobao");
        this.mEnable = SplitToggleHelper.getInstance().mHasColorSplitFeature;
        this.mEnableControlBarMenu = SplitToggleHelper.getInstance().mHasLargeScreenFeature;
        this.mEnableFakeSplitMode = SplitToggleHelper.getInstance().mHasLargeScreenFeature;
        this.mEnableSplitTips = SplitToggleHelper.getInstance().mHasLargeScreenFeature;
        this.mContext = context;
        this.mStageCoordinator = stageCoordinator;
        this.mMainStage = stageTaskListener;
        this.mSideStage = stageTaskListener2;
        this.mSplitLayoutSupplier = supplier;
        this.mTaskOrganizer = shellTaskOrganizer;
        this.mSyncQueue = syncTransactionQueue;
        this.mMainExecutor = shellExecutor;
        this.mTransactionPool = transactionPool;
        this.mTipsManager = SplitTipsManager.getInstance(context);
        this.mPowerManager = (PowerManager) context.getSystemService("power");
        if (z) {
            shellTaskOrganizer2 = shellTaskOrganizer;
            this.mMinimizedSplitManager = new MinimizedSplitManager(context, shellTaskOrganizer, stageCoordinator, stageTaskListener, stageTaskListener2, syncTransactionQueue, transactionPool, supplier, surfaceSession, shellExecutor);
        } else {
            shellTaskOrganizer2 = shellTaskOrganizer;
        }
        this.mDividerOrientationController = new DividerOrientationController(context, stageCoordinator, stageTaskListener, stageTaskListener2, shellExecutor, supplier, syncTransactionQueue, transactionPool);
        this.mRecentTasks = optional;
        this.mDisplayId = i;
        this.mDisplayImeController = displayImeController;
        createDividerMenu();
        createControlBarMenu();
        registerNavigationModeChangeObserver();
        shellTaskOrganizer2.setStageCoordinator(this);
        this.mSplitTransitions = splitScreenTransitions;
        this.mTransitions = transitions;
        transitions.registerObserver(transitionObserver);
        OplusZoomStateObserver.getInstance().addForZoomWindowObserver(this);
    }

    private void adjustSplitControlBarVisibility(boolean z) {
        StageTaskListener stageTaskListener = this.mMainStage;
        if (stageTaskListener == null || this.mSideStage == null) {
            return;
        }
        if (z || stageTaskListener.isActive()) {
            SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
            StageTaskListener stageTaskListener2 = this.mMainStage;
            if (z) {
                StageTaskListenerExt extImpl = stageTaskListener2.getExtImpl();
                SplitControlBarManager.HiddenFlag hiddenFlag = SplitControlBarManager.HiddenFlag.DEVICE_FOLD;
                extImpl.removeControlBarHiddenFlag(hiddenFlag, transaction);
                this.mSideStage.getExtImpl().removeControlBarHiddenFlag(hiddenFlag, transaction);
            } else {
                StageTaskListenerExt extImpl2 = stageTaskListener2.getExtImpl();
                SplitControlBarManager.HiddenFlag hiddenFlag2 = SplitControlBarManager.HiddenFlag.DEVICE_FOLD;
                extImpl2.addControlBarHiddenFlag(hiddenFlag2, transaction);
                this.mSideStage.getExtImpl().addControlBarHiddenFlag(hiddenFlag2, transaction);
            }
            transaction.apply();
        }
    }

    private boolean adjustZoomOrMirageModeWhenPairIntent(Intent intent, Intent intent2, int i, int i2, Bundle bundle) throws PendingIntent.CanceledException {
        String pkgInMinimized;
        int i3;
        boolean z;
        ComponentName componentName;
        String packageName;
        Intent intent3 = intent;
        if (intent3 == null || intent2 == null) {
            return false;
        }
        SplitScreenController splitScreenController = SplitToggleHelper.getInstance().mDivider;
        boolean z2 = true;
        if (isEncryptAndNoPassApp(intent3, i)) {
            bundle.putBoolean(KEY_IS_ENCRYPTAPP, true);
            Intent launchIntentForPackage = this.mContext.getPackageManager().getLaunchIntentForPackage(intent3.getPackage());
            if (launchIntentForPackage != null) {
                splitScreenController.startIntent(PendingIntent.getActivityAsUser(this.mContext, 0, launchIntentForPackage, 1140850688, null, UserHandle.of(i)), i, null, -1, bundle, null, -1);
            }
            return true;
        }
        if (isEncryptAndNoPassApp(intent2, i2)) {
            bundle.putBoolean(KEY_IS_ENCRYPTAPP, true);
            Intent launchIntentForPackage2 = this.mContext.getPackageManager().getLaunchIntentForPackage(intent2.getPackage());
            if (launchIntentForPackage2 != null) {
                splitScreenController.startIntent(PendingIntent.getActivityAsUser(this.mContext, 0, launchIntentForPackage2, 1140850688, null, UserHandle.of(i2)), i2, null, -1, bundle, null, -1);
            }
            return true;
        }
        SparseArray<TaskAppearedInfo> tasks = this.mTaskOrganizer.getTasks();
        String str = intent3.getPackage();
        String str2 = intent2.getPackage();
        SplitScreenUtils.setPendingUpdateRecommendAppPair(new Pair(str, str2));
        if (tasks != null && tasks.size() != 0) {
            int size = tasks.size() - 1;
            while (size >= 0) {
                ActivityManager.RunningTaskInfo taskInfo = tasks.valueAt(size).getTaskInfo();
                if (taskInfo == null || (componentName = taskInfo.realActivity) == null || (packageName = componentName.getPackageName()) == null || !(packageName.equals(str) || packageName.equals(str2))) {
                    z = z2;
                } else {
                    String str3 = TAG;
                    StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("adjustZoomOrMirageModeWhenPairIntent mTargetPkg:", packageName, " pkg1:", str, " pkg2:");
                    sbM.append(str2);
                    sbM.append(" displayId:");
                    sbM.append(taskInfo.displayId);
                    sbM.append(" windowMode:");
                    sbM.append(taskInfo.getWindowingMode());
                    Log.d(str3, sbM.toString());
                    if (taskInfo.displayId >= 10000) {
                        int i4 = packageName.equals(str) ? i : i2;
                        if (!packageName.equals(str)) {
                            intent3 = intent2;
                        }
                        splitScreenController.startIntent(PendingIntent.getActivityAsUser(this.mContext, 0, intent3, 1140850688, null, UserHandle.of(i4)), i4, null, -1, null, null, -1);
                        return true;
                    }
                    z = true;
                    if (taskInfo.getWindowingMode() == 100) {
                        ReflectionHelper.OplusZoomWindowManager_hideZoomWindow(14);
                        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
                        windowContainerTransaction.setBounds(taskInfo.token, (Rect) null);
                        windowContainerTransaction.setWindowingMode(taskInfo.token, 0);
                        windowContainerTransaction.reorder(taskInfo.token, false);
                        this.mSyncQueue.queue(windowContainerTransaction);
                    }
                }
                size--;
                z2 = z;
            }
        }
        boolean z3 = z2;
        MinimizedSplitManager minimizedSplitManager = this.mMinimizedSplitManager;
        if (minimizedSplitManager == null || (pkgInMinimized = minimizedSplitManager.getPkgInMinimized()) == null) {
            return false;
        }
        if (pkgInMinimized.endsWith(":999")) {
            pkgInMinimized = pkgInMinimized.substring(0, pkgInMinimized.indexOf(UserA11yQsShortcutsRepository.SETTING_SEPARATOR));
            i3 = 999;
        } else {
            i3 = 0;
        }
        if (pkgInMinimized.equals(str) && i3 == i) {
            startIntentFromPkg(str2, i2);
            return z3;
        }
        if (pkgInMinimized.equals(str2) && i3 == i2) {
            startIntentFromPkg(str, i);
            return z3;
        }
        startIntentFromPkg(str2, i2);
        return z3;
    }

    private void attachToDisplayArea(int i, SurfaceControl surfaceControl, SurfaceControl.Transaction transaction) {
        SplitScreenController splitScreenController = SplitToggleHelper.getInstance().mDivider;
        if (splitScreenController != null) {
            splitScreenController.attachToDisplayArea(i, surfaceControl, transaction);
        }
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [com.oplus.splitscreen.DividerMenu$1] */
    private void createDividerMenu() {
        if (this.mEnable) {
            Context context = this.mContext;
            Supplier<SplitLayout> supplier = this.mSplitLayoutSupplier;
            DividerMenu.SplitMenuPolicy splitMenuPolicy = new DividerMenu.SplitMenuPolicy() { // from class: com.android.wm.shell.splitscreen.StageCoordinatorExt.2
                @Override // com.oplus.splitscreen.DividerMenu.SplitMenuPolicy
                public boolean canSaveSplitPair() {
                    return (SplitScreenCombinationIconUtil.getPackageName(StageCoordinatorExt.this.mContext, StageCoordinatorExt.this.mMainStage.mRootTaskInfo).equals(SplitScreenCombinationIconUtil.getPackageName(StageCoordinatorExt.this.mContext, StageCoordinatorExt.this.mSideStage.mRootTaskInfo)) && StageCoordinatorExt.this.mMainStage.getTopChildTaskUid() == StageCoordinatorExt.this.mSideStage.getTopChildTaskUid()) ? false : true;
                }

                @Override // com.oplus.splitscreen.DividerMenu.SplitMenuPolicy
                public boolean canToggleDividerOrientation() {
                    return StageCoordinatorExt.this.mDividerOrientationController.canToggleDividerOrientation();
                }

                @Override // com.oplus.splitscreen.DividerMenu.SplitMenuPolicy
                public boolean supportToggleDividerOrientation() {
                    return StageCoordinatorExt.this.mDividerOrientationController.supportToggleDividerOrientation();
                }
            };
            DividerMenu.SplitMenuHandler splitMenuHandler = new DividerMenu.SplitMenuHandler() { // from class: com.android.wm.shell.splitscreen.StageCoordinatorExt.3
                @Override // com.oplus.splitscreen.DividerMenu.SplitMenuHandler
                public void onSaveSplitPair() {
                    try {
                        new SplitScreenCombinationIconUtil(StageCoordinatorExt.this.mContext.createContextAsUser(new UserHandle(ActivityManager.getCurrentUser()), 0)).addSplitScreenCombination(StageCoordinatorExt.this.mSideStage.mChildrenTaskInfo.valueAt(StageCoordinatorExt.this.mSideStage.getChildCount() - 1), StageCoordinatorExt.this.mMainStage.mChildrenTaskInfo.valueAt(StageCoordinatorExt.this.mMainStage.getChildCount() - 1), StageCoordinatorExt.this.mStageCoordinator.getSideStagePosition());
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }

                @Override // com.oplus.splitscreen.DividerMenu.SplitMenuHandler
                public void onSwapDockedTask() {
                    StageCoordinatorExt.this.startSwapTask();
                    Context unused = StageCoordinatorExt.this.mContext;
                    StackDividerStatisticUtils.sSplitScreenMenuOperationInfo.mSwitchSplitScreen = 1;
                    long jElapsedRealtime = SystemClock.elapsedRealtime() / 1000;
                    StackDividerStatisticUtils.SplitScreenUsagesInfo splitScreenUsagesInfo = StackDividerStatisticUtils.sSplitScreenUsagesInfo;
                    splitScreenUsagesInfo.setUpAppUsagesInfo(jElapsedRealtime);
                    splitScreenUsagesInfo.setBottomAppUsagesInfo(jElapsedRealtime);
                    String str = splitScreenUsagesInfo.mUpAppUsagePkgName;
                    splitScreenUsagesInfo.setUpAppUsageStartTimeAndPkgName(jElapsedRealtime, splitScreenUsagesInfo.mBottomUsagePkgName);
                    splitScreenUsagesInfo.setBottomAppUsagesStartTimeAndPkgName(jElapsedRealtime, str);
                }

                @Override // com.oplus.splitscreen.DividerMenu.SplitMenuHandler
                public void toggleDividerOrientation() {
                    if (FastClickUtil.isFastClick()) {
                        return;
                    }
                    if (DividerOrientation.isForceVerticalDivision()) {
                        StageCoordinatorExt.this.mDividerOrientationController.onEnterForceVerticalSplit("menu");
                    }
                    StageCoordinatorExt.this.mDividerOrientationController.toggleDividerOrientation();
                }
            };
            final DividerMenu dividerMenu = new DividerMenu();
            dividerMenu.mHandler = new Handler() { // from class: com.oplus.splitscreen.DividerMenu.1
                public AnonymousClass1() {
                }

                @Override // android.os.Handler
                public final void handleMessage(Message message) {
                    View view;
                    super.handleMessage(message);
                    int i = message.what;
                    DividerMenu dividerMenu2 = DividerMenu.this;
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3 || dividerMenu2.mDividerMenuPopup.isShowing() || (view = dividerMenu2.mDividerMenuAnchor) == null) {
                                return;
                            }
                            dividerMenu2.mDividerMenuPopup.show(view.findViewById(R.id.divider_menu_anchor));
                            CloseSystemDialogObserver.getInstance().addListener(dividerMenu2);
                            DisplayConfigurationObserver.getInstance().addListener(dividerMenu2);
                            return;
                        }
                        boolean zIsShowing = dividerMenu2.mDividerMenuPopup.isShowing();
                        LogUtil.debugD("DividerMenu", "showDividerMenu isShowing=" + zIsShowing);
                        if (zIsShowing) {
                            dividerMenu2.mDividerMenuPopup.dismissPopupWindow();
                            return;
                        } else {
                            dividerMenu2.reset$1();
                            return;
                        }
                    }
                    AnonymousClass1 anonymousClass1 = dividerMenu2.mHandler;
                    boolean zIsShowing2 = dividerMenu2.mDividerMenuPopup.isShowing();
                    LogUtil.debugD("DividerMenu", "showDividerMenu isShowing=" + zIsShowing2);
                    if (zIsShowing2) {
                        return;
                    }
                    dividerMenu2.initDividerMenuPopup();
                    SplitMenuPolicy splitMenuPolicy2 = dividerMenu2.mMenuPolicy;
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new PopupListItem(!DividerOrientation.isHorizontalDivision(dividerMenu2.mContext) ? R.drawable.split_screen_switch_horizontal : R.drawable.split_screen_switch_vertical, dividerMenu2.mContext.getString(R.string.oplus_swap_split_screen_position), true));
                    if (splitMenuPolicy2 != null && SplitToggleHelper.getInstance().mHasSplitPairFeature) {
                        arrayList.add(new PopupListItem(R.drawable.split_screen_save, dividerMenu2.mContext.getString(R.string.oplus_save_split_screen_combination), splitMenuPolicy2.canSaveSplitPair()));
                    }
                    if (splitMenuPolicy2 != null && splitMenuPolicy2.supportToggleDividerOrientation()) {
                        boolean zIsHorizontalDivision = DividerOrientation.isHorizontalDivision(dividerMenu2.mContext);
                        arrayList.add(new PopupListItem(zIsHorizontalDivision ? R.drawable.split_screen_switch_orientation_horizontal : R.drawable.split_screen_switch_orientation_vertical, dividerMenu2.mContext.getString(zIsHorizontalDivision ? R.string.oplus_split_screen_horizontal_orientation : R.string.oplus_split_screen_vertical_orientation), splitMenuPolicy2.canToggleDividerOrientation()));
                    }
                    Context context2 = dividerMenu2.mContext;
                    DividerMenuAdapter dividerMenuAdapter = new DividerMenuAdapter();
                    dividerMenuAdapter.mContext = context2;
                    dividerMenuAdapter.mItemList = arrayList;
                    Resources resources = context2.getResources();
                    dividerMenuAdapter.mPopupListPaddingVertical = resources.getDimensionPixelSize(com.android.systemui.R.dimen.coui_popup_list_padding_vertical);
                    dividerMenuAdapter.mPopupListItemPaddingVertical = resources.getDimensionPixelSize(com.android.systemui.R.dimen.coui_popup_list_window_item_padding_top_and_bottom);
                    dividerMenuAdapter.mPopupListItemMinHeight = resources.getDimensionPixelSize(com.android.systemui.R.dimen.coui_popup_list_window_item_min_height);
                    dividerMenu2.mDividerMenuPopup.setAdapter(dividerMenuAdapter);
                    if (dividerMenu2.mDividerMenuAnchor == null) {
                        View viewInflate = View.inflate(dividerMenu2.mContext, R.layout.split_screen_divider_menu_anchor, null);
                        dividerMenu2.mDividerMenuAnchor = viewInflate;
                        dividerMenu2.mDividerMenuPopup.show(viewInflate);
                        boolean zIsHorizontalDivision2 = DividerOrientation.isHorizontalDivision(dividerMenu2.mContext);
                        DividerMenuPopupListWindow dividerMenuPopupListWindow = dividerMenu2.mDividerMenuPopup;
                        Supplier supplier2 = dividerMenu2.mSplitLayoutSupplier;
                        dividerMenuPopupListWindow.measurePopupWindow(zIsHorizontalDivision2 ? ((SplitLayout) supplier2.get()).getDividerBounds().width() : ((SplitLayout) supplier2.get()).getDividerBounds().height());
                        int width = dividerMenu2.mDividerMenuPopup.getWidth();
                        int height = dividerMenu2.mDividerMenuPopup.getHeight();
                        Rect dividerBounds = ((SplitLayout) dividerMenu2.mSplitLayoutSupplier.get()).getDividerBounds();
                        int[] iArr = DividerUtils.HOME_AND_RECENTS;
                        Rect rect = new Rect();
                        int iCenterX = dividerBounds.centerX();
                        int iCenterY = dividerBounds.centerY();
                        boolean zIsLayoutDirectionRtl = SplitScreenUtils.isLayoutDirectionRtl();
                        int iWidth = iCenterX - (width / 2);
                        int iHeight = iCenterY - (height / 2);
                        int iWidth2 = rect.width() - iWidth;
                        int iHeight2 = rect.height() - iHeight;
                        if (iWidth2 <= width) {
                            iWidth = rect.width() - width;
                        }
                        if (iHeight2 <= height) {
                            iHeight = rect.height() - height;
                        }
                        int iDpToPx = DividerUtils.dpToPx(40.0f, dividerMenu2.mContext.getResources());
                        int iMax = Math.max(iWidth, iDpToPx);
                        int iMax2 = Math.max(iHeight, iDpToPx);
                        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                        layoutParams.flags = 536;
                        layoutParams.privateFlags |= 16;
                        layoutParams.format = -3;
                        layoutParams.width = rect.width() - iMax;
                        layoutParams.height = rect.height() - iMax2;
                        layoutParams.x = iMax;
                        layoutParams.y = iMax2;
                        layoutParams.type = FlexibleUtils.FLEXIBLE_TASK_CLOSE_EVENT;
                        layoutParams.setTitle("DividerMenuAnchor");
                        layoutParams.gravity = (zIsLayoutDirectionRtl ? 8388613 : 8388611) | 48;
                        layoutParams.layoutInDisplayCutoutMode = 3;
                        dividerMenu2.mDividerMenuAnchor.setSystemUiVisibility(772);
                        dividerMenu2.mWindowManager.addView(dividerMenu2.mDividerMenuAnchor, layoutParams);
                    }
                    anonymousClass1.removeMessages(3);
                    anonymousClass1.sendEmptyMessage(3);
                }
            };
            dividerMenu.mContext = context;
            dividerMenu.mWindowManager = (WindowManager) context.getSystemService(WindowManager.class);
            dividerMenu.mMenuHandler = splitMenuHandler;
            dividerMenu.mMenuPolicy = splitMenuPolicy;
            dividerMenu.mSplitLayoutSupplier = supplier;
            dividerMenu.initDividerMenuPopup();
            VarHandle.storeStoreFence();
            this.mDividerMenu = dividerMenu;
        }
    }

    private void dealBottomTaskPositionWhenShowIme(TransitionInfo transitionInfo, SurfaceControl.Transaction transaction) {
        if (transitionInfo.getType() == 2) {
            for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM >= 0; iM--) {
                TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
                if (change.getMode() == 6 && change.hasFlags(ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE) && change.getTaskInfo() != null && change.getTaskInfo().taskId != this.mMainStage.getTopVisibleChildTaskId()) {
                    int i = change.getTaskInfo().taskId;
                    this.mSideStage.getTopVisibleChildTaskId();
                }
            }
        }
    }

    private void enterNormalSplit(boolean z) {
        MinimizedSplitManager minimizedSplitManager = this.mMinimizedSplitManager;
        if (minimizedSplitManager != null) {
            minimizedSplitManager.enterNormalSplit(z);
        }
        showTips();
        this.mNeedEnterMinimizedSplit = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void exitSplitScreenForOneStageVisible() {
        StageTaskListener stageTaskListener = this.mMainStage;
        boolean z = stageTaskListener.mRootTaskInfo.isVisible;
        StageTaskListener stageTaskListener2 = this.mSideStage;
        boolean z2 = false;
        boolean z3 = z != stageTaskListener2.mRootTaskInfo.isVisible;
        if (stageTaskListener.mHasChildren && stageTaskListener2.mHasChildren) {
            z2 = true;
        }
        if (z3 && z2) {
            if (!z) {
                stageTaskListener = stageTaskListener2;
            }
            stageTaskListener.getTopVisibleChildTaskId();
        }
    }

    private void exitSplitScreenWithSlideAnim(boolean z, int i, SurfaceControl surfaceControl, SurfaceControl surfaceControl2, ScreenCaptureInternal.ScreenshotHardwareBuffer screenshotHardwareBuffer) {
        int topVisibleChildTaskId = (z ? this.mSideStage : this.mMainStage).getTopVisibleChildTaskId();
        this.mTaskOrganizer.getRunningTaskInfo(i);
        ActivityManager.RunningTaskInfo runningTaskInfo = this.mTaskOrganizer.getRunningTaskInfo(topVisibleChildTaskId);
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        if (runningTaskInfo != null) {
            windowContainerTransaction.setBounds(runningTaskInfo.token, (Rect) null);
        }
        Rect sideStageBounds = z ? getSideStageBounds() : getMainStageBounds();
        Rect mainStageBounds = z ? getMainStageBounds() : getSideStageBounds();
        getRootBounds();
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        attachToDisplayArea(surfaceControl2, transaction);
        transaction.setPosition(surfaceControl2, sideStageBounds.left, sideStageBounds.top);
        attachToDisplayArea(surfaceControl, transaction);
        transaction.setPosition(surfaceControl, mainStageBounds.left, mainStageBounds.top);
        transaction.apply();
        transaction.close();
        WindowContainerTransaction windowContainerTransaction2 = new WindowContainerTransaction();
        if (this.mMainStage.mChildrenTaskInfo.size() > 0) {
            windowContainerTransaction2.reparentTasks(this.mMainStage.mRootTaskInfo.token, (WindowContainerToken) null, SplitScreenConstants.CONTROLLED_WINDOWING_MODES_WHEN_ACTIVE, SplitScreenConstants.CONTROLLED_ACTIVITY_TYPES, z);
        }
        if (runningTaskInfo != null) {
            windowContainerTransaction2.setBounds(runningTaskInfo.token, sideStageBounds);
        }
        this.mSyncQueue.queue(windowContainerTransaction2);
    }

    private void exitSplitScreenWithSlideAnimAndShellTransition(WindowContainerTransaction windowContainerTransaction, SurfaceControl surfaceControl, ScreenCaptureInternal.ScreenshotHardwareBuffer screenshotHardwareBuffer, Runnable runnable, Runnable runnable2, Boolean bool, Rect rect, Rect rect2, Rect rect3, int i) {
    }

    private StageTaskListener getEnableMinimalOverlayStage() {
        if (this.mSplitLayoutSupplier.get() == null || !MinimalTaskOverlay.isDisplaySupport()) {
            return null;
        }
        this.mStageCoordinator.getSideStagePosition();
        return null;
    }

    private int getSwapDividerPosition(Rect rect, Rect rect2) {
        int i = rect.left;
        return (i == 0 && rect2.left == 0) ? rect.top > 0 ? rect.height() : rect2.height() : i > 0 ? rect.width() : rect2.width();
    }

    private int getSwapSidePosition(StageTaskListener stageTaskListener, Rect rect) {
        if (stageTaskListener == this.mSideStage && rect.left == 0 && rect.top == 0) {
            return 0;
        }
        if (stageTaskListener == this.mMainStage) {
            return (rect.left == 0 && rect.top == 0) ? 1 : 0;
        }
        return 1;
    }

    private boolean isInExcludeStartingWindowPkgList(ActivityManager.RunningTaskInfo runningTaskInfo) {
        ComponentName componentName = runningTaskInfo.baseActivity;
        return componentName != null && this.mExcludeStartingWindowPkgList.contains(componentName.getPackageName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$breakPairedTaskInRecent$8(int i, int i2, RecentTasksController recentTasksController) {
        if (i > 0) {
            recentTasksController.removeSplitPair(i);
        }
        if (i2 > 0) {
            recentTasksController.removeSplitPair(i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$delaySetLayoutOffsetTarget$12(int i, int i2, SplitLayout splitLayout) {
        this.mStageCoordinator.setLayoutOffsetTarget(i, i2, splitLayout);
    }

    private /* synthetic */ void lambda$exitSplitScreenWithSlideAnim$4(WindowContainerTransaction windowContainerTransaction, int i, int i2) {
        this.mTaskOrganizer.applyTransaction(windowContainerTransaction);
        ReflectionHelper.OplusSplitScreenManager_removeSelfSplitTaskIfNeed(i, i2);
    }

    private /* synthetic */ void lambda$exitSplitScreenWithSlideAnim$5(SurfaceControl surfaceControl, boolean z, ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl2, ActivityManager.RunningTaskInfo runningTaskInfo2) {
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        transaction.reparent(surfaceControl, (z ? this.mSideStage : this.mMainStage).mRootLeash);
        if (runningTaskInfo != null) {
            Point point = runningTaskInfo.positionInParent;
            transaction.setPosition(surfaceControl, point.x, point.y);
        }
        transaction.reparent(surfaceControl2, (z ? this.mMainStage : this.mSideStage).mRootLeash);
        if (runningTaskInfo2 != null) {
            Point point2 = runningTaskInfo2.positionInParent;
            transaction.setPosition(surfaceControl2, point2.x, point2.y);
        }
        transaction.apply();
        transaction.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$moveToSplitScreen$2(SplitLayout splitLayout, SurfaceControl.Transaction transaction) {
        this.mStageCoordinator.updateSurfaceBounds(splitLayout, transaction, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onRemoteAnimationCancelled$11(SurfaceControl.Transaction transaction) {
        setShouldUpdateRecents(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$resetStateOnDismissTransitionConsumed$14(SurfaceControl.Transaction transaction) {
        this.mMainStage.getSplitDecorManager().release(transaction);
        this.mSideStage.getSplitDecorManager().release(transaction);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startIntentAndTaskWithSlideAnim$3(WindowContainerTransaction windowContainerTransaction) {
        continueApplyDividerVisibility(null);
        this.mSyncQueue.queue(windowContainerTransaction);
    }

    private /* synthetic */ void lambda$startPairIntent$1(SplitLayout splitLayout, SurfaceControl.Transaction transaction) {
        this.mStageCoordinator.updateSurfaceBounds(splitLayout, transaction, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startPairIntentForSafeControlApp$0(SplitLayout splitLayout, SurfaceControl.Transaction transaction) {
        this.mStageCoordinator.updateSurfaceBounds(splitLayout, transaction, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startSwapTask$6(Rect rect, Rect rect2, SurfaceControl.Transaction transaction) {
        Rect mainStageBounds = getMainStageBounds();
        Rect sideStageBounds = getSideStageBounds();
        transaction.setWindowCrop(this.mMainStage.mRootLeash, mainStageBounds.width(), mainStageBounds.height());
        transaction.setWindowCrop(this.mSideStage.mRootLeash, sideStageBounds.width(), sideStageBounds.height());
        deferUpdateSurfaceBounds();
        this.mSplitScreenAnimator.startSwapAnimation(rect, rect2, mainStageBounds, sideStageBounds, this.mMainStage.mRootLeash, this.mSideStage.mRootLeash, new AnimatorListenerAdapter() { // from class: com.android.wm.shell.splitscreen.StageCoordinatorExt.7
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                StageCoordinatorExt.this.mPerformingSwapAnimation = false;
                StageCoordinatorExt.this.continueUpdateSurfaceBounds();
                SurfaceControl.Transaction transaction2 = new SurfaceControl.Transaction();
                StageCoordinatorExt.this.mStageCoordinator.updateSurfaceBounds(null, transaction2, false);
                transaction2.apply();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$switchToZoom$9(int i, Rect rect, float f, SurfaceControl.Transaction transaction) {
        ReflectionHelper.OplusSplitScreenManager_startZoomWindowFromSplit(rect, f, i);
        LogUtil.debugD(TAG, "switchToZoom: startZoomWindowFromSplit, motionStageId=" + i + ", zoomBounds=" + rect + ", zoomScale=" + f);
    }

    private Rect offsetControlBarBoundsToGlobal(Rect rect, int i, int i2, boolean z) {
        Rect rect2 = new Rect(rect);
        if (z) {
            Rect mainStageBounds = getMainStageBounds();
            rect2.offset(mainStageBounds.left, mainStageBounds.top);
        } else {
            Rect sideStageBounds = getSideStageBounds();
            rect2.offset(sideStageBounds.left, sideStageBounds.top);
        }
        rect2.offset(i, i2);
        return rect2;
    }

    private void onClickExchangeMenu(boolean z) {
        String topChildTaskPackageName = this.mMainStage.getExtImpl().getTopChildTaskPackageName();
        String topChildTaskPackageName2 = this.mSideStage.getExtImpl().getTopChildTaskPackageName();
        String str = z ? topChildTaskPackageName : topChildTaskPackageName2;
        if (z) {
            topChildTaskPackageName = topChildTaskPackageName2;
        }
        StageCoordinator stageCoordinator = this.mStageCoordinator;
        int mainStagePosition = z ? stageCoordinator.getMainStagePosition() : stageCoordinator.getSideStagePosition();
        Context context = this.mContext;
        StackDividerStatisticUtils.SplitScreenMenuOperationInfo splitScreenMenuOperationInfo = StackDividerStatisticUtils.sSplitScreenMenuOperationInfo;
        String str2 = mainStagePosition == 0 ? "up" : mainStagePosition == 1 ? "down" : "";
        HashMap map = new HashMap();
        map.put("pkg", OplusAmEncryptionUtils.getPackageNameHash(str));
        map.put("next_pkg", OplusAmEncryptionUtils.getPackageNameHash(topChildTaskPackageName));
        map.put("location", str2);
        LogUtil.debugD("SplitScreeenStaticsUtils", "onSplitScreenExchangeMenu(), eventID:split_screen_exchange_menu,logMap" + map);
        try {
            OplusTrackProxyUtil.onCommonSplitScreen(context, "split_screen_exchange_menu", map);
        } catch (NoSuchMethodError unused) {
            Log.e("StackDividerStatisticUtils", "onSplitScreenExchangeMenu no method onCommon!!");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onControlBarClicked(boolean z, View view) {
        Drawable drawableLoadIcon;
        if (this.mControlBarMenu != null) {
            Boolean bool = this.mIsUnfold;
            if (bool == null || bool.booleanValue()) {
                Rect rectOffsetControlBarBoundsToGlobal = offsetControlBarBoundsToGlobal(new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()), (z ? this.mMainStage : this.mSideStage).mRootTaskInfo.configuration.windowConfiguration.getBounds());
                ArrayList arrayList = new ArrayList();
                List<String> listOplusSplitScreenManager_getRecentUsedApp = ReflectionHelper.OplusSplitScreenManager_getRecentUsedApp();
                int i = 0;
                if (listOplusSplitScreenManager_getRecentUsedApp != null) {
                    for (String str : listOplusSplitScreenManager_getRecentUsedApp) {
                        Context context = this.mContext;
                        Method method = SplitScreenUtils.sSetDarkFilterMethod;
                        try {
                            PackageManager packageManager = context.getPackageManager();
                            drawableLoadIcon = packageManager.getApplicationInfo(str, 0).loadIcon(packageManager);
                            SplitScreenUtils.setDarkFilter(context, drawableLoadIcon);
                        } catch (PackageManager.NameNotFoundException e) {
                            e.printStackTrace();
                            drawableLoadIcon = null;
                        }
                        arrayList.add(new SplitControlBarMenu.AppMenuItem(str, drawableLoadIcon));
                    }
                }
                arrayList.add(new SplitControlBarMenu.AppMenuItem("allApps", this.mContext.getDrawable(R.drawable.split_screen_all_apps_icon_1)));
                int iCenterX = getRootBounds().centerX();
                SplitControlBarMenu splitControlBarMenu = this.mControlBarMenu;
                int iCenterX2 = rectOffsetControlBarBoundsToGlobal.centerX() - iCenterX;
                int iDpToPx = DividerUtils.dpToPx(8.0f, this.mContext.getResources()) + rectOffsetControlBarBoundsToGlobal.top;
                COUIPopupWindow cOUIPopupWindow = splitControlBarMenu.mMenuPopup;
                if (cOUIPopupWindow == null || !cOUIPopupWindow.isShowing()) {
                    COUIPopupWindow cOUIPopupWindow2 = new COUIPopupWindow(splitControlBarMenu.mContext);
                    splitControlBarMenu.mMenuPopup = cOUIPopupWindow2;
                    cOUIPopupWindow2.setBackgroundDrawable(null);
                    splitControlBarMenu.mMenuPopup.setWindowLayoutType(2008);
                    splitControlBarMenu.mMenuPopup.setDismissTouchOutside(true);
                    splitControlBarMenu.mMenuPopup.setSplitTouchEnabled(false);
                    splitControlBarMenu.mMenuPopup.setIsLaidOutInScreen(true);
                    splitControlBarMenu.mMenuPopup.setInputMethodMode(2);
                    splitControlBarMenu.mMenuPopup.setElevation(DividerUtils.dpToPx(12.0f, splitControlBarMenu.mContext.getResources()));
                    COUIPopupWindow cOUIPopupWindow3 = splitControlBarMenu.mMenuPopup;
                    SplitControlBarMenu$$ExternalSyntheticLambda0 splitControlBarMenu$$ExternalSyntheticLambda0 = new SplitControlBarMenu$$ExternalSyntheticLambda0();
                    splitControlBarMenu$$ExternalSyntheticLambda0.f$0 = splitControlBarMenu;
                    VarHandle.storeStoreFence();
                    cOUIPopupWindow3.setOnDismissListener(splitControlBarMenu$$ExternalSyntheticLambda0);
                    View viewInflate = LayoutInflater.from(splitControlBarMenu.mContext).inflate(R.layout.split_screen_control_bar_menu, (ViewGroup) null);
                    viewInflate.setBackground(splitControlBarMenu.mContext.getResources().getDrawable(R.drawable.split_screen_control_bar_menu_bg));
                    ViewTreeObserver viewTreeObserver = viewInflate.getViewTreeObserver();
                    SplitControlBarMenu$$ExternalSyntheticLambda2 splitControlBarMenu$$ExternalSyntheticLambda2 = new SplitControlBarMenu$$ExternalSyntheticLambda2();
                    splitControlBarMenu$$ExternalSyntheticLambda2.f$0 = splitControlBarMenu;
                    VarHandle.storeStoreFence();
                    viewTreeObserver.addOnWindowFocusChangeListener(splitControlBarMenu$$ExternalSyntheticLambda2);
                    splitControlBarMenu.mMenuPopup.setContentView(viewInflate);
                    TextView textView = (TextView) viewInflate.findViewById(R.id.full_btn);
                    SplitControlBarMenu$$ExternalSyntheticLambda3 splitControlBarMenu$$ExternalSyntheticLambda3 = new SplitControlBarMenu$$ExternalSyntheticLambda3(i);
                    splitControlBarMenu$$ExternalSyntheticLambda3.f$0 = splitControlBarMenu;
                    VarHandle.storeStoreFence();
                    textView.setOnClickListener(splitControlBarMenu$$ExternalSyntheticLambda3);
                    RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R.id.iconList);
                    splitControlBarMenu.mRv = recyclerView;
                    recyclerView.setLayoutManager(new LinearLayoutManager(0));
                    int i2 = -DividerUtils.dpToPx(4.0f, splitControlBarMenu.mContext.getResources());
                    splitControlBarMenu.mRv.setPadding(i2, 0, i2, 0);
                    RecyclerView recyclerView2 = splitControlBarMenu.mRv;
                    SplitControlBarMenu.ItemDecoration itemDecoration = new SplitControlBarMenu.ItemDecoration();
                    itemDecoration.this$0 = splitControlBarMenu;
                    itemDecoration.mItemSpacing = DividerUtils.dpToPx(8.0f, splitControlBarMenu.mContext.getResources());
                    itemDecoration.mDivider = splitControlBarMenu.mContext.getDrawable(R.drawable.split_screen_menu_divider_1);
                    VarHandle.storeStoreFence();
                    recyclerView2.addItemDecoration(itemDecoration);
                    SplitControlBarMenu.AppIconListAdapter appIconListAdapter = splitControlBarMenu.new AppIconListAdapter();
                    splitControlBarMenu.mIconAdapter = appIconListAdapter;
                    splitControlBarMenu.mRv.setAdapter(appIconListAdapter);
                    DividerUtils.getIconDrawableSizeDp(splitControlBarMenu.mContext);
                    splitControlBarMenu.mShowForMainStage = z;
                    if (!splitControlBarMenu.mAppItems.isEmpty()) {
                        splitControlBarMenu.mAppItems.clear();
                    }
                    splitControlBarMenu.mAppItems.addAll(arrayList);
                    splitControlBarMenu.mIconAdapter.notifyDataSetChanged();
                    if (((ArrayList) splitControlBarMenu.mAppItems).size() == 1) {
                        splitControlBarMenu.mMenuPopup.getContentView().setBackground(splitControlBarMenu.mContext.getResources().getDrawable(R.drawable.split_screen_control_bar_menu_bg_1));
                    } else if (((ArrayList) splitControlBarMenu.mAppItems).size() == 2) {
                        splitControlBarMenu.mMenuPopup.getContentView().setBackground(splitControlBarMenu.mContext.getResources().getDrawable(R.drawable.split_screen_control_bar_menu_bg_2));
                    } else if (((ArrayList) splitControlBarMenu.mAppItems).size() == 3) {
                        splitControlBarMenu.mMenuPopup.getContentView().setBackground(splitControlBarMenu.mContext.getResources().getDrawable(R.drawable.split_screen_control_bar_menu_bg_3));
                    } else if (((ArrayList) splitControlBarMenu.mAppItems).size() == 4) {
                        splitControlBarMenu.mMenuPopup.getContentView().setBackground(splitControlBarMenu.mContext.getResources().getDrawable(R.drawable.split_screen_control_bar_menu_bg_4));
                    }
                    splitControlBarMenu.mMenuPopup.showAtLocation(splitControlBarMenu.mWindowToken, 49, iCenterX2, iDpToPx);
                    DisplayConfigurationObserver.getInstance().addListener(splitControlBarMenu);
                    CloseSystemDialogObserver.getInstance().addListener(splitControlBarMenu);
                    SplitControlBarMenu.SplitControlBarMenuHandler splitControlBarMenuHandler = splitControlBarMenu.mMenuHandler;
                    if (splitControlBarMenuHandler != null) {
                        splitControlBarMenuHandler.onControlBarClicked(splitControlBarMenu.mShowForMainStage);
                    }
                }
            }
        }
    }

    private void onUnfoldStateChanged(Boolean bool) {
        adjustSplitControlBarVisibility(this.mIsUnfold.booleanValue());
    }

    private void registerNavigationModeChangeObserver() {
        this.mContext.getContentResolver().registerContentObserver(Settings.Secure.getUriFor("navigation_mode"), false, new ContentObserver(this, new Handler()) { // from class: com.android.wm.shell.splitscreen.StageCoordinatorExt.9
            @Override // android.database.ContentObserver
            public void onChange(boolean z) {
                super.onChange(z);
            }
        });
    }

    private void resetGuide() {
        boolean z = this.mKeyguardShowing || !this.mPowerManager.isScreenOn();
        LogUtil.debugD(TAG, "resetGuide isKeyGuardOrPowerOff=" + z);
        Context context = this.mContext;
        if (!z) {
            GestureGuideManager.getInstance(context).setIsKeyGuardOrPowerOff(false);
        } else {
            GestureGuideManager.getInstance(context).setIsKeyGuardOrPowerOff(true);
            GestureGuideManager.getInstance(this.mContext).removeGestureGuideIfNeed();
        }
    }

    private void setFakeSplitMode(boolean z) {
        if (this.mEnableFakeSplitMode && this.mFakeSplitMode != z) {
            this.mFakeSplitMode = z;
            updateFakeSplitMode();
        }
    }

    private void setMultiAppFlags(Intent intent, int i) {
        try {
            OplusIntent.setOplusFlags(intent, OplusMultiAppManager.getInstance().isMultiAppUserId(i) ? 4096 : 2048);
        } catch (Exception e) {
            Log.e("startPairIntent setOplusFlags for intent error ", e.getMessage());
        }
    }

    private SurfaceControl showScreenshotWhenEnter(ScreenCaptureInternal.ScreenshotHardwareBuffer screenshotHardwareBuffer) {
        if (screenshotHardwareBuffer == null || screenshotHardwareBuffer.getHardwareBuffer() == null) {
            return null;
        }
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        SurfaceControl surfaceControlBuild = new SurfaceControl.Builder(new SurfaceSession()).setName("SplitSurfaceSnapshotTmpForEnter").setFormat(-3).setSecure(screenshotHardwareBuffer.containsSecureLayers()).setCallsite("SplitSurfaceSnapshotTmpForEnter#startAnimation").setBLASTLayer().build();
        transaction.setBuffer(surfaceControlBuild, screenshotHardwareBuffer.getHardwareBuffer());
        transaction.setColorSpace(surfaceControlBuild, screenshotHardwareBuffer.getColorSpace());
        transaction.setLayer(surfaceControlBuild, SplitLayout.RESTING_DIM_LAYER);
        transaction.show(surfaceControlBuild);
        transaction.apply();
        return surfaceControlBuild;
    }

    private void splitWindowManager_setConfiguration(SplitLayout splitLayout, Configuration configuration) throws NoSuchFieldException {
        try {
            Field declaredField = sSplitWindowManagerField;
            if (declaredField == null) {
                declaredField = splitLayout.getClass().getDeclaredField("mSplitWindowManager");
                declaredField.setAccessible(true);
                sSplitWindowManagerField = declaredField;
            }
            ((SplitWindowManager) declaredField.get(splitLayout)).setConfiguration(configuration);
        } catch (Exception e) {
            Log.d(TAG, "splitWindowManager_setConfiguration failed catch:" + e.getMessage());
        }
    }

    private boolean startIntentAndTaskWithAnim(ActivityManager.RunningTaskInfo runningTaskInfo, int i, PendingIntent pendingIntent, Intent intent, Bundle bundle, int i2, RemoteTransition remoteTransition) {
        boolean z = (pendingIntent == null || intent == null) ? false : true;
        SplitLayout splitLayout = this.mSplitLayoutSupplier.get();
        if (splitLayout == null) {
            Log.e(TAG, "startIntentAndTaskWithAnim fail, null SplitLayout");
            return false;
        }
        splitLayout.init();
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        Bundle bundle2 = bundle == null ? ActivityOptions.makeBasic().toBundle() : bundle;
        this.mStageCoordinator.setSideStagePosition(i2, windowContainerTransaction);
        if (!this.mMainStage.isActive()) {
            this.mMainStage.activate(windowContainerTransaction, false);
        }
        StageCoordinator stageCoordinator = this.mStageCoordinator;
        stageCoordinator.updateActivityOptions(bundle2, stageCoordinator.getMainStagePosition());
        if (z) {
            windowContainerTransaction.sendPendingIntent(pendingIntent, intent, bundle2);
        } else {
            windowContainerTransaction.startTask(i, bundle2);
        }
        this.mSideStage.addTask(runningTaskInfo, windowContainerTransaction);
        ActivityManager.RunningTaskInfo splitRootTaskInfo = this.mStageCoordinator.getSplitRootTaskInfo();
        windowContainerTransaction.reorder(splitRootTaskInfo.token, true);
        windowContainerTransaction.setForceTranslucent(splitRootTaskInfo.token, false);
        this.mSplitTransitions.startEnterTransition(1, windowContainerTransaction, null, this.mStageCoordinator, 1104, false, i2);
        this.mApplyDividerVisibilityDefer.reset();
        return true;
    }

    private void startIntentAndTaskWithSlideAnim(ActivityManager.RunningTaskInfo runningTaskInfo, ScreenCaptureInternal.ScreenshotHardwareBuffer screenshotHardwareBuffer, int i, PendingIntent pendingIntent, Intent intent, Bundle bundle, int i2) {
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        int i3 = 0;
        prepareEvictChildTasks(0, windowContainerTransaction);
        prepareEvictChildTasks(1, windowContainerTransaction);
        try {
            if (runningTaskInfo.topActivityInfo.applicationInfo.targetSdkVersion < 29) {
                windowContainerTransaction.reorder(this.mSideStage.mRootTaskInfo.token, true);
            }
        } catch (Exception unused) {
        }
        StageCoordinatorExt$$ExternalSyntheticLambda1 stageCoordinatorExt$$ExternalSyntheticLambda1 = new StageCoordinatorExt$$ExternalSyntheticLambda1(i3);
        stageCoordinatorExt$$ExternalSyntheticLambda1.f$0 = this;
        stageCoordinatorExt$$ExternalSyntheticLambda1.f$1 = windowContainerTransaction;
        VarHandle.storeStoreFence();
        RemoteTransition remoteTransition = new RemoteTransition(SplitScreenUtils.toRemoteTransition(new AnonymousClass6(null, stageCoordinatorExt$$ExternalSyntheticLambda1, runningTaskInfo, screenshotHardwareBuffer)));
        deferApplyDividerVisibility();
        if (startIntentAndTaskWithAnim(runningTaskInfo, i, pendingIntent, intent, bundle, i2, remoteTransition)) {
            return;
        }
        continueApplyDividerVisibility(null);
    }

    private void startIntentFromPkg(String str, int i) throws PendingIntent.CanceledException {
        int i2 = SplitToggleHelper.getInstance().getStashPositionInMinimized() == 0 ? 1 : 0;
        Intent launchIntentForPackage = this.mContext.getPackageManager().getLaunchIntentForPackage(str);
        try {
            OplusIntent.setOplusFlags(launchIntentForPackage, 2048);
        } catch (Exception e) {
            Log.e("startIntentFromPkg setOplusFlags for intent error ", e.getMessage());
        }
        if (launchIntentForPackage != null) {
            PendingIntent activityAsUser = PendingIntent.getActivityAsUser(this.mContext, 0, launchIntentForPackage, 1140850688, null, UserHandle.of(i));
            Bundle bundle = ActivityOptions.makeBasic().toBundle();
            this.mStageCoordinator.updateActivityOptions(bundle, i2);
            try {
                activityAsUser.send(this.mContext, 0, null, null, null, null, bundle);
            } catch (Exception e2) {
                Log.d(TAG, "startIntentFromPkg e:" + e2.getMessage());
            }
        }
    }

    private void updateDividerPosition(SurfaceControl.Transaction transaction) {
        SurfaceControl dividerLeash = this.mSplitLayoutSupplier.get().getDividerLeash();
        if (dividerLeash == null || !dividerLeash.isValid()) {
            return;
        }
        Slog.d(TAG, "sideDividerPosition:" + this.mSplitLayoutSupplier.get().getDividerBounds());
        transaction.setPosition(dividerLeash, (float) this.mSplitLayoutSupplier.get().getDividerBounds().left, (float) this.mSplitLayoutSupplier.get().getDividerBounds().top);
    }

    private void updateFakeSplitMode() {
        if (this.mEnableFakeSplitMode) {
            try {
                SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
                boolean z = this.mFakeSplitMode;
                StageTaskListener stageTaskListener = this.mMainStage;
                if (z) {
                    StageTaskListenerExt extImpl = stageTaskListener.getExtImpl();
                    SplitControlBarManager.HiddenFlag hiddenFlag = SplitControlBarManager.HiddenFlag.FAKE_SPLIT;
                    extImpl.addControlBarHiddenFlag(hiddenFlag, transaction);
                    this.mSideStage.getExtImpl().addControlBarHiddenFlag(hiddenFlag, transaction);
                    this.mMainStage.getExtImpl().setDividerShow(true);
                    this.mSideStage.getExtImpl().setDividerShow(true);
                } else {
                    StageTaskListenerExt extImpl2 = stageTaskListener.getExtImpl();
                    SplitControlBarManager.HiddenFlag hiddenFlag2 = SplitControlBarManager.HiddenFlag.FAKE_SPLIT;
                    extImpl2.removeControlBarHiddenFlag(hiddenFlag2, transaction);
                    this.mSideStage.getExtImpl().removeControlBarHiddenFlag(hiddenFlag2, transaction);
                    showTips();
                }
                transaction.apply();
            } catch (Exception unused) {
            }
        }
    }

    private void updateSplitStageControlBarRegion(int i, int i2, boolean z) {
        Rect splitControlBarLocalBounds = (z ? this.mMainStage : this.mSideStage).getExtImpl().getSplitControlBarLocalBounds();
        if (splitControlBarLocalBounds != null) {
            Rect rectOffsetControlBarBoundsToGlobal = offsetControlBarBoundsToGlobal(splitControlBarLocalBounds, i, i2, z);
            (z ? this.mMainControlBarGlobalBounds : this.mSideControlBarGlobalBounds).set(rectOffsetControlBarBoundsToGlobal);
            ReflectionHelper.OplusSplitScreenManager_setSplitControlBarRegion(rectOffsetControlBarBoundsToGlobal, !z);
        }
    }

    public void addOnStageHasChildrenChangeListener(OnStageHasChildrenChangeListener onStageHasChildrenChangeListener) {
        if (this.mOnStageHasChildrenChangeListeners == null) {
            this.mOnStageHasChildrenChangeListeners = new ArrayList<>();
        }
        this.mOnStageHasChildrenChangeListeners.add(onStageHasChildrenChangeListener);
    }

    public void adjustTaskStateBeforeExitSplitScreen(int i, StageTaskListener stageTaskListener, WindowContainerTransaction windowContainerTransaction) {
    }

    public void afterApplyExitSplitScreen(int i, StageTaskListener stageTaskListener) {
        DividerMenu dividerMenu = this.mDividerMenu;
        if (dividerMenu != null) {
            dividerMenu.hideMenuIfNeed();
        }
        SplitControlBarMenu splitControlBarMenu = this.mControlBarMenu;
        if (splitControlBarMenu != null) {
            splitControlBarMenu.hidePopupInMainThread();
        }
        if (4 == i && stageTaskListener != null) {
            int topVisibleChildTaskId = stageTaskListener.getTopVisibleChildTaskId();
            StageTaskListener stageTaskListener2 = this.mMainStage;
            if (stageTaskListener == stageTaskListener2) {
                stageTaskListener2 = this.mSideStage;
            }
            ReflectionHelper.OplusSplitScreenManager_removeSelfSplitTaskIfNeed(topVisibleChildTaskId, stageTaskListener2.getTopVisibleChildTaskId());
        }
        this.mApplyDividerVisibilityDefer.reset();
        this.mUpdateSurfaceBoundsDefer.reset();
        this.mNeedEnterSplitScreen = false;
        SplitToggleHelper.getInstance().setExitSplitType(-1);
        SplitToggleHelper.getInstance().setEnterNormalType(-1);
        SplitToggleHelper.getInstance().setPendingEnterSplitTaskId(0);
    }

    public void applyMinimalTaskChanges(WindowContainerTransaction windowContainerTransaction) {
        StageTaskListener enableMinimalOverlayStage;
        if (MinimalTaskOverlay.isDeviceSupport() && (enableMinimalOverlayStage = getEnableMinimalOverlayStage()) != null) {
            windowContainerTransaction.reorder(enableMinimalOverlayStage.mRootTaskInfo.token, false);
        }
    }

    @Override // com.android.wm.shell.splitscreen.SplitStageDragPolicy.SplitDragHandler
    public void attachToSplitContainerLayer(SurfaceControl surfaceControl, SurfaceControl.Transaction transaction) {
    }

    public void breakPairedTaskInRecent(int i, int i2) {
        Optional<RecentTasksController> optional = this.mRecentTasks;
        StageCoordinatorExt$$ExternalSyntheticLambda16 stageCoordinatorExt$$ExternalSyntheticLambda16 = new StageCoordinatorExt$$ExternalSyntheticLambda16();
        stageCoordinatorExt$$ExternalSyntheticLambda16.f$0 = i;
        stageCoordinatorExt$$ExternalSyntheticLambda16.f$1 = i2;
        VarHandle.storeStoreFence();
        optional.ifPresent(stageCoordinatorExt$$ExternalSyntheticLambda16);
    }

    public boolean canDropAtPosition(int i) {
        return !(this.mStageCoordinator.getSideStagePosition() == i ? this.mSideStage : this.mMainStage).getExtImpl().isMinimalTaskOverlayEnabled();
    }

    @Override // com.android.wm.shell.splitscreen.SplitStageDragPolicy.SplitDragHandler
    public void cancelDividerFadeAnimator() {
    }

    public void clearLaunchRootTask(StageTaskListener stageTaskListener, WindowContainerTransaction windowContainerTransaction) {
        if (stageTaskListener != null) {
            StageTaskListener stageTaskListener2 = this.mMainStage;
            if (stageTaskListener != stageTaskListener2) {
                stageTaskListener2 = this.mSideStage;
            }
            windowContainerTransaction.setLaunchRoot(stageTaskListener2.mRootTaskInfo.token, (int[]) null, (int[]) null);
        }
    }

    public void continueApplyDividerVisibility(Runnable runnable) {
    }

    public void continueUpdateSurfaceBounds() {
        SplitScreenDefer splitScreenDefer = this.mUpdateSurfaceBoundsDefer;
        if (splitScreenDefer.mDeferCount.decrementAndGet() < 0) {
            splitScreenDefer.mDeferCount.set(0);
        }
    }

    public Bundle creatExtraBundleForRecents(int i, int i2, int i3, @SplitScreenConstants.PersistentSnapPosition int i4) {
        ActivityManager.RunningTaskInfo runningTaskInfo = this.mTaskOrganizer.getRunningTaskInfo(i);
        ActivityManager.RunningTaskInfo runningTaskInfo2 = this.mTaskOrganizer.getRunningTaskInfo(i2);
        Bundle bundle = new Bundle();
        if (runningTaskInfo == null || runningTaskInfo2 == null) {
            return bundle;
        }
        PendingStartInfo pendingStartInfo = new PendingStartInfo();
        pendingStartInfo.enterSplitType = 11;
        pendingStartInfo.toType = 1;
        pendingStartInfo.sidePosition = i3;
        pendingStartInfo.mainIntent = runningTaskInfo.baseIntent;
        pendingStartInfo.mainUser = runningTaskInfo.userId;
        pendingStartInfo.sideIntent = runningTaskInfo2.baseIntent;
        pendingStartInfo.sideUser = runningTaskInfo2.userId;
        pendingStartInfo.splitRatio = i4;
        pendingStartInfo.mainTaskId = runningTaskInfo.taskId;
        pendingStartInfo.sideTaskId = runningTaskInfo2.taskId;
        return AppLockManager.createExtraBundle(pendingStartInfo, bundle);
    }

    public void createControlBarMenu() {
        if (this.mEnableControlBarMenu) {
            Context context = this.mContext;
            ShellExecutor shellExecutor = this.mMainExecutor;
            AnonymousClass4 anonymousClass4 = new AnonymousClass4();
            SplitControlBarMenu splitControlBarMenu = new SplitControlBarMenu();
            splitControlBarMenu.mMainExecutor$1 = shellExecutor;
            splitControlBarMenu.mWindowToken = new Binder();
            splitControlBarMenu.mAppItems = new ArrayList();
            splitControlBarMenu.mContext = context;
            splitControlBarMenu.mMainExecutor = shellExecutor;
            splitControlBarMenu.mMenuHandler = anonymousClass4;
            VarHandle.storeStoreFence();
            this.mControlBarMenu = splitControlBarMenu;
        }
    }

    public void createTransitionFinishCallback(IBinder iBinder, Transitions.TransitionFinishCallback transitionFinishCallback) {
        this.mTransitionFinishCallback = new TransitionFinishCallback(iBinder, transitionFinishCallback);
        LogUtil.debugD(TAG, "createTransitionFinishCallback, transiton=" + iBinder);
    }

    public void deferApplyDividerVisibility() {
        SplitScreenDefer splitScreenDefer = this.mApplyDividerVisibilityDefer;
        splitScreenDefer.mDeferCount.incrementAndGet();
        splitScreenDefer.mLastCallSite = Debug.getCallers(2);
    }

    public void deferUpdateSurfaceBounds() {
        SplitScreenDefer splitScreenDefer = this.mUpdateSurfaceBoundsDefer;
        splitScreenDefer.mDeferCount.incrementAndGet();
        splitScreenDefer.mLastCallSite = Debug.getCallers(2);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean delaySetLayoutOffsetTarget(int r6, int r7, com.android.wm.shell.common.split.SplitLayout r8, android.app.ActivityManager.RunningTaskInfo r9, android.app.ActivityManager.RunningTaskInfo r10) {
        /*
            r5 = this;
            r0 = 0
            if (r6 != 0) goto L7
            if (r7 != 0) goto L7
            goto La2
        L7:
            com.oplus.splitscreen.SplitToggleHelper r1 = com.oplus.splitscreen.SplitToggleHelper.getInstance()
            r1.getClass()
            boolean r1 = com.oplus.splitscreen.SplitToggleHelper.isWhiteSwanDevice()
            android.graphics.Rect r2 = r8.getRootBounds()
            android.graphics.Rect r3 = new android.graphics.Rect
            android.content.res.Configuration r9 = r9.configuration
            android.app.WindowConfiguration r9 = r9.windowConfiguration
            android.graphics.Rect r9 = r9.getBounds()
            r3.<init>(r9)
            android.content.res.Configuration r9 = r10.configuration
            android.app.WindowConfiguration r9 = r9.windowConfiguration
            android.graphics.Rect r9 = r9.getBounds()
            r3.union(r9)
            int r9 = r3.width()
            int r10 = r3.height()
            int r9 = java.lang.Math.min(r9, r10)
            float r9 = (float) r9
            android.content.Context r10 = r5.mContext
            android.content.res.Resources r10 = r10.getResources()
            android.util.DisplayMetrics r10 = r10.getDisplayMetrics()
            float r10 = r10.density
            float r9 = r9 / r10
            int r9 = java.lang.Math.round(r9)
            boolean r9 = com.oplus.splitscreen.DividerUtils.isLargeScreen(r9)
            com.oplus.splitscreen.observer.DisplayFoldObserver r10 = com.oplus.splitscreen.observer.DisplayFoldObserver.getInstance()
            boolean r10 = r10.mDisplayFolded
            r4 = 1
            r10 = r10 ^ r4
            if (r9 != r10) goto L79
            if (r1 == 0) goto La2
            int r9 = r2.width()
            int r10 = r2.height()
            if (r9 <= r10) goto L68
            r9 = r4
            goto L69
        L68:
            r9 = r0
        L69:
            int r10 = r3.width()
            int r1 = r3.height()
            if (r10 <= r1) goto L75
            r10 = r4
            goto L76
        L75:
            r10 = r0
        L76:
            if (r9 != r10) goto L79
            goto La2
        L79:
            com.oplus.splitscreen.SplitToggleHelper r9 = com.oplus.splitscreen.SplitToggleHelper.getInstance()
            boolean r9 = r9.mIsFlipDevice
            if (r9 == 0) goto L82
            goto La2
        L82:
            com.oplus.splitscreen.SplitToggleHelper r9 = com.oplus.splitscreen.SplitToggleHelper.getInstance()
            boolean r9 = r9.mIsTabletDevice
            if (r9 == 0) goto L8b
            goto La2
        L8b:
            com.oplus.splitscreen.SplitToggleHelper r9 = com.oplus.splitscreen.SplitToggleHelper.getInstance()
            boolean r9 = r9.mIsTabletDevice
            if (r9 != 0) goto L9c
            com.oplus.splitscreen.SplitToggleHelper r9 = com.oplus.splitscreen.SplitToggleHelper.getInstance()
            boolean r9 = r9.mIsFoldDevice
            if (r9 != 0) goto L9c
            goto La2
        L9c:
            android.os.Handler r9 = com.android.wm.shell.ShellMainThread.getHandler()
            if (r9 != 0) goto La3
        La2:
            return r0
        La3:
            java.lang.String r10 = com.android.wm.shell.splitscreen.StageCoordinatorExt.TAG
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "delaySetLayoutOffsetTarget configBounds="
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r1 = ",rootBounds="
            r0.append(r1)
            r0.append(r2)
            java.lang.String r1 = ", unfold="
            r0.append(r1)
            com.oplus.splitscreen.observer.DisplayFoldObserver r1 = com.oplus.splitscreen.observer.DisplayFoldObserver.getInstance()
            boolean r1 = r1.mDisplayFolded
            r1 = r1 ^ r4
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            android.util.Log.d(r10, r0)
            com.android.wm.shell.splitscreen.StageCoordinatorExt$$ExternalSyntheticLambda14 r10 = new com.android.wm.shell.splitscreen.StageCoordinatorExt$$ExternalSyntheticLambda14
            r10.<init>()
            r10.f$0 = r5
            r10.f$1 = r6
            r10.f$2 = r7
            r10.f$3 = r8
            java.lang.invoke.VarHandle.storeStoreFence()
            r5 = 100
            r9.postDelayed(r10, r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.splitscreen.StageCoordinatorExt.delaySetLayoutOffsetTarget(int, int, com.android.wm.shell.common.split.SplitLayout, android.app.ActivityManager$RunningTaskInfo, android.app.ActivityManager$RunningTaskInfo):boolean");
    }

    public void enterMinimizedSplit(int i) {
        int childCount;
        ActivityManager.RunningTaskInfo runningTaskInfoValueAt;
        int childCount2;
        ActivityManager.RunningTaskInfo runningTaskInfoValueAt2;
        MinimizedSplitManager minimizedSplitManager = this.mMinimizedSplitManager;
        if (minimizedSplitManager == null || !this.mNeedEnterMinimizedSplit) {
            return;
        }
        this.mNeedEnterMinimizedSplit = false;
        minimizedSplitManager.enterMinimizedSplit(i);
        if (SplitToggleHelper.getInstance().mHasLargeScreenFeature) {
            if (this.mMainStage.mHasChildren && !this.mSideStage.mHasChildren && r5.getChildCount() - 1 >= 0 && (runningTaskInfoValueAt2 = this.mMainStage.mChildrenTaskInfo.valueAt(childCount2)) != null) {
                SplitScreenUtils.sendRecommendAppListToLauncher(this.mContext.createContextAsUser(new UserHandle(ActivityManager.getCurrentUser()), 0), runningTaskInfoValueAt2.realActivity.getPackageName());
            }
            if (this.mMainStage.mHasChildren) {
                return;
            }
            if (!this.mSideStage.mHasChildren || r5.getChildCount() - 1 < 0 || (runningTaskInfoValueAt = this.mSideStage.mChildrenTaskInfo.valueAt(childCount)) == null) {
                return;
            }
            SplitScreenUtils.sendRecommendAppListToLauncher(this.mContext.createContextAsUser(new UserHandle(ActivityManager.getCurrentUser()), 0), runningTaskInfoValueAt.realActivity.getPackageName());
        }
    }

    public void exitMinimizedSplit(boolean z) {
        MinimizedSplitManager minimizedSplitManager = this.mMinimizedSplitManager;
        if (minimizedSplitManager != null) {
            minimizedSplitManager.exitMinimizedSplit(z);
        }
        this.mNeedEnterMinimizedSplit = false;
    }

    public void exitSplitScreenByType(int i, int i2) {
        String str = TAG;
        LogUtil.debugD(str, "exitSplitScreenByType, toTopTaskId=" + i + ", type=" + i2);
        if (!this.mMainStage.isActive()) {
            LogUtil.debugD(str, "exitSplitScreenByType, split screen is not active");
        } else {
            if (i2 != 201) {
                return;
            }
            if (!this.mMainStage.containsTask(i)) {
                this.mSideStage.containsTask(i);
            }
            this.mStageCoordinator.getSideStagePosition();
        }
    }

    public ActivityManager.RunningTaskInfo findTaskInfo(boolean z, int i) {
        return z ? this.mMainStage.getExtImpl().findTaskInfo(i) : this.mSideStage.getExtImpl().findTaskInfo(i);
    }

    public Context getContext() {
        return this.mContext;
    }

    public Rect getMainStageBounds() {
        return new Rect();
    }

    public StageTaskListener getMinimizedStashStage() {
        return this.mMinimizedSplitManager.getStashStage();
    }

    public RemoteTransition getMinimizedToNormalRemoteTransition() {
        return this.mMinimizedSplitManager.getMinimizedToNormalRemoteTransition();
    }

    public String getPkgInMinimized() {
        return this.mMinimizedSplitManager.getPkgInMinimized();
    }

    public Rect getRootBounds() {
        Rect rect = new Rect();
        rect.set(this.mStageCoordinator.getSplitRootTaskInfo().configuration.windowConfiguration.getBounds());
        return rect;
    }

    public int getRootTaskId() {
        StageCoordinator stageCoordinator = this.mStageCoordinator;
        if (stageCoordinator == null) {
            return -1;
        }
        return stageCoordinator.getSplitRootTaskInfo().taskId;
    }

    public Rect getSideStageBounds() {
        return new Rect();
    }

    public HashMap getSplitAppName() {
        return null;
    }

    public SplitLayout getSplitLayout() {
        return this.mSplitLayoutSupplier.get();
    }

    public int getSplitRatio() {
        if (this.mSplitLayoutSupplier.get() == null) {
            return 0;
        }
        Rect rect = new Rect();
        return new Rect().top > rect.top ? rect.height() : rect.width();
    }

    public SplitScreenTransitionExt getSplitTransitionExt() {
        return null;
    }

    public SplitScreenTransitions getSplitTransitions() {
        return this.mSplitTransitions;
    }

    public StageTaskListener getStageByChildTaskId(int i) {
        if (i == -1) {
            return null;
        }
        if (this.mMainStage.containsTask(i)) {
            return this.mMainStage;
        }
        if (this.mSideStage.containsTask(i)) {
            return this.mSideStage;
        }
        return null;
    }

    public StageTaskListener getStageOfTask(ActivityManager.RunningTaskInfo runningTaskInfo) {
        StageTaskListener stageTaskListener = this.mMainStage;
        ActivityManager.RunningTaskInfo runningTaskInfo2 = stageTaskListener.mRootTaskInfo;
        if (runningTaskInfo2 != null && runningTaskInfo.parentTaskId == runningTaskInfo2.taskId) {
            return stageTaskListener;
        }
        StageTaskListener stageTaskListener2 = this.mSideStage;
        ActivityManager.RunningTaskInfo runningTaskInfo3 = stageTaskListener2.mRootTaskInfo;
        if (runningTaskInfo3 == null || runningTaskInfo.parentTaskId != runningTaskInfo3.taskId) {
            return null;
        }
        return stageTaskListener2;
    }

    public String getStagePackageName(boolean z) {
        return z ? this.mMainStage.getExtImpl().getTopChildTaskPackageName() : this.mSideStage.getExtImpl().getTopChildTaskPackageName();
    }

    @Override // com.android.wm.shell.splitscreen.SplitStageDragPolicy.SplitDragHandler
    public SurfaceControl getSurfaceForTask(int i) {
        return this.mTaskOrganizer.peekTaskLeash(i);
    }

    public ActivityManager.RunningTaskInfo getTargetPosTask(boolean z) {
        return z ? (this.mStageCoordinator.getSideStagePosition() == 0 ? this.mSideStage : this.mMainStage).mRootTaskInfo : (this.mStageCoordinator.getSideStagePosition() == 0 ? this.mMainStage : this.mSideStage).mRootTaskInfo;
    }

    public Rect getTargetStageBounds(@NonNull StageTaskListener stageTaskListener) {
        return stageTaskListener == this.mSideStage ? getSideStageBounds() : getMainStageBounds();
    }

    public StageTaskListener getTargetStageById(int i) {
        if (this.mMainStage.isRootTaskId(i)) {
            return this.mMainStage;
        }
        if (this.mSideStage.isRootTaskId(i)) {
            return this.mSideStage;
        }
        return null;
    }

    public int getTargetStartingWindowTaskId() {
        return this.mTargetStartingWindowTaskId;
    }

    @Override // com.android.wm.shell.splitscreen.SplitStageDragPolicy.SplitDragHandler
    public SurfaceControl getZoomTaskSurface() {
        return this.mTaskOrganizer.getZoomTaskSurface();
    }

    public void handleAfterRemoteTransitionStart(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SplitScreenTransitions.TransitSession transitSession, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback) {
        if (transitSession.mExtraTransitType == 1101) {
            enterNormalSplit();
        }
    }

    public void handleBeforeRemoteTransitionStart(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SplitScreenTransitions.TransitSession transitSession, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback) {
        LogUtil.debugD(TAG, "handleBeforeRemoteTransitionStart");
    }

    public boolean handleChangingFocusedTaskTransitionIfNeed(@NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback) {
        SplitStageDragPolicy splitStageDragPolicy;
        if (!this.mIsChangingFocusedTask || (splitStageDragPolicy = this.mStageDragPolicy) == null) {
            return false;
        }
        this.mIsChangingFocusedTask = false;
        return splitStageDragPolicy.restoreDragStageLeashIfNeed(transitionInfo, transaction, transaction2, transitionFinishCallback);
    }

    public boolean handlePendingDismissTransition(@NonNull IBinder iBinder, @NonNull SplitScreenTransitions.DismissSession dismissSession, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        int exitSplitType = SplitToggleHelper.getInstance().getExitSplitType();
        if (isMinimized() && exitSplitType == 1 && dismissSession.mDismissTop == -1) {
            exitMinimizedSplit(false);
            boolean z = this.mSideStage.mHasChildren && this.mMainStage.mHasChildren;
            SplitToggleHelper.getInstance().getClass();
            if (!z) {
                onTransitionFinished();
                return true;
            }
            LogUtil.debugD(TAG, "hook dismiss-top in handlePendingDismissTransition, bothHasChild=" + z + ", isSplitScreenGestureSnapshotRunning=false");
            return false;
        }
        if (dismissSession.mReason == 1) {
            for (int i = 0; i < transitionInfo.getChanges().size(); i++) {
                TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(i);
                if (change.getMode() == 6) {
                    LogUtil.debugD(TAG, "reset position for " + change.getLeash() + " when EXIT_REASON_APP_DOES_NOT_SUPPORT_MULTIWINDOW.");
                    transaction.setPosition(change.getLeash(), 0.0f, 0.0f);
                    return false;
                }
            }
        }
        return false;
    }

    public boolean handlePendingEnterTransition(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, int i, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback) {
        int enterMinimizedType = SplitToggleHelper.getInstance().getEnterMinimizedType();
        if (enterMinimizedType != 5 && enterMinimizedType != 3 && enterMinimizedType != 1 && enterMinimizedType != 6) {
            Method method = SplitScreenUtils.sSetDarkFilterMethod;
            if (enterMinimizedType != 7 && enterMinimizedType != 8) {
                return false;
            }
        }
        Method method2 = SplitScreenUtils.sSetDarkFilterMethod;
        if (i != 1102 && i != 1103) {
            return false;
        }
        int i2 = i == 1103 ? 1 : 0;
        boolean z = this.mStageCoordinator.getSideStagePosition() == i2;
        StageTaskListener stageTaskListener = z ? this.mSideStage : this.mMainStage;
        Rect sideStageBounds = z ? getSideStageBounds() : getMainStageBounds();
        LogUtil.debugD(TAG, "start enter minimizedSplit transition, enterMinimizedType = " + DividerConstant.enterMinimizedTypeToString(enterMinimizedType) + ", stagePosition = " + i2 + ", isSideStage = " + z + ", stageBounds = " + sideStageBounds);
        transaction.setPosition(stageTaskListener.mRootLeash, (float) sideStageBounds.left, (float) sideStageBounds.top).setCornerRadius(stageTaskListener.mRootLeash, (float) this.mContext.getResources().getDimensionPixelSize(R.dimen.split_rounded_corner_size)).apply();
        enterMinimizedSplit(i2);
        this.mMinimizedSplitManager.buildFinishTransactionForEnterMinimized(transitionInfo, transaction2);
        onTransitionFinished();
        return true;
    }

    public void handleRotationTransition(@NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2) {
        if (isMinimized()) {
            LogUtil.debugD(TAG, "handleRotationTransition for minimizedSplit");
            restoreMinimizedState(transaction2);
        }
    }

    public boolean handleTransitionInNormalSplitScreenModeIfNeed(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback) {
        int enterNormalType = SplitToggleHelper.getInstance().getEnterNormalType();
        Method method = SplitScreenUtils.sSetDarkFilterMethod;
        int i = enterNormalType >> 4;
        int i2 = enterNormalType - (i << 4);
        if ((i2 != 12 && i2 != 13) || transitionInfo.getType() != 5) {
            return false;
        }
        for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM >= 0; iM--) {
            TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
            ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
            if (taskInfo.taskId == i && taskInfo.getParentTaskId() == -1) {
                StageTaskListener stageTaskListener = i2 == 12 ? this.mMainStage : this.mSideStage;
                transaction.reparent(change.getLeash(), stageTaskListener.mRootLeash);
                transaction2.reparent(change.getLeash(), stageTaskListener.mRootLeash);
            }
        }
        return false;
    }

    public boolean hasChildTask(boolean z) {
        return z ? this.mMainStage.getExtImpl().hasChildTask() : this.mSideStage.getExtImpl().hasChildTask();
    }

    public void hideDividerMenu() {
        DividerMenu dividerMenu = this.mDividerMenu;
        if (dividerMenu != null) {
            dividerMenu.hideMenuIfNeed();
        }
    }

    public void hideImeDimLayerWhenRemoveImeSurface() {
        this.mStageCoordinator.getSideStagePosition();
        if (this.mSplitLayoutSupplier.get() == null) {
            Log.e(TAG, "hideImeDimLayerWhenRemoveImeSurface fail, null SplitLayout");
        }
    }

    public void hideTips() {
        if (this.mEnableSplitTips && this.mIsUnfold.booleanValue() && !this.mFakeSplitMode) {
            this.mTipsManager.hideTipsIfNeed(true);
        }
    }

    public void hideTipsNoRecord() {
        if (this.mEnableSplitTips && this.mIsUnfold.booleanValue() && !this.mFakeSplitMode) {
            this.mTipsManager.hideTipsIfNeed(false);
        }
    }

    public boolean hideZoomWindowWhenSplitPairStart(int i, Bundle bundle, int i2, Bundle bundle2, int i3, int i4, RemoteAnimationAdapter remoteAnimationAdapter) {
        SparseArray<TaskAppearedInfo> tasks = this.mTaskOrganizer.getTasks();
        if (tasks != null && tasks.size() != 0) {
            for (int size = tasks.size() - 1; size >= 0; size--) {
                TaskAppearedInfo taskAppearedInfoValueAt = tasks.valueAt(size);
                if (taskAppearedInfoValueAt != null && taskAppearedInfoValueAt.getTaskInfo().getWindowingMode() == 100) {
                    ActivityManager.RunningTaskInfo taskInfo = taskAppearedInfoValueAt.getTaskInfo();
                    if (taskInfo == null) {
                        return false;
                    }
                    Fragment$5$$ExternalSyntheticOutline0.m(taskInfo.taskId, TAG, FloatList$$ExternalSyntheticOutline0.m("hideZoomWindowWhenSplitPairStart mainTaskId:", i, i2, " sideTaskId:", " mTaskInfo:"));
                    int i5 = taskInfo.taskId;
                    if (i5 == i || i5 == i2) {
                        ReflectionHelper.OplusZoomWindowManager_hideZoomWindow(14);
                        OplusZoomWindowManager.getInstance().registerZoomWindowObserver(new OplusZoomWindowObserver(this) { // from class: com.android.wm.shell.splitscreen.StageCoordinatorExt.10
                            @Override // com.android.wm.shell.splitscreen.StageCoordinatorExt.OplusZoomWindowObserver, com.oplus.zoomwindow.IOplusZoomWindowObserver
                            public void onZoomWindowHide(OplusZoomWindowInfo oplusZoomWindowInfo) {
                                Log.d(StageCoordinatorExt.TAG, "onZoomWindowHide oplusZoomWindowInfo:" + oplusZoomWindowInfo);
                                OplusZoomWindowManager.getInstance().unregisterZoomWindowObserver(this);
                            }
                        });
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public void hookAnimatePendingSplitWithDisplayChange(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback) {
        if (SplitToggleHelper.getInstance().getEnterMinimizedType() != 6 || SplitToggleHelper.getInstance().mHasLargeScreenFeature) {
            return;
        }
        SurfaceControl.Transaction transactionAcquire = this.mTransactionPool.acquire();
        List homeAndRecentsTasks = DividerUtils.getHomeAndRecentsTasks(this.mTaskOrganizer);
        for (int i = 0; i < transitionInfo.getChanges().size(); i++) {
            TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(i);
            ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
            if (taskInfo != null) {
                Iterator it = homeAndRecentsTasks.iterator();
                while (it.hasNext()) {
                    if (((ActivityManager.RunningTaskInfo) it.next()).taskId == taskInfo.taskId) {
                        transaction.show(change.getLeash()).setAlpha(change.getLeash(), 1.0f);
                        transactionAcquire.show(change.getLeash()).setAlpha(change.getLeash(), 1.0f);
                    }
                }
            }
        }
        transactionAcquire.apply();
        this.mTransactionPool.release(transactionAcquire);
    }

    public int hookCancelPendingEnter(@SplitScreen.StageType int i) {
        if (SplitToggleHelper.getInstance().getEnterNormalType() != 14) {
            return i;
        }
        setSplitsVisible(true);
        startHome();
        return -1;
    }

    public void hookFinishTransactionOnFinish(TransitionInfo transitionInfo, SurfaceControl.Transaction transaction) {
        if (LogUtil.DEBUG) {
            LogUtil.debugD(TAG, "hookFinishTransactionOnFinish, " + transitionInfo);
        }
        if (isMinimized() || isEnteringMinimized()) {
            restoreMinimizedState(transaction);
            this.mMinimizedSplitManager.hookFinishTransactionOnFinish(transitionInfo, transaction);
        }
        if (SplitToggleHelper.getInstance().getEnterNormalType() != 14) {
            SplitToggleHelper.getInstance().setEnterNormalType(-1);
        }
        dealBottomTaskPositionWhenShowIme(transitionInfo, transaction);
    }

    public boolean hookRemoteHandlerOnTransitionFinished(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback, WindowContainerTransaction windowContainerTransaction) {
        LogUtil.debugD(TAG, "hookRemoteHandlerOnTransitionFinished");
        if (this.mSplitTransitions.isPendingEnter(iBinder) && this.mSplitTransitions.mPendingEnter.mExtraTransitType == 1004 && SplitToggleHelper.getInstance().getEnterNormalType() == 14 && this.mMainStage.isActive()) {
            try {
                if (this.mStageCoordinator.getSplitContainerLayer() == null || !this.mStageCoordinator.getSplitContainerLayer().isValid()) {
                    transitionFinishCallback.onTransitionFinished(windowContainerTransaction);
                    return true;
                }
                SurfaceControl.Transaction transactionAcquire = this.mTransactionPool.acquire();
                transactionAcquire.setAlpha(this.mStageCoordinator.getSplitContainerLayer(), 1.0f).apply();
                this.mTransactionPool.release(transactionAcquire);
                return false;
            } catch (Exception e) {
                Slog.e(TAG, "hookRemoteHandlerOnTransitionFinished error, " + e);
            }
        }
        return false;
    }

    public void hookStartTransactionForOpeningActivityRecord(@NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction) {
        for (int i = 0; i < transitionInfo.getChanges().size(); i++) {
            TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(i);
            if (change.getMode() == 1 && change.getParent() == null) {
                LogUtil.debugD(TAG, "hookStartTransactionForOpeningActivityRecord for " + change.getLeash());
                transaction.setPosition(change.getLeash(), 0.0f, 0.0f);
            }
        }
    }

    public boolean inGestureAnimation() {
        return this.mInGestureAnimation;
    }

    public boolean inSwapAnimation() {
        return this.mPerformingSwapAnimation;
    }

    public boolean interceptStartTaskOrIntentToSplit(int i, PendingIntent pendingIntent, Intent intent, int i2, Bundle bundle) {
        if (!this.mMainStage.containsTask(i) && !this.mSideStage.containsTask(i)) {
            if (!this.mMainStage.isActive()) {
                return false;
            }
            boolean zNeedEnterMinimizedSplit = needEnterMinimizedSplit();
            this.mNeedEnterMinimizedSplit = false;
            if (!this.mMainStage.mHasChildren && !this.mSideStage.mHasChildren) {
                return false;
            }
            addOnStageHasChildrenChangeListener(new AnonymousClass8(zNeedEnterMinimizedSplit, pendingIntent));
        }
        return true;
    }

    public boolean isApplyDividerVisibilityDeferred() {
        return this.mApplyDividerVisibilityDefer.mDeferCount.get() > 0;
    }

    public boolean isCompactWindowWhenStartWithLegacyTransition(int i) {
        SparseArray<TaskAppearedInfo> tasks;
        if (SplitToggleHelper.getInstance().mHasLargeScreenFeature && (tasks = this.mTaskOrganizer.getTasks()) != null && tasks.size() != 0) {
            for (int size = tasks.size() - 1; size >= 0; size--) {
                TaskAppearedInfo taskAppearedInfoValueAt = tasks.valueAt(size);
                if (taskAppearedInfoValueAt != null && taskAppearedInfoValueAt.getTaskInfo().taskId == i && taskAppearedInfoValueAt.getTaskInfo().getWindowingMode() == 120) {
                    Log.d(TAG, "taskId:" + i + " is compact window when startWithLegacyTransition");
                    return true;
                }
            }
        }
        return false;
    }

    public boolean isCtsPackage(List<TransitionInfo.Change> list) {
        ActivityManager.RunningTaskInfo taskInfo;
        ComponentName componentName;
        for (TransitionInfo.Change change : list) {
            if (change != null && (taskInfo = change.getTaskInfo()) != null && (componentName = taskInfo.baseActivity) != null && this.mCtsPkgList.contains(componentName.getPackageName())) {
                LogUtil.d(TAG, "isCtsPackage main cn = " + taskInfo.baseActivity + ",taskId=" + taskInfo.taskId);
                return true;
            }
        }
        return false;
    }

    public boolean isEncryptAndNoPassApp(Intent intent, int i) {
        boolean accessControlEnabled;
        boolean z;
        try {
            accessControlEnabled = OPlusAccessControlManager.getInstance().getAccessControlEnabled("type_encrypt", i);
        } catch (Exception e) {
            PeopleBackupFollowUpJob$$ExternalSyntheticOutline0.m("queryPrivacyAppList ex", "com.oplus.splitscreen.SplitScreenDragUtils", e);
            accessControlEnabled = false;
        }
        String str = intent.getPackage();
        if (accessControlEnabled) {
            boolean zIsEncryptedPackage = OPlusAccessControlManager.getInstance().isEncryptedPackage(str, i);
            z = zIsEncryptedPackage ? !OPlusAccessControlManager.getInstance().isEncryptPass(str, i) : false;
            z = zIsEncryptedPackage;
        } else {
            z = false;
        }
        String str2 = TAG;
        StringBuilder sbM = AuthenticationResultModel$$ExternalSyntheticOutline0.m("isEncryptPassApp() isEncryptedPackage=", ",packName=", str, z, ",userId=");
        ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0.m(i, ",isEncryptAndNoPassApp=", ",isEnable=", sbM, z);
        ChildHelper$$ExternalSyntheticOutline0.m(str2, sbM, accessControlEnabled);
        return z;
    }

    public boolean isEnteringMinimized() {
        return this.mMinimizedSplitManager.isEnteringMinimized();
    }

    public boolean isEnteringMinimizedOrInMinimized() {
        MinimizedSplitManager minimizedSplitManager = this.mMinimizedSplitManager;
        if (minimizedSplitManager == null) {
            return false;
        }
        return minimizedSplitManager.isEnteringMinimized() || this.mMinimizedSplitManager.isMinimized();
    }

    public boolean isExiting() {
        return this.mExiting;
    }

    public boolean isIncludeTask(boolean z, int i) {
        return z ? this.mMainStage.getExtImpl().isIncludeTask(i) : this.mSideStage.getExtImpl().isIncludeTask(i);
    }

    public boolean isLandscape() {
        SplitLayout splitLayout = this.mSplitLayoutSupplier.get();
        if (splitLayout != null) {
            return splitLayout.isLeftRightSplit();
        }
        Log.e(TAG, "isLandscape fail, null SplitLayout");
        return false;
    }

    public boolean isMainStageActive() {
        StageTaskListener stageTaskListener = this.mMainStage;
        return stageTaskListener != null && stageTaskListener.isActive();
    }

    public boolean isMinimized() {
        MinimizedSplitManager minimizedSplitManager = this.mMinimizedSplitManager;
        if (minimizedSplitManager != null) {
            return minimizedSplitManager.isMinimized();
        }
        return false;
    }

    public boolean isSplitDecorManagerIdle(boolean z) {
        return false;
    }

    public boolean isTargetStartingWindowOnTop() {
        return this.mIsTargetStartingWindowOnTop;
    }

    public boolean isUpdateSurfaceBoundsDeferred() {
        return this.mUpdateSurfaceBoundsDefer.mDeferCount.get() > 0;
    }

    public void lockOrientation() {
        this.mMainExecutor.removeCallbacks(this.mResetOrientation);
        setSplitRequestedOrientation(14);
        LogUtil.debugD(TAG, "lockOrientation", true);
        this.mMainExecutor.executeDelayed(this.mResetOrientation, 1000L);
    }

    @Override // com.android.wm.shell.splitscreen.SplitStageDragPolicy.SplitDragHandler
    public void maintainSplitToZoomTaskState(int i, boolean z) {
        ReflectionHelper.OplusSplitScreenManager_maintainSplitToZoomTaskState(i, z);
    }

    public boolean moveToSplitScreen(int i, PendingIntent pendingIntent, Intent intent, Bundle bundle, int i2) {
        SplitLayout splitLayout = this.mSplitLayoutSupplier.get();
        if (splitLayout == null) {
            Log.e(TAG, "moveToSplitScreen fail, null SplitLayout");
            return false;
        }
        ActivityManager.RunningTaskInfo runningTaskInfo = this.mTaskOrganizer.getRunningTaskInfo(i);
        if (runningTaskInfo == null) {
            Log.e(TAG, "moveToSplitScreen fail, null mainTaskInfo");
            return false;
        }
        splitLayout.init();
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        this.mStageCoordinator.setSideStagePosition(i2, windowContainerTransaction);
        if (!this.mMainStage.isActive()) {
            this.mMainStage.activate(windowContainerTransaction, false);
        }
        ActivityManager.RunningTaskInfo splitRootTaskInfo = this.mStageCoordinator.getSplitRootTaskInfo();
        int i3 = 1;
        windowContainerTransaction.reorder(splitRootTaskInfo.token, true);
        windowContainerTransaction.setForceTranslucent(splitRootTaskInfo.token, false);
        this.mMainStage.addTask(runningTaskInfo, windowContainerTransaction);
        if (bundle == null) {
            bundle = new Bundle();
        }
        StageCoordinator stageCoordinator = this.mStageCoordinator;
        stageCoordinator.updateActivityOptions(bundle, stageCoordinator.getSideStagePosition());
        if (intent == null) {
            intent = new Intent();
        }
        intent.addFlags(OplusAnimationController.FLAG_CANCEL_FIXED_ROTATION);
        windowContainerTransaction.sendPendingIntent(pendingIntent, intent, bundle);
        this.mTaskOrganizer.applyTransaction(windowContainerTransaction);
        SyncTransactionQueue syncTransactionQueue = this.mSyncQueue;
        StageCoordinatorExt$$ExternalSyntheticLambda7 stageCoordinatorExt$$ExternalSyntheticLambda7 = new StageCoordinatorExt$$ExternalSyntheticLambda7(i3);
        stageCoordinatorExt$$ExternalSyntheticLambda7.f$0 = this;
        stageCoordinatorExt$$ExternalSyntheticLambda7.f$1 = splitLayout;
        VarHandle.storeStoreFence();
        syncTransactionQueue.runInSync(stageCoordinatorExt$$ExternalSyntheticLambda7);
        return true;
    }

    public boolean needEnterMinimizedSplit() {
        return this.mNeedEnterMinimizedSplit;
    }

    public boolean needEnterNormalSplitWithoutEnterTransition(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback) {
        LogUtil.debugD(TAG, "needEnterNormalSplitWithoutEnterTransition");
        if (transitionInfo.getType() == 1105 || TransitionUtil.isOpeningType(transitionInfo.getType())) {
            Method method = SplitScreenUtils.sSetDarkFilterMethod;
            ArrayList arrayList = new ArrayList();
            for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM >= 0; iM--) {
                TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
                if (change.getMode() == 6 && change.hasFlags(ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE)) {
                    arrayList.add(change.getTaskInfo());
                }
            }
            boolean z = false;
            boolean z2 = false;
            StageTaskListener stageTaskListener = null;
            StageTaskListener stageTaskListener2 = null;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                int i = ((ActivityManager.RunningTaskInfo) arrayList.get(size)).taskId;
                StageTaskListener targetStageById = getTargetStageById(((ActivityManager.RunningTaskInfo) arrayList.get(size)).taskId);
                if (targetStageById != null) {
                    z2 = true;
                    stageTaskListener2 = targetStageById;
                }
                if (this.mMainStage.containsTask(i)) {
                    stageTaskListener = this.mMainStage;
                } else if (this.mSideStage.containsTask(i)) {
                    stageTaskListener = this.mSideStage;
                }
                z = true;
            }
            if (z && z2 && stageTaskListener == stageTaskListener2) {
                transaction.apply();
                enterNormalSplit(false);
                this.mStageCoordinator.finishEnterSplitScreen(transaction2);
                transitionFinishCallback.onTransitionFinished(null);
                return true;
            }
        }
        return false;
    }

    public boolean needInterceptInMinimized(String str, String str2) {
        MinimizedSplitManager minimizedSplitManager = this.mMinimizedSplitManager;
        if (minimizedSplitManager != null) {
            return minimizedSplitManager.needInterceptInMinimized(str, str2);
        }
        return false;
    }

    public boolean needRestoreMinimizedState() {
        return this.mNeedRestoreMinimizedState;
    }

    public void notifyOnStageHasChildrenChange(boolean z) {
        ArrayList<OnStageHasChildrenChangeListener> arrayList = this.mOnStageHasChildrenChangeListeners;
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            OnStageHasChildrenChangeListener onStageHasChildrenChangeListener = arrayList.get(i);
            i++;
            onStageHasChildrenChangeListener.onStageHasChildrenChanged(z);
        }
    }

    @Override // com.android.wm.shell.splitscreen.SplitStageDragPolicy.SplitDragHandler
    public void notifySplitDragAnimationEnd(boolean z) {
        SplitScreenStateChangedDispatcher splitScreenStateChangedDispatcher = SplitScreenStateChangedDispatcher.getInstance();
        synchronized (splitScreenStateChangedDispatcher.mListenersLock) {
            for (int i = 0; i < splitScreenStateChangedDispatcher.mListeners.size(); i++) {
                try {
                    ((SplitScreenStateChangedDispatcher.SplitStatusListener) splitScreenStateChangedDispatcher.mListeners.get(i)).getClass();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // com.android.wm.shell.splitscreen.SplitStageDragPolicy.SplitDragHandler
    public void notifySplitDragAnimationStart(boolean z) {
        SplitScreenStateChangedDispatcher splitScreenStateChangedDispatcher = SplitScreenStateChangedDispatcher.getInstance();
        synchronized (splitScreenStateChangedDispatcher.mListenersLock) {
            for (int i = 0; i < splitScreenStateChangedDispatcher.mListeners.size(); i++) {
                try {
                    ((SplitScreenStateChangedDispatcher.SplitStatusListener) splitScreenStateChangedDispatcher.mListeners.get(i)).getClass();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void onAddSplitPair(int i, int i2) {
        if (this.mEnableFakeSplitMode) {
            try {
                ActivityManager.RunningTaskInfo runningTaskInfo = this.mTaskOrganizer.getRunningTaskInfo(i2);
                ActivityManager.RunningTaskInfo runningTaskInfo2 = this.mTaskOrganizer.getRunningTaskInfo(i);
                setFakeSplitMode(runningTaskInfo != null && runningTaskInfo2 != null && runningTaskInfo.userId == runningTaskInfo2.userId && "com.tencent.mm".equals(runningTaskInfo.topActivityInfo.packageName) && "com.tencent.mm".equals(runningTaskInfo2.topActivityInfo.packageName));
            } catch (Exception unused) {
            }
        }
    }

    public void onDisplayConfigurationChanged(int i, Configuration configuration) {
        refreshDividerView(configuration);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onDividerStartDrag() {
        /*
            r13 = this;
            com.android.wm.shell.splitscreen.StageTaskListener r0 = r13.mMainStage
            com.android.wm.shell.splitscreen.StageTaskListenerExt r0 = r0.getExtImpl()
            int r0 = r0.getTopChildTaskId()
            com.android.wm.shell.splitscreen.StageTaskListener r1 = r13.mSideStage
            com.android.wm.shell.splitscreen.StageTaskListenerExt r1 = r1.getExtImpl()
            int r1 = r1.getTopChildTaskId()
            com.oplus.splitscreen.SplitToggleHelper r2 = com.oplus.splitscreen.SplitToggleHelper.getInstance()
            r2.getClass()
            java.lang.String r2 = "SplitToggleHelper"
            r3 = 2
            r4 = 1
            r5 = 0
            r6 = 0
            android.app.ActivityTaskManager r7 = android.app.ActivityTaskManager.getInstance()     // Catch: java.lang.Exception -> L83
            if (r7 == 0) goto L83
            if (r0 <= 0) goto L83
            if (r1 <= 0) goto L83
            r8 = 5
            java.util.List r7 = r7.getTasks(r8, r5)     // Catch: java.lang.Exception -> L83
            if (r7 == 0) goto L77
            boolean r8 = r7.isEmpty()     // Catch: java.lang.Exception -> L83
            if (r8 == 0) goto L39
            goto L77
        L39:
            r9 = r5
            r8 = r6
        L3b:
            int r10 = r7.size()     // Catch: java.lang.Exception -> L84
            if (r9 >= r10) goto L84
            java.lang.Object r10 = r7.get(r9)     // Catch: java.lang.Exception -> L84
            android.app.ActivityManager$RunningTaskInfo r10 = (android.app.ActivityManager.RunningTaskInfo) r10     // Catch: java.lang.Exception -> L84
            if (r10 == 0) goto L74
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L84
            r11.<init>()     // Catch: java.lang.Exception -> L84
            java.lang.String r12 = "getCurrentLetterbox ["
            r11.append(r12)     // Catch: java.lang.Exception -> L84
            r11.append(r9)     // Catch: java.lang.Exception -> L84
            java.lang.String r12 = "]="
            r11.append(r12)     // Catch: java.lang.Exception -> L84
            r11.append(r10)     // Catch: java.lang.Exception -> L84
            java.lang.String r11 = r11.toString()     // Catch: java.lang.Exception -> L84
            com.oplus.splitscreen.util.LogUtil.debugD(r2, r11)     // Catch: java.lang.Exception -> L84
            int r11 = r10.taskId     // Catch: java.lang.Exception -> L84
            if (r0 != r11) goto L6e
            android.graphics.Rect r6 = com.oplus.compatui.ReflectionHelper.RunningTaskInfo_topActivityLetterboxInsets(r10)     // Catch: java.lang.Exception -> L84
            goto L74
        L6e:
            if (r1 != r11) goto L74
            android.graphics.Rect r8 = com.oplus.compatui.ReflectionHelper.RunningTaskInfo_topActivityLetterboxInsets(r10)     // Catch: java.lang.Exception -> L84
        L74:
            int r9 = r9 + 1
            goto L3b
        L77:
            java.lang.String r7 = "getCurrentLetterbox  list no valid"
            android.util.Slog.d(r2, r7)     // Catch: java.lang.Exception -> L83
            android.graphics.Rect[] r7 = new android.graphics.Rect[r3]     // Catch: java.lang.Exception -> L83
            r7[r5] = r6     // Catch: java.lang.Exception -> L83
            r7[r4] = r6     // Catch: java.lang.Exception -> L83
            goto Lb3
        L83:
            r8 = r6
        L84:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r9 = "getCurrentLetterbox   mainTaskId="
            r7.<init>(r9)
            r7.append(r0)
            java.lang.String r0 = ",mainLetter="
            r7.append(r0)
            r7.append(r6)
            java.lang.String r0 = ", taskInfo="
            r7.append(r0)
            r7.append(r1)
            java.lang.String r0 = ",sideLetter="
            r7.append(r0)
            r7.append(r8)
            java.lang.String r0 = r7.toString()
            com.oplus.splitscreen.util.LogUtil.debugD(r2, r0)
            android.graphics.Rect[] r7 = new android.graphics.Rect[r3]
            r7[r5] = r6
            r7[r4] = r8
        Lb3:
            int r0 = r7.length
            if (r0 != r3) goto Lcc
            r0 = r7[r5]
            r1 = r7[r4]
            com.android.wm.shell.splitscreen.StageTaskListener r2 = r13.mMainStage
            com.android.wm.shell.splitscreen.StageTaskListenerExt r2 = r2.getExtImpl()
            r2.onResizeStart(r0)
            com.android.wm.shell.splitscreen.StageTaskListener r13 = r13.mSideStage
            com.android.wm.shell.splitscreen.StageTaskListenerExt r13 = r13.getExtImpl()
            r13.onResizeStart(r1)
        Lcc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.splitscreen.StageCoordinatorExt.onDividerStartDrag():void");
    }

    public void onFoldedStateChanged(boolean z) {
        if (z) {
            this.mStageCoordinator.isSplitScreenVisible();
        }
        DividerMenu dividerMenu = this.mDividerMenu;
        if (dividerMenu != null) {
            dividerMenu.hideMenuIfNeed();
        }
        SplitControlBarMenu splitControlBarMenu = this.mControlBarMenu;
        if (splitControlBarMenu != null) {
            splitControlBarMenu.hidePopupInMainThread();
        }
        if (this.mStageCoordinator.isSplitScreenVisible()) {
            this.mFoldedStateChange = true;
        }
        MinimizedSplitManager minimizedSplitManager = this.mMinimizedSplitManager;
        if (minimizedSplitManager != null) {
            minimizedSplitManager.onFoldedStateChanged(z);
        }
    }

    public /* bridge */ /* synthetic */ void onInputMethodChanged(boolean z) {
    }

    public void onKeyguardVisibilityChanged(boolean z) {
        FullScreenCornerGuideTipManager.getsInstance().onKeyguardVisibilityChanged(this.mKeyguardShowing, z);
        this.mKeyguardShowing = z;
        String str = TAG;
        StringBuilder sbM = RowView$$ExternalSyntheticOutline0.m("onKeyguardVisibilityChanged KeyguardShowing=", " isScreenOn:", z);
        sbM.append(this.mPowerManager.isScreenOn());
        LogUtil.debugD(str, sbM.toString());
        resetGuide();
        if (!isMinimized() && this.mMainStage.isActive()) {
            boolean z2 = this.mSideStage.mHasChildren;
            boolean z3 = this.mMainStage.mHasChildren;
            if (z2 && z3) {
                updateDimLayerForImeWhenKeyguardVisibilityChanged(this.mKeyguardShowing);
            }
            boolean z4 = this.mSideStage.mVisible;
            boolean z5 = this.mMainStage.mVisible;
            if (z4 || z5 || !z) {
                return;
            }
            SplitScreenStateChangedDispatcher.getInstance().getClass();
            SplitScreenStateChangedDispatcher.notifySplitScreenModeChanged(0.0f, false);
        }
    }

    public void onPreRootTaskInfoChanged(ActivityManager.RunningTaskInfo runningTaskInfo) {
        Boolean bool = this.mIsUnfold;
        boolean z = !DisplayFoldObserver.getInstance().mDisplayFolded;
        Boolean bool2 = this.mIsUnfold;
        if (bool2 == null || bool2.booleanValue() != z) {
            this.mIsUnfold = Boolean.valueOf(z);
            onUnfoldStateChanged(bool);
        }
    }

    public void onRemoteAnimationCancelled(WindowContainerTransaction windowContainerTransaction) {
        setDividerRemoteAnimating(false);
        setSplitRequestedOrientation(-2);
        Log.d(TAG, " onRemoteAnimationCancelled mMainStage:" + this.mMainStage.getChildCount() + " mSideStage:" + this.mSideStage.getChildCount());
        int i = 1;
        if (this.mMainStage.getChildCount() == 0 || this.mSideStage.getChildCount() == 0) {
            setShouldUpdateRecents(true);
            return;
        }
        this.mSyncQueue.queue(windowContainerTransaction);
        SyncTransactionQueue syncTransactionQueue = this.mSyncQueue;
        StageCoordinatorExt$$ExternalSyntheticLambda8 stageCoordinatorExt$$ExternalSyntheticLambda8 = new StageCoordinatorExt$$ExternalSyntheticLambda8(i);
        stageCoordinatorExt$$ExternalSyntheticLambda8.f$0 = this;
        VarHandle.storeStoreFence();
        syncTransactionQueue.runInSync(stageCoordinatorExt$$ExternalSyntheticLambda8);
    }

    public void onRootTaskInfoChanged(ActivityManager.RunningTaskInfo runningTaskInfo, ActivityManager.RunningTaskInfo runningTaskInfo2) {
        DividerMenuPopupListWindow dividerMenuPopupListWindow;
        Configuration configuration = runningTaskInfo.configuration;
        int[] iArr = DividerUtils.HOME_AND_RECENTS;
        if (DividerUtils.isLargeScreen(configuration.smallestScreenWidthDp) != DividerUtils.isLargeScreen(runningTaskInfo2.configuration.smallestScreenWidthDp)) {
            if (this.mMainStage.isActive()) {
                this.mSyncQueue.runInSync(new StageCoordinatorExt$$ExternalSyntheticLambda0());
            } else if (this.mSplitLayoutSupplier.get() != null) {
                this.mSplitLayoutSupplier.get().resetDividerPosition();
            }
        }
        MinimizedSplitManager minimizedSplitManager = this.mMinimizedSplitManager;
        if (minimizedSplitManager != null) {
            minimizedSplitManager.onRootTaskInfoChanged(runningTaskInfo, runningTaskInfo2);
        }
        DividerMenu dividerMenu = this.mDividerMenu;
        if (dividerMenu != null && (dividerMenuPopupListWindow = dividerMenu.mDividerMenuPopup) != null && dividerMenuPopupListWindow.isShowing()) {
            dividerMenu.hideMenuIfNeed();
        }
        updateFakeSplitMode();
    }

    public void onRotateChanged(int i, int i2) {
        LogUtil.debugD(TAG, "onRotateChanged  fromRotation=" + i + ",toRotation=" + i2);
        MinimizedSplitManager minimizedSplitManager = this.mMinimizedSplitManager;
        if (minimizedSplitManager != null) {
            if ((i == 1 && i2 == 0) || ((i == 3 && i2 == 0) || ((i == 3 && i2 == 2) || (i == 1 && i2 == 2)))) {
                minimizedSplitManager.swapMiniPositionWhenTabletDevice();
            }
        }
    }

    public void onStageChildTaskStatusChanged(StageTaskListener stageTaskListener, int i, boolean z, boolean z2) {
        boolean z3 = stageTaskListener == this.mMainStage;
        if (z) {
            ActivityManager.RunningTaskInfo runningTaskInfoFindTaskInfo = findTaskInfo(z3, i);
            ActivityInfo activityInfo = runningTaskInfoFindTaskInfo != null ? runningTaskInfoFindTaskInfo.topActivityInfo : null;
            String str = activityInfo != null ? activityInfo.packageName : null;
            if (str != null) {
                StackDividerStatisticUtils.SplitScreenUsagesInfo splitScreenUsagesInfo = StackDividerStatisticUtils.sSplitScreenUsagesInfo;
                long jElapsedRealtime = SystemClock.elapsedRealtime() / 1000;
                if (z3) {
                    splitScreenUsagesInfo.setBottomAppUsagesStartTimeAndPkgName(jElapsedRealtime, str);
                } else {
                    splitScreenUsagesInfo.setUpAppUsageStartTimeAndPkgName(jElapsedRealtime, str);
                }
            }
        }
    }

    public void onStageHasChildrenChanged(StageTaskListener stageTaskListener, boolean z) {
        boolean z2 = stageTaskListener.mHasChildren;
        boolean z3 = stageTaskListener == this.mSideStage;
        String str = TAG;
        StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("onStageHasChildrenChanged() isDropToNormal=", " hasChildren=", ",isSideStage=", z, z2);
        sbM.append(z3);
        sbM.append(",mainStage(mHasChildren=");
        sbM.append(this.mMainStage.mHasChildren);
        sbM.append(" mVisible=");
        sbM.append(this.mMainStage.mVisible);
        sbM.append(",isActive=");
        sbM.append(this.mMainStage.isActive());
        sbM.append("),,mSideStage(mHasChildren=");
        sbM.append(this.mSideStage.mHasChildren);
        sbM.append(",mVisible=");
        sbM.append(this.mSideStage.mVisible);
        sbM.append(")");
        LogUtil.debugD(str, sbM.toString());
        boolean z4 = this.mMainStage.mHasChildren;
        if (z4 && this.mSideStage.mHasChildren) {
            LogUtil.debugD(str, "onStageHasChildrenChanged() enterNormalSplit return");
            if (this.mNeedEnterSplitScreen) {
                Log.w(str, "none transition for enter normal split when minimized");
            }
            this.mNeedEnterSplitScreen = false;
        } else if (!z4 && !this.mSideStage.mHasChildren) {
            if (isApplyDividerVisibilityDeferred()) {
                this.mApplyDividerVisibilityDefer.reset();
            }
            this.mNeedEnterSplitScreen = false;
        } else if (z4) {
            LogUtil.debugD(str, "onStageHasChildrenChanged() enterMinimizedSplit from mian return");
        } else if (z) {
            LogUtil.debugD(str, "onStageHasChildrenChanged() needEnterNormal so return");
        } else {
            int enterMinimizedType = SplitToggleHelper.getInstance().getEnterMinimizedType();
            if (enterMinimizedType != 1 || SplitToggleHelper.getInstance().mHasLargeScreenFeature) {
                LogUtil.debugD(str, "onStageHasChildrenChanged() enterMinimizedSplit from side return, for ".concat(DividerConstant.enterMinimizedTypeToString(enterMinimizedType)));
            } else {
                LogUtil.debugD(str, "onStageHasChildrenChanged() enterMinimizedSplit from side");
                enterMinimizedSplit(this.mStageCoordinator.getSideStagePosition());
            }
        }
        if (z2) {
            SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
            updateMinimalTaskOverlay(transaction);
            transaction.apply();
        }
        notifyOnStageHasChildrenChange(!z3);
    }

    public void onStageRootTaskAppeared() {
        if (this.mMainStage.mHasRootTask && this.mSideStage.mHasRootTask) {
            ReflectionHelper.OplusSplitScreenManager_notifySplitRootTaskId(this.mStageCoordinator.getSplitRootTaskInfo().taskId, this.mSideStage.mRootTaskInfo.taskId, this.mMainStage.mRootTaskInfo.taskId);
        }
    }

    public void onStageTaskInfoChanged(boolean z, ActivityManager.RunningTaskInfo runningTaskInfo, ActivityManager.RunningTaskInfo runningTaskInfo2) {
        this.mDividerOrientationController.onStageTaskInfoChanged(z, runningTaskInfo, runningTaskInfo2);
    }

    public void onStartTaskToSplit() {
        if (this.mMainStage.isActive()) {
            return;
        }
        setNeedEnterMinimizedSplit();
        SplitToggleHelper.getInstance().getStartType();
        int enterMinimizedType = SplitToggleHelper.getInstance().getEnterMinimizedType();
        MinimizedSplitManager minimizedSplitManager = this.mMinimizedSplitManager;
        if (minimizedSplitManager != null) {
            minimizedSplitManager.onStartTaskToSideStage();
        }
        int pendingEnterSplitTaskId = SplitToggleHelper.getInstance().getPendingEnterSplitTaskId();
        ActivityManager.RunningTaskInfo pendingEnterSplitTaskInfo = SplitToggleHelper.getInstance().getPendingEnterSplitTaskInfo();
        if (enterMinimizedType != 1 || SplitToggleHelper.getInstance().mHasLargeScreenFeature || pendingEnterSplitTaskId == 0 || pendingEnterSplitTaskInfo == null) {
            return;
        }
        SplitToggleHelper.getInstance().setPendingEnterSplitTaskInfo(null);
        if (isInExcludeStartingWindowPkgList(pendingEnterSplitTaskInfo)) {
            ReflectionHelper.OplusSplitScreenManager_hideTargetSplashScreen(pendingEnterSplitTaskId);
        }
    }

    public void onStartedGoingToSleep() {
        resetGuide();
    }

    public void onStartedWakingUp() {
        resetGuide();
    }

    @Override // com.android.wm.shell.ShellTaskOrganizerExt.StartingWindowStateChangeListener
    public void onStartingWindowAdding(StartingWindowInfo startingWindowInfo) {
        LogUtil.debugD(TAG, "onStartingWindowAdding, info=" + startingWindowInfo);
        if (isInExcludeStartingWindowPkgList(startingWindowInfo)) {
            int i = startingWindowInfo.taskInfo.taskId;
            this.mIsTargetStartingWindowOnTop = true;
            this.mTargetStartingWindowTaskId = i;
        }
    }

    @Override // com.android.wm.shell.ShellTaskOrganizerExt.StartingWindowStateChangeListener
    public void onStartingWindowRemoving(StartingWindowRemovalInfo startingWindowRemovalInfo) {
        LogUtil.debugD(TAG, "onStartingWindowRemoving, info=" + startingWindowRemovalInfo);
        if (this.mIsTargetStartingWindowOnTop && this.mTargetStartingWindowTaskId == startingWindowRemovalInfo.taskId) {
            this.mIsTargetStartingWindowOnTop = false;
            this.mTargetStartingWindowTaskId = -1;
        }
    }

    public void onTransitionAnimationComplete() {
        if (this.mExiting) {
            this.mMinimizedSplitManager.onTransitionAnimationComplete();
        }
    }

    public void onTransitionConsumed(@NonNull IBinder iBinder, boolean z, @Nullable SurfaceControl.Transaction transaction) {
        String str = TAG;
        LogUtil.debugD(str, "onTransitionConsumed, aborted=" + z);
        if (z && this.mSplitTransitions.isPendingEnter(iBinder)) {
            int enterMinimizedType = SplitToggleHelper.getInstance().getEnterMinimizedType();
            int i = this.mSplitTransitions.mPendingEnter.mExtraTransitType;
            if (enterMinimizedType != 5 && enterMinimizedType != 3 && enterMinimizedType != 1 && enterMinimizedType != 6) {
                Method method = SplitScreenUtils.sSetDarkFilterMethod;
                if (enterMinimizedType != 7 && enterMinimizedType != 8) {
                    return;
                }
            }
            Method method2 = SplitScreenUtils.sSetDarkFilterMethod;
            if (i == 1102 || i == 1103) {
                int i2 = i == 1103 ? 1 : 0;
                boolean z2 = this.mStageCoordinator.getSideStagePosition() == i2;
                LogUtil.debugD(str, "start enter minimizedSplit transition, enterMinimizedType = " + DividerConstant.enterMinimizedTypeToString(enterMinimizedType) + ", stagePosition = " + i2 + ", isSideStage = " + z2 + ", stageBounds = " + (z2 ? getSideStageBounds() : getMainStageBounds()));
                enterMinimizedSplit(i2);
            }
        }
    }

    public void onTransitionFinished(@NonNull IBinder iBinder, boolean z) {
        TransitionFinishCallback transitionFinishCallback = this.mTransitionFinishCallback;
        if (transitionFinishCallback != null) {
            transitionFinishCallback.onFinished(iBinder);
        }
    }

    public void onTransitionMerged(@NonNull IBinder iBinder, @NonNull IBinder iBinder2) {
        TransitionFinishCallback transitionFinishCallback = this.mTransitionFinishCallback;
        if (transitionFinishCallback != null) {
            transitionFinishCallback.update(iBinder, iBinder2);
        }
    }

    public void onTransitionReady(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2) {
    }

    public void onTransitionStarting(@NonNull IBinder iBinder) {
    }

    public /* bridge */ /* synthetic */ void onZoomWindowDied(String str) {
    }

    @Override // com.oplus.splitscreen.observer.OplusZoomStateObserver.ZoomWindowObserver
    public void onZoomWindowHide(OplusZoomWindowInfo oplusZoomWindowInfo) {
        int i;
        if (oplusZoomWindowInfo.lastExitMethod != 4 || (i = oplusZoomWindowInfo.extension.getInt(OplusZoomStateObserver.ZOOM_TOP_CHILD_TASK_ID, -1)) == -1) {
            return;
        }
        Optional<RecentTasksController> optional = this.mRecentTasks;
        StageCoordinatorExt$$ExternalSyntheticLambda9 stageCoordinatorExt$$ExternalSyntheticLambda9 = new StageCoordinatorExt$$ExternalSyntheticLambda9(2);
        stageCoordinatorExt$$ExternalSyntheticLambda9.f$0 = i;
        VarHandle.storeStoreFence();
        optional.ifPresent(stageCoordinatorExt$$ExternalSyntheticLambda9);
    }

    public /* bridge */ /* synthetic */ void onZoomWindowShow(OplusZoomWindowInfo oplusZoomWindowInfo) {
    }

    public void postDelayExitSplitScreen() {
        this.mMainExecutor.executeDelayed(this.mExitSplitForOneSideVisible, 400L);
    }

    public void preHandleRequest(TransitionRequestInfo transitionRequestInfo, ActivityManager.RunningTaskInfo runningTaskInfo, IBinder iBinder) {
        AppLockManager.getInstance().setSafeAppFinishIfneed(false);
        if (transitionRequestInfo == null || runningTaskInfo == null) {
            return;
        }
        this.mTransitionBinder = iBinder;
        boolean zIsOpeningType = TransitionUtil.isOpeningType(transitionRequestInfo.getType());
        boolean z = runningTaskInfo.getWindowingMode() == 1;
        boolean z2 = runningTaskInfo.parentTaskId == -1;
        if (zIsOpeningType && z && z2) {
            SplitToggleHelper.getInstance().setIsOpeningFullApp(runningTaskInfo.taskId);
        }
        if (TransitionUtil.isClosingType(transitionRequestInfo.getType())) {
            AppLockManager appLockManager = AppLockManager.getInstance();
            appLockManager.getClass();
            if ("com.oplus.safecenter".equals(runningTaskInfo.baseIntent.getPackage())) {
                appLockManager.setSafeAppFinishIfneed(true);
            }
        }
        if (transitionRequestInfo.getType() == 5) {
            LogUtil.debugD(TAG, "preHandleRequest, type = TRANSIT_RELAUNCH.");
            SplitToggleHelper.getInstance().setAppReLaunchRequest(true);
        }
    }

    public void preStartTasksFromRecents(SplitLayout splitLayout, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        int i = bundle.getInt(DividerOrientation.KEY_SET_FORCE_DIVIDER_ORIENTATION);
        if (i == 1 || i == 2) {
            if (DividerOrientation.isForceVerticalDivision() != (i == 2)) {
                DividerOrientation.toggleDividerOrientation();
                SurfaceControl.Transaction transactionAcquire = this.mTransactionPool.acquire();
                splitLayout.update(transactionAcquire, true);
                this.mMainStage.getExtImpl().onResized(getMainStageBounds(), transactionAcquire);
                this.mSideStage.getExtImpl().onResized(getSideStageBounds(), transactionAcquire);
                transactionAcquire.apply();
                this.mTransactionPool.release(transactionAcquire);
            }
        }
    }

    public void prepareEvictChildTasks(@SplitScreenConstants.SplitPosition int i, WindowContainerTransaction windowContainerTransaction) {
        if (this.mSideStage == null || this.mMainStage == null) {
            Log.w(TAG, "prepareEvictChildTasks mSideStage or mMainStage is null!");
        }
    }

    public void prepareExitSplitScreenUncheck(int i, @NonNull WindowContainerTransaction windowContainerTransaction) {
    }

    public void refreshDividerView(Configuration configuration) {
    }

    public void removeExitSplitScreenRunnable() {
        this.mMainExecutor.removeCallbacks(this.mExitSplitForOneSideVisible);
    }

    public void removeOnStageHasChildrenChangeListener(OnStageHasChildrenChangeListener onStageHasChildrenChangeListener) {
        ArrayList<OnStageHasChildrenChangeListener> arrayList = this.mOnStageHasChildrenChangeListeners;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(onStageHasChildrenChangeListener);
        if (this.mOnStageHasChildrenChangeListeners.size() == 0) {
            this.mOnStageHasChildrenChangeListeners = null;
        }
    }

    public void removePairIfNeeded(int i) {
        if (i == -1) {
            return;
        }
        int topChildTaskId = i == this.mStageCoordinator.getSideStagePosition() ? this.mSideStage.getExtImpl().getTopChildTaskId() : this.mMainStage.getExtImpl().getTopChildTaskId();
        if (topChildTaskId > 0) {
            Optional<RecentTasksController> optional = this.mRecentTasks;
            StageCoordinatorExt$$ExternalSyntheticLambda9 stageCoordinatorExt$$ExternalSyntheticLambda9 = new StageCoordinatorExt$$ExternalSyntheticLambda9(1);
            stageCoordinatorExt$$ExternalSyntheticLambda9.f$0 = topChildTaskId;
            VarHandle.storeStoreFence();
            optional.ifPresent(stageCoordinatorExt$$ExternalSyntheticLambda9);
        }
    }

    public void resetDividerVisibilityDefer() {
        if (isApplyDividerVisibilityDeferred()) {
            this.mApplyDividerVisibilityDefer.reset();
        }
    }

    @Override // com.android.wm.shell.splitscreen.SplitStageDragPolicy.SplitDragHandler
    public void resetDragState() {
        Slog.d(TAG, "resetDragState");
        this.mStageDragPolicy = null;
        setAnimationState(false);
    }

    public void resetEnterNormalType() {
        this.mMainExecutor.removeCallbacks(this.mResetEnterNormalType);
        updateEnterNormalType(-1);
    }

    public void resetIsEnteringMinimized() {
        this.mMainExecutor.removeCallbacks(this.mResetIsEnteringMinimized);
        SplitScreenStateChangedDispatcher.getInstance().getClass();
        SplitScreenStateChangedDispatcher.notifySplitScreenEnteringMinimized(false);
        LogUtil.debugD(TAG, "resetIsEnteringMinimized", true);
    }

    public void resetOrientation() {
        this.mMainExecutor.removeCallbacks(this.mResetOrientation);
        setSplitRequestedOrientation(-2);
        LogUtil.debugD(TAG, "resetOrientation", true);
    }

    public void resetStateOnDismissTransitionConsumed(int i) {
        SyncTransactionQueue syncTransactionQueue = this.mSyncQueue;
        int i2 = 0;
        StageCoordinatorExt$$ExternalSyntheticLambda8 stageCoordinatorExt$$ExternalSyntheticLambda8 = new StageCoordinatorExt$$ExternalSyntheticLambda8(i2);
        stageCoordinatorExt$$ExternalSyntheticLambda8.f$0 = this;
        VarHandle.storeStoreFence();
        syncTransactionQueue.runInSync(stageCoordinatorExt$$ExternalSyntheticLambda8);
        SplitToggleHelper.getInstance().setExitSplitType(-1);
        SplitToggleHelper.getInstance().setEnterNormalType(-1);
        Optional<RecentTasksController> optional = this.mRecentTasks;
        StageCoordinatorExt$$ExternalSyntheticLambda9 stageCoordinatorExt$$ExternalSyntheticLambda9 = new StageCoordinatorExt$$ExternalSyntheticLambda9(i2);
        stageCoordinatorExt$$ExternalSyntheticLambda9.f$0 = i;
        VarHandle.storeStoreFence();
        optional.ifPresent(stageCoordinatorExt$$ExternalSyntheticLambda9);
    }

    public void restoreMinimizedState(@NonNull SurfaceControl.Transaction transaction) {
        this.mMinimizedSplitManager.restoreMinimizedState(transaction);
    }

    public void restoreSideStageAlphaIfNeed(SurfaceControl.Transaction transaction) {
        this.mMinimizedSplitManager.restoreSideStageAlphaIfNeed(transaction);
    }

    @Override // com.android.wm.shell.splitscreen.SplitStageDragPolicy.SplitDragHandler
    public void runInSync(SyncTransactionQueue.TransactionRunnable transactionRunnable) {
        this.mSyncQueue.runInSync(transactionRunnable);
    }

    /* renamed from: runWithTransaction, reason: merged with bridge method [inline-methods] */
    public void lambda$runWithTransactionDelayed$16(SyncTransactionQueue.TransactionRunnable transactionRunnable) {
        if (transactionRunnable == null) {
            return;
        }
        SurfaceControl.Transaction transactionAcquire = this.mTransactionPool.acquire();
        transactionRunnable.runWithTransaction(transactionAcquire);
        transactionAcquire.apply();
        this.mTransactionPool.release(transactionAcquire);
    }

    public void runWithTransactionDelayed(SyncTransactionQueue.TransactionRunnable transactionRunnable, long j) {
        ShellExecutor shellExecutor = this.mMainExecutor;
        StageCoordinatorExt$$ExternalSyntheticLambda1 stageCoordinatorExt$$ExternalSyntheticLambda1 = new StageCoordinatorExt$$ExternalSyntheticLambda1(1);
        stageCoordinatorExt$$ExternalSyntheticLambda1.f$0 = this;
        stageCoordinatorExt$$ExternalSyntheticLambda1.f$1 = transactionRunnable;
        VarHandle.storeStoreFence();
        shellExecutor.executeDelayed(stageCoordinatorExt$$ExternalSyntheticLambda1, j);
    }

    @Override // com.android.wm.shell.splitscreen.SplitStageDragPolicy.SplitDragHandler
    public void setAnimationState(boolean z) {
        this.mInGestureAnimation = z;
    }

    public void setDividerRemoteAnimating(boolean z) {
        try {
            Field declaredField = sDividerRemoteAnimatingField;
            if (declaredField == null) {
                declaredField = this.mStageCoordinator.getClass().getDeclaredField("mIsDividerRemoteAnimating");
                declaredField.setAccessible(true);
                sDividerRemoteAnimatingField = declaredField;
            }
            declaredField.set(this.mStageCoordinator, Boolean.valueOf(z));
        } catch (Throwable unused) {
        }
    }

    @Override // com.android.wm.shell.splitscreen.SplitStageDragPolicy.SplitDragHandler
    public void setDividerShown(boolean z, SurfaceControl.Transaction transaction) {
        if (this.mDividerShown == z) {
            return;
        }
        this.mDividerShown = z;
        SurfaceControl dividerLeash = this.mSplitLayoutSupplier.get().getDividerLeash();
        if (dividerLeash == null) {
            return;
        }
        if (z) {
            transaction.setAlpha(dividerLeash, 1.0f);
        } else {
            transaction.setAlpha(dividerLeash, 0.0f);
        }
    }

    public void setDropAnimalStatus(boolean z) {
        MinimizedSplitManager minimizedSplitManager = this.mMinimizedSplitManager;
        if (minimizedSplitManager != null) {
            minimizedSplitManager.setDropAnimalStatus(z);
        }
    }

    public void setEnterNormalType(int i) {
        this.mMainExecutor.removeCallbacks(this.mResetEnterNormalType);
        updateEnterNormalType(i);
        this.mMainExecutor.executeDelayed(this.mResetEnterNormalType, 1000L);
    }

    public void setIsChangingFocusedTaskTransition() {
        this.mIsChangingFocusedTask = true;
    }

    public void setIsEnteringMinimized() {
        this.mMainExecutor.removeCallbacks(this.mResetIsEnteringMinimized);
        SplitScreenStateChangedDispatcher.getInstance().getClass();
        SplitScreenStateChangedDispatcher.notifySplitScreenEnteringMinimized(true);
        LogUtil.debugD(TAG, "setIsEnteringMinimized", true);
        this.mMainExecutor.executeDelayed(this.mResetIsEnteringMinimized, 600L);
    }

    public void setIsExiting(boolean z) {
        this.mExiting = z;
        SplitScreenStateChangedDispatcher splitScreenStateChangedDispatcher = SplitScreenStateChangedDispatcher.getInstance();
        boolean z2 = this.mExiting;
        splitScreenStateChangedDispatcher.getClass();
        LogUtil.debugD("SplitScreenStateChangedDispatcher", "notifySplitScreenExiting isExiting: " + z2);
        Bundle bundle = new Bundle();
        bundle.putBoolean("isSplitExiting", z2);
        SplitScreenStateChangedDispatcher.notifySplitScreenManager("splitScreenExiting", bundle, Boolean.FALSE);
    }

    public void setMinimizedStashLeashVisible(SurfaceControl.Transaction transaction, boolean z) {
        MinimizedSplitManager minimizedSplitManager = this.mMinimizedSplitManager;
        if (minimizedSplitManager != null) {
            minimizedSplitManager.setSplitStashLeashVisible(transaction, z);
        }
    }

    public void setNeedEnterMinimizedSplit() {
        this.mNeedEnterMinimizedSplit = true;
    }

    public void setNeedEnterSplitScreenNormal(boolean z) {
        this.mNeedEnterSplitScreen = z;
    }

    public void setNeedRestoreMinimizedState(boolean z) {
        this.mNeedRestoreMinimizedState = z;
    }

    public void setResizingSplits(boolean z) {
        DividerMenu dividerMenu;
        this.mDividerOrientationController.setResizingSplits(z);
        if (!z || (dividerMenu = this.mDividerMenu) == null) {
            return;
        }
        dividerMenu.hideMenuIfNeed();
    }

    public void setShouldUpdateRecents(boolean z) {
        try {
            Field declaredField = sShouldUpdateRecentsField;
            if (declaredField == null) {
                declaredField = this.mStageCoordinator.getClass().getDeclaredField("mShouldUpdateRecents");
                declaredField.setAccessible(true);
                sShouldUpdateRecentsField = declaredField;
            }
            declaredField.set(this.mStageCoordinator, Boolean.valueOf(z));
        } catch (Throwable unused) {
        }
    }

    public void setSplitRequestedOrientation(int i) {
        ReflectionHelper.OplusSplitScreenManager_setSplitRequestedOrientation(i);
    }

    public void setSplitTaskLayerHierarchy(int i, int i2) {
    }

    public void setSplitsVisible(boolean z) {
        LogUtil.debugD(TAG, "setSplitsVisible in EXT, visible=" + z, true);
        StageTaskListener stageTaskListener = this.mMainStage;
        StageTaskListener stageTaskListener2 = this.mSideStage;
        stageTaskListener2.mVisible = z;
        stageTaskListener.mVisible = z;
        stageTaskListener2.mHasChildren = z;
        stageTaskListener.mHasChildren = z;
    }

    @Override // com.android.wm.shell.splitscreen.SplitStageDragPolicy.SplitDragHandler
    public void setWallpaperVisible(boolean z) {
        ReflectionHelper.OplusSplitScreenManager_setWallpaperVisible(z);
    }

    public void showDividerMenu() {
        this.mDividerOrientationController.onDividerClicked();
        DividerMenu dividerMenu = this.mDividerMenu;
        if (dividerMenu != null) {
            LogUtil.debugD("DividerMenu", "showMenuIfNeed");
            DividerMenu.AnonymousClass1 anonymousClass1 = dividerMenu.mHandler;
            anonymousClass1.removeMessages(2);
            anonymousClass1.removeMessages(1);
            anonymousClass1.removeMessages(3);
            anonymousClass1.sendEmptyMessage(1);
            StackDividerStatisticUtils.getSplitScreenMenuOperationInfo().mOpenSplitMenu = 1;
        }
    }

    public void showTips() {
        if (this.mEnableSplitTips && this.mIsUnfold.booleanValue()) {
            StageTaskListener stageTaskListener = this.mMainStage;
            if (stageTaskListener.mHasChildren && stageTaskListener.mVisible && this.mSideStage.mHasChildren && !this.mFakeSplitMode) {
                this.mTipsManager.showTipsIfNeed(getMainStageBounds(), getSideStageBounds(), this.mMainStage.getTopVisibleChildTaskId(), this.mSideStage.getTopVisibleChildTaskId());
            }
        }
    }

    public void showTipsOnFoldedStateChange() {
        if (this.mFoldedStateChange) {
            showTips();
        }
        this.mFoldedStateChange = false;
    }

    public void startDimAnimationForDragSplitToZoom() {
        SplitStageDragPolicy splitStageDragPolicy = this.mStageDragPolicy;
        if (splitStageDragPolicy != null) {
            splitStageDragPolicy.startDimAnimationForDragSplitToZoom();
        }
    }

    public void startHome() {
        Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
        intent.setPackage("com.android.launcher");
        intent.addCategory("android.intent.category.HOME");
        intent.addFlags(268435456);
        this.mContext.startActivity(intent);
        LogUtil.debugD(TAG, "startHome", true);
    }

    public boolean startIntentInMinimize(PendingIntent pendingIntent, Intent intent, int i, Bundle bundle) throws PendingIntent.CanceledException {
        if (!isMinimized()) {
            return false;
        }
        try {
            pendingIntent.send(this.mContext, 0, intent, null, null, null, bundle);
            return true;
        } catch (Exception e) {
            Status$$ExternalSyntheticBUOutline0.m(e);
            return false;
        }
    }

    public boolean startIntentToFullScreen(PendingIntent pendingIntent, Intent intent, Bundle bundle, ActivityManager.RunningTaskInfo runningTaskInfo) {
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        windowContainerTransaction.reorder(runningTaskInfo.token, false);
        windowContainerTransaction.sendPendingIntent(pendingIntent, intent, bundle);
        this.mTaskOrganizer.applyTransaction(windowContainerTransaction);
        return true;
    }

    public void startPairIntent(Intent intent, Intent intent2, int i, int i2, int i3, Bundle bundle) {
        setMultiAppFlags(intent, i);
        setMultiAppFlags(intent2, i2);
        if (startPairIntentForSafeControlApp(intent, intent2, i, i2, i3, bundle)) {
            LogUtil.d(TAG, "startPairIntent startPairIntentForSafeControlApp return true");
            return;
        }
        PendingStartInfo pendingStartInfo = new PendingStartInfo();
        pendingStartInfo.enterSplitType = 11;
        pendingStartInfo.toType = 1;
        pendingStartInfo.sidePosition = i3;
        pendingStartInfo.mainIntent = intent;
        pendingStartInfo.sideIntent = intent2;
        pendingStartInfo.mainTaskId = -1;
        pendingStartInfo.sideTaskId = -1;
        pendingStartInfo.mainUser = i;
        pendingStartInfo.sideUser = i2;
        Bundle bundleCreateExtraBundle = AppLockManager.createExtraBundle(pendingStartInfo, null);
        Bundle bundle2 = ActivityOptions.makeBasic().toBundle();
        bundle2.putBundle("androidx.activity.extra", bundleCreateExtraBundle);
        if (adjustZoomOrMirageModeWhenPairIntent(intent, intent2, i, i2, bundle2)) {
            LogUtil.w(TAG, "startPairIntent intercept");
            return;
        }
        if (SplitToggleHelper.getInstance().getExitSplitType() == 5) {
            LogUtil.w(TAG, "startPairIntent intercept, it's exit split-screen from return home");
            return;
        }
        final SplitLayout splitLayout = this.mSplitLayoutSupplier.get();
        if (splitLayout == null) {
            LogUtil.w(TAG, "startPairIntent fail, null SplitLayout");
            return;
        }
        final RemoteAnimationAdapter remoteAnimationAdapter = ActivityOptions.fromBundle(bundle).getRemoteAnimationAdapter();
        if (remoteAnimationAdapter == null) {
            Log.e(TAG, "startPairIntent adapter is null!");
            return;
        }
        splitLayout.init();
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        final WindowContainerTransaction windowContainerTransaction2 = new WindowContainerTransaction();
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent.getPackage());
        arrayList.add(intent2.getPackage());
        this.mSideStage.getExtImpl().evictALLChildrenWithoutStartPkg(windowContainerTransaction2, arrayList);
        this.mMainStage.getExtImpl().evictALLChildrenWithoutStartPkg(windowContainerTransaction2, arrayList);
        IRemoteAnimationRunner.Stub stub = new IRemoteAnimationRunner.Stub() { // from class: com.android.wm.shell.splitscreen.StageCoordinatorExt.5
            private SurfaceControl mPairTaskAnimationLayer = null;
            private ArrayList<SurfaceControl> transitionLeashes = new ArrayList<>();

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.wm.shell.splitscreen.StageCoordinatorExt$5$1, reason: invalid class name */
            class AnonymousClass1 extends IRemoteAnimationFinishedCallback.Stub {
                final /* synthetic */ IRemoteAnimationFinishedCallback val$finishedCallback;

                public AnonymousClass1(IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
                    this.val$finishedCallback = iRemoteAnimationFinishedCallback;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public /* synthetic */ void lambda$onAnimationFinished$0() {
                    AnonymousClass5 anonymousClass5 = AnonymousClass5.this;
                    anonymousClass5.cleanUpTransitionLeash(anonymousClass5.transitionLeashes);
                }

                public void onAnimationFinished() {
                    StageCoordinatorExt.this.mSyncQueue.queue(windowContainerTransaction2);
                    cleanUpPairTaskAnimation();
                    this.val$finishedCallback.onAnimationFinished();
                    ShellExecutor shellExecutor = StageCoordinatorExt.this.mMainExecutor;
                    StageCoordinatorExt$6$$ExternalSyntheticLambda0 stageCoordinatorExt$6$$ExternalSyntheticLambda0 = new StageCoordinatorExt$6$$ExternalSyntheticLambda0(1);
                    stageCoordinatorExt$6$$ExternalSyntheticLambda0.f$0 = this;
                    VarHandle.storeStoreFence();
                    shellExecutor.executeDelayed(stageCoordinatorExt$6$$ExternalSyntheticLambda0, 100L);
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void cleanUpPairTaskAnimation() {
                SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
                StageCoordinatorExt stageCoordinatorExt = StageCoordinatorExt.this;
                stageCoordinatorExt.attachToDisplayArea(stageCoordinatorExt.mStageCoordinator.getSplitContainerLayer(), transaction);
                cleanUpPairTaskAnimationLayer(transaction);
                transaction.apply();
            }

            private void cleanUpPairTaskAnimationLayer(SurfaceControl.Transaction transaction) {
                SurfaceControl surfaceControl = this.mPairTaskAnimationLayer;
                if (surfaceControl != null) {
                    transaction.remove(surfaceControl);
                    this.mPairTaskAnimationLayer = null;
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void cleanUpTransitionLeash(ArrayList<SurfaceControl> arrayList2) {
                try {
                    SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
                    for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                        SurfaceControl surfaceControl = arrayList2.get(i4);
                        if (surfaceControl != null && surfaceControl.isValid()) {
                            transaction.remove(surfaceControl);
                        }
                    }
                    transaction.apply();
                    arrayList2.clear();
                } catch (Exception e) {
                    Slog.e(StageCoordinatorExt.TAG, "cleanUpTransitionLeash fail," + e);
                }
            }

            public void onAnimationCancelled() {
                StageCoordinatorExt.this.mSyncQueue.queue(windowContainerTransaction2);
                cleanUpPairTaskAnimation();
                try {
                    remoteAnimationAdapter.getRunner().onAnimationCancelled();
                } catch (RemoteException e) {
                    Log.e(StageCoordinatorExt.TAG, "Error starting remote animation", e);
                }
            }

            public void onAnimationStart(int i4, RemoteAnimationTarget[] remoteAnimationTargetArr, RemoteAnimationTarget[] remoteAnimationTargetArr2, RemoteAnimationTarget[] remoteAnimationTargetArr3, IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
                SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
                cleanUpPairTaskAnimationLayer(transaction);
                SurfaceControl surfaceControlBuild = new SurfaceControl.Builder(new SurfaceSession()).setContainerLayer().setName("PairTaskAnimationContainer").setHidden(false).setCallsite("StageCoordinatorExt#startPairIntent").build();
                this.mPairTaskAnimationLayer = surfaceControlBuild;
                transaction.setLayer(surfaceControlBuild, 30000);
                StageCoordinatorExt.this.attachToDisplayArea(this.mPairTaskAnimationLayer, transaction);
                transaction.setAlpha(this.mPairTaskAnimationLayer, 0.0f);
                if (StageCoordinatorExt.this.mStageCoordinator.getSplitContainerLayer() != null) {
                    transaction.reparent(StageCoordinatorExt.this.mStageCoordinator.getSplitContainerLayer(), this.mPairTaskAnimationLayer);
                }
                this.transitionLeashes.clear();
                for (RemoteAnimationTarget remoteAnimationTarget : remoteAnimationTargetArr) {
                    if (remoteAnimationTarget.mode != 1) {
                        this.transitionLeashes.add(remoteAnimationTarget.leash);
                        transaction.show(StageCoordinatorExt.this.mStageCoordinator.getSplitContainerLayer());
                        transaction.setAlpha(StageCoordinatorExt.this.mStageCoordinator.getSplitContainerLayer(), 1.0f);
                        StageTaskListener stageOfTask = StageCoordinatorExt.this.getStageOfTask(remoteAnimationTarget.taskInfo);
                        LogUtil.debugD(StageCoordinatorExt.TAG, "startPairIntent, taskId=" + remoteAnimationTarget.taskId + ", stage=" + stageOfTask);
                        if (stageOfTask != null) {
                            transaction.reparent(remoteAnimationTarget.leash, stageOfTask.mRootLeash);
                            transaction.setPosition(remoteAnimationTarget.leash, 0.0f, 0.0f);
                            transaction.show(stageOfTask.mRootLeash);
                            transaction.setAlpha(stageOfTask.mRootLeash, 1.0f);
                        }
                        transaction.setAlpha(remoteAnimationTarget.leash, 1.0f);
                    }
                }
                transaction.apply();
                transaction.close();
                ArrayList arrayList2 = new ArrayList();
                for (RemoteAnimationTarget remoteAnimationTarget2 : remoteAnimationTargetArr) {
                    if (remoteAnimationTarget2.mode != 0) {
                        arrayList2.add(remoteAnimationTarget2);
                    }
                }
                int[] iArr = DividerUtils.HOME_AND_RECENTS;
                Rect rect = new Rect();
                ActivityManager.RunningTaskInfo splitRootTaskInfo = StageCoordinatorExt.this.mStageCoordinator.getSplitRootTaskInfo();
                arrayList2.add(new RemoteAnimationTarget(splitRootTaskInfo.taskId, 0, this.mPairTaskAnimationLayer, false, (Rect) null, (Rect) null, Integer.MAX_VALUE, new Point(0, 0), rect, rect, splitRootTaskInfo.configuration.windowConfiguration, false, (SurfaceControl) null, (Rect) null, splitRootTaskInfo, false));
                try {
                    remoteAnimationAdapter.getRunner().onAnimationStart(i4, (RemoteAnimationTarget[]) arrayList2.toArray(new RemoteAnimationTarget[0]), remoteAnimationTargetArr2, remoteAnimationTargetArr3, new AnonymousClass1(iRemoteAnimationFinishedCallback));
                } catch (RemoteException e) {
                    Log.e(StageCoordinatorExt.TAG, "Error starting remote animation", e);
                }
            }
        };
        Bundle bundle3 = ActivityOptions.makeRemoteAnimation(new RemoteAnimationAdapter(stub, remoteAnimationAdapter.getDuration(), remoteAnimationAdapter.getStatusBarTransitionDelay())).toBundle();
        bundle3.putBundle("androidx.activity.extra", bundleCreateExtraBundle);
        this.mStageCoordinator.setSideStagePosition(i3, windowContainerTransaction);
        if (!this.mMainStage.isActive()) {
            this.mMainStage.activate(windowContainerTransaction, false);
        }
        ActivityManager.RunningTaskInfo splitRootTaskInfo = this.mStageCoordinator.getSplitRootTaskInfo();
        windowContainerTransaction.reorder(splitRootTaskInfo.token, true);
        windowContainerTransaction.setForceTranslucent(splitRootTaskInfo.token, false);
        windowContainerTransaction.sendPendingIntent(PendingIntent.getActivitiesAsUser(this.mContext, 0, new Intent[]{intent, intent2}, 1140850688, bundle3, UserHandle.of(bundle.getInt("startUserId"))), (Intent) null, (Bundle) null);
        this.mSplitTransitions.startEnterTransition(1, windowContainerTransaction, new RemoteTransition(SplitScreenUtils.toRemoteTransition(stub)), this.mStageCoordinator, 1004, false, i3);
        SplitToggleHelper.getInstance().setEnterNormalType(11);
    }

    public boolean startPairIntentForSafeControlApp(Intent intent, Intent intent2, int i, int i2, int i3, Bundle bundle) {
        boolean z;
        int i4;
        int i5 = 0;
        if (bundle == null) {
            return false;
        }
        if (!AppLockManager.getInstance().getStartFromSafeControl()) {
            LogUtil.d(TAG, "startPairIntentForSafeControlApp getStartFromSafeControl is false");
            return false;
        }
        SplitLayout splitLayout = this.mSplitLayoutSupplier.get();
        if (splitLayout == null) {
            LogUtil.w(TAG, "startPairIntent fail, null SplitLayout");
            return false;
        }
        splitLayout.init();
        int splitRatio = AppLockManager.getInstance().getSplitRatio();
        if (splitRatio != 0) {
            splitLayout.setDivideRatio(splitRatio);
        }
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        WindowContainerTransaction windowContainerTransaction2 = new WindowContainerTransaction();
        Bundle bundle2 = ActivityOptions.makeBasic().toBundle();
        Method method = SplitScreenUtils.sSetDarkFilterMethod;
        bundle2.putBoolean("SPLIT_SCREEN_TRANSITION_NONE", true);
        this.mStageCoordinator.setSideStagePosition(i3, windowContainerTransaction);
        if (!this.mMainStage.isActive()) {
            this.mMainStage.activate(windowContainerTransaction, false);
        }
        ActivityManager.RunningTaskInfo splitRootTaskInfo = this.mStageCoordinator.getSplitRootTaskInfo();
        windowContainerTransaction.reorder(splitRootTaskInfo.token, true);
        windowContainerTransaction.setForceTranslucent(splitRootTaskInfo.token, false);
        SplitToggleHelper.getInstance().setEnterNormalType(16);
        PendingStartInfo currentStartInfo = AppLockManager.getInstance().getCurrentStartInfo();
        int i6 = -1;
        if (currentStartInfo != null) {
            int i7 = currentStartInfo.mainTaskId;
            i4 = currentStartInfo.sideTaskId;
            if (i7 == -1 || i4 == -1) {
                i6 = i7;
                z = false;
            } else {
                i6 = i7;
                z = true;
            }
        } else {
            z = false;
            i4 = -1;
        }
        if (z) {
            Bundle bundle3 = new Bundle();
            Bundle bundle4 = new Bundle();
            ArrayList arrayList = new ArrayList();
            arrayList.clear();
            arrayList.add(Integer.valueOf(i6));
            arrayList.add(Integer.valueOf(i4));
            this.mSideStage.getExtImpl().evictAllChildren(windowContainerTransaction2, arrayList);
            this.mMainStage.getExtImpl().evictAllChildren(windowContainerTransaction2, arrayList);
            windowContainerTransaction.startTask(i6, bundle3);
            windowContainerTransaction.startTask(i4, bundle4);
        } else {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent.getPackage());
            arrayList2.add(intent2.getPackage());
            this.mSideStage.getExtImpl().evictALLChildrenWithoutStartPkg(windowContainerTransaction2, arrayList2);
            this.mMainStage.getExtImpl().evictALLChildrenWithoutStartPkg(windowContainerTransaction2, arrayList2);
            windowContainerTransaction.sendPendingIntent(PendingIntent.getActivitiesAsUser(this.mContext, 0, new Intent[]{intent, intent2}, 1140850688, bundle2, UserHandle.of(bundle.getInt("startUserId"))), (Intent) null, (Bundle) null);
        }
        this.mTaskOrganizer.applyTransaction(windowContainerTransaction);
        SyncTransactionQueue syncTransactionQueue = this.mSyncQueue;
        StageCoordinatorExt$$ExternalSyntheticLambda7 stageCoordinatorExt$$ExternalSyntheticLambda7 = new StageCoordinatorExt$$ExternalSyntheticLambda7(i5);
        stageCoordinatorExt$$ExternalSyntheticLambda7.f$0 = this;
        stageCoordinatorExt$$ExternalSyntheticLambda7.f$1 = splitLayout;
        VarHandle.storeStoreFence();
        syncTransactionQueue.runInSync(stageCoordinatorExt$$ExternalSyntheticLambda7);
        return true;
    }

    public void startSwapTask() {
        int iHeight;
        int iHeight2;
        SplitLayout splitLayout = this.mSplitLayoutSupplier.get();
        if (splitLayout == null) {
            return;
        }
        if (this.mPerformingSwapAnimation) {
            Slog.d(TAG, "already performing swapAnimation");
            return;
        }
        this.mPerformingSwapAnimation = true;
        Slog.d(TAG, "begin performing swapAnimation and mPerformingSwapAnimation is " + this.mPerformingSwapAnimation);
        Rect mainStageBounds = getMainStageBounds();
        Rect sideStageBounds = getSideStageBounds();
        int[] iArr = DividerUtils.HOME_AND_RECENTS;
        Rect rect = new Rect();
        Rect rect2 = new Rect();
        if (splitLayout.isLeftRightSplit()) {
            iHeight = rect.width();
            iHeight2 = rect2.width();
        } else {
            iHeight = rect.height();
            iHeight2 = rect2.height();
        }
        int i = iHeight - iHeight2;
        if (i > 0) {
            splitLayout.setDivideRatio(i);
        }
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        StageCoordinator stageCoordinator = this.mStageCoordinator;
        stageCoordinator.setSideStagePosition(com.android.wm.shell.common.split.SplitScreenUtils.reverseSplitPosition(stageCoordinator.getSideStagePosition()), windowContainerTransaction);
        this.mSyncQueue.queue(windowContainerTransaction);
        SyncTransactionQueue syncTransactionQueue = this.mSyncQueue;
        StageCoordinatorExt$$ExternalSyntheticLambda10 stageCoordinatorExt$$ExternalSyntheticLambda10 = new StageCoordinatorExt$$ExternalSyntheticLambda10();
        stageCoordinatorExt$$ExternalSyntheticLambda10.f$0 = this;
        stageCoordinatorExt$$ExternalSyntheticLambda10.f$1 = mainStageBounds;
        stageCoordinatorExt$$ExternalSyntheticLambda10.f$2 = sideStageBounds;
        VarHandle.storeStoreFence();
        syncTransactionQueue.runInSync(stageCoordinatorExt$$ExternalSyntheticLambda10);
        setShouldUpdateRecents(true);
    }

    @Override // com.android.wm.shell.splitscreen.SplitStageDragPolicy.SplitDragHandler
    public void swapSplitStages(StageTaskListener stageTaskListener, Rect rect, Rect rect2) {
        int swapSidePosition = getSwapSidePosition(stageTaskListener, rect2);
        int swapDividerPosition = getSwapDividerPosition(rect, rect2);
        String str = TAG;
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("replaceSplitStages sidePosition:", swapSidePosition, swapDividerPosition, " dividerPosition:", " motionStageStartBounds:");
        sbM.append(rect);
        sbM.append(" nonMotionStageStartBounds:");
        sbM.append(rect2);
        Slog.d(str, sbM.toString());
    }

    @Override // com.android.wm.shell.splitscreen.SplitStageDragPolicy.SplitDragHandler
    public void switchToZoom(StageTaskListener stageTaskListener, Rect rect, float f) {
        int topVisibleChildTaskId = stageTaskListener.getTopVisibleChildTaskId();
        SyncTransactionQueue syncTransactionQueue = this.mSyncQueue;
        StageCoordinatorExt$$ExternalSyntheticLambda17 stageCoordinatorExt$$ExternalSyntheticLambda17 = new StageCoordinatorExt$$ExternalSyntheticLambda17();
        stageCoordinatorExt$$ExternalSyntheticLambda17.f$0 = topVisibleChildTaskId;
        stageCoordinatorExt$$ExternalSyntheticLambda17.f$1 = rect;
        stageCoordinatorExt$$ExternalSyntheticLambda17.f$2 = f;
        VarHandle.storeStoreFence();
        syncTransactionQueue.runInSync(stageCoordinatorExt$$ExternalSyntheticLambda17);
    }

    public void updateDimLayerForImeWhenKeyguardVisibilityChanged(boolean z) {
        this.mStageCoordinator.getSideStagePosition();
        this.mSplitLayoutSupplier.get();
    }

    public void updateEnterNormalType(int i) {
        ReflectionHelper.OplusSplitScreenManager_updateEnterNormalType(i);
    }

    public void updateFoldDividerPositionIfNeed(ActivityManager.RunningTaskInfo runningTaskInfo, ActivityManager.RunningTaskInfo runningTaskInfo2) {
        if (MinimalTaskOverlay.isDeviceSupport() && this.mSplitLayoutSupplier.get() != null && this.mMainStage.isActive()) {
            StageTaskListener stageTaskListener = this.mMainStage;
            if (stageTaskListener.mHasChildren && this.mSideStage.mHasChildren) {
                if (!(stageTaskListener.isFocused() && this.mStageCoordinator.getMainStagePosition() == 0) && this.mSideStage.isFocused()) {
                    this.mStageCoordinator.getSideStagePosition();
                }
            }
        }
    }

    public void updateMinimalTaskOverlay(SurfaceControl.Transaction transaction) {
        if (MinimalTaskOverlay.isDeviceSupport() && this.mSplitLayoutSupplier.get() != null) {
            StageTaskListener enableMinimalOverlayStage = getEnableMinimalOverlayStage();
            if (enableMinimalOverlayStage != null && enableMinimalOverlayStage.getExtImpl().getTopChildTaskId() > 0) {
                if (enableMinimalOverlayStage == this.mMainStage) {
                    getMainStageBounds();
                } else {
                    getSideStageBounds();
                }
            }
            StageTaskListener stageTaskListener = this.mMainStage;
            if (stageTaskListener != enableMinimalOverlayStage) {
                stageTaskListener.getExtImpl().disableMinimalTaskOverlay(transaction);
            }
            StageTaskListener stageTaskListener2 = this.mSideStage;
            if (stageTaskListener2 != enableMinimalOverlayStage) {
                stageTaskListener2.getExtImpl().disableMinimalTaskOverlay(transaction);
            }
        }
    }

    public void updateMinimizedVisibleSize() {
        SplitLayout splitLayout = this.mSplitLayoutSupplier.get();
        if (splitLayout != null && this.mMinimizedSplitManager != null) {
            this.mMinimizedSplitManager.updateMinimizedVisibleSize(splitLayout.isLeftRightSplit());
            return;
        }
        Log.e(TAG, "updateMinimizedVisibleSize fail,splitLayout=" + splitLayout + ",mMinimizedSplitManager=" + this.mMinimizedSplitManager);
    }

    public void updateRecommendAppList(int i, int i2) {
        ShellTaskOrganizer shellTaskOrganizer;
        Object obj;
        Method method = SplitScreenUtils.sSetDarkFilterMethod;
        boolean z = !SplitToggleHelper.getInstance().mHasLargeScreenFeature ? false : SplitScreenUtils.mShouldUpdateRecommendAppLIst;
        Pair<String, String> pendingUpdateRecommendAppPair = SplitScreenUtils.getPendingUpdateRecommendAppPair();
        if ((z || pendingUpdateRecommendAppPair != null) && (shellTaskOrganizer = this.mTaskOrganizer) != null) {
            ActivityManager.RunningTaskInfo runningTaskInfo = shellTaskOrganizer.getRunningTaskInfo(i);
            ActivityManager.RunningTaskInfo runningTaskInfo2 = this.mTaskOrganizer.getRunningTaskInfo(i2);
            if (runningTaskInfo == null || runningTaskInfo2 == null) {
                return;
            }
            String packageName = runningTaskInfo.realActivity.getPackageName();
            String packageName2 = runningTaskInfo2.realActivity.getPackageName();
            if (pendingUpdateRecommendAppPair != null) {
                Object obj2 = pendingUpdateRecommendAppPair.second;
                if (!z) {
                    packageName = (String) obj2;
                    packageName2 = (String) pendingUpdateRecommendAppPair.first;
                    SplitScreenUtils.setPendingUpdateRecommendAppPair(null);
                } else if (obj2 != null && ((String) obj2).equals(packageName) && (obj = pendingUpdateRecommendAppPair.first) != null && ((String) obj).equals(packageName2)) {
                    SplitScreenUtils.setPendingUpdateRecommendAppPair(null);
                }
            }
            Slog.i(TAG, "add or update pkg pair to recommend app list, mainpkg = " + packageName + " sidePkg = " + packageName2);
            SplitScreenUtils.updateRecommendAppList(packageName, packageName2);
        }
    }

    public void updateSplitControlBarRegion(int i, int i2) {
        Rect rect = new Rect(this.mMainControlBarGlobalBounds);
        Rect rect2 = new Rect(this.mSideControlBarGlobalBounds);
        updateSplitStageControlBarRegion(i, i2, true);
        updateSplitStageControlBarRegion(i, i2, false);
        if (this.mControlBarMenu != null) {
            if (rect.equals(this.mMainControlBarGlobalBounds) && rect2.equals(this.mSideControlBarGlobalBounds)) {
                return;
            }
            this.mControlBarMenu.hidePopupInMainThread();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    class OplusZoomWindowObserver extends IOplusZoomWindowObserver.Stub {
        public /* synthetic */ OplusZoomWindowObserver(StageCoordinatorExt stageCoordinatorExt, int i) {
            this(stageCoordinatorExt);
        }

        @Override // com.oplus.zoomwindow.IOplusZoomWindowObserver
        public void onInputMethodChanged(boolean z) {
        }

        @Override // com.oplus.zoomwindow.IOplusZoomWindowObserver
        public void onZoomWindowDied(String str) {
        }

        public void onZoomWindowHide(OplusZoomWindowInfo oplusZoomWindowInfo) {
        }

        @Override // com.oplus.zoomwindow.IOplusZoomWindowObserver
        public void onZoomWindowShow(OplusZoomWindowInfo oplusZoomWindowInfo) {
        }

        private OplusZoomWindowObserver(StageCoordinatorExt stageCoordinatorExt) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    class ControlBarListenerImpl implements SplitControlBarManager.ControlBarListener {
        private boolean inValidTouchEvent;
        private boolean mHasDeferUpdateSurfaceBounds;

        private ControlBarListenerImpl() {
            this.inValidTouchEvent = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onSingleTapUp$0(boolean z, View view) {
            StageCoordinatorExt.this.onControlBarClicked(z, view);
        }

        @Override // com.android.wm.shell.splitscreen.SplitControlBarManager.ControlBarListener
        public void onControlBarLayoutChanged(Rect rect) {
            boolean z = StageCoordinatorExt.this.mMainControlBarListener == this;
            StageCoordinatorExt stageCoordinatorExt = StageCoordinatorExt.this;
            Rect rect2 = z ? stageCoordinatorExt.mMainControlBarGlobalBounds : stageCoordinatorExt.mSideControlBarGlobalBounds;
            Rect rectOffsetControlBarBoundsToGlobal = StageCoordinatorExt.this.offsetControlBarBoundsToGlobal(rect, z);
            if (rect2.equals(rectOffsetControlBarBoundsToGlobal)) {
                return;
            }
            rect2.set(rectOffsetControlBarBoundsToGlobal);
            ReflectionHelper.OplusSplitScreenManager_setSplitControlBarRegion(rectOffsetControlBarBoundsToGlobal, !z);
            if (StageCoordinatorExt.this.mControlBarMenu != null) {
                StageCoordinatorExt.this.mControlBarMenu.hidePopupInMainThread();
            }
        }

        @Override // com.android.wm.shell.splitscreen.SplitControlBarManager.ControlBarListener
        public void onSingleTapUp(View view) {
            if (view == null) {
                return;
            }
            boolean z = StageCoordinatorExt.this.mMainControlBarListener == this;
            StageCoordinatorExt stageCoordinatorExt = StageCoordinatorExt.this;
            if ((z ? stageCoordinatorExt.mMainStage : stageCoordinatorExt.mSideStage).isFocused()) {
                StageCoordinatorExt.this.onControlBarClicked(z, view);
                return;
            }
            Handler handler = new Handler();
            StageCoordinatorExt$ControlBarListenerImpl$$ExternalSyntheticLambda0 stageCoordinatorExt$ControlBarListenerImpl$$ExternalSyntheticLambda0 = new StageCoordinatorExt$ControlBarListenerImpl$$ExternalSyntheticLambda0();
            stageCoordinatorExt$ControlBarListenerImpl$$ExternalSyntheticLambda0.f$0 = this;
            stageCoordinatorExt$ControlBarListenerImpl$$ExternalSyntheticLambda0.f$1 = z;
            stageCoordinatorExt$ControlBarListenerImpl$$ExternalSyntheticLambda0.f$2 = view;
            VarHandle.storeStoreFence();
            handler.postDelayed(stageCoordinatorExt$ControlBarListenerImpl$$ExternalSyntheticLambda0, 200L);
        }

        @Override // com.android.wm.shell.splitscreen.SplitControlBarManager.ControlBarListener
        public void onTouchDown(SplitControlBarTouchState splitControlBarTouchState) {
            boolean z = StageCoordinatorExt.this.mMainControlBarListener == this;
            StageCoordinatorExt stageCoordinatorExt = StageCoordinatorExt.this;
            StageTaskListener stageTaskListener = z ? stageCoordinatorExt.mMainStage : stageCoordinatorExt.mSideStage;
            StageCoordinatorExt stageCoordinatorExt2 = StageCoordinatorExt.this;
            StageTaskListener stageTaskListener2 = z ? stageCoordinatorExt2.mSideStage : stageCoordinatorExt2.mMainStage;
            if (!stageTaskListener.isFocused()) {
                StageCoordinatorExt.this.deferUpdateSurfaceBounds();
                this.mHasDeferUpdateSurfaceBounds = true;
                try {
                    ActivityTaskManager.getService().setFocusedTask(stageTaskListener.getTopVisibleChildTaskId());
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            if (StageCoordinatorExt.this.mStageDragPolicy != null) {
                this.inValidTouchEvent = true;
                Slog.d(StageCoordinatorExt.TAG, "invalid touch down.");
                return;
            }
            StageCoordinatorExt stageCoordinatorExt3 = StageCoordinatorExt.this;
            Rect mainStageBounds = z ? stageCoordinatorExt3.getMainStageBounds() : stageCoordinatorExt3.getSideStageBounds();
            StageCoordinatorExt stageCoordinatorExt4 = StageCoordinatorExt.this;
            Rect sideStageBounds = z ? stageCoordinatorExt4.getSideStageBounds() : stageCoordinatorExt4.getMainStageBounds();
            if (DisplayFoldObserver.getInstance().mDisplayFolded && SplitToggleHelper.getInstance().mIsFoldDevice) {
                return;
            }
            Log.d(StageCoordinatorExt.TAG, "creat SplitStageDragPolicy, innerScreent");
            StageCoordinatorExt stageCoordinatorExt5 = StageCoordinatorExt.this;
            stageCoordinatorExt5.mStageDragPolicy = new SplitStageDragPolicy(stageCoordinatorExt5.mContext, stageTaskListener, stageTaskListener2, mainStageBounds, sideStageBounds, StageCoordinatorExt.this.mSplitLayoutSupplier, StageCoordinatorExt.this);
            StageCoordinatorExt.this.mStageDragPolicy.onDown(splitControlBarTouchState);
            this.inValidTouchEvent = false;
        }

        @Override // com.android.wm.shell.splitscreen.SplitControlBarManager.ControlBarListener
        public void onTouchMove(SplitControlBarTouchState splitControlBarTouchState) {
            if (this.inValidTouchEvent) {
                Slog.d(StageCoordinatorExt.TAG, "invalid touch event.");
                return;
            }
            boolean z = StageCoordinatorExt.this.mMainControlBarListener == this;
            if (StageCoordinatorExt.this.mStageDragPolicy == null || StageCoordinatorExt.this.mStageDragPolicy.isDimAnimating()) {
                return;
            }
            if (!z || StageCoordinatorExt.this.mStageDragPolicy.getMotionStage() == StageCoordinatorExt.this.mMainStage) {
                StageCoordinatorExt.this.mStageDragPolicy.onMove(splitControlBarTouchState);
            }
        }

        @Override // com.android.wm.shell.splitscreen.SplitControlBarManager.ControlBarListener
        public void onTouchUp(SplitControlBarTouchState splitControlBarTouchState) {
            Log.d(StageCoordinatorExt.TAG, "onTouchUp");
            if (this.inValidTouchEvent) {
                this.inValidTouchEvent = false;
                Slog.d(StageCoordinatorExt.TAG, "invalid touch up/cancel.");
                return;
            }
            if (this.mHasDeferUpdateSurfaceBounds) {
                StageCoordinatorExt.this.continueUpdateSurfaceBounds();
                this.mHasDeferUpdateSurfaceBounds = false;
            }
            if (StageCoordinatorExt.this.mStageDragPolicy == null || StageCoordinatorExt.this.mStageDragPolicy.isDimAnimating()) {
                return;
            }
            if (StageCoordinatorExt.this.mMainControlBarListener == this && StageCoordinatorExt.this.mStageDragPolicy.getMotionStage() != StageCoordinatorExt.this.mMainStage) {
                Log.d(StageCoordinatorExt.TAG, "not handle touch up");
            } else {
                Log.d(StageCoordinatorExt.TAG, "handle touch up");
                StageCoordinatorExt.this.mStageDragPolicy.onUp(splitControlBarTouchState);
            }
        }

        public /* synthetic */ ControlBarListenerImpl(StageCoordinatorExt stageCoordinatorExt, int i) {
            this();
        }
    }

    public void onTransitionFinished() {
        this.mSplitTransitions.onFinish(null);
    }

    @Override // com.android.wm.shell.splitscreen.SplitStageDragPolicy.SplitDragHandler
    public void attachToDisplayArea(SurfaceControl surfaceControl, SurfaceControl.Transaction transaction) {
        attachToDisplayArea(0, surfaceControl, transaction);
    }

    public void enterNormalSplit() {
        enterNormalSplit(true);
    }

    private boolean isInExcludeStartingWindowPkgList(StartingWindowInfo startingWindowInfo) {
        return isInExcludeStartingWindowPkgList(startingWindowInfo.taskInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Rect offsetControlBarBoundsToGlobal(Rect rect, boolean z) {
        return offsetControlBarBoundsToGlobal(rect, 0, 0, z);
    }

    private Rect offsetControlBarBoundsToGlobal(Rect rect, Rect rect2) {
        Rect rect3 = new Rect(rect);
        rect3.offset(rect2.left, rect2.top);
        return rect3;
    }

    public void startIntentAndTaskWithSlideAnim(ActivityManager.RunningTaskInfo runningTaskInfo, HardwareBuffer hardwareBuffer, int i, boolean z, int i2, PendingIntent pendingIntent, Intent intent, Bundle bundle, int i3) {
        if (hardwareBuffer == null) {
            return;
        }
        startIntentAndTaskWithSlideAnim(runningTaskInfo, new ScreenCaptureInternal.ScreenshotHardwareBuffer(hardwareBuffer, ColorSpace.get(ColorSpace.Named.values()[i]), z, false), i2, pendingIntent, intent, bundle, i3);
    }

    private boolean exitSplitScreenWithSlideAnim(int i) {
        StageTaskListener stageTaskListener;
        if (!this.mMainStage.isActive() || this.mTaskOrganizer.getRunningTaskInfo(i) == null || this.mTaskOrganizer.peekTaskLeash(i) == null) {
            return false;
        }
        if (this.mMainStage.containsTask(i)) {
            stageTaskListener = this.mMainStage;
        } else {
            stageTaskListener = this.mSideStage.containsTask(i) ? this.mSideStage : null;
        }
        StageTaskListener stageTaskListener2 = this.mMainStage;
        if (stageTaskListener == stageTaskListener2) {
            stageTaskListener2 = this.mSideStage;
        }
        return this.mTaskOrganizer.peekTaskLeash(stageTaskListener2.getTopVisibleChildTaskId()) != null;
    }
}
