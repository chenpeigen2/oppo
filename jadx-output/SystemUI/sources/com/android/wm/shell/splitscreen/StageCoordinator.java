package com.android.wm.shell.splitscreen;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.NonNull;
import android.annotation.Nullable;
import android.app.ActivityManager;
import android.app.ActivityOptions;
import android.app.IActivityTaskManager;
import android.app.PendingIntent;
import android.app.TaskInfo;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.LauncherApps;
import android.content.pm.ShortcutInfo;
import android.content.res.Resources;
import android.graphics.Rect;
import android.hardware.devicestate.DeviceStateManager;
import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import android.os.Bundle;
import android.os.Debug;
import android.os.Handler;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.UserHandle;
import android.util.ArrayMap;
import android.util.ArraySet;
import android.util.IntArray;
import android.util.Log;
import android.util.Slog;
import android.util.SparseIntArray;
import android.view.Choreographer;
import android.view.IRemoteAnimationFinishedCallback;
import android.view.IRemoteAnimationRunner;
import android.view.RemoteAnimationAdapter;
import android.view.RemoteAnimationTarget;
import android.view.RoundedCorner;
import android.view.SurfaceControl;
import android.widget.Toast;
import android.window.DesktopExperienceFlags;
import android.window.DisplayAreaInfo;
import android.window.RemoteTransition;
import android.window.TaskAppearedInfo;
import android.window.TaskCreationParams;
import android.window.TaskPropertiesRequest;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.compose.runtime.composer.gapbuffer.changelist.ChangeList$$ExternalSyntheticOutline0;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.logging.InstanceId;
import com.android.internal.policy.FoldLockSettingsObserver;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.launcher3.icons.IconProvider;
import com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0;
import com.android.wm.shell.R;
import com.android.wm.shell.RootDisplayAreaOrganizer;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.back.BackAnimationController$$ExternalSyntheticOutline0;
import com.android.wm.shell.bubbles.BubbleController;
import com.android.wm.shell.common.ComponentUtils;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayImeController;
import com.android.wm.shell.common.DisplayInsetsController;
import com.android.wm.shell.common.LaunchAdjacentController;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.common.TouchInterceptLayer;
import com.android.wm.shell.common.pip.PipBoundsAlgorithm$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.split.OffscreenTouchZone;
import com.android.wm.shell.common.split.SplitDecorManager;
import com.android.wm.shell.common.split.SplitLayout;
import com.android.wm.shell.common.split.SplitScreenUtils;
import com.android.wm.shell.common.split.SplitState;
import com.android.wm.shell.common.split.SplitTransitionUtils;
import com.android.wm.shell.common.split.SplitWindowManager;
import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import com.android.wm.shell.packageupdate.PackageUpdateController;
import com.android.wm.shell.pip.PipTaskOrganizer$$ExternalSyntheticLambda1;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.recents.RecentTasksController;
import com.android.wm.shell.shared.TransactionPool;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.shared.split.SplitBounds;
import com.android.wm.shell.shared.split.SplitScreenConstants;
import com.android.wm.shell.splitscreen.SplitScreen;
import com.android.wm.shell.splitscreen.SplitScreenTransitions;
import com.android.wm.shell.transition.DefaultMixedHandler;
import com.android.wm.shell.transition.MixedTransitionHelper;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.WindowDecorViewModel;
import com.google.android.msdl.domain.MSDLPlayer;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import java.util.function.Predicate;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class StageCoordinator extends StageCoordinatorAbstract {
    private static final int DISABLE_LAUNCH_ADJACENT_AFTER_ENTER_TIMEOUT_MS = 1000;
    private static final String TAG = "StageCoordinator";
    private final IActivityTaskManager mActivityTaskManager;
    private boolean mBreakOnNextWake;
    private final Optional<BubbleController> mBubbleController;
    private final Context mContext;
    private final DesktopState mDesktopState;
    private final Optional<DesktopTasksController> mDesktopTasksController;
    private final Optional<DesktopUserRepositories> mDesktopUserRepositories;
    private final DisplayController mDisplayController;
    private int mDisplayId;
    private final DisplayImeController mDisplayImeController;
    private final DisplayInsetsController mDisplayInsetsController;
    private ValueAnimator mDividerFadeInAnimator;
    private boolean mDividerVisible;
    private boolean mExitSplitScreenOnHide;
    private StageCoordinatorExt mExtImpl;
    private final FoldLockSettingsObserver mFoldLockSettingsObserver;
    private boolean mIsDividerRemoteAnimating;
    private boolean mIsDropEnteringSplitInvisible;
    private boolean mIsDropEnteringSplitVisible;
    private boolean mIsExiting;
    private boolean mIsRootTranslucent;
    private boolean mKeyguardActive;

    @SplitScreen.StageType
    private int mLastActiveStage;
    private final LaunchAdjacentController mLaunchAdjacentController;
    private final SplitscreenEventLogger mLogger;
    private final MSDLPlayer mMSDLPlayer;
    private final ShellExecutor mMainExecutor;
    private final Handler mMainHandler;
    private StageTaskListener mMainStage;
    private DefaultMixedHandler mMixedHandler;
    private final Optional<PackageUpdateController> mPackageUpdateController;
    private final SplitWindowManager.ParentContainerCallbacks mParentContainerCallbacks;
    private final Runnable mReEnableLaunchAdjacentOnRoot;
    private final Optional<RecentTasksController> mRecentTasks;
    private final RootDisplayAreaOrganizer mRootDisplayAreaOrganizer;
    private final RootTaskDisplayAreaOrganizer mRootTDAOrganizer;
    private SurfaceControl mRootTaskLeash;
    private WindowContainerToken mRootTaskToken;
    private boolean mShowDecorImmediately;
    private StageTaskListener mSideStage;
    private boolean mSkipEvictingMainStageChildren;
    private SplitScreen.SplitInvocationListener mSplitInvocationListener;
    private Executor mSplitInvocationListenerExecutor;
    private SplitLayout mSplitLayout;
    private SplitRequest mSplitRequest;

    @VisibleForTesting
    ActivityManager.RunningTaskInfo mSplitRootTaskInfo;
    private final SplitState mSplitState;
    private final SplitTransitionModifier mSplitTransitionModifier;
    private SplitScreenTransitions mSplitTransitions;
    private final Toast mSplitUnsupportedToast;
    private StageOrderOperator mStageOrderOperator;
    private final SplitStatusBarHider mStatusBarHider;
    private final SyncTransactionQueue mSyncQueue;
    private final ShellTaskOrganizer mTaskOrganizer;
    private final TransactionPool mTransactionPool;
    private final Transitions mTransitions;
    private final Optional<WindowDecorViewModel> mWindowDecorViewModel;

    @SplitScreenConstants.SplitPosition
    private int mSideStagePosition = 1;
    private final List<SplitScreen.SplitScreenListener> mListeners = new ArrayList();
    private final Set<SplitScreen.SplitSelectListener> mSelectListeners = new HashSet();
    private final ArrayList<Integer> mPausingTasks = new ArrayList<>();
    private final Rect mTempRect1 = new Rect();
    private final Rect mTempRect2 = new Rect();
    private boolean mShouldUpdateRecents = true;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.splitscreen.StageCoordinator$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass1 implements SplitWindowManager.ParentContainerCallbacks {
        public AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onLeashReady$0(SurfaceControl.Transaction transaction) {
            StageCoordinator.this.lambda$setDividerVisibility$35(transaction);
        }

        @Override // com.android.wm.shell.common.split.SplitWindowManager.ParentContainerCallbacks
        public void attachToParentSurface(SurfaceControl.Builder builder) {
            builder.setParent(StageCoordinator.this.mRootTaskLeash);
        }

        @Override // com.android.wm.shell.common.split.SplitWindowManager.ParentContainerCallbacks
        public void inflateOnStageRoot(OffscreenTouchZone offscreenTouchZone) {
            SurfaceControl surfaceControl = StageCoordinator.this.getTopLeftStage().mRootLeash;
            SurfaceControl surfaceControl2 = StageCoordinator.this.getBottomRightStage().mRootLeash;
            Context context = StageCoordinator.this.mContext;
            if (!offscreenTouchZone.isTopLeft()) {
                surfaceControl = surfaceControl2;
            }
            offscreenTouchZone.inflate(context, surfaceControl, StageCoordinator.this.mSplitRootTaskInfo);
        }

        @Override // com.android.wm.shell.common.split.SplitWindowManager.ParentContainerCallbacks
        public void onLeashReady(SurfaceControl surfaceControl) {
            if (StageCoordinator.this.mDividerVisible) {
                SyncTransactionQueue syncTransactionQueue = StageCoordinator.this.mSyncQueue;
                StageCoordinator$$ExternalSyntheticLambda8 stageCoordinator$$ExternalSyntheticLambda8 = new StageCoordinator$$ExternalSyntheticLambda8(3);
                stageCoordinator$$ExternalSyntheticLambda8.f$0 = this;
                VarHandle.storeStoreFence();
                syncTransactionQueue.runInSync(stageCoordinator$$ExternalSyntheticLambda8);
            }
        }

        @Override // com.android.wm.shell.common.split.SplitWindowManager.ParentContainerCallbacks
        public void onSplitLayoutAnimating(boolean z) {
            StageCoordinator.this.notifySplitAnimationStatus(z);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.splitscreen.StageCoordinator$2, reason: invalid class name */
    /* loaded from: classes7.dex */
    class AnonymousClass2 extends IRemoteAnimationRunner.Stub {
        final /* synthetic */ boolean val$isEnteringSplit;
        final /* synthetic */ int val$position;

        public AnonymousClass2(boolean z, int i) {
            this.val$isEnteringSplit = z;
            this.val$position = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onAnimationCancelled$1() {
            StageCoordinator stageCoordinator = StageCoordinator.this;
            int childCount = stageCoordinator.mSideStage.getChildCount();
            StageCoordinator stageCoordinator2 = StageCoordinator.this;
            stageCoordinator.exitSplitScreen(childCount == 0 ? stageCoordinator2.mMainStage : stageCoordinator2.mSideStage, 0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onAnimationStart$0() {
            StageCoordinator.this.exitSplitScreen(null, 0);
        }

        public void onAnimationCancelled() {
            if (this.val$isEnteringSplit) {
                ShellExecutor shellExecutor = StageCoordinator.this.mMainExecutor;
                StageCoordinator$2$$ExternalSyntheticLambda0 stageCoordinator$2$$ExternalSyntheticLambda0 = new StageCoordinator$2$$ExternalSyntheticLambda0(0);
                stageCoordinator$2$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                shellExecutor.execute(stageCoordinator$2$$ExternalSyntheticLambda0);
            }
        }

        public void onAnimationStart(int i, RemoteAnimationTarget[] remoteAnimationTargetArr, RemoteAnimationTarget[] remoteAnimationTargetArr2, RemoteAnimationTarget[] remoteAnimationTargetArr3, IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
            if (this.val$isEnteringSplit && StageCoordinator.this.mSideStage.getChildCount() == 0) {
                ShellExecutor shellExecutor = StageCoordinator.this.mMainExecutor;
                StageCoordinator$2$$ExternalSyntheticLambda0 stageCoordinator$2$$ExternalSyntheticLambda0 = new StageCoordinator$2$$ExternalSyntheticLambda0(1);
                stageCoordinator$2$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                shellExecutor.execute(stageCoordinator$2$$ExternalSyntheticLambda0);
                Log.w(StageCoordinator.TAG, SplitScreenUtils.splitFailureMessage("startShortcut", "side stage was not populated"));
                StageCoordinator.this.handleUnsupportedSplitStart();
            }
            if (iRemoteAnimationFinishedCallback != null) {
                try {
                    iRemoteAnimationFinishedCallback.onAnimationFinished();
                } catch (RemoteException e) {
                    Slog.e(StageCoordinator.TAG, "Error finishing legacy transition: ", e);
                }
            }
            if (this.val$isEnteringSplit || remoteAnimationTargetArr == null) {
                return;
            }
            WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
            StageCoordinator.this.prepareEvictNonOpeningChildTasks(this.val$position, remoteAnimationTargetArr, windowContainerTransaction);
            StageCoordinator.this.mSyncQueue.queue(windowContainerTransaction);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    class StageChangeRecord {
        boolean mContainShowFullscreenChange = false;
        private final ArrayMap<StageTaskListener, StageChange> mChanges = new ArrayMap<>();

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        class StageChange {
            final IntArray mAddedTaskId = new IntArray();
            final IntArray mRemovedTaskId = new IntArray();
            final StageTaskListener mStageTaskListener;

            public StageChange(StageTaskListener stageTaskListener) {
                this.mStageTaskListener = stageTaskListener;
            }

            public boolean shouldDismissStage() {
                StageTaskListener stageTaskListener;
                if (this.mAddedTaskId.size() <= 0 && this.mRemovedTaskId.size() != 0) {
                    int size = this.mRemovedTaskId.size() - 1;
                    int i = 0;
                    while (true) {
                        stageTaskListener = this.mStageTaskListener;
                        if (size < 0) {
                            break;
                        }
                        if (stageTaskListener.containsTask(this.mRemovedTaskId.get(size))) {
                            i++;
                        }
                        size--;
                    }
                    if (i == stageTaskListener.getChildCount()) {
                        return true;
                    }
                }
                return false;
            }
        }

        public void addRecord(StageTaskListener stageTaskListener, boolean z, int i) {
            StageChange stageChange;
            if (this.mChanges.containsKey(stageTaskListener)) {
                stageChange = this.mChanges.get(stageTaskListener);
            } else {
                stageChange = new StageChange(stageTaskListener);
                this.mChanges.put(stageTaskListener, stageChange);
            }
            if (z) {
                stageChange.mAddedTaskId.add(i);
            } else {
                stageChange.mRemovedTaskId.add(i);
            }
        }

        public ArraySet<StageTaskListener> getShouldDismissedStage() {
            ArraySet<StageTaskListener> arraySet = new ArraySet<>();
            for (int size = this.mChanges.size() - 1; size >= 0; size--) {
                StageChange stageChangeValueAt = this.mChanges.valueAt(size);
                if (stageChangeValueAt.shouldDismissStage()) {
                    arraySet.add(stageChangeValueAt.mStageTaskListener);
                }
            }
            return arraySet;
        }
    }

    public StageCoordinator(Context context, int i, SyncTransactionQueue syncTransactionQueue, ShellTaskOrganizer shellTaskOrganizer, DisplayController displayController, DisplayImeController displayImeController, DisplayInsetsController displayInsetsController, Transitions transitions, TransactionPool transactionPool, IconProvider iconProvider, ShellExecutor shellExecutor, Handler handler, Optional<RecentTasksController> optional, LaunchAdjacentController launchAdjacentController, Optional<WindowDecorViewModel> optional2, SplitState splitState, Optional<DesktopTasksController> optional3, Optional<DesktopUserRepositories> optional4, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, RootDisplayAreaOrganizer rootDisplayAreaOrganizer, DesktopState desktopState, IActivityTaskManager iActivityTaskManager, MSDLPlayer mSDLPlayer, Optional<BubbleController> optional5, Optional<PackageUpdateController> optional6) {
        StageCoordinator$$ExternalSyntheticLambda3 stageCoordinator$$ExternalSyntheticLambda3 = new StageCoordinator$$ExternalSyntheticLambda3(0);
        stageCoordinator$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        this.mReEnableLaunchAdjacentOnRoot = stageCoordinator$$ExternalSyntheticLambda3;
        this.mParentContainerCallbacks = new AnonymousClass1();
        this.mContext = context;
        this.mDisplayId = i;
        this.mSyncQueue = syncTransactionQueue;
        this.mTaskOrganizer = shellTaskOrganizer;
        this.mRootDisplayAreaOrganizer = rootDisplayAreaOrganizer;
        this.mLogger = new SplitscreenEventLogger();
        this.mMainExecutor = shellExecutor;
        this.mMainHandler = handler;
        this.mRecentTasks = optional;
        this.mLaunchAdjacentController = launchAdjacentController;
        this.mWindowDecorViewModel = optional2;
        this.mSplitState = splitState;
        this.mDesktopTasksController = optional3;
        this.mDesktopUserRepositories = optional4;
        this.mRootTDAOrganizer = rootTaskDisplayAreaOrganizer;
        this.mDesktopState = desktopState;
        this.mMSDLPlayer = mSDLPlayer;
        this.mBubbleController = optional5;
        this.mPackageUpdateController = optional6;
        TaskAppearedInfo taskAppearedInfoCreateTask = shellTaskOrganizer.createTask(new TaskCreationParams.Builder().setName("SplitRoot").setDisplayId(i).setWindowingMode(1).setTaskPropertiesRequest(new TaskPropertiesRequest().setForceOpaque(true)).build(), this);
        this.mRootTaskToken = taskAppearedInfoCreateTask != null ? taskAppearedInfoCreateTask.getTaskInfo().getToken() : null;
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 1564738155237815538L, 0L, null);
        }
        this.mMainStage = new StageTaskListener(context, shellTaskOrganizer, this.mDisplayId, this, syncTransactionQueue, iconProvider, optional2, 0, optional5);
        this.mSideStage = new StageTaskListener(context, shellTaskOrganizer, this.mDisplayId, this, syncTransactionQueue, iconProvider, optional2, 1, optional5);
        this.mTransitions = transitions;
        this.mDisplayController = displayController;
        this.mDisplayImeController = displayImeController;
        this.mDisplayInsetsController = displayInsetsController;
        this.mTransactionPool = transactionPool;
        DeviceStateManager deviceStateManager = (DeviceStateManager) context.getSystemService(DeviceStateManager.class);
        Executor executor = shellTaskOrganizer.getExecutor();
        StageCoordinator$$ExternalSyntheticLambda4 stageCoordinator$$ExternalSyntheticLambda4 = new StageCoordinator$$ExternalSyntheticLambda4(0);
        stageCoordinator$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        deviceStateManager.registerCallback(executor, new DeviceStateManager.FoldStateListener(context, stageCoordinator$$ExternalSyntheticLambda4));
        StageCoordinator$$ExternalSyntheticLambda3 stageCoordinator$$ExternalSyntheticLambda32 = new StageCoordinator$$ExternalSyntheticLambda3(2);
        stageCoordinator$$ExternalSyntheticLambda32.f$0 = this;
        VarHandle.storeStoreFence();
        this.mSplitTransitions = new SplitScreenTransitions(transactionPool, transitions, stageCoordinator$$ExternalSyntheticLambda32, this);
        displayController.addDisplayWindowListener(this);
        displayController.addDisplayChangingController(this);
        transitions.addHandler(this);
        this.mSplitUnsupportedToast = createSplitUnsupportedToast();
        FoldLockSettingsObserver foldLockSettingsObserver = new FoldLockSettingsObserver(handler, context);
        this.mFoldLockSettingsObserver = foldLockSettingsObserver;
        foldLockSettingsObserver.register();
        StageCoordinator$$ExternalSyntheticLambda6 stageCoordinator$$ExternalSyntheticLambda6 = new StageCoordinator$$ExternalSyntheticLambda6();
        stageCoordinator$$ExternalSyntheticLambda6.f$0 = this;
        VarHandle.storeStoreFence();
        this.mExtImpl = new StageCoordinatorExt(context, this, stageCoordinator$$ExternalSyntheticLambda6, shellTaskOrganizer, syncTransactionQueue, transactionPool, this.mMainStage, this.mSideStage, null, shellExecutor, optional, displayImeController, this.mDisplayId, this.mSplitTransitions, transitions);
        this.mStatusBarHider = new SplitStatusBarHider(shellTaskOrganizer, splitState, rootDisplayAreaOrganizer);
        this.mSplitTransitionModifier = new SplitTransitionModifier();
        this.mActivityTaskManager = iActivityTaskManager;
    }

    private void activateSplit(WindowContainerTransaction windowContainerTransaction, boolean z, int i) {
        this.mMainStage.activate(windowContainerTransaction, z);
    }

    private void addActivityOptions(Bundle bundle, @Nullable StageTaskListener stageTaskListener) {
        ActivityOptions activityOptionsFromBundle = ActivityOptions.fromBundle(bundle);
        int i = 1;
        if (stageTaskListener != null) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -1218188467398233829L, 0L, String.valueOf(SplitScreen.stageTypeToString(stageTaskListener.getId())));
            }
            activityOptionsFromBundle.setLaunchRootTask(stageTaskListener.mRootTaskInfo.token);
        }
        activityOptionsFromBundle.setPendingIntentBackgroundActivityStartMode(3);
        activityOptionsFromBundle.setDisallowEnterPictureInPictureWhileLaunching(true);
        Optional<BubbleController> optional = this.mBubbleController;
        StageCoordinator$$ExternalSyntheticLambda18 stageCoordinator$$ExternalSyntheticLambda18 = new StageCoordinator$$ExternalSyntheticLambda18(i);
        stageCoordinator$$ExternalSyntheticLambda18.f$0 = activityOptionsFromBundle;
        VarHandle.storeStoreFence();
        optional.ifPresent(stageCoordinator$$ExternalSyntheticLambda18);
        bundle.putAll(activityOptionsFromBundle.toBundle());
    }

    private void addAllDimLayersToTransition(@NonNull TransitionInfo transitionInfo, boolean z) {
        if (this.mSplitState.currentStateHasOffscreenApps()) {
            SurfaceControl.Transaction transactionAcquire = this.mTransactionPool.acquire();
            if (this.mSplitState.get() == 4) {
                this.mSplitTransitionModifier.addDimLayerToTransition(transitionInfo, z, getTopLeftStage(), this.mSplitLayout.getTopLeftBounds(), transactionAcquire);
            } else if (this.mSplitState.get() == 3) {
                this.mSplitTransitionModifier.addDimLayerToTransition(transitionInfo, z, getBottomRightStage(), this.mSplitLayout.getBottomRightBounds(), transactionAcquire);
            }
            transactionAcquire.apply();
            this.mTransactionPool.release(transactionAcquire);
        }
    }

    private void addDividerBarToTransition(@NonNull TransitionInfo transitionInfo, boolean z) {
        SurfaceControl dividerLeash = this.mSplitLayout.getDividerLeash();
        if (dividerLeash == null || !dividerLeash.isValid()) {
            Slog.w(TAG, "addDividerBarToTransition but leash was released or not be created");
            return;
        }
        TransitionInfo.Change change = new TransitionInfo.Change((WindowContainerToken) null, new SurfaceControl(dividerLeash, "addDividerBarToTransition"));
        this.mSplitLayout.getDividerLeashBounds(this.mTempRect1);
        change.setParent(this.mSplitRootTaskInfo.token);
        change.setStartAbsBounds(this.mTempRect1);
        change.setEndAbsBounds(this.mTempRect1);
        change.setMode(z ? 3 : 4);
        change.setFlags(67108864);
        transitionInfo.addChange(change);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: applyDividerVisibility, reason: merged with bridge method [inline-methods] */
    public void lambda$setDividerVisibility$35(@Nullable SurfaceControl.Transaction transaction) {
        final SurfaceControl dividerLeash = this.mSplitLayout.getDividerLeash();
        if (dividerLeash == null) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -2891277396196116082L, 0L, null);
                return;
            }
            return;
        }
        if (this.mIsDividerRemoteAnimating) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 2835536597115549852L, 0L, null);
                return;
            }
            return;
        }
        ValueAnimator valueAnimator = this.mDividerFadeInAnimator;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.mDividerFadeInAnimator.cancel();
        }
        if (transaction != null) {
            updateSurfaceBounds(this.mSplitLayout, transaction, false);
            transaction.setVisibility(dividerLeash, this.mDividerVisible);
            return;
        }
        if (!this.mDividerVisible) {
            if (dividerLeash.isValid()) {
                SurfaceControl.Transaction transactionAcquire = this.mTransactionPool.acquire();
                transactionAcquire.hide(dividerLeash);
                transactionAcquire.apply();
                this.mTransactionPool.release(transactionAcquire);
                return;
            }
            return;
        }
        final SurfaceControl.Transaction transactionAcquire2 = this.mTransactionPool.acquire();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.mDividerFadeInAnimator = valueAnimatorOfFloat;
        StageCoordinator$$ExternalSyntheticLambda26 stageCoordinator$$ExternalSyntheticLambda26 = new StageCoordinator$$ExternalSyntheticLambda26();
        stageCoordinator$$ExternalSyntheticLambda26.f$0 = this;
        stageCoordinator$$ExternalSyntheticLambda26.f$1 = dividerLeash;
        stageCoordinator$$ExternalSyntheticLambda26.f$2 = transactionAcquire2;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(stageCoordinator$$ExternalSyntheticLambda26);
        this.mDividerFadeInAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.splitscreen.StageCoordinator.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                SurfaceControl surfaceControl = dividerLeash;
                if (surfaceControl != null && surfaceControl.isValid()) {
                    transactionAcquire2.setAlpha(dividerLeash, 1.0f);
                    transactionAcquire2.apply();
                }
                StageCoordinator.this.mTransactionPool.release(transactionAcquire2);
                StageCoordinator.this.mDividerFadeInAnimator = null;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                SurfaceControl surfaceControl = dividerLeash;
                if (surfaceControl == null || !surfaceControl.isValid()) {
                    StageCoordinator.this.mDividerFadeInAnimator.cancel();
                    return;
                }
                StageCoordinator stageCoordinator = StageCoordinator.this;
                stageCoordinator.updateSurfaceBounds(stageCoordinator.mSplitLayout, transactionAcquire2, false);
                transactionAcquire2.show(dividerLeash);
                transactionAcquire2.setAlpha(dividerLeash, 0.0f);
                transactionAcquire2.apply();
            }
        });
        this.mDividerFadeInAnimator.start();
    }

    private void applyExitSplitScreen(@Nullable StageTaskListener stageTaskListener, WindowContainerTransaction windowContainerTransaction, int i) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -8832527832122182701L, 0L, String.valueOf(SplitScreenController.exitReasonToString(i)));
        }
        if (!isSplitActive() || this.mIsExiting) {
            return;
        }
        onSplitScreenExit();
        this.mSplitState.exit();
        clearSplitPairedInRecents(i);
        this.mShouldUpdateRecents = false;
        this.mIsDividerRemoteAnimating = false;
        this.mSplitRequest = null;
        this.mSplitLayout.getInvisibleBounds(this.mTempRect1);
        if (stageTaskListener == null || stageTaskListener.getTopVisibleChildTaskId() == -1) {
            StageTaskListener stageTaskListener2 = this.mSideStage;
            stageTaskListener2.removeAllTasks(windowContainerTransaction, false, SplitScreenUtils.getNewParentTokenForStage(stageTaskListener2, this.mRootTDAOrganizer));
            deactivateSplit(windowContainerTransaction, -1);
            windowContainerTransaction.reorder(this.mSplitRootTaskInfo.token, false);
            setRootForceTranslucent(true, windowContainerTransaction);
            windowContainerTransaction.setBounds(this.mSideStage.mRootTaskInfo.token, this.mTempRect1);
            onTransitionAnimationComplete();
        } else {
            this.mIsExiting = true;
            stageTaskListener.resetBounds(windowContainerTransaction);
            windowContainerTransaction.reorder(stageTaskListener.mRootTaskInfo.token, true);
        }
        windowContainerTransaction.setReparentLeafTaskIfRelaunch(this.mSplitRootTaskInfo.token, false);
        SyncTransactionQueue syncTransactionQueue = this.mSyncQueue;
        StageCoordinator$$ExternalSyntheticLambda12 stageCoordinator$$ExternalSyntheticLambda12 = new StageCoordinator$$ExternalSyntheticLambda12();
        stageCoordinator$$ExternalSyntheticLambda12.f$0 = this;
        stageCoordinator$$ExternalSyntheticLambda12.f$1 = stageTaskListener;
        VarHandle.storeStoreFence();
        syncTransactionQueue.runInSync(stageCoordinator$$ExternalSyntheticLambda12);
        if (stageTaskListener != null) {
            logExitToStage(i, stageTaskListener == this.mMainStage);
        } else {
            logExit(i);
        }
    }

    private void clearRequestIfPresented() {
        boolean z;
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 4039662621566186722L, 0L, null);
        }
        StageTaskListener stageTaskListener = this.mSideStage;
        if (stageTaskListener.mVisible && (z = stageTaskListener.mHasChildren) && this.mMainStage.mVisible && z) {
            this.mSplitRequest = null;
        }
    }

    private Toast createSplitUnsupportedToast() {
        try {
            return Toast.makeText(this.mContext, R.string.dock_non_resizeble_failed_to_dock_text, 0);
        } catch (Exception e) {
            if (!ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[4]) {
                return null;
            }
            ProtoLogImpl_938057023.e(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 2377110222110995097L, 0L, String.valueOf(e.getMessage()));
            return null;
        }
    }

    private void deactivateSplit(WindowContainerTransaction windowContainerTransaction, @SplitScreen.StageType int i) {
        StageTaskListener stageTaskListener = this.mMainStage;
        stageTaskListener.deactivate(windowContainerTransaction, i == 0, SplitScreenUtils.getNewParentTokenForStage(stageTaskListener, this.mRootTDAOrganizer));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void exitSplitScreen(@Nullable StageTaskListener stageTaskListener, int i) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 153037047750734517L, 51L, Boolean.valueOf(stageTaskListener == this.mMainStage), String.valueOf(SplitScreenController.exitReasonToString(i)), Boolean.valueOf(isSplitActive()));
        }
        if (isSplitActive()) {
            applyExitSplitScreen(stageTaskListener, new WindowContainerTransaction(), i);
        }
    }

    private Rect getMainStageBounds() {
        int i = this.mSideStagePosition;
        SplitLayout splitLayout = this.mSplitLayout;
        return i == 0 ? splitLayout.getBottomRightBounds() : splitLayout.getTopLeftBounds();
    }

    private Rect getSideStageBounds() {
        int i = this.mSideStagePosition;
        SplitLayout splitLayout = this.mSplitLayout;
        return i == 0 ? splitLayout.getTopLeftBounds() : splitLayout.getBottomRightBounds();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: getStageOfTaskByParent, reason: merged with bridge method [inline-methods] */
    public StageTaskListener lambda$startAnimation$48(ActivityManager.RunningTaskInfo runningTaskInfo) {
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

    @SplitScreen.StageType
    private int getStageType(StageTaskListener stageTaskListener) {
        if (stageTaskListener == null) {
            return -1;
        }
        return stageTaskListener == this.mMainStage ? 0 : 1;
    }

    private void grantFocusForSnapPosition(@SplitScreenConstants.PersistentSnapPosition int i) {
        if (i == 3) {
            grantFocusToPosition(true);
        } else {
            if (i != 4) {
                return;
            }
            grantFocusToPosition(false);
        }
    }

    private boolean handlePippedSplitIntentsLaunch(PendingIntent pendingIntent, PendingIntent pendingIntent2, Bundle bundle, Bundle bundle2, ShortcutInfo shortcutInfo, ShortcutInfo shortcutInfo2, WindowContainerTransaction windowContainerTransaction, Intent intent, Intent intent2, RemoteTransition remoteTransition) {
        Intent intent3;
        StageCoordinator stageCoordinator;
        WindowContainerTransaction windowContainerTransaction2;
        RemoteTransition remoteTransition2;
        boolean zIsIntentInPip = this.mMixedHandler.isIntentInPip(pendingIntent);
        boolean zIsIntentInPip2 = this.mMixedHandler.isIntentInPip(pendingIntent2);
        if (!zIsIntentInPip && !zIsIntentInPip2) {
            return false;
        }
        if (!zIsIntentInPip2) {
            bundle = bundle2;
        }
        if (bundle == null) {
            bundle = new Bundle();
        }
        addActivityOptions(bundle, null, 1);
        if (shortcutInfo == null && shortcutInfo2 == null) {
            PendingIntent pendingIntent3 = zIsIntentInPip2 ? pendingIntent : pendingIntent2;
            if (zIsIntentInPip2) {
                intent3 = intent;
                stageCoordinator = this;
                remoteTransition2 = remoteTransition;
                windowContainerTransaction2 = windowContainerTransaction;
            } else {
                intent3 = intent2;
                stageCoordinator = this;
                windowContainerTransaction2 = windowContainerTransaction;
                remoteTransition2 = remoteTransition;
            }
            stageCoordinator.startSingleIntent(pendingIntent3, intent3, bundle, windowContainerTransaction2, remoteTransition2);
        } else {
            Bundle bundle3 = bundle;
            if (!zIsIntentInPip2) {
                shortcutInfo = shortcutInfo2;
            }
            windowContainerTransaction.startShortcut(this.mContext.getPackageName(), shortcutInfo, bundle3);
            this.mSplitTransitions.startFullscreenTransition(windowContainerTransaction, remoteTransition);
        }
        return true;
    }

    private boolean isLastTaskInAnyStage(int i) {
        return (this.mMainStage.containsTask(i) && this.mMainStage.getChildCount() == 1) || (this.mSideStage.containsTask(i) && this.mSideStage.getChildCount() == 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$addActivityOptions$24(ActivityOptions activityOptions, BubbleController bubbleController) {
        if (bubbleController.hasBubbles()) {
            activityOptions.setLaunchBounds(new Rect());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$addEnterOrExitForPipIfNeeded$45(ActivityManager.RunningTaskInfo runningTaskInfo, RecentTasksController recentTasksController) {
        recentTasksController.removeSplitPair(runningTaskInfo.taskId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$addExitForBubblesIfNeeded$47(ActivityManager.RunningTaskInfo runningTaskInfo, RecentTasksController recentTasksController) {
        recentTasksController.removeSplitPair(runningTaskInfo.taskId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$applyDividerVisibility$36(SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, ValueAnimator valueAnimator) {
        if (surfaceControl == null || !surfaceControl.isValid()) {
            this.mDividerFadeInAnimator.cancel();
            return;
        }
        transaction.setFrameTimelineVsync(Choreographer.getInstance().getVsyncId());
        transaction.setAlpha(surfaceControl, ((Float) valueAnimator.getAnimatedValue()).floatValue());
        transaction.apply();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$applyExitSplitScreen$10(StageTaskListener stageTaskListener) {
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        this.mIsExiting = false;
        deactivateSplit(windowContainerTransaction, stageTaskListener.getId());
        StageTaskListener stageTaskListener2 = this.mSideStage;
        stageTaskListener2.removeAllTasks(windowContainerTransaction, stageTaskListener == stageTaskListener2, SplitScreenUtils.getNewParentTokenForStage(stageTaskListener2, this.mRootTDAOrganizer));
        windowContainerTransaction.reorder(this.mSplitRootTaskInfo.token, false);
        setRootForceTranslucent(true, windowContainerTransaction);
        windowContainerTransaction.setBounds(this.mSideStage.mRootTaskInfo.token, this.mTempRect1);
        SyncTransactionQueue syncTransactionQueue = this.mSyncQueue;
        StageCoordinator$$ExternalSyntheticLambda8 stageCoordinator$$ExternalSyntheticLambda8 = new StageCoordinator$$ExternalSyntheticLambda8(2);
        stageCoordinator$$ExternalSyntheticLambda8.f$0 = this;
        VarHandle.storeStoreFence();
        syncTransactionQueue.runInSync(stageCoordinator$$ExternalSyntheticLambda8);
        onTransitionAnimationComplete();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$applyExitSplitScreen$11(StageTaskListener stageTaskListener, SurfaceControl.Transaction transaction) {
        transaction.setWindowCrop(this.mMainStage.mRootLeash, null).setWindowCrop(this.mSideStage.mRootLeash, null);
        transaction.hide(this.mMainStage.mDimLayer).hide(this.mSideStage.mDimLayer);
        setDividerVisibility(false, transaction);
        if (stageTaskListener == null) {
            transaction.setPosition(this.mSideStage.mRootLeash, 0.0f, 0.0f);
            this.mExtImpl.setIsExiting(false);
            return;
        }
        StageCoordinator$$ExternalSyntheticLambda7 stageCoordinator$$ExternalSyntheticLambda7 = new StageCoordinator$$ExternalSyntheticLambda7();
        stageCoordinator$$ExternalSyntheticLambda7.f$0 = this;
        stageCoordinator$$ExternalSyntheticLambda7.f$1 = stageTaskListener;
        VarHandle.storeStoreFence();
        stageTaskListener.fadeOutDecor(stageCoordinator$$ExternalSyntheticLambda7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$applyExitSplitScreen$9(SurfaceControl.Transaction transaction) {
        SurfaceControl surfaceControl = this.mSideStage.mRootLeash;
        Rect rect = this.mTempRect1;
        transaction.setPosition(surfaceControl, rect.left, rect.right);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$clearSplitPairedInRecents$12(RecentTasksController recentTasksController, Integer num) {
        recentTasksController.removeSplitPair(num.intValue());
    }

    private static /* synthetic */ void lambda$clearSplitPairedInRecents$13(RecentTasksController recentTasksController, StageTaskListener stageTaskListener) {
        StageCoordinator$$ExternalSyntheticLambda1 stageCoordinator$$ExternalSyntheticLambda1 = new StageCoordinator$$ExternalSyntheticLambda1(0);
        stageCoordinator$$ExternalSyntheticLambda1.f$0 = recentTasksController;
        VarHandle.storeStoreFence();
        stageTaskListener.doForAllChildTasks(stageCoordinator$$ExternalSyntheticLambda1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$clearSplitPairedInRecents$14(RecentTasksController recentTasksController, Integer num) {
        recentTasksController.removeSplitPair(num.intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$clearSplitPairedInRecents$15(RecentTasksController recentTasksController, Integer num) {
        recentTasksController.removeSplitPair(num.intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$clearSplitPairedInRecents$16(RecentTasksController recentTasksController) {
        StageTaskListener stageTaskListener = this.mMainStage;
        StageCoordinator$$ExternalSyntheticLambda1 stageCoordinator$$ExternalSyntheticLambda1 = new StageCoordinator$$ExternalSyntheticLambda1(1);
        stageCoordinator$$ExternalSyntheticLambda1.f$0 = recentTasksController;
        VarHandle.storeStoreFence();
        stageTaskListener.doForAllChildTasks(stageCoordinator$$ExternalSyntheticLambda1);
        StageTaskListener stageTaskListener2 = this.mSideStage;
        StageCoordinator$$ExternalSyntheticLambda1 stageCoordinator$$ExternalSyntheticLambda12 = new StageCoordinator$$ExternalSyntheticLambda1(2);
        stageCoordinator$$ExternalSyntheticLambda12.f$0 = recentTasksController;
        VarHandle.storeStoreFence();
        stageTaskListener2.doForAllChildTasks(stageCoordinator$$ExternalSyntheticLambda12);
    }

    private static /* synthetic */ boolean lambda$deactivateSplit$2(int i, StageTaskListener stageTaskListener) {
        return stageTaskListener.getId() == i;
    }

    private /* synthetic */ void lambda$finishEnterSplitScreen$22(StageTaskListener stageTaskListener) {
        stageTaskListener.getSplitDecorManager().inflate(this.mContext, stageTaskListener.mRootLeash);
    }

    private static /* synthetic */ boolean lambda$getStageOfTaskByParent$41(ActivityManager.RunningTaskInfo runningTaskInfo, StageTaskListener stageTaskListener) {
        ActivityManager.RunningTaskInfo runningTaskInfo2 = stageTaskListener.mRootTaskInfo;
        return runningTaskInfo2 != null && runningTaskInfo.parentTaskId == runningTaskInfo2.taskId;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$handleRequest$42(ActivityManager.RunningTaskInfo runningTaskInfo, RecentTasksController recentTasksController) {
        recentTasksController.removeSplitPair(runningTaskInfo.taskId);
    }

    private static /* synthetic */ boolean lambda$handleRequest$43(StageTaskListener stageTaskListener) {
        return stageTaskListener.getChildCount() != 0;
    }

    private static /* synthetic */ boolean lambda$isLastTaskInAnyStage$44(int i, StageTaskListener stageTaskListener) {
        return stageTaskListener.containsTask(i) && stageTaskListener.getChildCount() == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() {
        setLaunchAdjacentDisabled(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifySplitAnimationStatus$71(boolean z) {
        this.mSplitInvocationListener.onSplitAnimationInvoked(z);
    }

    private static /* synthetic */ boolean lambda$onChildTaskStatusChanged$26(StageTaskListener stageTaskListener) {
        return stageTaskListener.getChildCount() == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onLayoutSizeChanged$38(List list, boolean z, SurfaceControl.Transaction transaction) {
        this.mSplitLayout.setDividerInteractive(true, false, "onSplitResizeConsumed");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((SplitDecorManager) it.next()).releaseDecor(transaction);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onLayoutSizeChanged$39(WindowContainerTransaction windowContainerTransaction, SurfaceControl.Transaction transaction) {
        this.mSplitLayout.setDividerInteractive(true, false, "onSplitResizeFinish");
        this.mSplitLayout.populateTouchZones();
    }

    private static /* synthetic */ void lambda$onRecentsInSplitAnimationFinishing$67(SurfaceControl.Transaction transaction, StageTaskListener stageTaskListener) {
        transaction.reparent(stageTaskListener.mDimLayer, stageTaskListener.mRootLeash);
        transaction.setLayer(stageTaskListener.mDimLayer, SplitLayout.RESTING_DIM_LAYER);
    }

    private static /* synthetic */ boolean lambda$onRecentsInSplitAnimationStart$65(int i, StageTaskListener stageTaskListener) {
        return stageTaskListener.getTopVisibleChildTaskId() == i;
    }

    private static /* synthetic */ void lambda$onRootTaskAppeared$31(StageTaskListener stageTaskListener) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 6672420079565029309L, 12L, String.valueOf(SplitScreen.stageTypeToString(stageTaskListener.getId())), Boolean.valueOf(stageTaskListener.mHasRootTask));
        }
    }

    private static /* synthetic */ boolean lambda$onRootTaskAppeared$32(StageTaskListener stageTaskListener) {
        return !stageTaskListener.mHasRootTask;
    }

    private /* synthetic */ void lambda$onRootTaskAppeared$33(WindowContainerTransaction windowContainerTransaction, StageTaskListener stageTaskListener) {
        windowContainerTransaction.reparent(stageTaskListener.mRootTaskInfo.token, this.mSplitRootTaskInfo.token, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onRootTaskAppeared$34(SurfaceControl.Transaction transaction) {
        SurfaceControl surfaceControl = this.mSideStage.mRootLeash;
        Rect rect = this.mTempRect1;
        transaction.setPosition(surfaceControl, rect.left, rect.top);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$prepareDismissAnimation$57(ArrayMap arrayMap, RecentTasksController recentTasksController) {
        for (int size = arrayMap.size() - 1; size >= 0; size--) {
            recentTasksController.removeSplitPair(((Integer) arrayMap.keyAt(size)).intValue());
        }
    }

    private static /* synthetic */ boolean lambda$prepareDismissAnimation$59(int i, StageTaskListener stageTaskListener) {
        return stageTaskListener.getId() == i;
    }

    private static /* synthetic */ boolean lambda$prepareDismissAnimation$60(int i, StageTaskListener stageTaskListener) {
        return stageTaskListener.getId() != i;
    }

    private static /* synthetic */ boolean lambda$prepareExitSplitScreen$17(int i, StageTaskListener stageTaskListener) {
        return stageTaskListener.getId() != i;
    }

    private /* synthetic */ void lambda$prepareExitSplitScreen$18(WindowContainerTransaction windowContainerTransaction, StageTaskListener stageTaskListener) {
        stageTaskListener.removeAllTasks(windowContainerTransaction, false, SplitScreenUtils.getNewParentTokenForStage(stageTaskListener, this.mRootTDAOrganizer));
    }

    private static /* synthetic */ boolean lambda$prepareExitSplitScreen$19(int i, StageTaskListener stageTaskListener) {
        return stageTaskListener.getId() == i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$prepareExitSplitScreen$20(WindowContainerTransaction windowContainerTransaction, int i, ActivityManager.RunningTaskInfo runningTaskInfo) {
        windowContainerTransaction.setWindowingMode(runningTaskInfo.token, i);
    }

    private /* synthetic */ void lambda$recordLastActiveStage$8(StageTaskListener stageTaskListener) {
        this.mLastActiveStage = stageTaskListener.getId();
    }

    private static /* synthetic */ boolean lambda$requestImpliesSplitToBubble$46(int i, StageTaskListener stageTaskListener) {
        return stageTaskListener.getId() == i && stageTaskListener.getChildCount() == 1;
    }

    private static /* synthetic */ void lambda$setSplitsVisible$70(boolean z, StageTaskListener stageTaskListener) {
        stageTaskListener.mVisible = z;
        stageTaskListener.mHasChildren = z;
    }

    private static /* synthetic */ boolean lambda$startPendingAnimation$51(SplitScreenTransitions.DismissSession dismissSession, StageTaskListener stageTaskListener) {
        return stageTaskListener.getId() == dismissSession.mDismissTop;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startPendingDismissAnimation$64(WindowContainerTransaction windowContainerTransaction, SurfaceControl.Transaction transaction) {
        this.mMainStage.getSplitDecorManager().release(transaction);
        this.mSideStage.getSplitDecorManager().release(transaction);
        windowContainerTransaction.setReparentLeafTaskIfRelaunch(this.mSplitRootTaskInfo.token, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startPendingEnterAnimation$53(int i, WindowContainerTransaction windowContainerTransaction, SurfaceControl.Transaction transaction) {
        prepareExitSplitScreen(i, windowContainerTransaction, 0);
        logExit(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startPendingEnterAnimation$54() {
        notifySplitAnimationStatus(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startPendingEnterAnimation$55(TransitionInfo.Change change, TransitionInfo.Change change2, WindowDecorViewModel windowDecorViewModel) {
        if (change != null) {
            windowDecorViewModel.onTaskInfoChanged(change.getTaskInfo());
        }
        if (change2 != null) {
            windowDecorViewModel.onTaskInfoChanged(change2.getTaskInfo());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startPendingEnterAnimation$56(SplitScreenTransitions.EnterSession enterSession, TransitionInfo.Change change, boolean z, StageTaskListener stageTaskListener, Set set, TransitionInfo.Change change2, boolean z2, StageTaskListener stageTaskListener2, Set set2, WindowContainerTransaction windowContainerTransaction, WindowContainerTransaction windowContainerTransaction2, SurfaceControl.Transaction transaction) {
        this.mDisplayImeController.setImeInsetsUpdatesPaused(this.mDisplayId, false);
        if (!enterSession.mResizeAnim) {
            notifySplitAnimationStatus(false);
        }
        if (change != null) {
            if (z) {
                stageTaskListener.evictInvisibleChildren(windowContainerTransaction2);
            } else {
                stageTaskListener.evictOtherChildren(windowContainerTransaction2, set);
            }
        }
        if (change2 != null) {
            if (z2) {
                stageTaskListener2.evictInvisibleChildren(windowContainerTransaction2);
            } else {
                stageTaskListener2.evictOtherChildren(windowContainerTransaction2, set2);
            }
        }
        int i = 1;
        if (!windowContainerTransaction.isEmpty()) {
            windowContainerTransaction2.merge(windowContainerTransaction, true);
        }
        if (enterSession.mResizeAnim) {
            this.mShowDecorImmediately = true;
            int i2 = enterSession.mEnteringPosition;
            if (i2 == 3 || i2 == 4) {
                this.mSplitLayout.lambda$populateTouchZones$1(i2);
            } else {
                this.mSplitState.setAnimatingToState(1);
                SplitLayout splitLayout = this.mSplitLayout;
                StageCoordinator$$ExternalSyntheticLambda3 stageCoordinator$$ExternalSyntheticLambda3 = new StageCoordinator$$ExternalSyntheticLambda3(i);
                stageCoordinator$$ExternalSyntheticLambda3.f$0 = this;
                VarHandle.storeStoreFence();
                splitLayout.flingDividerToCenter(stageCoordinator$$ExternalSyntheticLambda3);
            }
        }
        windowContainerTransaction2.setReparentLeafTaskIfRelaunch(this.mSplitRootTaskInfo.token, false);
        Optional<WindowDecorViewModel> optional = this.mWindowDecorViewModel;
        StageCoordinator$$ExternalSyntheticLambda25 stageCoordinator$$ExternalSyntheticLambda25 = new StageCoordinator$$ExternalSyntheticLambda25();
        stageCoordinator$$ExternalSyntheticLambda25.f$0 = change;
        stageCoordinator$$ExternalSyntheticLambda25.f$1 = change2;
        VarHandle.storeStoreFence();
        optional.ifPresent(stageCoordinator$$ExternalSyntheticLambda25);
        this.mPausingTasks.clear();
        grantFocusForSnapPosition(enterSession.mEnteringPosition);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$switchSplitPosition$6(SplitDecorManager splitDecorManager, SplitDecorManager splitDecorManager2, SurfaceControl.Transaction transaction) {
        this.mSplitLayout.updateStateWithCurrentPosition();
        updateSurfaceBounds(this.mSplitLayout, transaction, false);
        this.mSplitLayout.populateTouchZones();
        notifySplitAnimationStatus(false);
        if (this.mSplitState.currentStateHasOffscreenApps()) {
            grantFocusForSnapPosition(SplitScreenConstants.splitStateToSnapPosition(this.mSplitState.get()));
        }
        splitDecorManager.fadeOutVeilAndCleanUp(transaction);
        splitDecorManager2.fadeOutVeilAndCleanUp(transaction);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$switchSplitPosition$7(StageTaskListener stageTaskListener, StageTaskListener stageTaskListener2, TouchInterceptLayer touchInterceptLayer, Rect rect) {
        SplitDecorManager decorManager = stageTaskListener.getDecorManager();
        SplitDecorManager decorManager2 = stageTaskListener2.getDecorManager();
        touchInterceptLayer.release();
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        setSideStagePosition(SplitScreenUtils.reverseSplitPosition(this.mSideStagePosition), windowContainerTransaction);
        this.mSyncQueue.queue(windowContainerTransaction);
        SyncTransactionQueue syncTransactionQueue = this.mSyncQueue;
        StageCoordinator$$ExternalSyntheticLambda23 stageCoordinator$$ExternalSyntheticLambda23 = new StageCoordinator$$ExternalSyntheticLambda23();
        stageCoordinator$$ExternalSyntheticLambda23.f$0 = this;
        stageCoordinator$$ExternalSyntheticLambda23.f$1 = decorManager;
        stageCoordinator$$ExternalSyntheticLambda23.f$2 = decorManager2;
        VarHandle.storeStoreFence();
        syncTransactionQueue.runInSync(stageCoordinator$$ExternalSyntheticLambda23);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateRecentTasksSplitPair$28(RecentTasksController recentTasksController) {
        List<Integer> list;
        int i;
        int i2;
        Rect rect = new Rect();
        this.mSplitLayout.copyTopLeftBounds(rect);
        Rect rect2 = new Rect();
        this.mSplitLayout.copyBottomRightBounds(rect2);
        new ArrayList();
        new ArrayList();
        StageTaskListener stageTaskListener = this.mMainStage;
        ActivityManager.RunningTaskInfo runningTaskInfo = stageTaskListener.mRootTaskInfo;
        ActivityManager.RunningTaskInfo runningTaskInfo2 = this.mSideStage.mRootTaskInfo;
        List<Integer> allVisibleChildTaskIds = stageTaskListener.getAllVisibleChildTaskIds();
        List<Integer> allVisibleChildTaskIds2 = this.mSideStage.getAllVisibleChildTaskIds();
        int topVisibleChildTaskId = this.mMainStage.getTopVisibleChildTaskId();
        int topVisibleChildTaskId2 = this.mSideStage.getTopVisibleChildTaskId();
        if (topVisibleChildTaskId == -1 || topVisibleChildTaskId2 == -1 || runningTaskInfo == null || runningTaskInfo2 == null || allVisibleChildTaskIds.isEmpty() || allVisibleChildTaskIds2.isEmpty()) {
            return;
        }
        if (this.mSideStagePosition == 0) {
            list = allVisibleChildTaskIds;
            i2 = topVisibleChildTaskId;
            i = topVisibleChildTaskId2;
        } else {
            list = allVisibleChildTaskIds2;
            i = topVisibleChildTaskId;
            i2 = topVisibleChildTaskId2;
            allVisibleChildTaskIds2 = allVisibleChildTaskIds;
        }
        int iCalculateCurrentSnapPosition = this.mSplitLayout.calculateCurrentSnapPosition();
        rect.left = Math.max(rect.left, 0);
        rect.top = Math.max(rect.top, 0);
        rect2.right = Math.min(rect2.right, this.mSplitLayout.getDisplayWidth());
        rect2.bottom = Math.min(rect2.bottom, this.mSplitLayout.getDisplayHeight());
        if (this.mSplitState.get() != iCalculateCurrentSnapPosition) {
            Log.wtf(TAG, "SplitState is " + this.mSplitState.get() + ", expected " + iCalculateCurrentSnapPosition);
            iCalculateCurrentSnapPosition = this.mSplitState.get();
        }
        if (recentTasksController.addSplitPair(topVisibleChildTaskId, topVisibleChildTaskId2, new SplitBounds(rect, rect2, i, i2, allVisibleChildTaskIds2, list, iCalculateCurrentSnapPosition)) && ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 7573645082552580193L, 0L, String.valueOf(allVisibleChildTaskIds2), String.valueOf(list));
        }
    }

    private void logExit(int i) {
        this.mLogger.logExit(i, -1, 0, -1, 0, isLeftRightSplit());
    }

    private void logExitToStage(int i, boolean z) {
        this.mLogger.logExit(i, z ? getMainStagePosition() : -1, z ? this.mMainStage.getTopChildTaskUid() : 0, z ? -1 : getSideStagePosition(), z ? 0 : this.mSideStage.getTopChildTaskUid(), isLeftRightSplit());
    }

    private void prepareActiveSplit(WindowContainerTransaction windowContainerTransaction, @Nullable ActivityManager.RunningTaskInfo runningTaskInfo, @SplitScreenConstants.SplitPosition int i, boolean z, @SplitScreenConstants.SplitIndex int i2) {
        boolean z2 = runningTaskInfo != null;
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -140824539907932688L, 29L, Long.valueOf(z2 ? runningTaskInfo.taskId : -1L), Boolean.valueOf(isSplitScreenVisible()), Long.valueOf(z2 ? runningTaskInfo.displayId : -1L));
        }
        setSplitsVisible(false);
        if (z2) {
            setSideStagePosition(i, windowContainerTransaction);
            this.mSideStage.addTask(runningTaskInfo, windowContainerTransaction);
        }
        activateSplit(windowContainerTransaction, true, i2);
        prepareSplitLayout(windowContainerTransaction, z);
    }

    private void prepareBringSplit(WindowContainerTransaction windowContainerTransaction, @Nullable ActivityManager.RunningTaskInfo runningTaskInfo, @SplitScreenConstants.SplitPosition int i, boolean z) {
        boolean z2 = runningTaskInfo != null;
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -6166879228188478708L, 29L, Long.valueOf(z2 ? runningTaskInfo.taskId : -1L), Boolean.valueOf(isSplitScreenVisible()), Long.valueOf(z2 ? runningTaskInfo.displayId : -1L));
        }
        if (z2) {
            windowContainerTransaction.startTask(runningTaskInfo.taskId, resolveStartStage(-1, i, null, windowContainerTransaction));
        }
        if (isSplitScreenVisible()) {
            return;
        }
        if (!this.mSkipEvictingMainStageChildren) {
            this.mMainStage.evictAllChildren(windowContainerTransaction);
        }
        this.mMainStage.reparentTopTask(windowContainerTransaction);
        prepareSplitLayout(windowContainerTransaction, z);
    }

    private void prepareSplitLayout(WindowContainerTransaction windowContainerTransaction, boolean z) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 4545601228927874522L, 3L, Boolean.valueOf(z));
        }
        SplitLayout splitLayout = this.mSplitLayout;
        if (z) {
            splitLayout.setDividerAtBorder(this.mSideStagePosition == 0);
        } else {
            splitLayout.resetDividerPosition();
        }
        updateWindowBounds(this.mSplitLayout, windowContainerTransaction);
        if (z) {
            windowContainerTransaction.setSmallestScreenWidthDp(this.mMainStage.mRootTaskInfo.token, 0);
            this.mSplitLayout.getInvisibleBounds(this.mTempRect1);
            this.mSplitLayout.setTaskBounds(windowContainerTransaction, this.mSideStage.mRootTaskInfo, this.mTempRect1);
        }
        windowContainerTransaction.reorder(this.mSplitRootTaskInfo.token, true);
        setRootForceTranslucent(false, windowContainerTransaction);
    }

    private void prepareStartTasks(@NonNull WindowContainerTransaction windowContainerTransaction, int i, @Nullable Bundle bundle, int i2, @Nullable Bundle bundle2, @SplitScreenConstants.SplitPosition int i3) {
        ActivityManager.RunningTaskInfo runningTaskInfo;
        if (i == -1 || i2 == -1) {
            Path$$ExternalSyntheticBUOutline0.m("task ids must be valid");
            return;
        }
        if (DesktopExperienceFlags.ENABLE_NON_DEFAULT_DISPLAY_SPLIT_BUGFIX.isTrue() && (runningTaskInfo = this.mTaskOrganizer.getRunningTaskInfo(i)) != null) {
            SplitScreenUtils.updateSplitLayoutConfig(this.mRootTDAOrganizer, runningTaskInfo.displayId, this.mSplitLayout);
            prepareMovingSplitScreenRoot(windowContainerTransaction, runningTaskInfo.displayId, true);
        }
        if (!this.mMainStage.isActive() || !this.mSideStage.isActive() || !isSplitScreenVisible()) {
            setDividerVisibility(false, null);
        }
        setSideStagePosition(i3, windowContainerTransaction);
        if (bundle == null) {
            bundle = new Bundle();
        }
        addActivityOptions(bundle, this.mSideStage);
        Bundle[] bundleArr = {bundle, bundle2};
        prepareTasksForSplitScreen(new int[]{i, i2}, windowContainerTransaction, bundleArr);
        windowContainerTransaction.startTask(i, bundleArr[0]);
    }

    private void prepareStartWithTask(@NonNull WindowContainerTransaction windowContainerTransaction, int i, @Nullable Bundle bundle, @SplitScreenConstants.PersistentSnapPosition int i2, @Nullable InstanceId instanceId, @SplitScreenConstants.SplitPosition int i3) {
        if (!isSplitActive()) {
            activateSplit(windowContainerTransaction, false, -1);
        }
        this.mSplitState.setAnimatingToState(i2);
        this.mSplitLayout.setDivideRatio(i2);
        updateWindowBounds(this.mSplitLayout, windowContainerTransaction);
        windowContainerTransaction.reorder(this.mSplitRootTaskInfo.token, true);
        windowContainerTransaction.setReparentLeafTaskIfRelaunch(this.mSplitRootTaskInfo.token, false);
        setRootForceTranslucent(false, windowContainerTransaction);
        StageTaskListener stageTaskListener = this.mMainStage;
        if (bundle == null) {
            bundle = new Bundle();
        }
        addActivityOptions(bundle, stageTaskListener);
        windowContainerTransaction.startTask(i, bundle);
        if (this.mPausingTasks.contains(Integer.valueOf(i))) {
            this.mPausingTasks.clear();
        }
    }

    private void prepareTasksForSplitScreen(int[] iArr, WindowContainerTransaction windowContainerTransaction, Bundle[] bundleArr) {
        if (iArr.length != bundleArr.length) {
            Slog.w(TAG, "The length of taskIds and bundles are not the same.");
            return;
        }
        for (int i = 0; i < iArr.length; i++) {
            ActivityManager.RunningTaskInfo runningTaskInfo = this.mTaskOrganizer.getRunningTaskInfo(iArr[i]);
            if (runningTaskInfo != null) {
                windowContainerTransaction.setWindowingMode(runningTaskInfo.getToken(), 0).setBounds(runningTaskInfo.getToken(), (Rect) null);
            } else {
                ActivityOptions activityOptionsFromBundle = ActivityOptions.fromBundle(bundleArr[i]);
                if (activityOptionsFromBundle == null) {
                    activityOptionsFromBundle = ActivityOptions.makeBasic();
                }
                activityOptionsFromBundle.setLaunchBounds(new Rect());
                bundleArr[i] = activityOptionsFromBundle.toBundle();
            }
        }
    }

    @SplitScreenConstants.PersistentSnapPosition
    private int resolveEffectiveSnapPosition() {
        if (this.mIsDropEnteringSplitVisible) {
            return this.mSplitLayout.calculateCurrentSnapPosition();
        }
        return 1;
    }

    private void runForActiveStages(Consumer<StageTaskListener> consumer) {
        this.mStageOrderOperator.getActiveStages().forEach(consumer);
    }

    private boolean runForActiveStagesAllMatch(Predicate<StageTaskListener> predicate) {
        List<StageTaskListener> activeStages = this.mStageOrderOperator.getActiveStages();
        return !activeStages.isEmpty() && activeStages.stream().allMatch(predicate);
    }

    private void sendOnBoundsChanged() {
        if (this.mSplitLayout == null) {
            return;
        }
        for (int size = this.mListeners.size() - 1; size >= 0; size--) {
            this.mListeners.get(size).onSplitBoundsChanged(this.mSplitLayout.getRootBounds(), getMainStageBounds(), getSideStageBounds());
        }
    }

    private void sendOnStagePositionChanged() {
        for (int size = this.mListeners.size() - 1; size >= 0; size--) {
            SplitScreen.SplitScreenListener splitScreenListener = this.mListeners.get(size);
            splitScreenListener.onStagePositionChanged(0, getMainStagePosition());
            splitScreenListener.onStagePositionChanged(1, getSideStagePosition());
        }
    }

    private void sendSplitVisibilityChanged(boolean z) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -1023677597576446492L, 3L, Boolean.valueOf(this.mDividerVisible));
        }
        for (int size = this.mListeners.size() - 1; size >= 0; size--) {
            this.mListeners.get(size).onSplitVisibilityChanged(z);
        }
        sendOnBoundsChanged();
    }

    private void setEnterInstanceId(InstanceId instanceId) {
        if (instanceId != null) {
            this.mLogger.enterRequested(instanceId, 3);
        }
    }

    private void setLaunchAdjacentDisabled(boolean z) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -4543435650501889644L, 3L, Boolean.valueOf(z));
        }
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        windowContainerTransaction.setDisableLaunchAdjacent(this.mSplitRootTaskInfo.token, z);
        this.mTaskOrganizer.applyTransaction(windowContainerTransaction);
    }

    private void setRootForceTranslucent(boolean z, WindowContainerTransaction windowContainerTransaction) {
        if (this.mIsRootTranslucent == z) {
            return;
        }
        this.mIsRootTranslucent = z;
        windowContainerTransaction.setForceTranslucent(this.mSplitRootTaskInfo.token, z);
    }

    private void setSplitsVisible(boolean z) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -7171744665051645980L, 3L, Boolean.valueOf(z));
        }
        StageTaskListener stageTaskListener = this.mMainStage;
        StageTaskListener stageTaskListener2 = this.mSideStage;
        stageTaskListener2.mVisible = z;
        stageTaskListener.mVisible = z;
        stageTaskListener2.mHasChildren = z;
        stageTaskListener.mHasChildren = z;
        this.mStatusBarHider.onSplitVisibilityChanged(z);
        sendSplitVisibilityChanged(z);
    }

    private boolean shouldBreakPairedTaskInRecents(int i) {
        return i == 0 || i == 1 || i == 2 || i == 3 || i == 4 || i == 8 || i == 9 || i == 11 || i == 12;
    }

    private boolean shouldPlayResizeAnimation(@SplitScreenConstants.SplitPosition int i) {
        if (!this.mIsDropEnteringSplitVisible) {
            return !this.mIsDropEnteringSplitInvisible;
        }
        if (i == -1) {
            return false;
        }
        int iCalculateCurrentSnapPosition = this.mSplitLayout.calculateCurrentSnapPosition();
        if (iCalculateCurrentSnapPosition == 4 || iCalculateCurrentSnapPosition == 3) {
            return (i == 0 && iCalculateCurrentSnapPosition == 4) || (i == 1 && iCalculateCurrentSnapPosition == 3);
        }
        return false;
    }

    private boolean startPendingDismissAnimation(@NonNull SplitScreenTransitions.DismissSession dismissSession, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 1384474473890067295L, 1L, Long.valueOf(transitionInfo.getDebugId()), String.valueOf(dismissSession));
        }
        prepareDismissAnimation(dismissSession.mDismissTop, dismissSession.mReason, transitionInfo, transaction, transaction2);
        int i = 0;
        if (dismissSession.mDismissTop == -1) {
            setDividerVisibility(false, transaction);
            this.mSplitLayout.release(transaction);
            this.mSplitTransitions.mPendingDismiss = null;
            return false;
        }
        StageCoordinator$$ExternalSyntheticLambda29 stageCoordinator$$ExternalSyntheticLambda29 = new StageCoordinator$$ExternalSyntheticLambda29(i);
        stageCoordinator$$ExternalSyntheticLambda29.f$0 = this;
        VarHandle.storeStoreFence();
        dismissSession.setFinishedCallback(stageCoordinator$$ExternalSyntheticLambda29);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x00ed A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean startPendingEnterAnimation(@android.annotation.NonNull android.os.IBinder r25, @android.annotation.NonNull com.android.wm.shell.splitscreen.SplitScreenTransitions.EnterSession r26, @android.annotation.NonNull android.window.TransitionInfo r27, @android.annotation.NonNull android.view.SurfaceControl.Transaction r28, @android.annotation.NonNull android.view.SurfaceControl.Transaction r29) {
        /*
            Method dump skipped, instructions count: 664
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.splitscreen.StageCoordinator.startPendingEnterAnimation(android.os.IBinder, com.android.wm.shell.splitscreen.SplitScreenTransitions$EnterSession, android.window.TransitionInfo, android.view.SurfaceControl$Transaction, android.view.SurfaceControl$Transaction):boolean");
    }

    private void startSingleIntent(PendingIntent pendingIntent, Intent intent, Bundle bundle, WindowContainerTransaction windowContainerTransaction, RemoteTransition remoteTransition) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        addActivityOptions(bundle, null, 1);
        windowContainerTransaction.sendPendingIntent(pendingIntent, intent, bundle);
        this.mSplitTransitions.startFullscreenTransition(windowContainerTransaction, remoteTransition);
    }

    private void startSingleTask(int i, Bundle bundle, WindowContainerTransaction windowContainerTransaction, RemoteTransition remoteTransition) {
        if (this.mMainStage.containsTask(i) || this.mSideStage.containsTask(i)) {
            prepareExitSplitScreen(-1, windowContainerTransaction, 13);
        }
        if (this.mRecentTasks.isPresent()) {
            this.mRecentTasks.get().removeSplitPair(i);
        }
        if (bundle == null) {
            bundle = new Bundle();
        }
        addActivityOptions(bundle, null, 1);
        Bundle[] bundleArr = {bundle};
        ActivityManager.RunningTaskInfo runningTaskInfo = this.mTaskOrganizer.getRunningTaskInfo(i);
        if (runningTaskInfo != null && runningTaskInfo.getWindowingMode() == 5) {
            ActivityManager.RunningTaskInfo runningTaskInfo2 = this.mTaskOrganizer.getRunningTaskInfo(i);
            prepareTasksForSplitScreen(new int[]{i}, windowContainerTransaction, bundleArr);
            DesktopRepository desktopRepository = (DesktopRepository) this.mDesktopUserRepositories.map(new PipTaskOrganizer$$ExternalSyntheticLambda1()).orElse(null);
            if (desktopRepository != null && desktopRepository.isActiveTask(i)) {
                windowContainerTransaction.reparent(runningTaskInfo2.getToken(), (WindowContainerToken) null, true);
            }
        }
        windowContainerTransaction.startTask(i, bundleArr[0]);
        this.mSplitTransitions.startFullscreenTransition(windowContainerTransaction, remoteTransition);
    }

    private void startWithTask(WindowContainerTransaction windowContainerTransaction, int i, @Nullable Bundle bundle, @SplitScreenConstants.PersistentSnapPosition int i2, @Nullable RemoteTransition remoteTransition, @Nullable InstanceId instanceId, @SplitScreenConstants.SplitPosition int i3) {
        prepareStartWithTask(windowContainerTransaction, i, bundle, i2, instanceId, i3);
        this.mSplitTransitions.startEnterTransition(3, windowContainerTransaction, remoteTransition, this, 1004, false, i2);
        setEnterInstanceId(instanceId);
    }

    private void startWithTaskWithExistingTransition(@NonNull IBinder iBinder, @NonNull WindowContainerTransaction windowContainerTransaction, int i, @Nullable Bundle bundle, @SplitScreenConstants.PersistentSnapPosition int i2, @SplitScreenConstants.SplitPosition int i3) {
        prepareStartWithTask(windowContainerTransaction, i, bundle, i2, null, i3);
        this.mSplitTransitions.setEnterTransition(iBinder, null, 1004, false, i2);
    }

    private void updateRecentTasksSplitPair() {
        if (!this.mShouldUpdateRecents || !this.mPausingTasks.isEmpty()) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 1621558214698676699L, 0L, !this.mShouldUpdateRecents ? "shouldn't update" : "no pausing tasks");
            }
        } else {
            Optional<RecentTasksController> optional = this.mRecentTasks;
            StageCoordinator$$ExternalSyntheticLambda4 stageCoordinator$$ExternalSyntheticLambda4 = new StageCoordinator$$ExternalSyntheticLambda4(2);
            stageCoordinator$$ExternalSyntheticLambda4.f$0 = this;
            VarHandle.storeStoreFence();
            optional.ifPresent(stageCoordinator$$ExternalSyntheticLambda4);
        }
    }

    private void updateStageWindowBoundsForIndex(@Nullable WindowContainerTransaction windowContainerTransaction, @SplitScreenConstants.SplitIndex int i) {
        if (this.mStageOrderOperator.getStageForIndex(i).mVisible) {
            SplitLayout splitLayout = this.mSplitLayout;
            if (windowContainerTransaction == null) {
                onLayoutSizeChanged(splitLayout);
            } else {
                updateWindowBounds(splitLayout, windowContainerTransaction);
                sendOnBoundsChanged();
            }
        }
    }

    private boolean updateWindowBounds(SplitLayout splitLayout, WindowContainerTransaction windowContainerTransaction) {
        boolean zApplyTaskChanges = splitLayout.applyTaskChanges(windowContainerTransaction, getTopLeftStage().mRootTaskInfo, getBottomRightStage().mRootTaskInfo);
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -2337050910502079842L, 0L, String.valueOf(splitLayout.getTopLeftBounds()), String.valueOf(splitLayout.getBottomRightBounds()));
        }
        return zApplyTaskChanges;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00a7  */
    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void addEnterOrExitForPipIfNeeded(@android.annotation.Nullable android.window.TransitionRequestInfo r14, @android.annotation.NonNull android.window.WindowContainerTransaction r15) {
        /*
            r13 = this;
            boolean[] r0 = com.android.internal.protolog.ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled
            r1 = 1
            boolean r0 = r0[r1]
            if (r0 == 0) goto L20
            int r0 = r14.getDebugId()
            long r2 = (long) r0
            com.android.wm.shell.protolog.ShellProtoLogGroup r4 = com.android.wm.shell.protolog.ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN
            java.lang.Long r0 = java.lang.Long.valueOf(r2)
            java.lang.Object[] r9 = new java.lang.Object[]{r0}
            r5 = 2903785196408028946(0x284c51404ff03f12, double:1.4373576531133516E-114)
            r7 = 1
            com.android.internal.protolog.ProtoLogImpl_938057023.d(r4, r5, r7, r9)
        L20:
            int r0 = r14.getType()
            boolean r2 = r13.isSplitActive()
            if (r2 == 0) goto Lab
            boolean r0 = com.android.wm.shell.shared.TransitionUtil.isOpeningType(r0)
            if (r0 != 0) goto Lab
            boolean r0 = r13.hasEmptyStage()
            if (r0 == 0) goto Lab
            boolean[] r0 = com.android.internal.protolog.ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled
            r2 = 0
            boolean r0 = r0[r2]
            if (r0 == 0) goto L63
            com.android.wm.shell.splitscreen.StageTaskListener r0 = r13.mMainStage
            int r0 = r0.getChildCount()
            long r3 = (long) r0
            com.android.wm.shell.splitscreen.StageTaskListener r0 = r13.mSideStage
            int r0 = r0.getChildCount()
            long r5 = (long) r0
            com.android.wm.shell.protolog.ShellProtoLogGroup r7 = com.android.wm.shell.protolog.ShellProtoLogGroup.WM_SHELL_TRANSITIONS
            java.lang.Long r0 = java.lang.Long.valueOf(r3)
            java.lang.Long r3 = java.lang.Long.valueOf(r5)
            java.lang.Object[] r12 = new java.lang.Object[]{r0, r3}
            r8 = -53908552430897890(0xff407a750a00351e, double:-9.040226363084587E304)
            r10 = 5
            com.android.internal.protolog.ProtoLogImpl_938057023.v(r7, r8, r10, r12)
        L63:
            android.app.ActivityManager$RunningTaskInfo r14 = r14.getTriggerTask()
            if (r14 == 0) goto L7e
            java.util.Optional<com.android.wm.shell.recents.RecentTasksController> r0 = r13.mRecentTasks
            com.android.wm.shell.splitscreen.StageCoordinator$$ExternalSyntheticLambda11 r3 = new com.android.wm.shell.splitscreen.StageCoordinator$$ExternalSyntheticLambda11
            r4 = 2
            r3.<init>(r4)
            r3.f$0 = r14
            java.lang.invoke.VarHandle.storeStoreFence()
            r0.ifPresent(r3)
            r14 = 9
            r13.logExit(r14)
        L7e:
            boolean r14 = r13.isSplitScreenVisible()
            if (r14 == 0) goto La7
            com.android.wm.shell.splitscreen.StageTaskListener r14 = r13.mMainStage
            int r14 = r14.getChildCount()
            if (r14 == 0) goto L96
            com.android.wm.shell.splitscreen.StageTaskListener r14 = r13.mSideStage
            int r14 = r14.getChildCount()
            if (r14 != 0) goto L96
            r1 = r2
            goto La8
        L96:
            com.android.wm.shell.splitscreen.StageTaskListener r14 = r13.mSideStage
            int r14 = r14.getChildCount()
            if (r14 == 0) goto La7
            com.android.wm.shell.splitscreen.StageTaskListener r14 = r13.mMainStage
            int r14 = r14.getChildCount()
            if (r14 != 0) goto La7
            goto La8
        La7:
            r1 = -1
        La8:
            r13.prepareExitSplitScreen(r1, r15, r2)
        Lab:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.splitscreen.StageCoordinator.addEnterOrExitForPipIfNeeded(android.window.TransitionRequestInfo, android.window.WindowContainerTransaction):void");
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    public void addExitForBubblesIfNeeded(@Nullable TransitionRequestInfo transitionRequestInfo, @NonNull WindowContainerTransaction windowContainerTransaction) {
        int i = 1;
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 2903785196408028946L, 1L, Long.valueOf(transitionRequestInfo.getDebugId()));
        }
        ActivityManager.RunningTaskInfo triggerTask = transitionRequestInfo.getTriggerTask();
        Optional<RecentTasksController> optional = this.mRecentTasks;
        StageCoordinator$$ExternalSyntheticLambda11 stageCoordinator$$ExternalSyntheticLambda11 = new StageCoordinator$$ExternalSyntheticLambda11(0);
        stageCoordinator$$ExternalSyntheticLambda11.f$0 = triggerTask;
        VarHandle.storeStoreFence();
        optional.ifPresent(stageCoordinator$$ExternalSyntheticLambda11);
        logExit(14);
        if (!isSplitScreenVisible()) {
            i = -1;
        } else if (getCurrentStageTypeOfTask(triggerTask.taskId) != 0) {
            i = 0;
        }
        prepareExitSplitScreen(i, windowContainerTransaction, 0);
    }

    @Override // com.android.wm.shell.splitscreen.SplitMultiDisplayProvider
    public void addMoveSplitPairToDisplayChanges(int i, int i2, @NonNull WindowContainerTransaction windowContainerTransaction, boolean z) {
        if (DesktopExperienceFlags.ENABLE_NON_DEFAULT_DISPLAY_SPLIT_BUGFIX.isTrue()) {
            if (this.mSplitRootTaskInfo.displayId == i) {
                prepareMovingSplitScreenRoot(windowContainerTransaction, i2, z);
            } else if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -278268188545109289L, 1L, Long.valueOf(i));
            }
        }
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    public int calculateCurrentSnapPosition() {
        return this.mSplitLayout.calculateCurrentSnapPosition();
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    public void clearSplitPairedInRecents(int i) {
        int i2 = 1;
        if (!shouldBreakPairedTaskInRecents(i) || !this.mShouldUpdateRecents) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 2584929832216640845L, 0L, String.valueOf(!this.mShouldUpdateRecents ? "shouldn't update" : SplitScreenController.exitReasonToString(i)));
                return;
            }
            return;
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 6140256617638804326L, 0L, String.valueOf(SplitScreenController.exitReasonToString(i)));
        }
        Optional<RecentTasksController> optional = this.mRecentTasks;
        StageCoordinator$$ExternalSyntheticLambda4 stageCoordinator$$ExternalSyntheticLambda4 = new StageCoordinator$$ExternalSyntheticLambda4(i2);
        stageCoordinator$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        optional.ifPresent(stageCoordinator$$ExternalSyntheticLambda4);
        logExit(i);
    }

    public CloseTaskResult closeTask(int i) {
        int sideStagePosition;
        if (!isSplitActive()) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[3]) {
                ProtoLogImpl_938057023.w(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 852667389571252035L, 1L, Long.valueOf(i), String.valueOf(CloseTaskResult.NOT_ACTIVE));
            }
            return CloseTaskResult.NOT_ACTIVE;
        }
        if (this.mSplitLayout.isCurrentlyDividerFlinging()) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[3]) {
                ProtoLogImpl_938057023.w(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 852667389571252035L, 1L, Long.valueOf(i), String.valueOf(CloseTaskResult.DIVIDER_FLINGING));
            }
            return CloseTaskResult.DIVIDER_FLINGING;
        }
        if (this.mSplitTransitions.mPendingDismiss != null) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[3]) {
                ProtoLogImpl_938057023.w(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 852667389571252035L, 1L, Long.valueOf(i), String.valueOf(CloseTaskResult.PENDING_DISMISS));
            }
            return CloseTaskResult.PENDING_DISMISS;
        }
        ActivityManager.RunningTaskInfo runningTaskInfo = this.mTaskOrganizer.getRunningTaskInfo(i);
        if (runningTaskInfo == null) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[3]) {
                ProtoLogImpl_938057023.w(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 852667389571252035L, 1L, Long.valueOf(i), String.valueOf(CloseTaskResult.NO_TASK_INFO));
            }
            return CloseTaskResult.NO_TASK_INFO;
        }
        StageTaskListener stageTaskListenerLambda$startAnimation$48 = lambda$startAnimation$48(runningTaskInfo);
        if (stageTaskListenerLambda$startAnimation$48 == null) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[3]) {
                ProtoLogImpl_938057023.w(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 852667389571252035L, 1L, Long.valueOf(i), String.valueOf(CloseTaskResult.NO_STAGE));
            }
            return CloseTaskResult.NO_STAGE;
        }
        if (this.mMainStage.containsTask(i)) {
            sideStagePosition = getMainStagePosition();
        } else {
            if (!this.mSideStage.containsTask(i)) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[3]) {
                    ProtoLogImpl_938057023.w(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 852667389571252035L, 1L, Long.valueOf(i), String.valueOf(CloseTaskResult.STAGE_POSITION_UNKNOWN));
                }
                return CloseTaskResult.STAGE_POSITION_UNKNOWN;
            }
            sideStagePosition = getSideStagePosition();
        }
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        windowContainerTransaction.removeTask(runningTaskInfo.token);
        stageTaskListenerLambda$startAnimation$48.markToBeVanished(i);
        if (stageTaskListenerLambda$startAnimation$48.areAllTasksToBeVanished()) {
            this.mSplitLayout.flingDividerToDismiss(sideStagePosition == 1, 2, windowContainerTransaction);
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[2]) {
                ProtoLogImpl_938057023.i(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -6053864114667045668L, 1L, Long.valueOf(i), String.valueOf(CloseTaskResult.CLOSED_TASK_SPLIT_DISMISSED));
            }
            return CloseTaskResult.CLOSED_TASK_SPLIT_DISMISSED;
        }
        this.mTransitions.startTransition(2, windowContainerTransaction, null);
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[2]) {
            ProtoLogImpl_938057023.i(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -6053864114667045668L, 1L, Long.valueOf(i), String.valueOf(CloseTaskResult.CLOSED_TASK_SPLIT_REMAINED));
        }
        return CloseTaskResult.CLOSED_TASK_SPLIT_REMAINED;
    }

    @VisibleForTesting
    public void dismissSplit(@SplitScreen.StageType int i, int i2) {
        if (isSplitActive()) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 3937840824344131371L, 0L, String.valueOf(SplitScreen.stageTypeToString(i)), String.valueOf(SplitScreenController.exitReasonToString(i2)));
            }
            clearSplitPairedInRecents(i2);
            WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
            prepareExitSplitScreen(i, windowContainerTransaction, i2);
            this.mSplitTransitions.startDismissTransition(windowContainerTransaction, this, i, i2);
            setSplitsVisible(false);
            logExit(i2);
        }
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    public void dismissSplitInBackground(int i) {
        dismissSplit(-1, i);
    }

    public void dismissSplitKeepingLastActiveStage(int i) {
        int i2 = this.mLastActiveStage;
        if (i2 == -1) {
            return;
        }
        dismissSplit(i2, i);
        this.mBreakOnNextWake = false;
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    public void dismissSplitScreen(int i, int i2) {
        if (isSplitActive()) {
            int currentStageTypeOfTask = getCurrentStageTypeOfTask(i);
            WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
            prepareExitSplitScreen(currentStageTypeOfTask, windowContainerTransaction, i2);
            this.mSplitTransitions.startDismissTransition(windowContainerTransaction, this, currentStageTypeOfTask, i2);
            setSideStagePosition(1, null);
            logExit(i2);
        }
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract, com.android.wm.shell.ShellTaskOrganizer.TaskListener
    public void dump(@NonNull PrintWriter printWriter, String str) {
        String strM = Bundler$$ExternalSyntheticOutline0.m(str, "  ");
        String strConcat = strM.concat("  ");
        StringBuilder sbM = ChangeList$$ExternalSyntheticOutline0.m(str);
        sbM.append(TAG);
        sbM.append(" mDisplayId=");
        StringBuilder sbM2 = BackAnimationController$$ExternalSyntheticOutline0.m(PipBoundsAlgorithm$$ExternalSyntheticOutline0.m(sbM, this.mDisplayId, printWriter, strM, "mDividerVisible="), this.mDividerVisible, printWriter, strM, "isSplitActive=");
        sbM2.append(isSplitActive());
        printWriter.println(sbM2.toString());
        StringBuilder sb = new StringBuilder();
        sb.append(strM);
        sb.append("mLastActiveStage=");
        StringBuilder sbM3 = PipBoundsAlgorithm$$ExternalSyntheticOutline0.m(sb, this.mLastActiveStage, printWriter, strM, "isSplitVisible=");
        sbM3.append(isSplitScreenVisible());
        printWriter.println(sbM3.toString());
        StringBuilder sb2 = new StringBuilder();
        sb2.append(strM);
        sb2.append("isLeftRightSplit=");
        sb2.append(this.mSplitLayout != null ? Boolean.valueOf(isLeftRightSplit()) : "null");
        printWriter.println(sb2.toString());
        printWriter.println(strConcat + "isActive=" + isSplitActive());
        if (this.mMainStage != null) {
            printWriter.println(strM.concat("MainStage"));
            printWriter.println(strConcat + "stagePosition=" + SplitScreenConstants.splitPositionToString(getMainStagePosition()));
            this.mMainStage.dump(printWriter, strConcat);
        }
        if (this.mSideStage != null) {
            printWriter.println(strM.concat("SideStage"));
            printWriter.println(strConcat + "stagePosition=" + SplitScreenConstants.splitPositionToString(getSideStagePosition()));
            this.mSideStage.dump(printWriter, strConcat);
        }
        SplitLayout splitLayout = this.mSplitLayout;
        if (splitLayout != null) {
            splitLayout.dump(printWriter, strConcat);
        }
        if (this.mPausingTasks.isEmpty()) {
            return;
        }
        StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(strConcat, "mPausingTasks=");
        sbM16m.append(this.mPausingTasks);
        printWriter.println(sbM16m.toString());
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    public boolean end() {
        return this.mSplitTransitions.end();
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    public void exitSplitScreenOnHide(boolean z) {
        this.mExitSplitScreenOnHide = z;
    }

    public void exitStage(@SplitScreenConstants.SplitPosition int i) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -5899788857091801169L, 1L, Long.valueOf(i));
        }
        this.mSplitLayout.flingDividerToDismiss(i == 1, 2, new WindowContainerTransaction());
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    public void finishEnterSplitScreen(SurfaceControl.Transaction transaction) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -3613640443892843881L, 0L, null);
        }
        this.mSplitLayout.updateStateWithCurrentPosition();
        this.mSplitLayout.update(null, true);
        this.mMainStage.getSplitDecorManager().inflate(this.mContext, this.mMainStage.mRootLeash);
        this.mSideStage.getSplitDecorManager().inflate(this.mContext, this.mSideStage.mRootLeash);
        setDividerVisibility(true, transaction);
        SurfaceControl dividerLeash = this.mSplitLayout.getDividerLeash();
        if (dividerLeash != null && dividerLeash.isValid()) {
            transaction.reparent(dividerLeash, this.mRootTaskLeash);
        }
        StageTaskListener stageTaskListener = this.mMainStage;
        transaction.reparent(stageTaskListener.mDimLayer, stageTaskListener.mRootLeash);
        StageTaskListener stageTaskListener2 = this.mSideStage;
        transaction.reparent(stageTaskListener2.mDimLayer, stageTaskListener2.mRootLeash);
        updateSurfaceBounds(this.mSplitLayout, transaction, false);
        transaction.show(this.mRootTaskLeash);
        setSplitsVisible(true);
        this.mIsDropEnteringSplitInvisible = false;
        this.mIsDropEnteringSplitVisible = false;
        this.mSkipEvictingMainStageChildren = false;
        this.mSplitRequest = null;
        updateRecentTasksSplitPair();
        this.mLogger.logEnter(this.mSplitLayout.getDividerPositionAsFraction(), getMainStagePosition(), this.mMainStage.getTopChildTaskUid(), getSideStagePosition(), this.mSideStage.getTopChildTaskUid(), isLeftRightSplit());
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    public int getActivateSplitPosition(TaskInfo taskInfo) {
        SplitRequest splitRequest = this.mSplitRequest;
        if (splitRequest != null && taskInfo != null) {
            int i = splitRequest.mActivateTaskId;
            if ((i == 0 || splitRequest.mActivateTaskId2 != taskInfo.taskId) && i != taskInfo.taskId) {
                String packageName = ComponentUtils.getPackageName(splitRequest.mStartIntent);
                String packageName2 = ComponentUtils.getPackageName(taskInfo.baseIntent);
                if (packageName != null && packageName.equals(packageName2)) {
                    return this.mSplitRequest.mActivatePosition;
                }
                String packageName3 = ComponentUtils.getPackageName(this.mSplitRequest.mStartIntent2);
                if (packageName3 != null && packageName3.equals(packageName2)) {
                    return this.mSplitRequest.mActivatePosition;
                }
            }
            return splitRequest.mActivatePosition;
        }
        return -1;
    }

    public StageTaskListener getBottomRightStage() {
        return this.mSideStagePosition == 0 ? this.mMainStage : this.mSideStage;
    }

    @Nullable
    public StageTaskListener getCurrentStageOfTask(int i) {
        if (this.mMainStage.containsTask(i)) {
            return this.mMainStage;
        }
        if (this.mSideStage.containsTask(i)) {
            return this.mSideStage;
        }
        return null;
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    @SplitScreen.StageType
    public int getCurrentStageTypeOfTask(int i) {
        return getStageType(getCurrentStageOfTask(i));
    }

    @Override // com.android.wm.shell.splitscreen.SplitMultiDisplayProvider
    public WindowContainerToken getDisplayRootForDisplayId(int i) {
        ActivityManager.RunningTaskInfo runningTaskInfo = this.mSplitRootTaskInfo;
        if (runningTaskInfo != null) {
            return runningTaskInfo.token;
        }
        return null;
    }

    public StageCoordinatorExt getExtImpl() {
        return this.mExtImpl;
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    public int getLastActiveStage() {
        return this.mLastActiveStage;
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    public SplitscreenEventLogger getLogger() {
        return this.mLogger;
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    @SplitScreenConstants.SplitPosition
    public int getMainStagePosition() {
        return SplitScreenUtils.reverseSplitPosition(this.mSideStagePosition);
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    public void getRefStageBounds(Rect rect, Rect rect2) {
        rect.set(this.mSplitLayout.getTopLeftRefBounds());
        rect2.set(this.mSplitLayout.getBottomRightRefBounds());
    }

    public RoundedCorner getRoundedCorner() {
        return this.mContext.getDisplay().getRoundedCorner(0);
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    @SplitScreenConstants.SplitPosition
    public int getSideStagePosition() {
        return this.mSideStagePosition;
    }

    public SurfaceControl getSplitContainerLayer() {
        return this.mRootTaskLeash;
    }

    @Override // com.android.wm.shell.common.split.SplitLayout.SplitLayoutHandler
    public int getSplitItemPosition(WindowContainerToken windowContainerToken) {
        if (windowContainerToken == null) {
            return -1;
        }
        if (this.mMainStage.containsToken(windowContainerToken)) {
            return getMainStagePosition();
        }
        if (this.mSideStage.containsToken(windowContainerToken)) {
            return getSideStagePosition();
        }
        return -1;
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    @SplitScreen.StageType
    public int getSplitItemStage(@Nullable WindowContainerToken windowContainerToken) {
        if (windowContainerToken == null) {
            return -1;
        }
        if (this.mMainStage.containsToken(windowContainerToken)) {
            return 0;
        }
        return this.mSideStage.containsToken(windowContainerToken) ? 1 : -1;
    }

    public SplitLayout getSplitLayout() {
        return this.mSplitLayout;
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    @SplitScreenConstants.SplitPosition
    public int getSplitPosition(int i) {
        if (this.mSideStage.getTopVisibleChildTaskId() == i) {
            return getSideStagePosition();
        }
        if (this.mMainStage.getTopVisibleChildTaskId() == i) {
            return getMainStagePosition();
        }
        return -1;
    }

    @SplitScreenConstants.SplitPosition
    public int getSplitPositionIgnoreVisible(int i) {
        if (this.mSideStage.getTopChildTaskId() == i) {
            return getSideStagePosition();
        }
        if (this.mMainStage.getTopChildTaskId() == i) {
            return getMainStagePosition();
        }
        return -1;
    }

    public ActivityManager.RunningTaskInfo getSplitRootTaskInfo() {
        return this.mSplitRootTaskInfo;
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    @VisibleForTesting
    public SplitScreenTransitions getSplitTransitions() {
        return this.mSplitTransitions;
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    public void getStageBounds(Rect rect, Rect rect2) {
        rect.set(this.mSplitLayout.getTopLeftBounds());
        rect2.set(this.mSplitLayout.getBottomRightBounds());
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    public int getTaskId(@SplitScreenConstants.SplitPosition int i) {
        if (i == -1) {
            return -1;
        }
        return this.mSideStagePosition == i ? this.mSideStage.getTopVisibleChildTaskId() : this.mMainStage.getTopVisibleChildTaskId();
    }

    public int getTaskIdAt(int i, int i2) {
        if (isSplitScreenVisible() && this.mDisplayId == i2) {
            this.mSplitLayout.getStageBounds(this.mTempRect1, this.mTempRect2);
            Rect rect = this.mTempRect1;
            if (i >= rect.left && i < rect.right) {
                return getTaskId(0);
            }
            Rect rect2 = this.mTempRect2;
            if (i >= rect2.left && i < rect2.right) {
                return getTaskId(1);
            }
        }
        return -1;
    }

    public StageTaskListener getTopLeftStage() {
        return this.mSideStagePosition == 0 ? this.mSideStage : this.mMainStage;
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    public void goToFullscreenFromSplit() {
        boolean z = true;
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -2439376142264352980L, 0L, null);
        }
        boolean zIsFocused = this.mMainStage.isFocused();
        int i = this.mSideStagePosition;
        if (!zIsFocused ? i != 0 : i != 1) {
            z = false;
        }
        this.mSplitLayout.flingDividerToDismiss(z, 11, new WindowContainerTransaction());
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    public void grantFocusToPosition(boolean z) {
        grantFocusToStage(this.mSideStagePosition == 1 ? z ? getMainStagePosition() : getSideStagePosition() : z ? getSideStagePosition() : getMainStagePosition());
    }

    public void grantFocusToStage(@SplitScreenConstants.SplitPosition int i) {
        try {
            this.mActivityTaskManager.setFocusedTask(getTaskId(i));
        } catch (RemoteException | NullPointerException e) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[4]) {
                ProtoLogImpl_938057023.e(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -7228576009982558496L, 0L, String.valueOf(e.getMessage()));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v7 */
    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public WindowContainerTransaction handleRequest(@NonNull IBinder iBinder, @Nullable TransitionRequestInfo transitionRequestInfo) {
        ?? r19;
        WindowContainerTransaction windowContainerTransaction;
        ActivityManager.RunningTaskInfo triggerTask = transitionRequestInfo.getTriggerTask();
        boolean z = false;
        TransitionRequestInfo.DisplayChange displayChange = null;
        if (triggerTask == null) {
            ActivityManager.RunningTaskInfo runningTaskInfo = this.mSplitRootTaskInfo;
            if (runningTaskInfo != null && runningTaskInfo.displayId == 0) {
                z = true;
            }
            if (!isSplitActive() || !z) {
                return null;
            }
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 914707202565812593L, 1L, Long.valueOf(transitionRequestInfo.getDebugId()));
            }
            if (transitionRequestInfo.getDisplayChanges() != null && !transitionRequestInfo.getDisplayChanges().isEmpty()) {
                displayChange = (TransitionRequestInfo.DisplayChange) transitionRequestInfo.getDisplayChanges().getFirst();
            }
            if (transitionRequestInfo.getType() == 6 && displayChange != null && displayChange.getStartRotation() != displayChange.getEndRotation()) {
                this.mSplitLayout.setFreezeDividerWindow(true);
            }
            if (transitionRequestInfo.getRemoteTransition() != null) {
                this.mSplitTransitions.setRemotePassThroughTransition(iBinder, transitionRequestInfo.getRemoteTransition());
            }
            return new WindowContainerTransaction();
        }
        if (triggerTask.displayId != this.mDisplayId && getCurrentStageTypeOfTask(triggerTask.taskId) == -1 && !isPendingEnter(iBinder)) {
            return null;
        }
        int type = transitionRequestInfo.getType();
        boolean zIsOpeningType = TransitionUtil.isOpeningType(type);
        ?? r6 = triggerTask.getWindowingMode() == 1;
        ?? r11 = this.mDesktopTasksController.isPresent() && this.mDesktopTasksController.get().isAnyDeskActive(this.mDisplayId, triggerTask.userId);
        ?? r12 = zIsOpeningType && this.mDesktopState.canEnterDesktopMode() && triggerTask.getWindowingMode() == 5;
        ?? r13 = transitionRequestInfo.getFullscreenRequestChange() != null;
        StageTaskListener stageTaskListenerLambda$startAnimation$48 = lambda$startAnimation$48(triggerTask);
        if (r13 == true) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 8313842807597644648L, 1L, Long.valueOf(transitionRequestInfo.getDebugId()));
            }
            return null;
        }
        if (r11 == true || r12 == true) {
            return null;
        }
        if (zIsOpeningType && r6 != false) {
            Optional optional = this.mRecentTasks;
            StageCoordinator$$ExternalSyntheticLambda11 stageCoordinator$$ExternalSyntheticLambda11 = new StageCoordinator$$ExternalSyntheticLambda11(3);
            stageCoordinator$$ExternalSyntheticLambda11.f$0 = triggerTask;
            VarHandle.storeStoreFence();
            optional.ifPresent(stageCoordinator$$ExternalSyntheticLambda11);
            logExit(13);
        }
        if (!isSplitActive()) {
            if (stageTaskListenerLambda$startAnimation$48 == null || !zIsOpeningType) {
                return null;
            }
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -8859917926934956411L, 1L, Long.valueOf(transitionRequestInfo.getDebugId()));
            }
            WindowContainerTransaction windowContainerTransaction2 = new WindowContainerTransaction();
            prepareEnterSplitScreen(windowContainerTransaction2);
            this.mSplitTransitions.setEnterTransition(iBinder, transitionRequestInfo.getRemoteTransition(), 1004, !this.mIsDropEnteringSplitInvisible, 1);
            return windowContainerTransaction2;
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -3120441554095620640L, 1L, Long.valueOf(transitionRequestInfo.getDebugId()));
        }
        StageTaskListener stageTaskListener = this.mMainStage;
        StageTaskListener stageTaskListener2 = this.mSideStage;
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            windowContainerTransaction = null;
            r19 = r6;
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 2314694263264721062L, 81L, Long.valueOf(triggerTask.taskId), String.valueOf(Transitions.transitTypeToString(type)), Long.valueOf(stageTaskListener.getChildCount()), Long.valueOf(stageTaskListener2.getChildCount()));
        } else {
            r19 = r6;
            windowContainerTransaction = null;
        }
        WindowContainerTransaction windowContainerTransaction3 = new WindowContainerTransaction();
        if (stageTaskListenerLambda$startAnimation$48 != null) {
            if (TransitionUtil.isClosingType(type) && stageTaskListenerLambda$startAnimation$48.getChildCount() == 1) {
                int i = getStageType(stageTaskListenerLambda$startAnimation$48) == 0 ? 1 : 0;
                prepareExitSplitScreen(i, windowContainerTransaction3, 2);
                this.mSplitTransitions.setDismissTransition(iBinder, i, 2);
            } else if (!isSplitScreenVisible() && zIsOpeningType) {
                prepareEnterSplitScreen(windowContainerTransaction3);
                this.mSplitTransitions.setEnterTransition(iBinder, transitionRequestInfo.getRemoteTransition(), 1004, !this.mIsDropEnteringSplitInvisible, 1);
            } else if (isSplitScreenVisible() && zIsOpeningType && requestHasLaunchAdjacentFlag(transitionRequestInfo)) {
                if (this.mSplitLayout.calculateCurrentSnapPosition() != 1) {
                    this.mSplitTransitions.setEnterTransition(iBinder, transitionRequestInfo.getRemoteTransition(), 1005, true, 1);
                }
            } else if (r19 != false) {
                isSplitScreenVisible();
            }
        } else if (zIsOpeningType && r19 == true) {
            if (isHomeOrRecents(triggerTask)) {
                return windowContainerTransaction;
            }
            if (isLastTaskInAnyStage(triggerTask.taskId)) {
                if (triggerTask.displayId != this.mDisplayId) {
                    int i2 = getCurrentStageTypeOfTask(triggerTask.taskId) != 0 ? 0 : 1;
                    prepareExitSplitScreen(i2, windowContainerTransaction3, 13);
                    this.mSplitTransitions.setDismissTransition(iBinder, i2, 13);
                    windowContainerTransaction3.setWindowingMode(triggerTask.token, SplitScreenUtils.getTargetWindowingModeWhenExitSplit(this.mRootTDAOrganizer, triggerTask.displayId));
                    windowContainerTransaction3.setBounds(triggerTask.token, windowContainerTransaction);
                    return windowContainerTransaction3;
                }
                prepareExitSplitScreen(-1, windowContainerTransaction3, 13);
            }
        } else if (type == 8 && triggerTask.topActivity != null && isSplitScreenVisible()) {
            int i3 = !triggerTask.topActivity.equals(this.mMainStage.mRootTaskInfo.topActivity) ? 1 : 0;
            prepareExitSplitScreen(i3, windowContainerTransaction3, 8);
            this.mSplitTransitions.setDismissTransition(iBinder, i3, 8);
        }
        if (!windowContainerTransaction3.isEmpty()) {
            return windowContainerTransaction3;
        }
        if (!isSplitScreenVisible()) {
            return null;
        }
        boolean z2 = (this.mMainStage.getChildCount() == 0 || this.mSideStage.getChildCount() == 0) ? false : true;
        if (requestHasLaunchAdjacentFlag(transitionRequestInfo) && z2) {
            return null;
        }
        return windowContainerTransaction3;
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    public void handleUnsupportedSplitStart() {
        Toast toast = this.mSplitUnsupportedToast;
        if (toast != null) {
            toast.show();
        } else if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[3]) {
            ProtoLogImpl_938057023.w(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 5800016089034275528L, 0L, null);
        }
        notifySplitAnimationStatus(false);
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    public boolean hasEmptyStage() {
        return this.mMainStage.getChildCount() == 0 || this.mSideStage.getChildCount() == 0;
    }

    public boolean isDividerFlinging() {
        return this.mSplitLayout.isCurrentlyDividerFlinging();
    }

    public boolean isHomeOrRecents(TaskInfo taskInfo) {
        return taskInfo.getActivityType() == 2 || taskInfo.getActivityType() == 3;
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    public boolean isLaunchToSplit(TaskInfo taskInfo) {
        return getActivateSplitPosition(taskInfo) != -1;
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    public boolean isLeftRightSplit() {
        SplitLayout splitLayout = this.mSplitLayout;
        return splitLayout != null && splitLayout.isLeftRightSplit();
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    public boolean isPendingEnter(IBinder iBinder) {
        return this.mSplitTransitions.isPendingEnter(iBinder);
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    public boolean isRootOrStageRoot(int i) {
        ActivityManager.RunningTaskInfo runningTaskInfo = this.mSplitRootTaskInfo;
        return (runningTaskInfo != null && runningTaskInfo.taskId == i) || this.mMainStage.isRootTaskId(i) || this.mSideStage.isRootTaskId(i);
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    public boolean isSplitActive() {
        return this.mMainStage.isActive();
    }

    public boolean isSplitScreenFocused() {
        if (isSplitActive() && isSplitScreenVisible()) {
            return this.mMainStage.isFocused() || this.mSideStage.isFocused();
        }
        return false;
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    public boolean isSplitScreenVisible() {
        return this.mSideStage.mVisible && this.mMainStage.mVisible;
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    public boolean isStatusBarImmersive() {
        return this.mStatusBarHider.isStatusBarImmersive();
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    public boolean isTaskOnSplitDisplay(@NonNull TaskInfo taskInfo) {
        return taskInfo.displayId == this.mDisplayId;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public void mergeAnimation(IBinder iBinder, TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, IBinder iBinder2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -7527927886439366740L, 1L, Long.valueOf(transitionInfo.getDebugId()));
        }
        this.mSplitTransitions.mergeAnimation(iBinder, transitionInfo, transaction, transaction2, iBinder2, transitionFinishCallback);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void moveTaskToFullscreen(int r9, int r10) {
        /*
            r8 = this;
            boolean[] r0 = com.android.internal.protolog.ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled
            r1 = 1
            boolean r0 = r0[r1]
            if (r0 == 0) goto L14
            com.android.wm.shell.protolog.ShellProtoLogGroup r2 = com.android.wm.shell.protolog.ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN
            r5 = 0
            r7 = 0
            r3 = -4495304678011028405(0xc19d783666003c4b, double:-1.2360437750023E8)
            com.android.internal.protolog.ProtoLogImpl_938057023.d(r2, r3, r5, r7)
        L14:
            com.android.wm.shell.splitscreen.StageTaskListener r0 = r8.mMainStage
            boolean r0 = r0.containsTask(r9)
            r2 = 0
            if (r0 == 0) goto L23
            int r9 = r8.mSideStagePosition
            if (r9 != 0) goto L30
        L21:
            r2 = r1
            goto L30
        L23:
            com.android.wm.shell.splitscreen.StageTaskListener r0 = r8.mSideStage
            boolean r9 = r0.containsTask(r9)
            if (r9 == 0) goto L3c
            int r9 = r8.mSideStagePosition
            if (r9 != r1) goto L30
            goto L21
        L30:
            com.android.wm.shell.common.split.SplitLayout r8 = r8.mSplitLayout
            r9 = r2 ^ 1
            android.window.WindowContainerTransaction r0 = new android.window.WindowContainerTransaction
            r0.<init>()
            r8.flingDividerToDismiss(r9, r10, r0)
        L3c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.splitscreen.StageCoordinator.moveTaskToFullscreen(int, int):void");
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    public boolean moveToStage(ActivityManager.RunningTaskInfo runningTaskInfo, @SplitScreenConstants.SplitPosition int i, WindowContainerTransaction windowContainerTransaction) {
        int i2;
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            i2 = i;
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 6885829087230506992L, 21L, Long.valueOf(runningTaskInfo.taskId), Long.valueOf(i2), Long.valueOf(runningTaskInfo.displayId));
        } else {
            i2 = i;
        }
        prepareEnterSplitScreen(windowContainerTransaction, runningTaskInfo, i2, false, -1);
        this.mSplitTransitions.startEnterTransition(3, windowContainerTransaction, null, this, isSplitScreenVisible() ? 1005 : 1004, !this.mIsDropEnteringSplitInvisible, 1);
        this.mIsDropEnteringSplitInvisible = false;
        this.mSkipEvictingMainStageChildren = false;
        return true;
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    public void notifySplitAnimationStatus(boolean z) {
        Executor executor;
        if (this.mSplitInvocationListener == null || (executor = this.mSplitInvocationListenerExecutor) == null) {
            return;
        }
        StageCoordinator$$ExternalSyntheticLambda36 stageCoordinator$$ExternalSyntheticLambda36 = new StageCoordinator$$ExternalSyntheticLambda36();
        stageCoordinator$$ExternalSyntheticLambda36.f$0 = this;
        stageCoordinator$$ExternalSyntheticLambda36.f$1 = z;
        VarHandle.storeStoreFence();
        executor.execute(stageCoordinator$$ExternalSyntheticLambda36);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004f  */
    @Override // com.android.wm.shell.splitscreen.StageTaskListener.StageListenerCallbacks
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onChildTaskMovedToBubble(com.android.wm.shell.splitscreen.StageTaskListener r10, int r11) {
        /*
            r9 = this;
            int r0 = r10.getChildCount()
            r1 = 1
            if (r0 == 0) goto L38
            boolean[] r9 = com.android.internal.protolog.ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled
            boolean r9 = r9[r1]
            if (r9 == 0) goto L37
            long r0 = (long) r11
            int r9 = r10.getId()
            java.lang.String r9 = com.android.wm.shell.splitscreen.SplitScreen.stageTypeToString(r9)
            java.lang.String r9 = java.lang.String.valueOf(r9)
            int r10 = r10.getChildCount()
            long r10 = (long) r10
            com.android.wm.shell.protolog.ShellProtoLogGroup r2 = com.android.wm.shell.protolog.ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.Long r10 = java.lang.Long.valueOf(r10)
            java.lang.Object[] r7 = new java.lang.Object[]{r0, r9, r10}
            r3 = -8838315189252047504(0x8557ff29abb13d70, double:-6.4549984488279935E-283)
            r5 = 17
            com.android.internal.protolog.ProtoLogImpl_938057023.d(r2, r3, r5, r7)
        L37:
            return
        L38:
            boolean r0 = r9.isSplitScreenVisible()
            if (r0 == 0) goto L4f
            com.android.wm.shell.splitscreen.StageTaskListener r0 = r9.mMainStage
            if (r10 != r0) goto L44
            com.android.wm.shell.splitscreen.StageTaskListener r0 = r9.mSideStage
        L44:
            int r2 = r0.getChildCount()
            if (r2 <= 0) goto L4f
            int r0 = r0.getId()
            goto L50
        L4f:
            r0 = -1
        L50:
            boolean[] r2 = com.android.internal.protolog.ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled
            boolean r1 = r2[r1]
            if (r1 == 0) goto L7f
            long r1 = (long) r11
            int r10 = r10.getId()
            java.lang.String r10 = com.android.wm.shell.splitscreen.SplitScreen.stageTypeToString(r10)
            java.lang.String r10 = java.lang.String.valueOf(r10)
            java.lang.String r11 = com.android.wm.shell.splitscreen.SplitScreen.stageTypeToString(r0)
            java.lang.String r11 = java.lang.String.valueOf(r11)
            com.android.wm.shell.protolog.ShellProtoLogGroup r3 = com.android.wm.shell.protolog.ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            java.lang.Object[] r8 = new java.lang.Object[]{r1, r10, r11}
            r4 = 5849462763602721660(0x512d7764476a3b7c, double:1.118035310824019E83)
            r6 = 1
            com.android.internal.protolog.ProtoLogImpl_938057023.d(r3, r4, r6, r8)
        L7f:
            r10 = 14
            r9.dismissSplit(r0, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.splitscreen.StageCoordinator.onChildTaskMovedToBubble(com.android.wm.shell.splitscreen.StageTaskListener, int):void");
    }

    @Override // com.android.wm.shell.splitscreen.StageTaskListener.StageListenerCallbacks
    public void onChildTaskStatusChanged(StageTaskListener stageTaskListener, int i, boolean z, boolean z2) {
        int i2 = 1;
        int i3 = z ? stageTaskListener == this.mSideStage ? 1 : 0 : -1;
        if (i3 == 0) {
            this.mLogger.logMainStageAppChange(getMainStagePosition(), this.mMainStage.getTopChildTaskUid(), isLeftRightSplit());
        } else if (i3 == 1) {
            this.mLogger.logSideStageAppChange(getSideStagePosition(), this.mSideStage.getTopChildTaskUid(), isLeftRightSplit());
        }
        if (z) {
            updateRecentTasksSplitPair();
        } else if (this.mMainStage.getChildCount() == 0 && this.mSideStage.getChildCount() == 0) {
            Optional<RecentTasksController> optional = this.mRecentTasks;
            StageCoordinator$$ExternalSyntheticLambda21 stageCoordinator$$ExternalSyntheticLambda21 = new StageCoordinator$$ExternalSyntheticLambda21(i2);
            stageCoordinator$$ExternalSyntheticLambda21.f$0 = i;
            VarHandle.storeStoreFence();
            optional.ifPresent(stageCoordinator$$ExternalSyntheticLambda21);
            dismissSplitScreen(-1, 6);
        }
        for (int size = this.mListeners.size() - 1; size >= 0; size--) {
            this.mListeners.get(size).onTaskStageChanged(i, i3, z2);
        }
    }

    @Override // com.android.wm.shell.common.DisplayChangeController.OnDisplayChangingListener
    public void onDisplayChange(int i, int i2, int i3, @Nullable DisplayAreaInfo displayAreaInfo, WindowContainerTransaction windowContainerTransaction) throws Resources.NotFoundException {
        ActivityManager.RunningTaskInfo runningTaskInfo = this.mSplitRootTaskInfo;
        if (runningTaskInfo == null) {
            return;
        }
        boolean z = runningTaskInfo.displayId == i;
        if (i == 0 && isSplitActive() && z) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -6802425196666471292L, 21L, Long.valueOf(i), Long.valueOf(i2), Long.valueOf(i3), String.valueOf(displayAreaInfo != null ? displayAreaInfo.configuration : null));
            }
            SplitLayout splitLayout = this.mSplitLayout;
            if (displayAreaInfo != null) {
                splitLayout.updateConfiguration(displayAreaInfo.configuration, i);
            } else {
                splitLayout.rotateTo(i3);
            }
            updateWindowBounds(this.mSplitLayout, windowContainerTransaction);
            sendOnBoundsChanged();
        }
    }

    @Override // com.android.wm.shell.common.split.SplitLayout.SplitLayoutHandler
    public void onDoubleTappedDivider() {
        switchSplitPosition("double tap");
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    public void onDroppedToSplit(@SplitScreenConstants.SplitPosition int i, InstanceId instanceId) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 3250015241683482964L, 1L, Long.valueOf(i));
        }
        if (isSplitScreenVisible()) {
            this.mIsDropEnteringSplitVisible = true;
        } else {
            this.mIsDropEnteringSplitInvisible = true;
            this.mSkipEvictingMainStageChildren = true;
        }
        this.mLogger.enterRequestedByDrag(i, instanceId);
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    public void onExitingSplit() {
        setSplitsVisible(false);
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    @VisibleForTesting
    public void onFoldedStateChanged(boolean z) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -665186314396288994L, 3L, Boolean.valueOf(z));
        }
        if (!z) {
            this.mBreakOnNextWake = false;
        } else {
            recordLastActiveStage();
            this.mBreakOnNextWake = willSleepOnFold();
        }
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    public void onKeyguardStateChanged(boolean z, boolean z2) {
        this.mKeyguardActive = z;
        this.mExtImpl.onKeyguardVisibilityChanged(z);
        if (isSplitActive()) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -468740076483298004L, 15L, Boolean.valueOf(z), Boolean.valueOf(z2));
            }
            setDividerVisibility(!this.mKeyguardActive, null);
        }
    }

    @Override // com.android.wm.shell.common.split.SplitLayout.SplitLayoutHandler
    public void onLayoutPositionChanging(SplitLayout splitLayout) {
        SurfaceControl.Transaction transactionAcquire = this.mTransactionPool.acquire();
        transactionAcquire.setFrameTimelineVsync(Choreographer.getInstance().getVsyncId());
        updateSurfaceBounds(splitLayout, transactionAcquire, false);
        transactionAcquire.apply();
        this.mTransactionPool.release(transactionAcquire);
    }

    @Override // com.android.wm.shell.common.split.SplitLayout.SplitLayoutHandler
    public void onLayoutSizeChanged(SplitLayout splitLayout) {
        int i = 1;
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 4982149234074334951L, 0L, null);
        }
        this.mShowDecorImmediately = false;
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        if (!updateWindowBounds(splitLayout, windowContainerTransaction)) {
            SurfaceControl.Transaction transactionAcquire = this.mTransactionPool.acquire();
            this.mMainStage.onResized(transactionAcquire);
            this.mSideStage.onResized(transactionAcquire);
            this.mTransactionPool.release(transactionAcquire);
            return;
        }
        ArrayList arrayList = new ArrayList();
        SplitDecorManager splitDecorManager = this.mMainStage.getSplitDecorManager();
        SplitDecorManager splitDecorManager2 = this.mSideStage.getSplitDecorManager();
        if (splitDecorManager != null) {
            arrayList.add(splitDecorManager);
        }
        if (splitDecorManager2 != null) {
            arrayList.add(splitDecorManager2);
        }
        sendOnBoundsChanged();
        this.mSplitLayout.setDividerInteractive(false, false, "onSplitResizeStart");
        SplitScreenTransitions splitScreenTransitions = this.mSplitTransitions;
        StageCoordinator$$ExternalSyntheticLambda33 stageCoordinator$$ExternalSyntheticLambda33 = new StageCoordinator$$ExternalSyntheticLambda33();
        stageCoordinator$$ExternalSyntheticLambda33.f$0 = this;
        stageCoordinator$$ExternalSyntheticLambda33.f$1 = arrayList;
        VarHandle.storeStoreFence();
        StageCoordinator$$ExternalSyntheticLambda29 stageCoordinator$$ExternalSyntheticLambda29 = new StageCoordinator$$ExternalSyntheticLambda29(i);
        stageCoordinator$$ExternalSyntheticLambda29.f$0 = this;
        VarHandle.storeStoreFence();
        splitScreenTransitions.startResizeTransition(windowContainerTransaction, this, stageCoordinator$$ExternalSyntheticLambda33, stageCoordinator$$ExternalSyntheticLambda29);
        int iCalculateCurrentSnapPosition = splitLayout.calculateCurrentSnapPosition();
        if (iCalculateCurrentSnapPosition == 3) {
            grantFocusToPosition(true);
        } else if (iCalculateCurrentSnapPosition == 4) {
            grantFocusToPosition(false);
        }
        this.mLogger.logResize(this.mSplitLayout.getDividerPositionAsFraction());
    }

    @Override // com.android.wm.shell.common.split.SplitLayout.SplitLayoutHandler
    public void onLayoutSizeChanging(SplitLayout splitLayout, int i, int i2, boolean z) {
        SurfaceControl.Transaction transactionAcquire = this.mTransactionPool.acquire();
        transactionAcquire.setFrameTimelineVsync(Choreographer.getInstance().getVsyncId());
        updateSurfaceBounds(splitLayout, transactionAcquire, z);
        getMainStageBounds(this.mTempRect1);
        getSideStageBounds(this.mTempRect2);
        Rect rootBounds = this.mSplitLayout.getRootBounds();
        this.mMainStage.onResizing(this.mTempRect1, this.mTempRect2, rootBounds, transactionAcquire, i, i2, this.mShowDecorImmediately);
        this.mSideStage.onResizing(this.mTempRect2, this.mTempRect1, rootBounds, transactionAcquire, i, i2, this.mShowDecorImmediately);
        transactionAcquire.apply();
        this.mTransactionPool.release(transactionAcquire);
    }

    @Override // com.android.wm.shell.splitscreen.StageTaskListener.StageListenerCallbacks
    public void onNoLongerSupportMultiWindow(StageTaskListener stageTaskListener, ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 8876191938084552299L, 0L, String.valueOf(runningTaskInfo));
        }
        if (isSplitActive()) {
            int i = this.mMainStage == stageTaskListener ? 1 : 0;
            boolean zIsSplitScreenVisible = isSplitScreenVisible();
            int i2 = zIsSplitScreenVisible ? i ^ 1 : -1;
            WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
            prepareExitSplitScreen(i2, windowContainerTransaction, 1);
            clearSplitPairedInRecents(1);
            this.mSplitTransitions.startDismissTransition(windowContainerTransaction, this, i2, 1);
            Log.w(TAG, SplitScreenUtils.splitFailureMessage("onNoLongerSupportMultiWindow", "app package " + runningTaskInfo.baseIntent.getComponent() + " does not support splitscreen, or is a controlled activity type"));
            if (zIsSplitScreenVisible) {
                handleUnsupportedSplitStart();
            }
        }
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    public void onPipExpandToSplit(WindowContainerTransaction windowContainerTransaction, ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 241889366381180208L, 0L, String.valueOf(runningTaskInfo));
        }
        prepareEnterSplitScreen(windowContainerTransaction, runningTaskInfo, getActivateSplitPosition(runningTaskInfo), false, -1);
        if (!isSplitScreenVisible() || this.mSplitRequest == null) {
            return;
        }
        (getMainStagePosition() == this.mSplitRequest.mActivatePosition ? this.mMainStage : this.mSideStage).evictOtherChildren(windowContainerTransaction, Set.of(Integer.valueOf(runningTaskInfo.taskId)));
    }

    public void onRecentsInSplitAnimationCanceled(@Nullable TransitionInfo transitionInfo) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -6931743103654743905L, 0L, null);
        }
        if (TransitionUtil.isHomeTransitionEndingOnDisplay(transitionInfo, this.mDisplayId)) {
            this.mSplitLayout.setRecentsAnimating(false);
        }
        this.mPausingTasks.clear();
        setSplitsVisible(false);
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        windowContainerTransaction.setReparentLeafTaskIfRelaunch(this.mSplitRootTaskInfo.token, true);
        this.mTaskOrganizer.applyTransaction(windowContainerTransaction);
    }

    public void onRecentsInSplitAnimationFinishing(boolean z, @NonNull WindowContainerTransaction windowContainerTransaction, @NonNull SurfaceControl.Transaction transaction, @Nullable TransitionInfo transitionInfo) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -7098334258329928429L, 3L, Boolean.valueOf(z));
        }
        if (TransitionUtil.isHomeTransitionEndingOnDisplay(transitionInfo, this.mDisplayId)) {
            this.mSplitLayout.setRecentsAnimating(false);
        }
        this.mPausingTasks.clear();
        if (!z) {
            setSplitsVisible(false);
            windowContainerTransaction.setReparentLeafTaskIfRelaunch(this.mSplitRootTaskInfo.token, true);
            return;
        }
        StageTaskListener stageTaskListener = this.mMainStage;
        transaction.reparent(stageTaskListener.mDimLayer, stageTaskListener.mRootLeash);
        StageTaskListener stageTaskListener2 = this.mSideStage;
        transaction.reparent(stageTaskListener2.mDimLayer, stageTaskListener2.mRootLeash);
        transaction.setLayer(this.mMainStage.mDimLayer, SplitLayout.RESTING_DIM_LAYER);
        transaction.setLayer(this.mSideStage.mDimLayer, SplitLayout.RESTING_DIM_LAYER);
        updateSurfaceBounds(this.mSplitLayout, transaction, false);
        SurfaceControl dividerLeash = this.mSplitLayout.getDividerLeash();
        if (dividerLeash == null || !dividerLeash.isValid()) {
            Slog.w(TAG, "divider leash was released or not be created!");
            return;
        }
        transaction.reparent(dividerLeash, this.mRootTaskLeash);
        setDividerVisibility(true, transaction);
        this.mSplitLayout.populateTouchZones();
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    public void onRecentsInSplitAnimationStart(TransitionInfo transitionInfo) {
        int i;
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -5213330322118069807L, 1L, Long.valueOf(transitionInfo.getDebugId()));
        }
        if (isSplitScreenVisible()) {
            if (TransitionUtil.isHomeTransitionEndingOnDisplay(transitionInfo, this.mDisplayId)) {
                this.mSplitLayout.setRecentsAnimating(true);
            }
            for (int i2 = 0; i2 < transitionInfo.getChanges().size(); i2++) {
                TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(i2);
                if (TransitionUtil.isClosingType(change.getMode()) && change.getTaskInfo() != null && (this.mMainStage.getTopVisibleChildTaskId() == (i = change.getTaskInfo().taskId) || this.mSideStage.getTopVisibleChildTaskId() == i)) {
                    this.mPausingTasks.add(Integer.valueOf(i));
                }
            }
        }
        addDividerBarToTransition(transitionInfo, false);
        addAllDimLayersToTransition(transitionInfo, false);
        this.mSplitLayout.removeTouchZones();
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    public void onRecentsPairToPairAnimationFinish(WindowContainerTransaction windowContainerTransaction) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 3838958226342231619L, 0L, null);
        }
        for (int size = this.mPausingTasks.size() - 1; size >= 0; size--) {
            int iIntValue = this.mPausingTasks.get(size).intValue();
            if (this.mMainStage.containsTask(iIntValue)) {
                this.mMainStage.evictChild(windowContainerTransaction, iIntValue, "recentsPairToPair");
            } else if (this.mSideStage.containsTask(iIntValue)) {
                this.mSideStage.evictChild(windowContainerTransaction, iIntValue, "recentsPairToPair");
            }
        }
        if (this.mSplitTransitions.mPendingEnter == null) {
            this.mPausingTasks.clear();
            updateRecentTasksSplitPair();
        }
    }

    @Override // com.android.wm.shell.splitscreen.StageTaskListener.StageListenerCallbacks
    @VisibleForTesting
    public void onRootTaskAppeared() {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 3196764427582911387L, 60L, String.valueOf(this.mSplitRootTaskInfo), Boolean.valueOf(this.mMainStage.mHasRootTask), Boolean.valueOf(this.mSideStage.mHasRootTask));
        }
        int i = 0;
        boolean z = (this.mMainStage.mHasRootTask && this.mSideStage.mHasRootTask) ? false : true;
        if (this.mSplitRootTaskInfo == null || z) {
            return;
        }
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        windowContainerTransaction.reparent(this.mMainStage.mRootTaskInfo.token, this.mSplitRootTaskInfo.token, true);
        windowContainerTransaction.reparent(this.mSideStage.mRootTaskInfo.token, this.mSplitRootTaskInfo.token, true);
        windowContainerTransaction.setDisallowOverrideBoundsForChildren(this.mMainStage.mRootTaskInfo.token, true);
        windowContainerTransaction.setDisallowOverrideBoundsForChildren(this.mSideStage.mRootTaskInfo.token, true);
        windowContainerTransaction.setDisallowOverrideWindowingModeForChildren(this.mMainStage.mRootTaskInfo.token, true);
        windowContainerTransaction.setDisallowOverrideWindowingModeForChildren(this.mSideStage.mRootTaskInfo.token, true);
        setRootForceTranslucent(true, windowContainerTransaction);
        windowContainerTransaction.setAdjacentRoots(new WindowContainerToken[]{this.mMainStage.mRootTaskInfo.token, this.mSideStage.mRootTaskInfo.token});
        this.mSplitLayout.getInvisibleBounds(this.mTempRect1);
        windowContainerTransaction.setBounds(this.mSideStage.mRootTaskInfo.token, this.mTempRect1);
        this.mSyncQueue.queue(windowContainerTransaction);
        SyncTransactionQueue syncTransactionQueue = this.mSyncQueue;
        StageCoordinator$$ExternalSyntheticLambda8 stageCoordinator$$ExternalSyntheticLambda8 = new StageCoordinator$$ExternalSyntheticLambda8(i);
        stageCoordinator$$ExternalSyntheticLambda8.f$0 = this;
        VarHandle.storeStoreFence();
        syncTransactionQueue.runInSync(stageCoordinator$$ExternalSyntheticLambda8);
        this.mLaunchAdjacentController.setLaunchAdjacentRoot(this.mSideStage.mRootTaskInfo.token);
    }

    @Override // com.android.wm.shell.splitscreen.StageTaskListener.StageListenerCallbacks
    public void onRootTaskVanished() {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -8718789868823431286L, 0L, null);
        }
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        this.mLaunchAdjacentController.clearLaunchAdjacentRoot();
        applyExitSplitScreen(null, windowContainerTransaction, 6);
        this.mDisplayInsetsController.removeInsetsChangedListener(this.mSplitRootTaskInfo.displayId, this.mSplitLayout);
    }

    @Override // com.android.wm.shell.common.split.SplitLayout.SplitLayoutHandler
    public void onSnappedToDismiss(boolean z, int i, WindowContainerTransaction windowContainerTransaction) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -5678120486275894442L, 3L, Boolean.valueOf(z), String.valueOf(SplitScreenController.exitReasonToString(i)));
        }
        int i2 = this.mSideStagePosition;
        int i3 = 0;
        if (!z ? i2 == 0 : i2 == 1) {
            i3 = 1;
        }
        int i4 = i3 ^ 1;
        (i3 != 0 ? this.mMainStage : this.mSideStage).resetBounds(windowContainerTransaction);
        prepareExitSplitScreen(i4, windowContainerTransaction, 4);
        ActivityManager.RunningTaskInfo runningTaskInfo = this.mSplitRootTaskInfo;
        if (runningTaskInfo != null) {
            windowContainerTransaction.setDoNotPip(runningTaskInfo.token);
        }
        this.mSplitTransitions.startDismissTransition(windowContainerTransaction, this, i4, 4);
    }

    public void onSplitScreenEnter() {
    }

    public void onSplitScreenExit() {
    }

    @Override // com.android.wm.shell.splitscreen.StageTaskListener.StageListenerCallbacks
    public void onStageVisibilityChanged(StageTaskListener stageTaskListener) {
        if (isSplitActive()) {
            boolean z = this.mSideStage.mVisible;
            boolean z2 = this.mMainStage.mVisible;
            if (z2 != z) {
                return;
            }
            if (!z2 && this.mExitSplitScreenOnHide) {
                exitSplitScreen(null, 5);
                return;
            }
            WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
            if (z2) {
                clearRequestIfPresented();
                windowContainerTransaction.setReparentLeafTaskIfRelaunch(this.mSplitRootTaskInfo.token, false);
                setRootForceTranslucent(false, windowContainerTransaction);
            } else {
                windowContainerTransaction.setReparentLeafTaskIfRelaunch(this.mSplitRootTaskInfo.token, true);
                setRootForceTranslucent(true, windowContainerTransaction);
            }
            this.mSyncQueue.queue(windowContainerTransaction);
            setDividerVisibility(z2, null);
        }
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    public void onStartedGoingToSleep() {
        this.mExtImpl.onStartedGoingToSleep();
        recordLastActiveStage();
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    public void onStartedWakingUp() {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -7075086966267693690L, 0L, null);
        }
        this.mExtImpl.onStartedWakingUp();
        if (this.mBreakOnNextWake) {
            dismissSplitKeepingLastActiveStage(3);
        }
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskAppearedListener
    public void onTaskAppeared(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl) {
        int i;
        if (this.mSplitRootTaskInfo != null || runningTaskInfo.hasParentTask()) {
            StageCoordinator$$ExternalSyntheticBUOutline0.m(this, "\n Unknown task appeared: ", runningTaskInfo);
            return;
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 141305615486892765L, 0L, String.valueOf(runningTaskInfo));
        }
        this.mSplitRootTaskInfo = runningTaskInfo;
        this.mRootTaskLeash = surfaceControl;
        if (this.mSplitLayout == null) {
            i = 4;
            SplitLayout splitLayout = new SplitLayout(DebugInfo$$ExternalSyntheticOutline0.m(new StringBuilder(), TAG, "SplitDivider"), this.mContext, this.mSplitRootTaskInfo.configuration, this, this.mParentContainerCallbacks, this.mDisplayController, this.mDisplayImeController, this.mTaskOrganizer, runningTaskInfo.displayId == 0 ? 4 : 2, this.mSplitState, this.mMainHandler, this.mStatusBarHider, this.mDesktopState, this.mMSDLPlayer);
            this.mSplitLayout = splitLayout;
            this.mDisplayInsetsController.addInsetsChangedListener(this.mDisplayId, splitLayout);
        } else {
            i = 4;
        }
        Optional<PackageUpdateController> optional = this.mPackageUpdateController;
        StageCoordinator$$ExternalSyntheticLambda11 stageCoordinator$$ExternalSyntheticLambda11 = new StageCoordinator$$ExternalSyntheticLambda11(i);
        stageCoordinator$$ExternalSyntheticLambda11.f$0 = runningTaskInfo;
        VarHandle.storeStoreFence();
        optional.ifPresent(stageCoordinator$$ExternalSyntheticLambda11);
        onRootTaskAppeared();
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskInfoChangedListener
    public void onTaskInfoChanged(ActivityManager.RunningTaskInfo runningTaskInfo) {
        ActivityManager.RunningTaskInfo runningTaskInfo2 = this.mSplitRootTaskInfo;
        if (runningTaskInfo2 == null || runningTaskInfo2.taskId != runningTaskInfo.taskId) {
            StageCoordinator$$ExternalSyntheticBUOutline0.m(this, "\n Unknown task info changed: ", runningTaskInfo);
            return;
        }
        this.mSplitRootTaskInfo = runningTaskInfo;
        if (this.mSplitLayout != null && isSplitActive() && this.mSplitLayout.updateConfiguration(runningTaskInfo.configuration, runningTaskInfo.displayId)) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 808996695524260386L, 1L, Long.valueOf(runningTaskInfo.taskId));
            }
            this.mIsDividerRemoteAnimating = false;
            this.mSplitLayout.update(null, false);
            onLayoutSizeChanged(this.mSplitLayout);
        }
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskVanishedListener
    public void onTaskVanished(ActivityManager.RunningTaskInfo runningTaskInfo) {
        int i = 1;
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 6301854730259805020L, 0L, String.valueOf(runningTaskInfo));
        }
        if (this.mSplitRootTaskInfo == null) {
            StageCoordinator$$ExternalSyntheticBUOutline0.m(this, "\n Unknown task vanished: ", runningTaskInfo);
            return;
        }
        Optional<PackageUpdateController> optional = this.mPackageUpdateController;
        StageCoordinator$$ExternalSyntheticLambda11 stageCoordinator$$ExternalSyntheticLambda11 = new StageCoordinator$$ExternalSyntheticLambda11(i);
        stageCoordinator$$ExternalSyntheticLambda11.f$0 = runningTaskInfo;
        VarHandle.storeStoreFence();
        optional.ifPresent(stageCoordinator$$ExternalSyntheticLambda11);
        onRootTaskVanished();
        SplitLayout splitLayout = this.mSplitLayout;
        if (splitLayout != null) {
            splitLayout.release();
            this.mSplitLayout = null;
        }
        this.mSplitRootTaskInfo = null;
        this.mRootTaskLeash = null;
        this.mIsRootTranslucent = false;
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    public void onTransitionAnimationComplete() {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 3546642264633455342L, 0L, null);
        }
        if (isSplitActive() || this.mIsExiting) {
            return;
        }
        this.mSplitLayout.release();
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public void onTransitionConsumed(@NonNull IBinder iBinder, boolean z, @Nullable SurfaceControl.Transaction transaction) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 5115115808305329563L, 0L, null);
        }
        this.mSplitTransitions.onTransitionConsumed(iBinder, z, transaction);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    public void prepareDismissAnimation(@SplitScreen.StageType int i, int i2, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2) {
        boolean z;
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -1807079196441233509L, 5L, Long.valueOf(transitionInfo.getDebugId()), Long.valueOf(i), String.valueOf(SplitScreenController.exitReasonToString(i2)));
        }
        if (i == -1) {
            if (this.mMainStage.getChildCount() != 0) {
                StringBuilder sb = new StringBuilder();
                int i3 = 0;
                while (i3 < this.mMainStage.getChildCount()) {
                    sb.append(i3 != 0 ? ", " : "");
                    sb.append(this.mMainStage.mChildrenTaskInfo.keyAt(i3));
                    i3++;
                }
                Log.w(TAG, "Expected onTaskVanished on " + this.mMainStage + " to have been called with [" + ((Object) sb) + "] before startAnimation().");
            }
            if (this.mSideStage.getChildCount() != 0) {
                StringBuilder sb2 = new StringBuilder();
                int i4 = 0;
                while (i4 < this.mSideStage.getChildCount()) {
                    sb2.append(i4 != 0 ? ", " : "");
                    sb2.append(this.mSideStage.mChildrenTaskInfo.keyAt(i4));
                    i4++;
                }
                Log.w(TAG, "Expected onTaskVanished on " + this.mSideStage + " to have been called with [" + ((Object) sb2) + "] before startAnimation().");
            }
        }
        ArrayMap arrayMap = new ArrayMap();
        for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM >= 0; iM--) {
            TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
            ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
            if (taskInfo != null && (lambda$startAnimation$48(taskInfo) != null || getSplitItemPosition(change.getLastParent()) != -1)) {
                arrayMap.put(Integer.valueOf(taskInfo.taskId), change.getLeash());
            }
        }
        if (shouldBreakPairedTaskInRecents(i2)) {
            Optional<RecentTasksController> optional = this.mRecentTasks;
            z = false;
            StageCoordinator$$ExternalSyntheticLambda18 stageCoordinator$$ExternalSyntheticLambda18 = new StageCoordinator$$ExternalSyntheticLambda18(0 == true ? 1 : 0);
            stageCoordinator$$ExternalSyntheticLambda18.f$0 = arrayMap;
            VarHandle.storeStoreFence();
            optional.ifPresent(stageCoordinator$$ExternalSyntheticLambda18);
        } else {
            z = false;
        }
        this.mSplitRequest = null;
        setSplitsVisible(z);
        transaction.setCrop(this.mMainStage.mRootLeash, null);
        transaction.setCrop(this.mSideStage.mRootLeash, null);
        if (i != -1) {
            transaction.hide((i == 0 ? this.mSideStage : this.mMainStage).mRootLeash);
            transaction.setPosition((i == 0 ? this.mMainStage : this.mSideStage).mRootLeash, 0.0f, 0.0f);
        } else {
            for (int size = arrayMap.size() - 1; size >= 0; size--) {
                transaction2.hide((SurfaceControl) arrayMap.valueAt(size));
            }
        }
        if (i == -1) {
            logExit(i2);
        } else {
            logExitToStage(i2, i == 0);
        }
        setDividerVisibility(false, transaction);
        transaction2.hide(this.mMainStage.mDimLayer);
        transaction2.hide(this.mSideStage.mDimLayer);
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    public void prepareEnterSplitScreen(WindowContainerTransaction windowContainerTransaction, @Nullable ActivityManager.RunningTaskInfo runningTaskInfo, @SplitScreenConstants.SplitPosition int i, boolean z, @SplitScreenConstants.SplitIndex int i2) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -6530163913509030546L, 29L, Long.valueOf(i), Boolean.valueOf(z), Long.valueOf(runningTaskInfo != null ? runningTaskInfo.displayId : -1L));
        }
        onSplitScreenEnter();
        windowContainerTransaction.setReparentLeafTaskIfRelaunch(this.mSplitRootTaskInfo.token, false);
        if (isSplitActive()) {
            prepareBringSplit(windowContainerTransaction, runningTaskInfo, i, z);
        } else {
            prepareActiveSplit(windowContainerTransaction, runningTaskInfo, i, z, i2);
        }
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    public void prepareEvictInvisibleChildTasks(WindowContainerTransaction windowContainerTransaction) {
        this.mMainStage.evictInvisibleChildren(windowContainerTransaction);
        this.mSideStage.evictInvisibleChildren(windowContainerTransaction);
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    public void prepareEvictNonOpeningChildTasks(@SplitScreenConstants.SplitPosition int i, RemoteAnimationTarget[] remoteAnimationTargetArr, WindowContainerTransaction windowContainerTransaction) {
        if (i == this.mSideStagePosition) {
            this.mSideStage.evictNonOpeningChildren(remoteAnimationTargetArr, windowContainerTransaction);
        } else {
            this.mMainStage.evictNonOpeningChildren(remoteAnimationTargetArr, windowContainerTransaction);
        }
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    public void prepareExitSplitScreen(@SplitScreen.StageType int i, @NonNull WindowContainerTransaction windowContainerTransaction, int i2) {
        if (isSplitActive()) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 6292194992427381667L, 0L, String.valueOf(SplitScreen.stageTypeToString(i)), String.valueOf(SplitScreenController.exitReasonToString(i2)));
            }
            StageTaskListener stageTaskListener = this.mSideStage;
            stageTaskListener.removeAllTasks(windowContainerTransaction, i == 1, SplitScreenUtils.getNewParentTokenForStage(stageTaskListener, this.mRootTDAOrganizer));
            if (i2 != 12) {
                StageTaskListener stageTaskListener2 = i == 0 ? this.mMainStage : this.mSideStage;
                int targetWindowingModeWhenExitSplit = SplitScreenUtils.getTargetWindowingModeWhenExitSplit(this.mRootTDAOrganizer, this.mDisplayId);
                StageCoordinator$$ExternalSyntheticLambda2 stageCoordinator$$ExternalSyntheticLambda2 = new StageCoordinator$$ExternalSyntheticLambda2();
                stageCoordinator$$ExternalSyntheticLambda2.f$0 = windowContainerTransaction;
                stageCoordinator$$ExternalSyntheticLambda2.f$1 = targetWindowingModeWhenExitSplit;
                VarHandle.storeStoreFence();
                stageTaskListener2.doForAllChildTaskInfos(stageCoordinator$$ExternalSyntheticLambda2);
            }
            if (DesktopExperienceFlags.ENABLE_NON_DEFAULT_DISPLAY_SPLIT_BUGFIX.isTrue()) {
                prepareMovingSplitScreenRoot(windowContainerTransaction, 0, false);
            }
            deactivateSplit(windowContainerTransaction, i);
            this.mSplitState.exit();
        }
    }

    @Override // com.android.wm.shell.splitscreen.SplitMultiDisplayProvider
    public void prepareMovingSplitScreenRoot(WindowContainerTransaction windowContainerTransaction, int i, boolean z) {
        DisplayAreaInfo displayAreaInfo;
        ActivityManager.RunningTaskInfo runningTaskInfo = this.mSplitRootTaskInfo;
        if (runningTaskInfo == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("Failed to find current split screen root task info.");
            return;
        }
        if (i == runningTaskInfo.displayId || (displayAreaInfo = this.mRootTDAOrganizer.getDisplayAreaInfo(i)) == null) {
            return;
        }
        windowContainerTransaction.reparent(this.mSplitRootTaskInfo.token, displayAreaInfo.token, z);
        this.mDisplayId = i;
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 5868171295766951481L, 1L, Long.valueOf(i));
        }
    }

    public void recordLastActiveStage() {
        if (!isSplitActive() || !isSplitScreenVisible()) {
            this.mLastActiveStage = -1;
        } else if (this.mMainStage.isFocused()) {
            this.mLastActiveStage = 0;
        } else if (this.mSideStage.isFocused()) {
            this.mLastActiveStage = 1;
        }
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    public void registerSplitAnimationListener(@NonNull SplitScreen.SplitInvocationListener splitInvocationListener, @NonNull Executor executor) {
        this.mSplitInvocationListener = splitInvocationListener;
        this.mSplitInvocationListenerExecutor = executor;
        this.mSplitTransitions.registerSplitAnimListener(splitInvocationListener, executor);
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    public void registerSplitScreenListener(SplitScreen.SplitScreenListener splitScreenListener) {
        if (this.mListeners.contains(splitScreenListener)) {
            return;
        }
        this.mListeners.add(splitScreenListener);
        sendStatusToListener(splitScreenListener);
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    public void registerSplitSelectListener(SplitScreen.SplitSelectListener splitSelectListener) {
        this.mSelectListeners.add(splitSelectListener);
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    public void removePipFromSplitIfNeeded(@NonNull TransitionRequestInfo transitionRequestInfo, @NonNull WindowContainerTransaction windowContainerTransaction) {
        if (transitionRequestInfo.getPipChange() == null || transitionRequestInfo.getPipChange().getTaskInfo() == null) {
            return;
        }
        int currentStageTypeOfTask = getCurrentStageTypeOfTask(((TaskInfo) transitionRequestInfo.getPipChange().getTaskInfo()).taskId);
        prepareExitSplitScreen(currentStageTypeOfTask != 0 ? currentStageTypeOfTask == 1 ? 0 : -1 : 1, windowContainerTransaction, 9);
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    public boolean requestEnterSplitSelect(ActivityManager.RunningTaskInfo runningTaskInfo, int i, Rect rect, boolean z, @Nullable WindowContainerTransaction windowContainerTransaction) {
        Boolean boolValueOf = Boolean.FALSE;
        for (SplitScreen.SplitSelectListener splitSelectListener : this.mSelectListeners) {
            ActivityManager.RunningTaskInfo runningTaskInfo2 = runningTaskInfo;
            boolValueOf = Boolean.valueOf(splitSelectListener.onRequestEnterSplitSelect(runningTaskInfo2, i, rect, z, windowContainerTransaction) | boolValueOf.booleanValue());
            runningTaskInfo = runningTaskInfo2;
        }
        return boolValueOf.booleanValue();
    }

    public boolean requestHasLaunchAdjacentFlag(TransitionRequestInfo transitionRequestInfo) {
        Intent intent;
        ActivityManager.RunningTaskInfo triggerTask = transitionRequestInfo.getTriggerTask();
        return (triggerTask == null || (intent = triggerTask.baseIntent) == null || (intent.getFlags() & 4096) == 0) ? false : true;
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    public boolean requestImpliesSplitToBubble(TaskInfo taskInfo) {
        int currentStageTypeOfTask;
        if (!isSplitActive() || taskInfo == null || taskInfo.displayId != this.mDisplayId || (currentStageTypeOfTask = getCurrentStageTypeOfTask(taskInfo.taskId)) == -1) {
            return false;
        }
        if ((currentStageTypeOfTask == 0 && this.mMainStage.getChildCount() == 1) || (currentStageTypeOfTask == 1 && this.mSideStage.getChildCount() == 1)) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -5451746506659971576L, 0L, null);
            }
            return true;
        }
        return false;
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    public Bundle resolveStartStage(@SplitScreen.StageType int i, @SplitScreenConstants.SplitPosition int i2, @Nullable Bundle bundle, @Nullable WindowContainerTransaction windowContainerTransaction) {
        if (i == -1) {
            if (i2 == -1) {
                Slog.w(TAG, "No stage type nor split position specified to resolve start stage");
                return bundle;
            }
            if (isSplitScreenVisible()) {
                return resolveStartStage(i2 != this.mSideStagePosition ? 0 : 1, i2, bundle, windowContainerTransaction);
            }
            return resolveStartStage(1, i2, bundle, windowContainerTransaction);
        }
        if (i == 0) {
            if (i2 != -1) {
                setSideStagePosition(SplitScreenUtils.reverseSplitPosition(i2), windowContainerTransaction);
            } else {
                i2 = getMainStagePosition();
            }
            if (bundle == null) {
                bundle = new Bundle();
            }
            updateActivityOptions(bundle, i2);
            return bundle;
        }
        if (i != 1) {
            Path$$ExternalSyntheticBUOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Unknown stage="));
            return null;
        }
        if (i2 != -1) {
            setSideStagePosition(i2, windowContainerTransaction);
        } else {
            i2 = getSideStagePosition();
        }
        if (bundle == null) {
            bundle = new Bundle();
        }
        updateActivityOptions(bundle, i2);
        return bundle;
    }

    public Bundle resolveStartStageForIndex(@Nullable Bundle bundle, @Nullable WindowContainerTransaction windowContainerTransaction, @SplitScreenConstants.SplitIndex int i) {
        StageOrderOperator stageOrderOperator = this.mStageOrderOperator;
        StageTaskListener stageForIndex = i == -1 ? stageOrderOperator.getStageForIndex(1) : stageOrderOperator.getStageForIndex(i);
        if (bundle == null) {
            bundle = new Bundle();
        }
        updateStageWindowBoundsForIndex(windowContainerTransaction, i);
        addActivityOptions(bundle, stageForIndex);
        return bundle;
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    public void sendStatusToListener(SplitScreen.SplitScreenListener splitScreenListener) {
        splitScreenListener.onStagePositionChanged(0, getMainStagePosition());
        splitScreenListener.onStagePositionChanged(1, getSideStagePosition());
        splitScreenListener.onSplitVisibilityChanged(isSplitScreenVisible());
        SplitLayout splitLayout = this.mSplitLayout;
        if (splitLayout != null) {
            splitScreenListener.onSplitBoundsChanged(splitLayout.getRootBounds(), getMainStageBounds(), getSideStageBounds());
        }
        this.mSideStage.onSplitScreenListenerRegistered(splitScreenListener, 1);
        this.mMainStage.onSplitScreenListenerRegistered(splitScreenListener, 0);
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    public void setDividerVisibility(boolean z, @Nullable SurfaceControl.Transaction transaction) {
        if (z == this.mDividerVisible) {
            return;
        }
        int i = 1;
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            boolean z2 = this.mKeyguardActive;
            boolean z3 = this.mIsDividerRemoteAnimating;
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -4204423971804924690L, 63L, Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(z3), String.valueOf(Debug.getCaller()));
        }
        if (z && this.mKeyguardActive) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 4019041459758970273L, 0L, null);
                return;
            }
            return;
        }
        this.mDividerVisible = z;
        if (this.mIsDividerRemoteAnimating) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 2835536597115549852L, 0L, null);
            }
        } else {
            if (transaction != null) {
                lambda$setDividerVisibility$35(transaction);
                return;
            }
            SyncTransactionQueue syncTransactionQueue = this.mSyncQueue;
            StageCoordinator$$ExternalSyntheticLambda8 stageCoordinator$$ExternalSyntheticLambda8 = new StageCoordinator$$ExternalSyntheticLambda8(i);
            stageCoordinator$$ExternalSyntheticLambda8.f$0 = this;
            VarHandle.storeStoreFence();
            syncTransactionQueue.runInSync(stageCoordinator$$ExternalSyntheticLambda8);
        }
    }

    @Override // com.android.wm.shell.common.split.SplitLayout.SplitLayoutHandler
    public void setExcludeImeInsets(boolean z) {
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        if (this.mSplitRootTaskInfo == null) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[4]) {
                ProtoLogImpl_938057023.e(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 4198412715397103084L, 0L, null);
            }
        } else {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 519207319043127665L, 13L, Long.valueOf(r1.taskId), Boolean.valueOf(z));
            }
            windowContainerTransaction.setExcludeImeInsets(this.mSplitRootTaskInfo.token, z);
            this.mTaskOrganizer.applyTransaction(windowContainerTransaction);
        }
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    public void setFullscreenRequestAllowMode(int i) {
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        windowContainerTransaction.setFullscreenRequestAllowMode(this.mRootTaskToken, i);
        this.mTaskOrganizer.applyTransaction(windowContainerTransaction);
    }

    @Override // com.android.wm.shell.common.split.SplitLayout.SplitLayoutHandler
    public void setLayoutOffsetTarget(int i, int i2, SplitLayout splitLayout) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 786816716454508474L, 5L, Long.valueOf(i), Long.valueOf(i2));
        }
        StageTaskListener topLeftStage = getTopLeftStage();
        StageTaskListener bottomRightStage = getBottomRightStage();
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        splitLayout.applyLayoutOffsetTarget(windowContainerTransaction, i, i2, topLeftStage.mRootTaskInfo, bottomRightStage.mRootTaskInfo);
        this.mTaskOrganizer.applyTransaction(windowContainerTransaction);
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    public void setMixedHandler(DefaultMixedHandler defaultMixedHandler) {
        this.mMixedHandler = defaultMixedHandler;
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    public void setSideStagePosition(@SplitScreenConstants.SplitPosition int i, @Nullable WindowContainerTransaction windowContainerTransaction) {
        if (this.mSideStagePosition == i) {
            return;
        }
        this.mSideStagePosition = i;
        sendOnStagePositionChanged();
        if (this.mSideStage.mVisible) {
            SplitLayout splitLayout = this.mSplitLayout;
            if (windowContainerTransaction == null) {
                onLayoutSizeChanged(splitLayout);
            } else {
                updateWindowBounds(splitLayout, windowContainerTransaction);
                sendOnBoundsChanged();
            }
        }
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    @VisibleForTesting
    public void setSplitTransitions(SplitScreenTransitions splitScreenTransitions) {
        this.mSplitTransitions = splitScreenTransitions;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public boolean startAnimation(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback) {
        boolean z;
        int i;
        boolean z2;
        TransitionInfo.Change change;
        int i2;
        SurfaceControl.Transaction transaction3 = transaction;
        boolean z3 = false;
        boolean z4 = true;
        if (this.mSplitTransitions.isPendingTransition(iBinder)) {
            if (this.mMixedHandler == null || !TransitionUtil.hasDisplayChange(transitionInfo)) {
                if (this.mSplitTransitions.isPendingPassThrough(iBinder)) {
                    if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                        ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 9106024789016981533L, 1L, Long.valueOf(transitionInfo.getDebugId()));
                    }
                    this.mSplitTransitions.mPendingRemotePassthrough.mRemoteHandler.startAnimation(iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback);
                    notifySplitAnimationStatus(false);
                    return true;
                }
            } else if (this.mMixedHandler.animatePendingSplitWithDisplayChange(iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback)) {
                if (this.mSplitTransitions.isPendingResize(iBinder)) {
                    if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                        ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -6116775544800529753L, 1L, Long.valueOf(transitionInfo.getDebugId()));
                    }
                    z = true;
                    this.mSplitLayout.update(transaction, true);
                    transaction.apply();
                } else {
                    z = true;
                }
                notifySplitAnimationStatus(false);
                return z;
            }
            return startPendingAnimation(iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback);
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 9045757852937958130L, 13L, Long.valueOf(transitionInfo.getDebugId()), Boolean.valueOf(isSplitActive()));
        }
        TransitionInfo.Change change2 = null;
        if (!isSplitActive()) {
            StageCoordinator$$ExternalSyntheticLambda20 stageCoordinator$$ExternalSyntheticLambda20 = new StageCoordinator$$ExternalSyntheticLambda20();
            stageCoordinator$$ExternalSyntheticLambda20.f$0 = this;
            VarHandle.storeStoreFence();
            WindowContainerTransaction windowContainerTransactionHandleMalformedEnterTransition = SplitTransitionUtils.handleMalformedEnterTransition(transitionInfo, stageCoordinator$$ExternalSyntheticLambda20);
            if (windowContainerTransactionHandleMalformedEnterTransition != null) {
                this.mTransitions.startTransition(2, windowContainerTransactionHandleMalformedEnterTransition, null);
            }
            return false;
        }
        this.mSplitLayout.setFreezeDividerWindow(false);
        StageChangeRecord stageChangeRecord = new StageChangeRecord();
        int type = transitionInfo.getType();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int i3 = -1;
        sparseIntArray.put(0, -1);
        sparseIntArray.put(1, -1);
        int i4 = 0;
        int i5 = -1;
        while (i4 < transitionInfo.getChanges().size()) {
            TransitionInfo.Change change3 = (TransitionInfo.Change) transitionInfo.getChanges().get(i4);
            if (change3.getMode() == 6 && (change3.getFlags() & 32) != 0) {
                this.mSplitLayout.update(transaction3, z3);
            }
            if (this.mMixedHandler.isEnteringPip(change3, type) && getSplitItemStage(change3.getLastParent()) != i3) {
                change2 = change3;
            }
            ActivityManager.RunningTaskInfo taskInfo = change3.getTaskInfo();
            if (taskInfo == null) {
                change = change2;
                i2 = type;
            } else if (taskInfo.token.equals(this.mSplitRootTaskInfo.token)) {
                if (TransitionUtil.isOpeningType(change3.getMode())) {
                    setSplitsVisible(z4);
                    WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
                    windowContainerTransaction.setReparentLeafTaskIfRelaunch(this.mSplitRootTaskInfo.token, z3);
                    this.mTaskOrganizer.applyTransaction(windowContainerTransaction);
                } else if (TransitionUtil.isClosingType(change3.getMode())) {
                    setSplitsVisible(z3);
                    WindowContainerTransaction windowContainerTransaction2 = new WindowContainerTransaction();
                    windowContainerTransaction2.setReparentLeafTaskIfRelaunch(this.mSplitRootTaskInfo.token, z4);
                    this.mTaskOrganizer.applyTransaction(windowContainerTransaction2);
                }
                change = change2;
                i2 = type;
            } else {
                int i6 = taskInfo.taskId;
                StageTaskListener currentStageOfTask = getCurrentStageOfTask(i6);
                StageTaskListener stageTaskListenerLambda$startAnimation$48 = lambda$startAnimation$48(taskInfo);
                if (stageTaskListenerLambda$startAnimation$48 == null || stageTaskListenerLambda$startAnimation$48.containsTask(i6) || !TransitionUtil.isOpeningType(change3.getMode())) {
                    change = change2;
                    i2 = type;
                } else {
                    change = change2;
                    i2 = type;
                    Log.w(TAG, "Expected onTaskAppeared on " + stageTaskListenerLambda$startAnimation$48 + " to have been called with " + i6 + " before startAnimation().");
                    stageChangeRecord.addRecord(stageTaskListenerLambda$startAnimation$48, true, i6);
                }
                if (currentStageOfTask != null && currentStageOfTask.containsTask(i6) && (currentStageOfTask != stageTaskListenerLambda$startAnimation$48 || TransitionUtil.isClosingType(change3.getMode()))) {
                    Log.w(TAG, "Expected onTaskVanished on " + currentStageOfTask + " to have been called with " + i6 + " before startAnimation().");
                    stageChangeRecord.addRecord(currentStageOfTask, false, i6);
                }
                if (currentStageOfTask != null) {
                    if (TransitionUtil.isClosingType(change3.getMode())) {
                        i5 = i6;
                    }
                    if (change3.getMode() == 4 || change3.getMode() == 3) {
                        sparseIntArray.put(getStageType(currentStageOfTask), change3.getMode());
                    }
                } else if (change3.getParent() == null && change3.getEndDisplayId() == this.mDisplayId && !TransitionUtil.isClosingType(change3.getMode()) && taskInfo.getWindowingMode() == 1 && !isHomeOrRecents(taskInfo)) {
                    stageChangeRecord.mContainShowFullscreenChange = true;
                }
            }
            i4++;
            transaction3 = transaction;
            change2 = change;
            type = i2;
            z3 = false;
            z4 = true;
            i3 = -1;
        }
        if (change2 != null) {
            boolean z5 = MixedTransitionHelper.getPipReplacingChange(transitionInfo, change2, this.mMainStage.mRootTaskInfo.taskId, this.mSideStage.mRootTaskInfo.taskId, getSplitItemStage(change2.getLastParent())) != null && i5 == -1;
            if (z5) {
                this.mSplitTransitions.setEnterTransition(iBinder, null, 1005, false, 1);
                z2 = false;
            } else {
                Optional<RecentTasksController> optional = this.mRecentTasks;
                z2 = false;
                StageCoordinator$$ExternalSyntheticLambda21 stageCoordinator$$ExternalSyntheticLambda21 = new StageCoordinator$$ExternalSyntheticLambda21(0 == true ? 1 : 0);
                stageCoordinator$$ExternalSyntheticLambda21.f$0 = i5;
                VarHandle.storeStoreFence();
                optional.ifPresent(stageCoordinator$$ExternalSyntheticLambda21);
                logExit(13);
            }
            this.mMixedHandler.animatePendingEnterPipFromSplit(iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback, z5);
            notifySplitAnimationStatus(z2);
            return true;
        }
        if (this.mKeyguardActive && sparseIntArray.size() > 0) {
            int iValueAt = sparseIntArray.valueAt(0);
            int i7 = 0;
            while (true) {
                if (i7 >= sparseIntArray.size()) {
                    break;
                }
                if (sparseIntArray.valueAt(i7) != iValueAt) {
                    dismissSplitKeepingLastActiveStage(8);
                    break;
                }
                i7++;
            }
        }
        ArraySet<StageTaskListener> shouldDismissedStage = stageChangeRecord.getShouldDismissedStage();
        if (!hasEmptyStage()) {
            i = 1;
            if (shouldDismissedStage.size() == 1) {
            }
            notifySplitAnimationStatus(false);
            return false;
        }
        i = 1;
        Log.e(TAG, "Somehow removed the last task in a stage outside of a proper transition.");
        clearSplitPairedInRecents(2);
        WindowContainerTransaction windowContainerTransaction3 = new WindowContainerTransaction();
        int i8 = ((shouldDismissedStage.size() == i && getStageType(shouldDismissedStage.valueAt(0)) == 0) || this.mMainStage.getChildCount() == 0) ? 1 : 0;
        prepareExitSplitScreen((stageChangeRecord.mContainShowFullscreenChange || !isSplitScreenVisible()) ? -1 : i8, windowContainerTransaction3, 2);
        this.mSplitTransitions.startDismissTransition(windowContainerTransaction3, this, i8, 2);
        notifySplitAnimationStatus(false);
        return false;
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    public void startIntent(PendingIntent pendingIntent, Intent intent, @SplitScreenConstants.SplitPosition int i, @Nullable Bundle bundle, @Nullable WindowContainerToken windowContainerToken, @Nullable WindowContainerTransaction windowContainerTransaction, @SplitScreenConstants.SplitIndex int i2, int i3) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 5549206730724687003L, 4L, String.valueOf(pendingIntent.getIntent()), Long.valueOf(i));
        }
        this.mSplitRequest = new SplitRequest(this, pendingIntent.getIntent(), i);
        WindowContainerTransaction windowContainerTransaction2 = new WindowContainerTransaction();
        if (windowContainerTransaction != null) {
            windowContainerTransaction2.merge(windowContainerTransaction, true);
        }
        Bundle bundleResolveStartStage = resolveStartStage(-1, i, bundle, null);
        if (windowContainerToken != null) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 1580296436628468854L, 0L, null);
            }
            windowContainerTransaction2.reorder(windowContainerToken, false);
        }
        SplitScreenUtils.updateSplitLayoutConfig(this.mRootTDAOrganizer, i3, this.mSplitLayout);
        prepareMovingSplitScreenRoot(windowContainerTransaction2, i3, true);
        windowContainerTransaction2.sendPendingIntent(pendingIntent, intent, bundleResolveStartStage);
        DefaultMixedHandler defaultMixedHandler = this.mMixedHandler;
        if (defaultMixedHandler != null && defaultMixedHandler.isIntentInPip(pendingIntent)) {
            this.mTaskOrganizer.applyTransaction(windowContainerTransaction2);
            return;
        }
        if (!isSplitScreenVisible()) {
            this.mSkipEvictingMainStageChildren = true;
            setDividerVisibility(false, null);
        }
        int i4 = isSplitActive() ? 1005 : 1004;
        boolean zShouldPlayResizeAnimation = shouldPlayResizeAnimation(i);
        prepareEnterSplitScreen(windowContainerTransaction2, null, i, zShouldPlayResizeAnimation, i2);
        this.mSplitTransitions.startEnterTransition(3, windowContainerTransaction2, null, this, i4, zShouldPlayResizeAnimation, resolveEffectiveSnapPosition());
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    public void startIntentAndTask(PendingIntent pendingIntent, Intent intent, @Nullable Bundle bundle, int i, @Nullable Bundle bundle2, @SplitScreenConstants.SplitPosition int i2, @SplitScreenConstants.PersistentSnapPosition int i3, @Nullable RemoteTransition remoteTransition, InstanceId instanceId) {
        int i4;
        ActivityManager.RunningTaskInfo runningTaskInfo;
        StageCoordinator stageCoordinator = this;
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            i4 = i3;
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 8162109405342937906L, 84L, String.valueOf(pendingIntent.getIntent()), Long.valueOf(i), Long.valueOf(i2), Long.valueOf(i4));
        } else {
            i4 = i3;
        }
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        boolean zIsIntentInPip = stageCoordinator.mMixedHandler.isIntentInPip(pendingIntent);
        boolean zIsTaskInPip = stageCoordinator.mMixedHandler.isTaskInPip(i, stageCoordinator.mTaskOrganizer);
        if (i == -1) {
            stageCoordinator = this;
        } else if (!zIsTaskInPip) {
            if (zIsIntentInPip) {
                stageCoordinator.startSingleTask(i, bundle2, windowContainerTransaction, remoteTransition);
                return;
            }
            if (DesktopExperienceFlags.ENABLE_NON_DEFAULT_DISPLAY_SPLIT_BUGFIX.isTrue() && (runningTaskInfo = stageCoordinator.mTaskOrganizer.getRunningTaskInfo(i)) != null) {
                SplitScreenUtils.updateSplitLayoutConfig(stageCoordinator.mRootTDAOrganizer, runningTaskInfo.displayId, stageCoordinator.mSplitLayout);
                stageCoordinator.prepareMovingSplitScreenRoot(windowContainerTransaction, runningTaskInfo.displayId, true);
            }
            stageCoordinator.setSideStagePosition(i2, windowContainerTransaction);
            Bundle bundle3 = bundle != null ? bundle : new Bundle();
            stageCoordinator.addActivityOptions(bundle3, stageCoordinator.mSideStage);
            windowContainerTransaction.sendPendingIntent(pendingIntent, intent, bundle3);
            Bundle[] bundleArr = {bundle2};
            stageCoordinator.prepareTasksForSplitScreen(new int[]{i}, windowContainerTransaction, bundleArr);
            stageCoordinator.startWithTask(windowContainerTransaction, i, bundleArr[0], i4, remoteTransition, instanceId, i2);
            return;
        }
        stageCoordinator.startSingleIntent(pendingIntent, intent, bundle, windowContainerTransaction, remoteTransition);
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    public void startIntents(PendingIntent pendingIntent, Intent intent, @Nullable ShortcutInfo shortcutInfo, @Nullable Bundle bundle, @Nullable PendingIntent pendingIntent2, Intent intent2, @Nullable ShortcutInfo shortcutInfo2, @Nullable Bundle bundle2, @SplitScreenConstants.SplitPosition int i, @SplitScreenConstants.PersistentSnapPosition int i2, @Nullable RemoteTransition remoteTransition, InstanceId instanceId) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -3036901654114583224L, 80L, String.valueOf(pendingIntent.getIntent()), String.valueOf(pendingIntent2 != null ? pendingIntent2.getIntent() : "null"), Long.valueOf(i), Long.valueOf(i2));
        }
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        if (pendingIntent2 == null) {
            Bundle bundle3 = bundle != null ? bundle : new Bundle();
            addActivityOptions(bundle3, null, 1);
            if (shortcutInfo != null) {
                windowContainerTransaction.startShortcut(this.mContext.getPackageName(), shortcutInfo, bundle3);
            } else {
                windowContainerTransaction.sendPendingIntent(pendingIntent, intent, bundle3);
            }
            this.mSplitTransitions.startFullscreenTransition(windowContainerTransaction, remoteTransition);
            return;
        }
        if (handlePippedSplitIntentsLaunch(pendingIntent, pendingIntent2, bundle, bundle2, shortcutInfo, shortcutInfo2, windowContainerTransaction, intent, intent2, remoteTransition)) {
            return;
        }
        if (!isSplitActive()) {
            activateSplit(windowContainerTransaction, false, -1);
        }
        setSideStagePosition(i, windowContainerTransaction);
        this.mSplitState.setAnimatingToState(i2);
        this.mSplitLayout.setDivideRatio(i2);
        updateWindowBounds(this.mSplitLayout, windowContainerTransaction);
        windowContainerTransaction.reorder(this.mSplitRootTaskInfo.token, true);
        windowContainerTransaction.setReparentLeafTaskIfRelaunch(this.mSplitRootTaskInfo.token, false);
        setRootForceTranslucent(false, windowContainerTransaction);
        Bundle bundle4 = bundle != null ? bundle : new Bundle();
        addActivityOptions(bundle4, this.mSideStage);
        if (shortcutInfo != null) {
            windowContainerTransaction.startShortcut(this.mContext.getPackageName(), shortcutInfo, bundle4);
        } else {
            windowContainerTransaction.sendPendingIntent(pendingIntent, intent, bundle4);
        }
        StageTaskListener stageTaskListener = this.mMainStage;
        Bundle bundle5 = bundle2 != null ? bundle2 : new Bundle();
        addActivityOptions(bundle5, stageTaskListener);
        if (shortcutInfo2 != null) {
            windowContainerTransaction.startShortcut(this.mContext.getPackageName(), shortcutInfo2, bundle5);
        } else {
            windowContainerTransaction.sendPendingIntent(pendingIntent2, intent2, bundle5);
        }
        this.mSplitTransitions.startEnterTransition(3, windowContainerTransaction, remoteTransition, this, 1004, false, i2);
        setEnterInstanceId(instanceId);
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    public boolean startPendingAnimation(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback) {
        boolean zStartPendingEnterAnimation;
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -2032741871919746197L, 1L, Long.valueOf(transitionInfo.getDebugId()));
        }
        boolean zIsPendingEnter = this.mSplitTransitions.isPendingEnter(iBinder);
        SplitScreenTransitions splitScreenTransitions = this.mSplitTransitions;
        if (zIsPendingEnter) {
            zStartPendingEnterAnimation = startPendingEnterAnimation(iBinder, splitScreenTransitions.mPendingEnter, transitionInfo, transaction, transaction2);
            setLaunchAdjacentDisabled(true);
            this.mMainHandler.removeCallbacks(this.mReEnableLaunchAdjacentOnRoot);
            this.mMainHandler.postDelayed(this.mReEnableLaunchAdjacentOnRoot, 1000L);
            if (zStartPendingEnterAnimation && this.mSplitTransitions.mPendingEnter.mRequireRootsInTransition) {
                this.mSplitTransitionModifier.addStageRootsToTransition(transitionInfo, this.mMainStage, this.mSideStage, getMainStageBounds(), getSideStageBounds(), this.mSplitRootTaskInfo, this.mRootTaskLeash, this.mSplitLayout.getRootBounds());
            }
        } else {
            boolean zIsPendingDismiss = splitScreenTransitions.isPendingDismiss(iBinder);
            SplitScreenTransitions splitScreenTransitions2 = this.mSplitTransitions;
            if (zIsPendingDismiss) {
                SplitScreenTransitions.DismissSession dismissSession = splitScreenTransitions2.mPendingDismiss;
                boolean zStartPendingDismissAnimation = startPendingDismissAnimation(dismissSession, transitionInfo, transaction, transaction2);
                if (zStartPendingDismissAnimation && dismissSession.mReason == 4) {
                    StageTaskListener stageTaskListener = dismissSession.mDismissTop == 0 ? this.mMainStage : this.mSideStage;
                    this.mSplitTransitions.playDragDismissAnimation(iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback, stageTaskListener.mRootTaskInfo.token, stageTaskListener.getSplitDecorManager(), this.mSplitRootTaskInfo.token);
                    return true;
                }
                zStartPendingEnterAnimation = zStartPendingDismissAnimation;
            } else {
                if (splitScreenTransitions2.isPendingResize(iBinder)) {
                    HashMap map = new HashMap();
                    map.put(this.mMainStage.mRootTaskInfo.getToken(), this.mMainStage.getSplitDecorManager());
                    map.put(this.mSideStage.mRootTaskInfo.getToken(), this.mSideStage.getSplitDecorManager());
                    this.mSplitTransitions.playResizeAnimation(iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback, map);
                    return true;
                }
                zStartPendingEnterAnimation = true;
            }
        }
        if (!zStartPendingEnterAnimation) {
            return false;
        }
        this.mSplitTransitions.playAnimation(iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback, this.mMainStage.mRootTaskInfo.token, this.mSideStage.mRootTaskInfo.token, this.mSplitRootTaskInfo.token);
        return true;
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    public void startShortcut(String str, String str2, @SplitScreenConstants.SplitPosition int i, Bundle bundle, UserHandle userHandle) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -5167067216468757684L, 80L, String.valueOf(str), String.valueOf(str2), Long.valueOf(i), Long.valueOf(userHandle.getIdentifier()));
        }
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(!isSplitActive(), i);
        Bundle bundleResolveStartStage = resolveStartStage(-1, i, bundle, null);
        RemoteAnimationAdapter remoteAnimationAdapter = new RemoteAnimationAdapter(anonymousClass2, 0L, 0L);
        ActivityOptions activityOptionsFromBundle = ActivityOptions.fromBundle(bundleResolveStartStage);
        activityOptionsFromBundle.setApplyNoUserActionFlagForShortcut(true);
        activityOptionsFromBundle.update(ActivityOptions.makeRemoteAnimation(remoteAnimationAdapter));
        try {
            ((LauncherApps) this.mContext.getSystemService(LauncherApps.class)).startShortcut(str, str2, null, activityOptionsFromBundle.toBundle(), userHandle);
        } catch (ActivityNotFoundException e) {
            Slog.e(TAG, "Failed to launch shortcut", e);
        }
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    public void startShortcutAndTask(ShortcutInfo shortcutInfo, @Nullable Bundle bundle, int i, @Nullable Bundle bundle2, @SplitScreenConstants.SplitPosition int i2, @SplitScreenConstants.PersistentSnapPosition int i3, @Nullable RemoteTransition remoteTransition, InstanceId instanceId) {
        int i4;
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            i4 = i3;
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 3306666680418709578L, 84L, String.valueOf(shortcutInfo), Long.valueOf(i), Long.valueOf(i2), Long.valueOf(i4));
        } else {
            i4 = i3;
        }
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        if (i == -1) {
            Bundle bundle3 = bundle != null ? bundle : new Bundle();
            addActivityOptions(bundle3, null, 1);
            windowContainerTransaction.startShortcut(this.mContext.getPackageName(), shortcutInfo, bundle3);
            this.mSplitTransitions.startFullscreenTransition(windowContainerTransaction, remoteTransition);
            return;
        }
        setSideStagePosition(i2, windowContainerTransaction);
        Bundle bundle4 = bundle != null ? bundle : new Bundle();
        addActivityOptions(bundle4, this.mSideStage);
        windowContainerTransaction.startShortcut(this.mContext.getPackageName(), shortcutInfo, bundle4);
        Bundle[] bundleArr = {bundle2};
        prepareTasksForSplitScreen(new int[]{i}, windowContainerTransaction, bundleArr);
        startWithTask(windowContainerTransaction, i, bundleArr[0], i4, remoteTransition, instanceId, i2);
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    public void startTask(int i, @SplitScreenConstants.SplitPosition int i2, @Nullable Bundle bundle, @Nullable WindowContainerToken windowContainerToken, @SplitScreenConstants.SplitIndex int i3) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -5985507751851902320L, 21L, Long.valueOf(i), Long.valueOf(i2), Long.valueOf(i3));
        }
        this.mSplitRequest = new SplitRequest(this, i, i2);
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        Bundle bundleResolveStartStage = resolveStartStage(-1, i2, bundle, null);
        if (windowContainerToken != null) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 1580296436628468854L, 0L, null);
            }
            windowContainerTransaction.reorder(windowContainerToken, false);
        }
        Bundle[] bundleArr = {bundleResolveStartStage};
        prepareTasksForSplitScreen(new int[]{i}, windowContainerTransaction, bundleArr);
        windowContainerTransaction.startTask(i, bundleArr[0]);
        DefaultMixedHandler defaultMixedHandler = this.mMixedHandler;
        if (defaultMixedHandler != null && defaultMixedHandler.isTaskInPip(i, this.mTaskOrganizer)) {
            this.mTaskOrganizer.applyTransaction(windowContainerTransaction);
            return;
        }
        if (!isSplitScreenVisible()) {
            this.mSkipEvictingMainStageChildren = true;
            setDividerVisibility(false, null);
        }
        int i4 = isSplitActive() ? 1005 : 1004;
        boolean zShouldPlayResizeAnimation = shouldPlayResizeAnimation(i2);
        int launchDisplayId = ActivityOptions.fromBundle(bundleResolveStartStage).getLaunchDisplayId();
        int i5 = launchDisplayId != -1 ? launchDisplayId : 0;
        SplitScreenUtils.updateSplitLayoutConfig(this.mRootTDAOrganizer, i5, this.mSplitLayout);
        prepareMovingSplitScreenRoot(windowContainerTransaction, i5, true);
        prepareEnterSplitScreen(windowContainerTransaction, null, i2, zShouldPlayResizeAnimation, i3);
        this.mSplitTransitions.startEnterTransition(3, windowContainerTransaction, null, this, i4, zShouldPlayResizeAnimation, resolveEffectiveSnapPosition());
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    public void startTasks(int i, @Nullable Bundle bundle, int i2, @Nullable Bundle bundle2, @SplitScreenConstants.SplitPosition int i3, @SplitScreenConstants.PersistentSnapPosition int i4, @Nullable RemoteTransition remoteTransition, InstanceId instanceId) {
        int i5;
        ActivityManager.RunningTaskInfo runningTaskInfo;
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            i5 = i4;
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -6325240002302691464L, 85L, Long.valueOf(i), Long.valueOf(i2), Long.valueOf(i3), Long.valueOf(i5));
        } else {
            i5 = i4;
        }
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        if (i2 != -1) {
            prepareStartTasks(windowContainerTransaction, i, bundle, i2, bundle2, i3);
            startWithTask(windowContainerTransaction, i2, bundle2, i5, remoteTransition, instanceId, i3);
            return;
        }
        if (DesktopExperienceFlags.ENABLE_NON_DEFAULT_DISPLAY_SPLIT_BUGFIX.isTrue() && (runningTaskInfo = this.mTaskOrganizer.getRunningTaskInfo(i)) != null) {
            SplitScreenUtils.updateSplitLayoutConfig(this.mRootTDAOrganizer, runningTaskInfo.displayId, this.mSplitLayout);
            prepareMovingSplitScreenRoot(windowContainerTransaction, runningTaskInfo.displayId, true);
        }
        startSingleTask(i, bundle, windowContainerTransaction, remoteTransition);
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    public void startTasksWithExistingTransition(@NonNull IBinder iBinder, @NonNull WindowContainerTransaction windowContainerTransaction, int i, @Nullable Bundle bundle, int i2, @Nullable Bundle bundle2, @SplitScreenConstants.SplitPosition int i3, @SplitScreenConstants.PersistentSnapPosition int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            i6 = i;
            i7 = i2;
            i5 = i4;
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -5761947671737715339L, 85L, Long.valueOf(i6), Long.valueOf(i7), Long.valueOf(i3), Long.valueOf(i5), String.valueOf(iBinder));
            i8 = i3;
        } else {
            i5 = i4;
            i6 = i;
            i7 = i2;
            i8 = i3;
        }
        prepareStartTasks(windowContainerTransaction, i6, bundle, i7, bundle2, i8);
        startWithTaskWithExistingTransition(iBinder, windowContainerTransaction, i7, bundle2, i5, i8);
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskListener
    public boolean supportCompatUI() {
        return false;
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    public void switchSplitPosition(String str) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 1399060535595712440L, 0L, null);
        }
        SurfaceControl.Transaction transactionAcquire = this.mTransactionPool.acquire();
        this.mTempRect1.setEmpty();
        StageTaskListener topLeftStage = getTopLeftStage();
        StageTaskListener bottomRightStage = getBottomRightStage();
        TouchInterceptLayer touchInterceptLayer = new TouchInterceptLayer();
        touchInterceptLayer.inflate(this.mRootTaskLeash, this.mSplitRootTaskInfo.displayId);
        touchInterceptLayer.show(Integer.MAX_VALUE);
        this.mSplitLayout.removeTouchZones();
        notifySplitAnimationStatus(true);
        SplitLayout splitLayout = this.mSplitLayout;
        StageCoordinator$$ExternalSyntheticLambda35 stageCoordinator$$ExternalSyntheticLambda35 = new StageCoordinator$$ExternalSyntheticLambda35();
        stageCoordinator$$ExternalSyntheticLambda35.f$0 = this;
        stageCoordinator$$ExternalSyntheticLambda35.f$1 = topLeftStage;
        stageCoordinator$$ExternalSyntheticLambda35.f$2 = bottomRightStage;
        stageCoordinator$$ExternalSyntheticLambda35.f$3 = touchInterceptLayer;
        VarHandle.storeStoreFence();
        splitLayout.playSwapAnimation(transactionAcquire, topLeftStage, bottomRightStage, stageCoordinator$$ExternalSyntheticLambda35);
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 8065000900149852489L, 0L, String.valueOf(str));
        }
        this.mLogger.logSwap(getMainStagePosition(), this.mMainStage.getTopChildTaskUid(), getSideStagePosition(), this.mSideStage.getTopChildTaskUid(), isLeftRightSplit());
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    public boolean transitionImpliesSplitToFullscreen(TransitionInfo transitionInfo) {
        if (isSplitActive() && !isSplitScreenVisible()) {
            for (int i = 0; i < transitionInfo.getChanges().size(); i++) {
                TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(i);
                ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
                if (taskInfo != null && !isHomeOrRecents(taskInfo)) {
                    boolean zIsOpeningMode = TransitionUtil.isOpeningMode(change.getMode());
                    boolean z = taskInfo.getWindowingMode() == 1;
                    if (zIsOpeningMode && z && (isLastTaskInAnyStage(((TaskInfo) taskInfo).taskId) || hasEmptyStage())) {
                        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 7591380739889838356L, 0L, null);
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    public void unregisterSplitScreenListener(SplitScreen.SplitScreenListener splitScreenListener) {
        this.mListeners.remove(splitScreenListener);
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    public void unregisterSplitSelectListener(SplitScreen.SplitSelectListener splitSelectListener) {
        this.mSelectListeners.remove(splitSelectListener);
    }

    public void updateActivityOptions(Bundle bundle, @SplitScreenConstants.SplitPosition int i) {
        addActivityOptions(bundle, i == this.mSideStagePosition ? this.mSideStage : this.mMainStage);
    }

    public void updateSurfaceBounds(@Nullable SplitLayout splitLayout, @NonNull SurfaceControl.Transaction transaction, boolean z) {
        StageTaskListener topLeftStage = getTopLeftStage();
        StageTaskListener bottomRightStage = getBottomRightStage();
        (splitLayout != null ? splitLayout : this.mSplitLayout).applySurfaceChanges(transaction, topLeftStage.mRootLeash, bottomRightStage.mRootLeash, topLeftStage.mDimLayer, bottomRightStage.mDimLayer, z);
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -8927322811896087248L, 0L, String.valueOf(splitLayout.getTopLeftBounds()), String.valueOf(splitLayout.getBottomRightBounds()));
        }
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    public void updateSurfaces(SurfaceControl.Transaction transaction) {
        updateSurfaceBounds(this.mSplitLayout, transaction, false);
        this.mSplitLayout.update(transaction, true);
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    public boolean wctIsReorderingSplitToTop(@NonNull WindowContainerTransaction windowContainerTransaction) {
        for (int i = 0; i < windowContainerTransaction.getHierarchyOps().size(); i++) {
            WindowContainerTransaction.HierarchyOp hierarchyOp = (WindowContainerTransaction.HierarchyOp) windowContainerTransaction.getHierarchyOps().get(i);
            IBinder container = hierarchyOp.getContainer();
            boolean z = this.mMainStage.containsContainer(container) || this.mSideStage.containsContainer(container);
            if (hierarchyOp.getType() == 1 && hierarchyOp.getToTop() && z) {
                return true;
            }
        }
        return false;
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    @VisibleForTesting
    public boolean willSleepOnFold() {
        FoldLockSettingsObserver foldLockSettingsObserver = this.mFoldLockSettingsObserver;
        return foldLockSettingsObserver != null && foldLockSettingsObserver.isSleepOnFold();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    class SplitRequest {

        @SplitScreenConstants.SplitPosition
        int mActivatePosition;
        int mActivateTaskId;
        int mActivateTaskId2;
        Intent mStartIntent;
        Intent mStartIntent2;

        public SplitRequest(StageCoordinator stageCoordinator, int i, Intent intent, int i2) {
            this.mActivateTaskId = i;
            this.mStartIntent = intent;
            this.mActivatePosition = i2;
        }

        public SplitRequest(StageCoordinator stageCoordinator, Intent intent, int i) {
            this.mStartIntent = intent;
            this.mActivatePosition = i;
        }

        public SplitRequest(StageCoordinator stageCoordinator, Intent intent, Intent intent2, int i) {
            this.mStartIntent = intent;
            this.mStartIntent2 = intent2;
            this.mActivatePosition = i;
        }

        public SplitRequest(StageCoordinator stageCoordinator, int i, int i2) {
            this.mActivateTaskId = i;
            this.mActivatePosition = i2;
        }

        public SplitRequest(StageCoordinator stageCoordinator, int i, int i2, int i3) {
            this.mActivateTaskId = i;
            this.mActivateTaskId2 = i2;
            this.mActivatePosition = i3;
        }
    }

    private void getMainStageBounds(Rect rect) {
        int i = this.mSideStagePosition;
        SplitLayout splitLayout = this.mSplitLayout;
        if (i == 0) {
            splitLayout.copyBottomRightBounds(rect);
        } else {
            splitLayout.copyTopLeftBounds(rect);
        }
    }

    private void getSideStageBounds(Rect rect) {
        int i = this.mSideStagePosition;
        SplitLayout splitLayout = this.mSplitLayout;
        if (i == 0) {
            splitLayout.copyTopLeftBounds(rect);
        } else {
            splitLayout.copyBottomRightBounds(rect);
        }
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    public void onRecentsInSplitAnimationCanceled() {
        onRecentsInSplitAnimationCanceled(null);
    }

    private void prepareEnterSplitScreen(WindowContainerTransaction windowContainerTransaction) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 2994550463633307045L, 0L, null);
        }
        prepareEnterSplitScreen(windowContainerTransaction, null, -1, !this.mIsDropEnteringSplitInvisible, -1);
    }

    private void addActivityOptions(Bundle bundle, @Nullable StageTaskListener stageTaskListener, int i) {
        ActivityOptions activityOptionsFromBundle = ActivityOptions.fromBundle(bundle);
        activityOptionsFromBundle.setLaunchWindowingMode(i);
        if (i == 1) {
            activityOptionsFromBundle.setReparentLeafTaskToTda(true);
        }
        bundle.putAll(activityOptionsFromBundle.toBundle());
        addActivityOptions(bundle, stageTaskListener);
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    public void onRecentsInSplitAnimationFinishing(boolean z, @NonNull WindowContainerTransaction windowContainerTransaction, @NonNull SurfaceControl.Transaction transaction) {
        onRecentsInSplitAnimationFinishing(z, windowContainerTransaction, transaction, null);
    }

    @VisibleForTesting
    public StageCoordinator(Context context, int i, SyncTransactionQueue syncTransactionQueue, ShellTaskOrganizer shellTaskOrganizer, StageTaskListener stageTaskListener, StageTaskListener stageTaskListener2, DisplayController displayController, DisplayImeController displayImeController, DisplayInsetsController displayInsetsController, SplitLayout splitLayout, Transitions transitions, TransactionPool transactionPool, ShellExecutor shellExecutor, Handler handler, Optional<RecentTasksController> optional, LaunchAdjacentController launchAdjacentController, Optional<WindowDecorViewModel> optional2, SplitState splitState, Optional<DesktopTasksController> optional3, Optional<DesktopUserRepositories> optional4, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, RootDisplayAreaOrganizer rootDisplayAreaOrganizer, DesktopState desktopState, IActivityTaskManager iActivityTaskManager, MSDLPlayer mSDLPlayer, Optional<BubbleController> optional5, Optional<PackageUpdateController> optional6) {
        StageCoordinator$$ExternalSyntheticLambda3 stageCoordinator$$ExternalSyntheticLambda3 = new StageCoordinator$$ExternalSyntheticLambda3(0);
        stageCoordinator$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        this.mReEnableLaunchAdjacentOnRoot = stageCoordinator$$ExternalSyntheticLambda3;
        this.mParentContainerCallbacks = new AnonymousClass1();
        this.mContext = context;
        this.mDisplayId = i;
        this.mSyncQueue = syncTransactionQueue;
        this.mTaskOrganizer = shellTaskOrganizer;
        this.mMainStage = stageTaskListener;
        this.mSideStage = stageTaskListener2;
        this.mTransitions = transitions;
        this.mDisplayController = displayController;
        this.mDisplayImeController = displayImeController;
        this.mDisplayInsetsController = displayInsetsController;
        this.mTransactionPool = transactionPool;
        this.mSplitLayout = splitLayout;
        this.mActivityTaskManager = iActivityTaskManager;
        StageCoordinator$$ExternalSyntheticLambda3 stageCoordinator$$ExternalSyntheticLambda32 = new StageCoordinator$$ExternalSyntheticLambda3(2);
        stageCoordinator$$ExternalSyntheticLambda32.f$0 = this;
        VarHandle.storeStoreFence();
        this.mSplitTransitions = new SplitScreenTransitions(transactionPool, transitions, stageCoordinator$$ExternalSyntheticLambda32, this);
        this.mLogger = new SplitscreenEventLogger();
        this.mMainExecutor = shellExecutor;
        this.mMainHandler = handler;
        this.mRecentTasks = optional;
        this.mLaunchAdjacentController = launchAdjacentController;
        this.mWindowDecorViewModel = optional2;
        this.mSplitState = splitState;
        this.mDesktopTasksController = optional3;
        this.mDesktopUserRepositories = optional4;
        this.mRootTDAOrganizer = rootTaskDisplayAreaOrganizer;
        this.mDesktopState = desktopState;
        this.mMSDLPlayer = mSDLPlayer;
        this.mBubbleController = optional5;
        this.mPackageUpdateController = optional6;
        displayController.addDisplayWindowListener(this);
        transitions.addHandler(this);
        this.mSplitUnsupportedToast = createSplitUnsupportedToast();
        FoldLockSettingsObserver foldLockSettingsObserver = new FoldLockSettingsObserver(context.getMainThreadHandler(), context);
        this.mFoldLockSettingsObserver = foldLockSettingsObserver;
        foldLockSettingsObserver.register();
        this.mRootDisplayAreaOrganizer = rootDisplayAreaOrganizer;
        this.mStatusBarHider = new SplitStatusBarHider(shellTaskOrganizer, splitState, rootDisplayAreaOrganizer);
        this.mSplitTransitionModifier = new SplitTransitionModifier();
    }
}
