package com.android.wm.shell.recents;

import android.annotation.Nullable;
import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.app.ActivityOptions;
import android.app.ActivityTaskManager;
import android.app.IApplicationThread;
import android.app.PendingIntent;
import android.app.PictureInPictureParams;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.ArrayMap;
import android.util.IntArray;
import android.util.Log;
import android.util.Pair;
import android.util.Slog;
import android.view.RemoteAnimationTarget;
import android.view.SurfaceControl;
import android.window.IRemoteTransitionFinishedCallback;
import android.window.PictureInPictureSurfaceTransaction;
import android.window.TaskSnapshot;
import android.window.TaskSnapshotManager;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowAnimationState;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.compose.runtime.OpaqueKey$$ExternalSyntheticOutline0;
import androidx.slice.widget.RowView$$ExternalSyntheticOutline0;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.os.IResultReceiver;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.bubbles.BubbleHelper;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.SchedUtil;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.pip.PipBoundsAlgorithm;
import com.android.wm.shell.desktopmode.multidesks.DesksOrganizer;
import com.android.wm.shell.pip.PipTransitionController;
import com.android.wm.shell.pip2.phone.PipTransition;
import com.android.wm.shell.pip2.phone.PipTransitionState;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.recents.IRecentsAnimationController;
import com.android.wm.shell.shared.R;
import com.android.wm.shell.shared.ShellSharedConstants;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.shared.pip.PipFlags;
import com.android.wm.shell.shared.split.SplitBounds;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.AdaptiveSmoothShellAnimManager;
import com.android.wm.shell.transition.HomeTransitionObserver;
import com.android.wm.shell.transition.OplusPanoramaWorkBranchAnimController;
import com.android.wm.shell.transition.TransitionLog;
import com.android.wm.shell.transition.Transitions;
import com.oplus.compatui.FantasyWindowDBConstants;
import com.oplus.flexibletask.animation.OplusFlexibleTaskRotationController;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplus.flexibletask.utils.OplusFlexibleRotationHelper;
import com.oplus.pip2.OplusPipShellExt;
import com.oplus.splitscreen.SplitToggleHelper;
import com.oplus.transition.OplusTransitionReflectionHelper;
import com.oplus.transition.ShellContinuousTransitionController;
import com.oplus.transition.ShellContinuousTransitionUtils;
import com.oplus.transition.WCTExtInfoReflectionHelper;
import com.oplus.uifirst.OplusUIFirstManager;
import com.oplus.view.inputmethod.OplusInputMethodManager;
import com.oplus.zoom.animation.ZoomAnimationUtils;
import com.oplus.zoom.common.ReflectionHelper;
import com.oplus.zoom.common.ZoomUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class RecentsTransitionHandler implements Transitions.TransitionHandler, Transitions.TransitionObserver {
    private static final int CANCEL_WITH_SNAPSHOTS_FINISH_TIMEOUT_MS = 200;
    public static final IBinder SYNTHETIC_TRANSITION = new Binder();
    private static final String TAG = "RecentsTransitionHandler";

    @Nullable
    private Color mBackgroundColor;
    private final BubbleHelper mBubbleHelper;
    private final DesksOrganizer mDesksOrganizer;
    private final DisplayController mDisplayController;
    private final ShellExecutor mExecutor;
    private final HomeTransitionObserver mHomeTransitionObserver;
    private IRemoteTransitionFinishedCallback mIRemoteTransitionFinishedCallback;
    private final Lazy mPipTransitionController;
    private boolean mRecentFinishInputConsumerEnabled;

    @Nullable
    private final RecentTasksController mRecentTasksController;
    private final ShellTaskOrganizer mShellTaskOrganizer;
    private final Transitions mTransitions;
    private IApplicationThread mAnimApp = null;
    private final ArrayList<RecentsController> mControllers = new ArrayList<>();
    private final ArrayList<RecentsTransitionStateListener> mStateListeners = new ArrayList<>();
    private Supplier<SurfaceControl.Transaction> mFinishTransactionSupplier = null;
    private final ArrayList<RecentsMixedHandler> mMixers = new ArrayList<>();
    private boolean mInputConsumerEnabled = false;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface RecentsMixedHandler extends Transitions.TransitionHandler {
        void handleFinishRecents(boolean z, WindowContainerTransaction windowContainerTransaction, SurfaceControl.Transaction transaction);

        @Nullable
        Consumer<IBinder> handleRecentsRequest(int i);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class TaskState {
        int mFlags;
        final boolean mIsTranslucent;

        @Nullable
        SurfaceControl mLeash;
        ActivityManager.RunningTaskInfo mTaskInfo;
        SurfaceControl mTaskSurface;
        WindowContainerToken mToken;

        public TaskState(TransitionInfo.Change change, SurfaceControl surfaceControl) {
            this.mFlags = 0;
            this.mToken = change.getContainer();
            this.mTaskInfo = change.getTaskInfo();
            this.mTaskSurface = change.getLeash();
            this.mIsTranslucent = (change.getFlags() & 4) != 0;
            this.mLeash = surfaceControl;
            this.mFlags = change.getFlags() | this.mFlags;
        }

        public static int indexOf(ArrayList<TaskState> arrayList, TransitionInfo.Change change) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (arrayList.get(size).mToken.equals(change.getContainer())) {
                    return size;
                }
            }
            return -1;
        }

        public int getFlags() {
            return this.mFlags;
        }

        public boolean isLeaf() {
            return this.mLeash != null;
        }

        public String toString() {
            return "" + this.mToken + " : " + this.mLeash;
        }
    }

    public RecentsTransitionHandler(ShellInit shellInit, ShellTaskOrganizer shellTaskOrganizer, Transitions transitions, @Nullable RecentTasksController recentTasksController, HomeTransitionObserver homeTransitionObserver, DisplayController displayController, DesksOrganizer desksOrganizer, BubbleHelper bubbleHelper, Lazy lazy) {
        int i = 0;
        this.mShellTaskOrganizer = shellTaskOrganizer;
        this.mTransitions = transitions;
        this.mExecutor = transitions.getMainExecutor();
        this.mRecentTasksController = recentTasksController;
        this.mHomeTransitionObserver = homeTransitionObserver;
        this.mDisplayController = displayController;
        this.mDesksOrganizer = desksOrganizer;
        this.mBubbleHelper = bubbleHelper;
        this.mPipTransitionController = lazy;
        if (recentTasksController == null) {
            return;
        }
        RecentsTransitionHandler$$ExternalSyntheticLambda0 recentsTransitionHandler$$ExternalSyntheticLambda0 = new RecentsTransitionHandler$$ExternalSyntheticLambda0(i);
        recentsTransitionHandler$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(recentsTransitionHandler$$ExternalSyntheticLambda0, this);
        transitions.setRecentsTransitionHandler(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean containsDisplayRotationChange(TransitionInfo transitionInfo) {
        for (TransitionInfo.Change change : transitionInfo.getChanges()) {
            if (change.hasFlags(32) && change.getStartRotation() != change.getEndRotation()) {
                return true;
            }
        }
        return false;
    }

    @Nullable
    private RecentsController findControllerForDisplay(int i) {
        for (int i2 = 0; i2 < this.mControllers.size(); i2++) {
            RecentsController recentsController = this.mControllers.get(i2);
            if (recentsController.mDisplayId == i) {
                return recentsController;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hookPipTransitionNotConsumed() {
        PipTransitionState pipTransitionState;
        PipTransitionController pipTransitionController = (PipTransitionController) this.mPipTransitionController.get();
        if ((pipTransitionController instanceof PipTransition) && (pipTransitionState = ((PipTransition) pipTransitionController).getPipTransitionState()) != null && pipTransitionState.getState() == 2) {
            pipTransitionState.setState(9);
        }
    }

    private boolean hookStartRecentsTransitionForPIP() {
        PipTransitionState pipTransitionState;
        PipTransitionController pipTransitionController = (PipTransitionController) this.mPipTransitionController.get();
        if (!(pipTransitionController instanceof PipTransition) || (pipTransitionState = ((PipTransition) pipTransitionController).getPipTransitionState()) == null || !pipTransitionState.getExitingPipState()) {
            return false;
        }
        Slog.e(TAG, "startRecentsTransition: pip not finish, don't start recent");
        pipTransitionState.setExitingPipState(false);
        return true;
    }

    private boolean hookStartRecentsTransitionForSplitScreen(RecentsController recentsController) throws Resources.NotFoundException {
        SplitScreenController splitScreenController = SplitToggleHelper.getInstance().mDivider;
        int iHookStartRecentsTransition = (splitScreenController == null || splitScreenController.getExtImpl() == null) ? -1 : splitScreenController.getExtImpl().hookStartRecentsTransition();
        if (iHookStartRecentsTransition == 0) {
            return false;
        }
        if (iHookStartRecentsTransition == 1) {
            return true;
        }
        if (iHookStartRecentsTransition != 2) {
            return false;
        }
        recentsController.cancel("startRecentsTransition");
        return true;
    }

    private boolean hookStartRecentsTransitionForZoomWindow(RecentsController recentsController) throws Resources.NotFoundException {
        boolean z = ZoomAnimationUtils.sAnimating;
        if (z) {
            Slog.i(TAG, "intercept startRecentsTransition due to zoom animation is running!");
            ZoomAnimationUtils.sAnimating = false;
            recentsController.cancel("startRecentsTransition");
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onInit() {
        this.mRecentTasksController.setTransitionHandler(this);
        this.mTransitions.addHandler(this);
        this.mTransitions.registerObserver(this);
    }

    public static boolean shouldSkipLiveSwipePipSnapshot(ActivityManager.RunningTaskInfo runningTaskInfo, int i, TransitionInfo transitionInfo) {
        return runningTaskInfo != null && i != -1 && runningTaskInfo.taskId == i && runningTaskInfo.isVisible && runningTaskInfo.isRunning && runningTaskInfo.numActivities == 1 && runningTaskInfo.getWindowingMode() == 1 && !containsDisplayRotationChange(transitionInfo) && PipBoundsAlgorithm.getValidSourceHintRect(runningTaskInfo.pictureInPictureParams, runningTaskInfo.configuration.windowConfiguration.getBounds()) != null;
    }

    private IBinder startRealRecentsTransition(PendingIntent pendingIntent, Intent intent, Bundle bundle, @Nullable WindowContainerTransaction windowContainerTransaction, IRecentsAnimationRunner iRecentsAnimationRunner, int i, IApplicationThread iApplicationThread) throws Resources.NotFoundException, RemoteException {
        Transitions.TransitionHandler transitionHandler;
        int i2 = 0;
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 6288394923523520719L, 1L, Long.valueOf(i));
        }
        WindowContainerTransaction windowContainerTransaction2 = windowContainerTransaction != null ? windowContainerTransaction : new WindowContainerTransaction();
        windowContainerTransaction2.sendPendingIntent(pendingIntent, intent, bundle);
        if (iApplicationThread != null) {
            windowContainerTransaction2.setAnimationDelegate(iApplicationThread.asBinder());
        }
        Consumer<IBinder> consumerHandleRecentsRequest = null;
        while (true) {
            if (i2 >= this.mMixers.size()) {
                transitionHandler = null;
                break;
            }
            consumerHandleRecentsRequest = this.mMixers.get(i2).handleRecentsRequest(i);
            if (consumerHandleRecentsRequest != null) {
                transitionHandler = (RecentsMixedHandler) this.mMixers.get(i2);
                break;
            }
            i2++;
        }
        RecentsController recentsController = new RecentsController(iRecentsAnimationRunner, i);
        if (!AdaptiveSmoothShellAnimManager.getInstance().hookStartRecentsTransiton(recentsController, windowContainerTransaction2, bundle)) {
            return null;
        }
        if (hookStartRecentsTransitionForPIP()) {
            recentsController.cancel("startRecentsTransition");
            return null;
        }
        IBinder iBinderStartTransition = this.mTransitions.startTransition(Transitions.TRANSIT_START_RECENTS_TRANSITION, windowContainerTransaction2, transitionHandler == null ? this : transitionHandler);
        AdaptiveSmoothShellAnimManager.getInstance().requestRecentsTransitionResult(iBinderStartTransition);
        if (transitionHandler != null) {
            consumerHandleRecentsRequest.accept(iBinderStartTransition);
        }
        if (hookStartRecentsTransitionForSplitScreen(recentsController) || hookStartRecentsTransitionForZoomWindow(recentsController)) {
            return null;
        }
        if (iBinderStartTransition == null) {
            recentsController.cancel("startRecentsTransition");
            return iBinderStartTransition;
        }
        recentsController.setTransition(iBinderStartTransition);
        this.mControllers.add(recentsController);
        return iBinderStartTransition;
    }

    private IBinder startSyntheticRecentsTransition(IRecentsAnimationRunner iRecentsAnimationRunner, int i) throws Resources.NotFoundException, RemoteException {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, -7950764117591575828L, 0L, null);
        }
        RecentsController recentsController = new RecentsController(iRecentsAnimationRunner, i);
        recentsController.startSyntheticTransition(i);
        this.mControllers.add(recentsController);
        return SYNTHETIC_TRANSITION;
    }

    public void addMixer(RecentsMixedHandler recentsMixedHandler) {
        this.mMixers.add(recentsMixedHandler);
    }

    public void addTransitionStateListener(RecentsTransitionStateListener recentsTransitionStateListener) {
        this.mStateListeners.add(recentsTransitionStateListener);
    }

    public void advancedFinish(IBinder iBinder) throws Resources.NotFoundException {
        RecentsController recentsControllerFindController = findController(iBinder);
        if (recentsControllerFindController == null) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -5197304724135791673L, 0L, null);
            }
        } else {
            recentsControllerFindController.sendCancel(null, null);
            recentsControllerFindController.finishInner(true, true, null, "advancedFinish");
            Log.d(TAG, "recent advancedFinish");
        }
    }

    @VisibleForTesting
    @Nullable
    public RecentsController findController(IBinder iBinder) {
        for (int size = this.mControllers.size() - 1; size >= 0; size--) {
            RecentsController recentsController = this.mControllers.get(size);
            if (recentsController.mTransition == iBinder) {
                return recentsController;
            }
        }
        return null;
    }

    public void forceCancelAll() throws Resources.NotFoundException {
        for (int size = this.mControllers.size() - 1; size >= 0; size--) {
            this.mControllers.get(size).cancel("forceCancelAll");
        }
    }

    public boolean getInputConsumerEnabled() {
        return this.mInputConsumerEnabled;
    }

    public RecentsController getRecentController(IBinder iBinder) {
        return findController(iBinder);
    }

    public ArrayList<RecentsController> getRecentsControllers() {
        return this.mControllers;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
        if (this.mControllers.isEmpty()) {
            return null;
        }
        ((RecentsController) OpaqueKey$$ExternalSyntheticOutline0.m(this.mControllers, 1)).handleMidTransitionRequest(transitionRequestInfo);
        return null;
    }

    public boolean isOnlyTask(ArrayList<TaskState> arrayList, TransitionInfo.Change change, IBinder iBinder, String str) {
        if (arrayList == null || change == null || arrayList.size() != 1 || TaskState.indexOf(arrayList, change) == -1 || AdaptiveSmoothShellAnimManager.getInstance().shouldMergeToRecents(iBinder, "QuickstepLaunch")) {
            return false;
        }
        TransitionLog.always("RecentsTransitionHandlerchange: " + change + " is the only task in " + str);
        return true;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public void mergeAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, IBinder iBinder2, Transitions.TransitionFinishCallback transitionFinishCallback) throws Resources.NotFoundException {
        RecentsController recentsControllerFindController = findController(iBinder2);
        if (recentsControllerFindController != null) {
            recentsControllerFindController.cachePlayingAndMergedInfo(iBinder2, iBinder, transitionInfo);
            recentsControllerFindController.merge(transitionInfo, transaction, transaction2, transitionFinishCallback);
        } else if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, -9101066424534024548L, 0L, null);
        }
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public void onTransitionConsumed(IBinder iBinder, boolean z, SurfaceControl.Transaction transaction) throws Resources.NotFoundException {
        OplusFlexibleTaskRotationController.getInstance().onTransitionConsumed(iBinder, z, transaction);
        for (int size = this.mControllers.size() - 1; size >= 0; size--) {
            this.mControllers.get(size).cancel("onTransitionConsumed");
        }
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public void onTransitionReady(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) throws Resources.NotFoundException {
        RecentsController recentsControllerFindController = findController(SYNTHETIC_TRANSITION);
        if (recentsControllerFindController != null) {
            recentsControllerFindController.cancel("incoming_transition");
        }
    }

    public void removeMixer(RecentsMixedHandler recentsMixedHandler) {
        this.mMixers.remove(recentsMixedHandler);
    }

    @VisibleForTesting
    public void setFinishTransactionSupplier(Supplier<SurfaceControl.Transaction> supplier) {
        this.mFinishTransactionSupplier = supplier;
    }

    public void setTransitionBackgroundColor(@Nullable Color color) {
        this.mBackgroundColor = color;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        Transitions.TransitionFinishCallback transitionFinishCallback2;
        RecentsController recentsControllerFindController = findController(iBinder);
        if (recentsControllerFindController == null) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 9121280089055901232L, 0L, null);
            }
            return false;
        }
        this.mAnimApp = null;
        Transitions.TransitionFinishCallback transitionFinishCallbackStartAnimationWithFlexibleRotation = OplusFlexibleTaskRotationController.getInstance().startAnimationWithFlexibleRotation(this, iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback);
        if (transitionFinishCallbackStartAnimationWithFlexibleRotation == null || transitionFinishCallbackStartAnimationWithFlexibleRotation == transitionFinishCallback) {
            transitionFinishCallback2 = transitionFinishCallback;
        } else {
            TransitionLog.debug("RecentsTransitionHandler has flexibleRotationRecentMixed.");
            OplusFlexibleTaskRotationController.getInstance().onTransitionStartResult(iBinder, true);
            transitionFinishCallback2 = transitionFinishCallbackStartAnimationWithFlexibleRotation;
        }
        if (recentsControllerFindController.start(transitionInfo, transaction, transaction2, transitionFinishCallback2)) {
            Transitions.setRunningRemoteTransitionDelegate(iBinder);
            return true;
        }
        OplusFlexibleTaskRotationController.getInstance().onTransitionStartResult(iBinder, false);
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, -8594519572043583178L, 0L, null);
        }
        return false;
    }

    @VisibleForTesting
    public IBinder startRecentsTransition(PendingIntent pendingIntent, Intent intent, Bundle bundle, @Nullable WindowContainerTransaction windowContainerTransaction, IApplicationThread iApplicationThread, IRecentsAnimationRunner iRecentsAnimationRunner) throws Resources.NotFoundException, RemoteException {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, -851688776077722340L, 0L, null);
        }
        boolean z = bundle.getBoolean("is_synthetic_recents_transition", false);
        int launchDisplayId = ActivityOptions.fromBundle(bundle).getLaunchDisplayId();
        int i = launchDisplayId == -1 ? 0 : launchDisplayId;
        SchedUtil.optimizeRecentsAnimForMemProtect(true);
        try {
            RecentsController recentsControllerFindControllerForDisplay = findControllerForDisplay(i);
            if (recentsControllerFindControllerForDisplay != null) {
                recentsControllerFindControllerForDisplay.cancel(recentsControllerFindControllerForDisplay.isSyntheticTransition() ? "existing_running_synthetic_transition" : "existing_running_transition");
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, -7579829179677591675L, 0L, null);
                }
                SchedUtil.optimizeRecentsAnimForMemProtect(false);
                return null;
            }
            for (int i2 = 0; i2 < this.mStateListeners.size(); i2++) {
                this.mStateListeners.get(i2).onTransitionStateChanged(2, i);
            }
            IBinder iBinderStartSyntheticRecentsTransition = z ? startSyntheticRecentsTransition(iRecentsAnimationRunner, i) : startRealRecentsTransition(pendingIntent, intent, bundle, windowContainerTransaction, iRecentsAnimationRunner, i, iApplicationThread);
            if (iBinderStartSyntheticRecentsTransition == null) {
                SchedUtil.optimizeRecentsAnimForMemProtect(false);
            }
            return iBinderStartSyntheticRecentsTransition;
        } catch (Throwable th) {
            SchedUtil.optimizeRecentsAnimForMemProtect(false);
            throw th;
        }
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public void updateFinishT(IBinder iBinder, SurfaceControl.Transaction transaction) {
        RecentsController recentsControllerFindController = findController(iBinder);
        if (recentsControllerFindController == null) {
            Log.e(TAG, "RecentsTransitionHandler.updateFinishT: no controller found");
        } else {
            recentsControllerFindController.updateFinishT(transaction);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    public class RecentsController extends IRecentsAnimationController.Stub {
        public static final int STATE_NEW_TASK = 1;
        private static final int STATE_NORMAL = 0;
        private boolean mAwaitingCancelCompletion;
        private IBinder.DeathRecipient mDeathHandler;
        private final int mDisplayId;
        private Rect mEndRect;
        private IRecentsAnimationRunner mListener;
        TransitionInfo mMergedInfo;
        IBinder mMergedToken;
        private TransitionInfo mMergingInfo;
        private SurfaceControl.Transaction mPendingFinishTransaction;
        private IBinder mPendingFinishTransition;
        private Pair<int[], TaskSnapshot[]> mPendingPauseSnapshotsForCancel;
        private IResultReceiver mPendingRunnerFinishCb;
        IBinder mPlayingToken;
        private SurfaceControl mSnapShotLeash;
        private SurfaceControl mTargetLeash;
        Transitions.ActiveTransition mTmpRemote;
        private SurfaceControl mZoomRootLeash;
        private Rect mZoomWindowCrop;
        private Transitions.TransitionFinishCallback mFinishCB = null;
        private SurfaceControl.Transaction mFinishTransaction = null;
        private HashMap<WindowContainerToken, TaskState> mTaskStates = new HashMap<>();
        private ArrayList<TaskState> mPausingTasks = null;
        private int mPausingDeskId = -1;
        private ArrayList<TaskState> mClosingTasks = null;
        private ArrayList<TaskState> mOpeningTasks = null;
        private WindowContainerToken mPipTask = null;
        private int mPipTaskId = -1;
        private SurfaceControl mPipOverlay = null;
        private WindowContainerToken mRecentsTask = null;
        private int mRecentsTaskId = -1;
        private TransitionInfo mInfo = null;
        private boolean mOpeningSeparateHome = false;
        private boolean mPausingSeparateHome = false;
        private ArrayMap<SurfaceControl, SurfaceControl> mLeashMap = null;
        private PictureInPictureSurfaceTransaction mPipTransaction = null;
        private IBinder mTransition = null;
        private boolean mKeyguardLocked = false;
        private boolean mWillFinishToHome = false;
        private Transitions.TransitionHandler mTakeoverHandler = null;
        private int mState = 0;
        private boolean mIsEnterZoom = false;
        private Bundle mZoomBundle = new Bundle();
        private final int mInstanceId = System.identityHashCode(this);

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.wm.shell.recents.RecentsTransitionHandler$RecentsController$1, reason: invalid class name */
        /* loaded from: classes7.dex */
        class AnonymousClass1 extends IRemoteTransitionFinishedCallback.Stub {
            final /* synthetic */ Transitions.TransitionFinishCallback val$finishCallback;
            final /* synthetic */ TransitionInfo val$info;

            public AnonymousClass1(TransitionInfo transitionInfo, Transitions.TransitionFinishCallback transitionFinishCallback) {
                this.val$info = transitionInfo;
                this.val$finishCallback = transitionFinishCallback;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void lambda$onTransitionFinished$0(TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, Transitions.TransitionFinishCallback transitionFinishCallback) {
                Transitions.ActiveTransition playingRecents;
                SurfaceControl.Transaction transaction2;
                if (!AdaptiveSmoothShellAnimManager.getInstance().isPredictiveBackAnimation(transitionInfo) || (playingRecents = RecentsTransitionHandler.this.mTransitions.getPlayingRecents()) == null) {
                    if (RecentsController.this.mFinishCB == null) {
                        TransitionLog.w("recent already finish, don't release surface and call onMerge");
                        return;
                    } else {
                        TransitionLog.w("call onMerge from launcher.");
                        transitionFinishCallback.onTransitionFinished(null);
                        return;
                    }
                }
                ArrayList<Transitions.ActiveTransition> arrayList = playingRecents.mMerged;
                if (arrayList != null && !arrayList.isEmpty()) {
                    Transitions.ActiveTransition activeTransition = (Transitions.ActiveTransition) playingRecents.mMerged.getLast();
                    if (activeTransition != null && (transaction2 = activeTransition.mFinishT) != null && transaction2.mNativeObject != 0 && transaction != null) {
                        transaction2.merge(transaction);
                        TransitionLog.w("[consumeMerge-onTransitionFinished] predictive back merged is not empty, mFinishT:" + activeTransition.mFinishT.getId() + ", transaction:" + transaction.getId());
                    }
                } else if (RecentsController.this.mFinishTransaction != null && RecentsController.this.mFinishTransaction.mNativeObject != 0 && transaction != null) {
                    TransitionLog.w("[consumeMerge-onTransitionFinished] predictive back, mFinishT:" + RecentsController.this.mFinishTransaction.getId() + ", transaction:" + transaction.getId());
                    RecentsController.this.mFinishTransaction.merge(transaction);
                }
                AdaptiveSmoothShellAnimManager.getInstance().setRemoteToBackAnimContinuous(true);
            }

            public void onTransitionFinished(WindowContainerTransaction windowContainerTransaction, SurfaceControl.Transaction transaction) {
                ShellExecutor shellExecutor = RecentsTransitionHandler.this.mExecutor;
                TransitionInfo transitionInfo = this.val$info;
                Transitions.TransitionFinishCallback transitionFinishCallback = this.val$finishCallback;
                RecentsTransitionHandler$RecentsController$1$$ExternalSyntheticLambda0 recentsTransitionHandler$RecentsController$1$$ExternalSyntheticLambda0 = new RecentsTransitionHandler$RecentsController$1$$ExternalSyntheticLambda0();
                recentsTransitionHandler$RecentsController$1$$ExternalSyntheticLambda0.f$0 = this;
                recentsTransitionHandler$RecentsController$1$$ExternalSyntheticLambda0.f$1 = transitionInfo;
                recentsTransitionHandler$RecentsController$1$$ExternalSyntheticLambda0.f$2 = transaction;
                recentsTransitionHandler$RecentsController$1$$ExternalSyntheticLambda0.f$3 = transitionFinishCallback;
                VarHandle.storeStoreFence();
                shellExecutor.execute(recentsTransitionHandler$RecentsController$1$$ExternalSyntheticLambda0);
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes7.dex */
        class PendingFinishTransitionHandler implements Transitions.TransitionHandler {
            private PendingFinishTransitionHandler() {
            }

            @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
            @Nullable
            public WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
                return null;
            }

            @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
            public void onTransitionConsumed(IBinder iBinder, boolean z, @Nullable SurfaceControl.Transaction transaction) {
                if (RecentsController.this.mPendingFinishTransition == null) {
                    return;
                }
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 2453918240060944389L, 1L, Long.valueOf(RecentsController.this.mInstanceId));
                }
                RecentsController.this.onFinishInner(null);
            }

            @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
            public boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, -6737537019866497532L, 1L, Long.valueOf(RecentsController.this.mInstanceId));
                }
                return false;
            }
        }

        public RecentsController(IRecentsAnimationRunner iRecentsAnimationRunner, int i) throws RemoteException {
            this.mDisplayId = i;
            this.mListener = iRecentsAnimationRunner;
            RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda0 recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda0 = new RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda0();
            recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            this.mDeathHandler = recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda0;
            try {
                iRecentsAnimationRunner.asBinder().linkToDeath(this.mDeathHandler, 0);
            } catch (RemoteException e) {
                Slog.e(RecentsTransitionHandler.TAG, "RecentsController: failed to link to death", e);
                this.mListener = null;
            }
        }

        private boolean allAppsAreTranslucent(ArrayList<TaskState> arrayList) {
            if (arrayList == null) {
                return false;
            }
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (!arrayList.get(size).mIsTranslucent) {
                    return false;
                }
            }
            return true;
        }

        private void cleanUpPausingOrClosingTask(TaskState taskState, WindowContainerTransaction windowContainerTransaction, SurfaceControl.Transaction transaction, boolean z) {
            if (!z && taskState.isLeaf()) {
                windowContainerTransaction.setDoNotPip(taskState.mToken);
            }
            SurfaceControl surfaceControl = taskState.mTaskSurface;
            if (surfaceControl == null || !surfaceControl.isValid()) {
                return;
            }
            transaction.hide(taskState.mTaskSurface);
        }

        private void cleanUpTasksOnFinish(WindowContainerTransaction windowContainerTransaction, SurfaceControl.Transaction transaction, boolean z) throws Resources.NotFoundException {
            for (int i = 0; i < this.mOpeningTasks.size(); i++) {
                if (AdaptiveSmoothShellAnimManager.getInstance().showOpenTaskInFinishIfNeeded(this.mInfo.getTrack(), this.mOpeningTasks.get(i).mToken, this.mMergedToken)) {
                    transaction.show(this.mOpeningTasks.get(i).mTaskSurface);
                }
            }
            setCornerRadiusForFreeformTasks(RecentsTransitionHandler.this.mRecentTasksController.getContext(), transaction, this.mOpeningTasks);
            if (this.mPausingTasks != null) {
                for (int i2 = 0; i2 < this.mPausingTasks.size(); i2++) {
                    cleanUpPausingOrClosingTask(this.mPausingTasks.get(i2), windowContainerTransaction, transaction, z);
                }
            }
            for (int i3 = 0; i3 < this.mClosingTasks.size(); i3++) {
                cleanUpPausingOrClosingTask(this.mClosingTasks.get(i3), windowContainerTransaction, transaction, z);
            }
        }

        private static float[] colorToFloatArray(Color color) {
            return new float[]{color.red(), color.green(), color.blue()};
        }

        private void consumeMerge(TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, -7456572021788229708L, 1L, Long.valueOf(this.mInstanceId));
            }
            Transitions.TransitionFinishCallback transitionFinishCallbackHandleMergeRecentsForFlexible = OplusFlexibleTaskRotationController.getInstance().handleMergeRecentsForFlexible(this.mTransition, transitionInfo, this.mMergedToken, this.mState, transaction, transaction2, this.mFinishTransaction, this.mFinishCB);
            if (transitionFinishCallbackHandleMergeRecentsForFlexible != null && transitionFinishCallbackHandleMergeRecentsForFlexible != this.mFinishCB) {
                TransitionLog.debug("RecentsTransitionHandler consumeMerge has flexibleRotationRecentMixed.");
                this.mFinishCB = transitionFinishCallbackHandleMergeRecentsForFlexible;
                OplusFlexibleTaskRotationController.getInstance().onTransitionStartResult(this.mTransition, true);
            }
            if (AdaptiveSmoothShellAnimManager.getInstance().isPredictiveBackAnimation(transitionInfo)) {
                TransitionLog.always("RecentsController.PredictiveBackAnimMerge: don't apply startT: " + transaction);
            } else {
                transaction.apply();
            }
            RecentsTransitionHandler.this.mIRemoteTransitionFinishedCallback = new AnonymousClass1(transitionInfo, transitionFinishCallback);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: createBackgroundSurface, reason: merged with bridge method [inline-methods] */
        public void lambda$start$7(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, int i) {
            if (RecentsTransitionHandler.this.mBackgroundColor == null) {
                return;
            }
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 812426231714299700L, 1L, Long.valueOf(i));
            }
            SurfaceControl surfaceControlBuild = new SurfaceControl.Builder().setName("recents_background").setColorLayer().setOpaque(true).setParent(surfaceControl).build();
            transaction.setColor(surfaceControlBuild, colorToFloatArray(RecentsTransitionHandler.this.mBackgroundColor));
            transaction.setLayer(surfaceControlBuild, i);
            transaction.setAlpha(surfaceControlBuild, 1.0f);
            transaction.show(surfaceControlBuild);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r16v1 */
        /* JADX WARN: Type inference failed for: r16v2 */
        /* JADX WARN: Type inference failed for: r16v3 */
        /* JADX WARN: Type inference failed for: r24v0, types: [com.android.wm.shell.recents.RecentsTransitionHandler$RecentsController] */
        private void finishInner(boolean z, boolean z2, IResultReceiver iResultReceiver, String str, long j, WindowContainerTransaction windowContainerTransaction) throws Resources.NotFoundException {
            ?? r16;
            int i;
            TransitionInfo.Change change;
            SurfaceControl leash;
            boolean z3;
            WindowContainerToken windowContainerToken;
            WindowContainerToken windowContainerToken2;
            WindowContainerToken windowContainerToken3;
            if (finishSyntheticTransition(iResultReceiver, str)) {
                return;
            }
            SurfaceControl.Transaction transaction = RecentsTransitionHandler.this.mFinishTransactionSupplier != null ? (SurfaceControl.Transaction) RecentsTransitionHandler.this.mFinishTransactionSupplier.get() : new SurfaceControl.Transaction();
            if (this.mAwaitingCancelCompletion) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, -136319532455348315L, 13L, Long.valueOf(this.mInstanceId), Boolean.valueOf(z2));
                }
                WindowContainerTransaction windowContainerTransaction2 = new WindowContainerTransaction();
                cleanUpTasksOnFinish(windowContainerTransaction2, transaction, z2);
                for (int i2 = 0; i2 < RecentsTransitionHandler.this.mMixers.size(); i2++) {
                    ((RecentsMixedHandler) RecentsTransitionHandler.this.mMixers.get(i2)).handleFinishRecents(false, windowContainerTransaction2, transaction);
                }
                this.mPendingRunnerFinishCb = iResultReceiver;
                this.mPendingFinishTransaction = transaction;
                onFinishInner(windowContainerTransaction2);
                return;
            }
            if (this.mFinishCB == null || this.mPendingFinishTransition != null) {
                Slog.e(RecentsTransitionHandler.TAG, "Duplicate call to finish, mFinishCB=" + this.mFinishCB + ", mInstanceId=" + this.mInstanceId + ", mTransition=" + this.mTransition);
                if (iResultReceiver != null) {
                    try {
                        if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 4783697728749450411L, 1L, Long.valueOf(this.mInstanceId));
                        }
                        iResultReceiver.send(0, (Bundle) null);
                        return;
                    } catch (RemoteException e) {
                        Slog.e(RecentsTransitionHandler.TAG, "Failed to report transition finished", e);
                        return;
                    }
                }
                return;
            }
            boolean z4 = (z || this.mWillFinishToHome || this.mPausingTasks == null || this.mState != 0) ? false : true;
            if (z4) {
                AdaptiveSmoothShellAnimManager adaptiveSmoothShellAnimManager = AdaptiveSmoothShellAnimManager.getInstance();
                TransitionInfo transitionInfo = this.mInfo;
                if (adaptiveSmoothShellAnimManager.avoidReturningToAppIfNeed(transitionInfo != null ? transitionInfo.getTrack() : -1)) {
                    z4 = false;
                }
            }
            if (!z && !this.mWillFinishToHome && AdaptiveSmoothShellAnimManager.getInstance().returningToAppWhenKeyGuardLocked(RecentsTransitionHandler.this)) {
                z4 = true;
            }
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                r16 = 0;
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 8378224957991956577L, 3581L, Long.valueOf(this.mInstanceId), Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(this.mWillFinishToHome), Long.valueOf(this.mState), Boolean.valueOf(this.mPausingTasks != null), String.valueOf(str));
            } else {
                r16 = 0;
            }
            TransitionLog.always(String.format("[%d] RecentsController.finishInner: toHome=%b userLeave=%b willFinishToHome=%b state=%d", Integer.valueOf(this.mInstanceId), Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(this.mWillFinishToHome), Integer.valueOf(this.mState)));
            WindowContainerTransaction windowContainerTransaction3 = windowContainerTransaction != null ? windowContainerTransaction : new WindowContainerTransaction();
            if (this.mKeyguardLocked && (windowContainerToken3 = this.mRecentsTask) != null) {
                if (z) {
                    windowContainerTransaction3.reorder(windowContainerToken3, true);
                } else {
                    windowContainerTransaction3.restoreTransientOrder(windowContainerToken3);
                }
            }
            if (z4) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[r16]) {
                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, -2795398877882993822L, 0L, null);
                }
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(this.mOpeningTasks);
                arrayList.addAll(this.mPausingTasks);
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    TaskState taskState = (TaskState) arrayList.get(size);
                    if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[r16]) {
                        ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 3524411208404120479L, 1L, Long.valueOf(taskState.mTaskInfo.taskId));
                    }
                    windowContainerTransaction3.reorder(taskState.mToken, true);
                    transaction.show(taskState.mTaskSurface);
                }
                setCornerRadiusForFreeformTasks(RecentsTransitionHandler.this.mRecentTasksController.getContext(), transaction, arrayList);
                if (!this.mKeyguardLocked && (windowContainerToken2 = this.mRecentsTask) != null) {
                    windowContainerTransaction3.restoreTransientOrder(windowContainerToken2);
                }
            } else if (z && this.mOpeningSeparateHome && this.mPausingTasks != null) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[r16]) {
                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 7705607535415475525L, 0L, null);
                }
                for (int i3 = r16; i3 < this.mOpeningTasks.size(); i3++) {
                    TaskState taskState2 = this.mOpeningTasks.get(i3);
                    if (taskState2.mTaskInfo.topActivityType == 2) {
                        windowContainerTransaction3.reorder(taskState2.mToken, true);
                    }
                    transaction.show(taskState2.mTaskSurface);
                }
                for (int size2 = this.mPausingTasks.size() - 1; size2 >= 0; size2--) {
                    transaction.hide(this.mPausingTasks.get(size2).mTaskSurface);
                }
                if (!this.mKeyguardLocked && (windowContainerToken = this.mRecentsTask) != null) {
                    windowContainerTransaction3.restoreTransientOrder(windowContainerToken);
                }
            } else {
                if (z && this.mWillFinishToHome) {
                    AdaptiveSmoothShellAnimManager.getInstance().hideOpenTaskInFinishIfNeeded();
                }
                if (this.mPausingSeparateHome) {
                    if (this.mOpeningTasks.isEmpty()) {
                        if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[r16]) {
                            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, -7724966684610905687L, 0L, null);
                        }
                    } else if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[r16]) {
                        ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 5024705213560797545L, 0L, null);
                    }
                }
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[r16]) {
                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 7501267451241772263L, 0L, null);
                }
                cleanUpTasksOnFinish(windowContainerTransaction3, transaction, z2);
                if (this.mPipTransaction != null && z2) {
                    int i4 = this.mPipTaskId;
                    WindowContainerToken windowContainerToken4 = this.mPipTask;
                    if (windowContainerToken4 != null) {
                        change = this.mInfo.getChange(windowContainerToken4);
                        i = change.getTaskInfo().taskId;
                        leash = change.getLeash();
                    } else if (i4 != -1) {
                        TransitionInfo.Change change2 = null;
                        SurfaceControl leash2 = null;
                        for (TransitionInfo.Change change3 : this.mInfo.getChanges()) {
                            if (change3.getTaskInfo() != null && change3.getTaskInfo().taskId == this.mPipTaskId) {
                                leash2 = change3.getLeash();
                                if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[r16]) {
                                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, -4811508400070969094L, 1L, Long.valueOf(this.mPipTaskId));
                                }
                                change2 = change3;
                            }
                        }
                        i = i4;
                        change = change2;
                        leash = leash2;
                    } else {
                        i = i4;
                        change = null;
                        leash = null;
                    }
                    if (leash != null) {
                        SurfaceControl surfaceControl = this.mPipOverlay;
                        if (surfaceControl == null || !surfaceControl.isValid()) {
                            z3 = r16;
                        } else {
                            transaction.reparent(this.mPipOverlay, leash).setLayer(this.mPipOverlay, Integer.MAX_VALUE);
                            this.mPipOverlay = null;
                            z3 = true;
                        }
                        transaction.show(leash);
                        PictureInPictureSurfaceTransaction.apply(this.mPipTransaction, leash, transaction);
                        if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[r16]) {
                            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 1735868815195455144L, 0L, String.valueOf(this.mPipTransaction));
                        }
                        if (PipFlags.isPip2ExperimentEnabled()) {
                            TransitionRequestInfo transitionRequestInfo = new TransitionRequestInfo(10, (ActivityManager.RunningTaskInfo) null, change.getTaskInfo(), (TransitionRequestInfo.RemoteTransitionInfo) null, (List) null, 0);
                            Transitions.RequestResult requestResultDispatchRequest = RecentsTransitionHandler.this.mTransitions.dispatchRequest(this.mTransition, transitionRequestInfo, null);
                            if (requestResultDispatchRequest == null) {
                                Slog.e(RecentsTransitionHandler.TAG, "RecentsController.finishInner: PipHandler not consumed, clear stuck scheduled_enter_pip and retry");
                                RecentsTransitionHandler.this.hookPipTransitionNotConsumed();
                                requestResultDispatchRequest = RecentsTransitionHandler.this.mTransitions.dispatchRequest(this.mTransition, transitionRequestInfo, null);
                            }
                            if (requestResultDispatchRequest == null) {
                                Slog.e(RecentsTransitionHandler.TAG, "RecentsController.finishInner: pip2 dispatchRequest still null, finish recents normally. pipTaskId=" + i);
                                this.mPendingRunnerFinishCb = iResultReceiver;
                                this.mPendingFinishTransaction = transaction;
                                onFinishInner(windowContainerTransaction3);
                                return;
                            }
                            windowContainerTransaction3.merge(requestResultDispatchRequest.mWct, true);
                            WCTExtInfoReflectionHelper.setEnterPipToWctExtendInfo(windowContainerTransaction3, true);
                            boolean z5 = (z3 || !RecentsTransitionHandler.shouldSkipLiveSwipePipSnapshot(change.getTaskInfo(), i, this.mInfo)) ? r16 : true;
                            int i5 = (z3 || z5) ? i : -1;
                            WCTExtInfoReflectionHelper.setPipOverlayTaskId(windowContainerTransaction3, i5);
                            StringBuilder sb = new StringBuilder("PipSnapshotPolicy: swipe request, taskId=");
                            sb.append(i);
                            sb.append(", skipTaskId=");
                            ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0.m(i5, ", hasOverlay=", ", liveSwipe=", sb, z3);
                            sb.append(z5);
                            Log.i(RecentsTransitionHandler.TAG, sb.toString());
                            OplusPipShellExt.getInstance().setRecentToPipTransition(RecentsTransitionHandler.this.mTransitions.startTransition(10, windowContainerTransaction3, requestResultDispatchRequest.mHandler));
                            windowContainerTransaction3.clear();
                            for (int i6 = r16; i6 < RecentsTransitionHandler.this.mMixers.size(); i6++) {
                                ((RecentsMixedHandler) RecentsTransitionHandler.this.mMixers.get(i6)).handleFinishRecents(z4, windowContainerTransaction3, transaction);
                            }
                            OplusFlexibleTaskRotationController.getInstance().handleTransitionFinish(this.mTransition, z4, (z && this.mWillFinishToHome) ? true : r16, windowContainerTransaction3, transaction);
                            this.mPendingRunnerFinishCb = iResultReceiver;
                            this.mPendingFinishTransaction = transaction;
                            if (OplusFlexibleTaskRotationController.getInstance().hasActiveRecentsFlexibleFixRotation(this.mTransition)) {
                                onFinishInner(windowContainerTransaction3);
                                return;
                            } else {
                                onFinishInner(null);
                                return;
                            }
                        }
                    } else if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[r16]) {
                        ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 9022094119540111634L, 16L, String.valueOf(this.mPipTransaction), String.valueOf(this.mPipTask), Long.valueOf(this.mPipTaskId));
                    }
                }
            }
            boolean z6 = z4;
            AdaptiveSmoothShellAnimManager adaptiveSmoothShellAnimManager2 = AdaptiveSmoothShellAnimManager.getInstance();
            if (z && this.mWillFinishToHome) {
                adaptiveSmoothShellAnimManager2.reorderHomeWhenFinish(this.mState, this.mRecentsTask, this.mInfo.getTrack(), windowContainerTransaction3);
            }
            WindowContainerTransaction windowContainerTransaction4 = windowContainerTransaction3;
            adaptiveSmoothShellAnimManager2.recordRecentFinishState(windowContainerTransaction4, z, j, RecentsTransitionHandler.this.mRecentFinishInputConsumerEnabled, (adaptiveSmoothShellAnimManager2.isDeferCommit() && this.mState == 1) ? true : r16);
            this.mIsEnterZoom = ZoomUtil.handleRecentEnterZoom(this.mIsEnterZoom, transaction, RecentsTransitionHandler.this.mTransitions, this.mZoomBundle, this.mZoomRootLeash, this.mSnapShotLeash, this.mTargetLeash, this.mEndRect, this.mZoomWindowCrop);
            AdaptiveSmoothShellAnimManager.getInstance().hookRecentFinish();
            for (int i7 = r16; i7 < RecentsTransitionHandler.this.mMixers.size(); i7++) {
                ((RecentsMixedHandler) RecentsTransitionHandler.this.mMixers.get(i7)).handleFinishRecents(z6, windowContainerTransaction4, transaction);
            }
            OplusFlexibleTaskRotationController.getInstance().handleTransitionFinish(this.mTransition, z6, (z && this.mWillFinishToHome) ? true : r16, windowContainerTransaction4, transaction);
            this.mPendingRunnerFinishCb = iResultReceiver;
            this.mPendingFinishTransaction = transaction;
            onFinishInner(windowContainerTransaction4);
        }

        private int getCornerRadius(Context context, int i) throws Resources.NotFoundException {
            Context displayContext = RecentsTransitionHandler.this.mDisplayController.getDisplayContext(i);
            if (displayContext != null) {
                context = displayContext;
            }
            return context.getResources().getDimensionPixelSize(R.dimen.desktop_windowing_freeform_rounded_corner_radius);
        }

        private Pair<int[], TaskSnapshot[]> getSnapshotsForPausingTasks() {
            TaskSnapshot[] taskSnapshotArr;
            ArrayList<TaskState> arrayList = this.mPausingTasks;
            int[] iArr = null;
            if (arrayList == null || arrayList.size() <= 0) {
                taskSnapshotArr = null;
            } else {
                int[] iArr2 = new int[this.mPausingTasks.size()];
                taskSnapshotArr = new TaskSnapshot[this.mPausingTasks.size()];
                for (int i = 0; i < this.mPausingTasks.size(); i++) {
                    try {
                        TaskState taskState = this.mPausingTasks.get(0);
                        if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, -564434088454636251L, 5L, Long.valueOf(this.mInstanceId), Long.valueOf(taskState.mTaskInfo.taskId));
                        }
                        taskSnapshotArr[i] = TaskSnapshotManager.getInstance().takeTaskSnapshot(taskState.mTaskInfo.taskId, true);
                    } catch (RemoteException unused) {
                    }
                }
                iArr = iArr2;
            }
            return new Pair<>(iArr, taskSnapshotArr);
        }

        private boolean isSettingsTaskInPlayingRecents() {
            Intent intent;
            TransitionInfo transitionInfo = this.mInfo;
            if (transitionInfo == null) {
                return false;
            }
            Iterator it = transitionInfo.getChanges().iterator();
            while (it.hasNext()) {
                ActivityManager.RunningTaskInfo taskInfo = ((TransitionInfo.Change) it.next()).getTaskInfo();
                if (taskInfo != null && (intent = taskInfo.baseIntent) != null && intent.getComponent() != null && FantasyWindowDBConstants.PACKAGE_NAME_SETTINGS.equals(taskInfo.baseIntent.getComponent().getPackageName())) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$detachNavigationBarFromApp$31() {
            if (this.mTransition == null) {
                return;
            }
            try {
                ActivityTaskManager.getService().detachNavigationBarFromApp(this.mTransition);
            } catch (RemoteException e) {
                Slog.e(RecentsTransitionHandler.TAG, "Failed to detach the navigation bar from app", e);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$finish$26(boolean z, boolean z2, IResultReceiver iResultReceiver) throws Resources.NotFoundException {
            finishInner(z, z2, iResultReceiver, "requested");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$finishExtended$27(boolean z, boolean z2, long j) throws Resources.NotFoundException {
            finishInner(z, z2, null, "requested", j, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$finishWithWCT$28(boolean z, boolean z2, long j, WindowContainerTransaction windowContainerTransaction) throws Resources.NotFoundException {
            finishInner(z, z2, null, "requested", j, windowContainerTransaction);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$handOffAnimation$8(Transitions.TransitionFinishCallback transitionFinishCallback, WindowContainerTransaction windowContainerTransaction) throws Resources.NotFoundException {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 6127017363858667288L, 1L, Long.valueOf(this.mInstanceId));
            }
            this.mFinishCB = transitionFinishCallback;
            finishInner(true, false, null, "takeOverAnimation");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$handOffAnimation$9(RemoteAnimationTarget[] remoteAnimationTargetArr, WindowAnimationState[] windowAnimationStateArr) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 7080950910277792428L, 1L, Long.valueOf(this.mInstanceId));
            }
            if (this.mTakeoverHandler == null) {
                Slog.e(RecentsTransitionHandler.TAG, "Tried to hand off an animation without a valid takeover handler.");
                return;
            }
            if (remoteAnimationTargetArr.length != windowAnimationStateArr.length) {
                Slog.e(RecentsTransitionHandler.TAG, "Tried to hand off an animation, but the number of targets (" + remoteAnimationTargetArr.length + ") doesn't match the number of states (" + windowAnimationStateArr.length + ")");
                return;
            }
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 8368627614333417427L, 21L, Long.valueOf(this.mInstanceId), Long.valueOf(windowAnimationStateArr.length), Long.valueOf(this.mInfo.getChanges().size()));
            }
            int size = this.mInfo.getChanges().size();
            WindowAnimationState[] windowAnimationStateArr2 = new WindowAnimationState[size];
            for (int i = 0; i < remoteAnimationTargetArr.length; i++) {
                windowAnimationStateArr2[size - remoteAnimationTargetArr[i].prefixOrderIndex] = windowAnimationStateArr[i];
            }
            Transitions.TransitionFinishCallback transitionFinishCallback = this.mFinishCB;
            this.mFinishCB = null;
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 5597521808764776610L, 5L, Long.valueOf(this.mInstanceId), Long.valueOf(size));
            }
            Transitions.TransitionHandler transitionHandler = this.mTakeoverHandler;
            IBinder iBinder = this.mTransition;
            TransitionInfo transitionInfo = this.mInfo;
            SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
            RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda7 recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda7 = new RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda7();
            recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda7.f$0 = this;
            recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda7.f$1 = transitionFinishCallback;
            VarHandle.storeStoreFence();
            transitionHandler.takeOverAnimation(iBinder, transitionInfo, transaction, recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda7, windowAnimationStateArr2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$merge$10() {
            onFinishInner(null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$merge$11() throws Resources.NotFoundException {
            finishInner(true, false, null, "transit_sleep_oneshot");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$merge$12() throws Resources.NotFoundException {
            cancel("transit_sleep");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$merge$13() throws Resources.NotFoundException {
            cancel(true, this.mWillFinishToHome, "transit_remove_pip");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$merge$14() throws Resources.NotFoundException {
            finishInner(true, false, null, "keyguard_oneshot");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$merge$15() throws Resources.NotFoundException {
            cancel(this.mWillFinishToHome, false, "keyguard_locked");
        }

        private /* synthetic */ void lambda$merge$16(Transitions.TransitionFinishCallback transitionFinishCallback, IBinder iBinder, WindowContainerTransaction windowContainerTransaction) {
            transitionFinishCallback.onTransitionFinished(windowContainerTransaction);
            RecentsTransitionHandler.this.mTransitions.getLeashManager().cleanUp(iBinder);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$merge$17(ActivityManager.RunningTaskInfo runningTaskInfo) throws Resources.NotFoundException {
            cancel("task #" + runningTaskInfo.taskId + " is bubble");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$merge$18(ActivityManager.RunningTaskInfo runningTaskInfo) throws Resources.NotFoundException {
            cancel("task #" + runningTaskInfo.taskId + " is always_on_top");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$merge$19(ActivityManager.RunningTaskInfo runningTaskInfo) throws Resources.NotFoundException {
            cancel("task #" + runningTaskInfo.taskId + " is removed with its original parent");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$merge$20() throws Resources.NotFoundException {
            cancel(true, true, "display change");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$merge$21() throws Resources.NotFoundException {
            finishInner(true, false, null, "merge");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$merge$22() {
            sendCancelWithSnapshots();
            ShellExecutor shellExecutor = RecentsTransitionHandler.this.mExecutor;
            RecentsTransitionHandler$$ExternalSyntheticLambda0 recentsTransitionHandler$$ExternalSyntheticLambda0 = new RecentsTransitionHandler$$ExternalSyntheticLambda0(10);
            recentsTransitionHandler$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            shellExecutor.executeDelayed(recentsTransitionHandler$$ExternalSyntheticLambda0, 0L);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$merge$23(boolean z) throws Resources.NotFoundException {
            cancel(!z, false, "didn't merge");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$new$0() throws Resources.NotFoundException {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, -8322929235470962491L, 1L, Long.valueOf(this.mInstanceId));
            }
            Slog.e(RecentsTransitionHandler.TAG, "RecentsController.DeathRecipient: binder died, mInstanceId:" + this.mInstanceId);
            finishInner(this.mWillFinishToHome, false, null, "deathRecipient");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$new$1() {
            ShellExecutor shellExecutor = RecentsTransitionHandler.this.mExecutor;
            RecentsTransitionHandler$$ExternalSyntheticLambda0 recentsTransitionHandler$$ExternalSyntheticLambda0 = new RecentsTransitionHandler$$ExternalSyntheticLambda0(9);
            recentsTransitionHandler$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            shellExecutor.execute(recentsTransitionHandler$$ExternalSyntheticLambda0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$notifyRecentsTransitionScene$29(int i) {
            OplusFlexibleTaskRotationController.getInstance().notifyRecentsTransitionScene(i, this.mTransition, this.mFinishTransaction);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$setFinishTaskTransaction$25(int i, PictureInPictureSurfaceTransaction pictureInPictureSurfaceTransaction, SurfaceControl surfaceControl) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 518525023057359864L, 53L, Long.valueOf(this.mInstanceId), Long.valueOf(i), Boolean.valueOf(this.mFinishCB != null));
            }
            if (this.mFinishCB == null) {
                return;
            }
            this.mPipTransaction = pictureInPictureSurfaceTransaction;
            this.mPipTaskId = i;
            this.mPipOverlay = surfaceControl;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$setInputConsumerEnabled$24(boolean z) {
            Transitions.TransitionFinishCallback transitionFinishCallback = this.mFinishCB;
            if (transitionFinishCallback == null || !z) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, -7556875887646265289L, 15L, Boolean.valueOf(transitionFinishCallback != null), Boolean.valueOf(z));
                    return;
                }
                return;
            }
            int displayId = this.mInfo.getRootCount() > 0 ? this.mInfo.getRoot(0).getDisplayId() : 0;
            try {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, -4169896698222200348L, 1L, Long.valueOf(this.mInstanceId));
                }
                ActivityTaskManager.getService().focusTopTask(displayId);
            } catch (RemoteException e) {
                Slog.e(RecentsTransitionHandler.TAG, "Failed to set focused task", e);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$setWillFinishToHome$30(boolean z) {
            this.mWillFinishToHome = z;
            AdaptiveSmoothShellAnimManager adaptiveSmoothShellAnimManager = AdaptiveSmoothShellAnimManager.getInstance();
            WindowContainerToken windowContainerToken = this.mRecentsTask;
            if (windowContainerToken != null) {
                adaptiveSmoothShellAnimManager.setOneShotClearToken(windowContainerToken);
            }
            if (!z) {
                adaptiveSmoothShellAnimManager.setDeferCommit(false);
            } else if (adaptiveSmoothShellAnimManager.isOneShotDeferCommitRequested()) {
                adaptiveSmoothShellAnimManager.setDeferCommit(true);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$setupFinishOnTimeout$2(IBinder iBinder) throws Resources.NotFoundException {
            if (this.mTransition != iBinder || this.mFinishCB == null) {
                return;
            }
            finishInner(true, false, null, "cancel-timeout");
        }

        private /* synthetic */ void lambda$start$4(Transitions.TransitionFinishCallback transitionFinishCallback, IBinder iBinder, WindowContainerTransaction windowContainerTransaction) {
            transitionFinishCallback.onTransitionFinished(windowContainerTransaction);
            RecentsTransitionHandler.this.mTransitions.getLeashManager().cleanUp(iBinder);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ int lambda$start$5(TransitionInfo transitionInfo, TransitionInfo.Change change) {
            return TransitionUtil.rootIndexFor(change, transitionInfo);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ SurfaceControl lambda$start$6(TransitionInfo transitionInfo, int i) {
            return transitionInfo.getRoot(i).getLeash();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ boolean lambda$startSyntheticTransition$3(ActivityManager.RunningTaskInfo runningTaskInfo) {
            return runningTaskInfo.getActivityType() == 2;
        }

        private void mergeActivityOnly(TransitionInfo transitionInfo, SurfaceControl.Transaction transaction) {
            for (int i = 0; i < transitionInfo.getChanges().size(); i++) {
                TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(i);
                if (change != null && change.getLeash() != null && change.getLeash().isValid()) {
                    if (TransitionUtil.isOpeningType(change.getMode())) {
                        transaction.show(change.getLeash());
                        transaction.setAlpha(change.getLeash(), 1.0f);
                    } else if (TransitionUtil.isClosingType(change.getMode())) {
                        if (!AdaptiveSmoothShellAnimManager.getInstance().skipHideLauncher(transitionInfo, this.mInfo, change)) {
                            transaction.hide(change.getLeash());
                        }
                    } else if (change.getMode() == 6 && change.getTaskFragmentToken() != null && change.getStartAbsBounds() != null && change.getEndAbsBounds() != null && !change.getStartAbsBounds().equals(change.getEndAbsBounds()) && isSettingsTaskInPlayingRecents()) {
                        if (change.getEndRelOffset() != null) {
                            transaction.setPosition(change.getLeash(), r2.x, r2.y);
                        }
                        transaction.show(change.getLeash());
                        transaction.setAlpha(change.getLeash(), 1.0f);
                    }
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void onFinishInner(@Nullable WindowContainerTransaction windowContainerTransaction) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 8994155724944389193L, 1L, Long.valueOf(this.mInstanceId));
            }
            Transitions.TransitionFinishCallback transitionFinishCallback = this.mFinishCB;
            IResultReceiver iResultReceiver = this.mPendingRunnerFinishCb;
            this.mFinishTransaction.merge(this.mPendingFinishTransaction);
            transitionFinishCallback.onTransitionFinished(windowContainerTransaction);
            cleanUp();
            ZoomUtil.updateCurrentLeash(null, null);
            ZoomUtil.setEnterFlexibleFreeformLeashInfo(null, null, null, this.mEndRect, this.mZoomWindowCrop, null);
            if (iResultReceiver != null) {
                try {
                    if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                        ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 4783697728749450411L, 1L, Long.valueOf(this.mInstanceId));
                    }
                    iResultReceiver.send(0, (Bundle) null);
                } catch (RemoteException e) {
                    Slog.e(RecentsTransitionHandler.TAG, "Failed to report transition finished", e);
                }
            }
        }

        private void refuseMerge(SurfaceControl.Transaction transaction, @Nullable Runnable runnable) {
            if (runnable != null) {
                runnable.run();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean sendCancel(@Nullable int[] iArr, @Nullable TaskSnapshot[] taskSnapshotArr) {
            String str = taskSnapshotArr != null ? "with snapshots" : "";
            try {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, -9022140943350351976L, 1L, Long.valueOf(this.mInstanceId), str);
                }
                this.mListener.onAnimationCanceled(iArr, taskSnapshotArr);
                return true;
            } catch (RemoteException e) {
                Slog.e(RecentsTransitionHandler.TAG, "Error canceling recents animation", e);
                return false;
            }
        }

        private boolean sendCancelWithSnapshots() {
            Pair<int[], TaskSnapshot[]> snapshotsForPausingTasks = this.mPendingPauseSnapshotsForCancel;
            if (snapshotsForPausingTasks == null) {
                snapshotsForPausingTasks = getSnapshotsForPausingTasks();
            }
            return sendCancel((int[]) snapshotsForPausingTasks.first, (TaskSnapshot[]) snapshotsForPausingTasks.second);
        }

        private void setCornerRadiusForFreeformTasks(Context context, SurfaceControl.Transaction transaction, List<TaskState> list) throws Resources.NotFoundException {
            for (int i = 0; i < list.size(); i++) {
                TaskState taskState = list.get(i);
                ActivityManager.RunningTaskInfo runningTaskInfo = taskState.mTaskInfo;
                if (runningTaskInfo != null && runningTaskInfo.isFreeform()) {
                    transaction.setCornerRadius(taskState.mTaskSurface, getCornerRadius(context, taskState.mTaskInfo.displayId));
                }
            }
        }

        private void setupFinishOnTimeout(IBinder iBinder) {
            ShellExecutor shellExecutor = RecentsTransitionHandler.this.mExecutor;
            RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda1 recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda1 = new RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda1(0);
            recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda1.f$0 = this;
            recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda1.f$1 = iBinder;
            VarHandle.storeStoreFence();
            shellExecutor.executeDelayed(recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda1, 200L);
        }

        private TaskState updateTaskState(TransitionInfo.Change change, @Nullable SurfaceControl surfaceControl) {
            return new TaskState(change, surfaceControl);
        }

        public void cachePlayingAndMergedInfo(IBinder iBinder, IBinder iBinder2, TransitionInfo transitionInfo) {
            this.mPlayingToken = iBinder;
            this.mMergedToken = iBinder2;
            this.mMergedInfo = transitionInfo;
        }

        public void cancel(boolean z, boolean z2, String str) throws Resources.NotFoundException {
            TransitionInfo transitionInfo;
            if (cancelSyntheticTransition(str)) {
                return;
            }
            OplusFlexibleTaskRotationController.getInstance().handleRecentCancel(this.mTransition, z, z2, str);
            AdaptiveSmoothShellAnimManager.getInstance().onRecentsCancel(this);
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 670018289057347867L, 61L, Long.valueOf(this.mInstanceId), Boolean.valueOf(z), Boolean.valueOf(z2), String.valueOf(str));
            }
            if (this.mListener != null) {
                if (z2) {
                    sendCancelWithSnapshots();
                } else {
                    sendCancel(null, null);
                }
            }
            if (z && (transitionInfo = this.mMergingInfo) != null && this.mPausingTasks != null && transitionInfo.getType() == 6 && TransitionUtil.hasDisplayChange(this.mMergingInfo)) {
                List changes = this.mMergingInfo.getChanges();
                for (int size = changes.size() - 1; size >= 0; size--) {
                    TransitionInfo.Change change = (TransitionInfo.Change) changes.get(size);
                    if (change.getTaskInfo() != null && change.getMode() == 6 && TaskState.indexOf(this.mPausingTasks, change) >= 0) {
                        change.setMode(4);
                        if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 8558764067932683865L, 5L, Long.valueOf(this.mInstanceId), Long.valueOf(r10.taskId));
                        }
                    }
                }
            }
            if (this.mFinishCB == null) {
                cleanUp();
                return;
            }
            if (!z2) {
                finishInner(z, false, null, "cancel");
                return;
            }
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, -8843963695800763331L, 1L, Long.valueOf(this.mInstanceId));
            }
            this.mAwaitingCancelCompletion = true;
            setupFinishOnTimeout(this.mTransition);
        }

        public boolean cancelSyntheticTransition(String str) {
            if (!isSyntheticTransition()) {
                return false;
            }
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 7929383390866127656L, 1L, Long.valueOf(this.mInstanceId), String.valueOf(str));
            }
            try {
                this.mListener.onAnimationCanceled(new int[0], new TaskSnapshot[0]);
            } catch (RemoteException e) {
                Slog.e(RecentsTransitionHandler.TAG, "Error canceling previous recents animation", e);
            }
            cleanUp();
            return true;
        }

        public void cleanUp() {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 3856935944170387493L, 1L, Long.valueOf(this.mInstanceId));
            }
            SchedUtil.optimizeRecentsAnimForMemProtect(false);
            AdaptiveSmoothShellAnimManager.getInstance().onRecentsCleanup(this);
            if (this.mTransition != null) {
                OplusPanoramaWorkBranchAnimController.getInstance().discardDeferredRecentPanoramaFinishTransaction(this.mTransition);
            }
            IRecentsAnimationRunner iRecentsAnimationRunner = this.mListener;
            if (iRecentsAnimationRunner != null && this.mDeathHandler != null) {
                iRecentsAnimationRunner.asBinder().unlinkToDeath(this.mDeathHandler, 0);
                this.mDeathHandler = null;
            }
            this.mListener = null;
            this.mFinishCB = null;
            if (this.mLeashMap != null) {
                for (int i = 0; i < this.mLeashMap.size(); i++) {
                    this.mLeashMap.valueAt(i).release();
                }
                this.mLeashMap = null;
            }
            this.mFinishTransaction = null;
            this.mAwaitingCancelCompletion = false;
            this.mTaskStates.clear();
            this.mPausingTasks = null;
            this.mPausingDeskId = -1;
            this.mClosingTasks = null;
            this.mOpeningTasks = null;
            this.mInfo = null;
            this.mMergingInfo = null;
            this.mTransition = null;
            this.mPendingPauseSnapshotsForCancel = null;
            this.mPipTaskId = -1;
            this.mPipTask = null;
            this.mPipTransaction = null;
            this.mPendingRunnerFinishCb = null;
            this.mPendingFinishTransition = null;
            SurfaceControl.Transaction transaction = this.mPendingFinishTransaction;
            if (transaction != null) {
                transaction.close();
            }
            this.mPendingFinishTransaction = null;
            RecentsTransitionHandler.this.mControllers.remove(this);
            for (int i2 = 0; i2 < RecentsTransitionHandler.this.mStateListeners.size(); i2++) {
                ((RecentsTransitionStateListener) RecentsTransitionHandler.this.mStateListeners.get(i2)).onTransitionStateChanged(1, this.mDisplayId);
            }
        }

        @Override // com.android.wm.shell.recents.IRecentsAnimationController
        public void detachNavigationBarFromApp(boolean z) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, -8743103462975981981L, 1L, Long.valueOf(this.mInstanceId));
            }
            ShellExecutor shellExecutor = RecentsTransitionHandler.this.mExecutor;
            RecentsTransitionHandler$$ExternalSyntheticLambda0 recentsTransitionHandler$$ExternalSyntheticLambda0 = new RecentsTransitionHandler$$ExternalSyntheticLambda0(11);
            recentsTransitionHandler$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            shellExecutor.execute(recentsTransitionHandler$$ExternalSyntheticLambda0);
        }

        @Override // com.android.wm.shell.recents.IRecentsAnimationController
        public void enterZoomFromRecent(SurfaceControl surfaceControl, SurfaceControl surfaceControl2, SurfaceControl surfaceControl3, Rect rect, Rect rect2, Bundle bundle) {
            if (OplusPanoramaWorkBranchAnimController.getInstance().finishTransitionFromRecent(bundle, this.mTransition, this.mFinishTransaction)) {
                finish(bundle.getBoolean("toHome"), bundle.getBoolean("sendUserLeaveHint"), null);
                return;
            }
            if (bundle != null && bundle.getBoolean("isFlexibleTask")) {
                this.mZoomRootLeash = surfaceControl;
                this.mTargetLeash = surfaceControl3;
                this.mSnapShotLeash = surfaceControl2;
                this.mZoomWindowCrop = rect;
                this.mEndRect = rect2;
                this.mZoomBundle.putBoolean("isFlexibleTask", true);
                this.mZoomBundle.putFloat("flexibleScale", bundle.getFloat("flexibleScale"));
                this.mZoomBundle.putInt("flexibleRadius", bundle.getInt("flexibleRadius"));
                this.mZoomBundle.putInt("flexibleShadows", bundle.getInt("flexibleShadows"));
                this.mZoomBundle.putInt("topTaskLayer", bundle.getInt("topTaskLayer"));
                this.mZoomBundle.putBoolean("isAlphaFloatAnim", bundle.getBoolean("isAlphaFloatAnim"));
                this.mZoomBundle.putFloat("flexibleSnapshotScale", bundle.getFloat("flexibleSnapshotScale", 1.0f));
                this.mZoomBundle.putInt("flexibleTaskId", bundle.getInt("flexibleTaskId", -1));
                this.mIsEnterZoom = true;
            }
            if (surfaceControl3 != null && surfaceControl3.isValid() && surfaceControl != null && surfaceControl.isValid() && bundle != null) {
                this.mZoomRootLeash = surfaceControl;
                this.mTargetLeash = surfaceControl3;
                this.mZoomWindowCrop = rect;
                this.mEndRect = rect2;
                this.mZoomBundle.putFloat("ZoomScale", bundle.getFloat("ZoomScale"));
                this.mZoomBundle.putBoolean("hideWindow", bundle.getBoolean("hideWindow"));
                this.mZoomBundle.putInt("zoomRadius", bundle.getInt("zoomRadius"));
                this.mIsEnterZoom = true;
            }
            Slog.i(RecentsTransitionHandler.TAG, "enterZoomFromRecent and finish recent animation, instanceId=" + this.mInstanceId + ", mFinishCB = " + this.mFinishCB + ", transition = " + this.mTransition);
            finish(this.mZoomBundle.getBoolean("toHome"), this.mZoomBundle.getBoolean("sendUserLeaveHint"), null);
        }

        @Override // com.android.wm.shell.recents.IRecentsAnimationController
        @SuppressLint({"NewApi"})
        public void finish(boolean z, boolean z2, IResultReceiver iResultReceiver) {
            StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("RecentsController.finish toHome:", " sendUserLeaveHint:", " callingPid:", z, z2);
            sbM.append(Binder.getCallingPid());
            sbM.append(" callingUid:");
            sbM.append(Binder.getCallingUid());
            Slog.i(RecentsTransitionHandler.TAG, sbM.toString());
            ShellExecutor shellExecutor = RecentsTransitionHandler.this.mExecutor;
            RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda25 recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda25 = new RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda25();
            recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda25.f$0 = this;
            recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda25.f$1 = z;
            recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda25.f$2 = z2;
            recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda25.f$3 = iResultReceiver;
            VarHandle.storeStoreFence();
            shellExecutor.execute(recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda25);
        }

        @Override // com.android.wm.shell.recents.IRecentsAnimationController
        public void finishExtended(boolean z, boolean z2, long j) {
            StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("RecentsController.finish toHome:", " sendUserLeaveHint:", " seqId:", z, z2);
            sbM.append(j);
            sbM.append(" callingPid:");
            sbM.append(Binder.getCallingPid());
            sbM.append(" callingUid:");
            sbM.append(Binder.getCallingUid());
            TransitionLog.w(sbM.toString());
            RecentsTransitionHandler recentsTransitionHandler = RecentsTransitionHandler.this;
            recentsTransitionHandler.mRecentFinishInputConsumerEnabled = recentsTransitionHandler.mInputConsumerEnabled;
            ShellExecutor shellExecutor = RecentsTransitionHandler.this.mExecutor;
            RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda26 recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda26 = new RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda26();
            recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda26.f$0 = this;
            recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda26.f$1 = z;
            recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda26.f$2 = z2;
            recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda26.f$3 = j;
            VarHandle.storeStoreFence();
            shellExecutor.execute(recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda26);
        }

        @Override // com.android.wm.shell.recents.IRecentsAnimationController
        public void finishPutt(int i, int i2, Rect rect, int i3, Bundle bundle) {
        }

        public boolean finishSyntheticTransition(IResultReceiver iResultReceiver, String str) {
            if (!isSyntheticTransition()) {
                return false;
            }
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, -1388540859255603550L, 1L, Long.valueOf(this.mInstanceId), String.valueOf(str));
            }
            if (iResultReceiver != null) {
                try {
                    if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                        ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 4783697728749450411L, 1L, Long.valueOf(this.mInstanceId));
                    }
                    iResultReceiver.send(0, (Bundle) null);
                } catch (RemoteException e) {
                    Slog.e(RecentsTransitionHandler.TAG, "Failed to report transition finished", e);
                }
            }
            cleanUp();
            return true;
        }

        @Override // com.android.wm.shell.recents.IRecentsAnimationController
        public void finishWithWCT(boolean z, boolean z2, long j, WindowContainerTransaction windowContainerTransaction) {
            StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("RecentsController.finish toHome:", " sendUserLeaveHint:", " seqId:", z, z2);
            sbM.append(j);
            sbM.append(" callingPid:");
            sbM.append(Binder.getCallingPid());
            sbM.append(" callingUid:");
            sbM.append(Binder.getCallingUid());
            sbM.append("; finishWct: ");
            sbM.append(windowContainerTransaction);
            TransitionLog.w(sbM.toString());
            RecentsTransitionHandler recentsTransitionHandler = RecentsTransitionHandler.this;
            recentsTransitionHandler.mRecentFinishInputConsumerEnabled = recentsTransitionHandler.mInputConsumerEnabled;
            ShellExecutor shellExecutor = RecentsTransitionHandler.this.mExecutor;
            RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda24 recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda24 = new RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda24();
            recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda24.f$0 = this;
            recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda24.f$1 = z;
            recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda24.f$2 = z2;
            recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda24.f$3 = j;
            recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda24.f$4 = windowContainerTransaction;
            VarHandle.storeStoreFence();
            shellExecutor.execute(recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda24);
        }

        @Override // com.android.wm.shell.recents.IRecentsAnimationController
        public void finishZoom(boolean z, boolean z2, int i, int i2, Rect rect, int i3, Bundle bundle) {
            this.mZoomBundle.putBoolean("moveHomeToTop", z);
            this.mZoomBundle.putBoolean("sendUserLeaveHint", z2);
            this.mIsEnterZoom = true;
        }

        @VisibleForTesting
        public ArrayMap<SurfaceControl, SurfaceControl> getLeashMapForTesting() {
            return this.mLeashMap;
        }

        public IRecentsAnimationRunner getListener() {
            return this.mListener;
        }

        public TransitionInfo getPlayingTransitionInfo() {
            return this.mInfo;
        }

        public Transitions.ActiveTransition getTmpRemote() {
            return this.mTmpRemote;
        }

        @Override // com.android.wm.shell.recents.IRecentsAnimationController
        public void handOffAnimation(RemoteAnimationTarget[] remoteAnimationTargetArr, WindowAnimationState[] windowAnimationStateArr) {
            ShellExecutor shellExecutor = RecentsTransitionHandler.this.mExecutor;
            RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda5 recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda5 = new RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda5();
            recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda5.f$0 = this;
            recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda5.f$1 = remoteAnimationTargetArr;
            recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda5.f$2 = windowAnimationStateArr;
            VarHandle.storeStoreFence();
            shellExecutor.execute(recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda5);
        }

        public void handleMidTransitionRequest(TransitionRequestInfo transitionRequestInfo) {
            if (transitionRequestInfo.getType() != 6 || transitionRequestInfo.getDisplayChanges() == null || transitionRequestInfo.getDisplayChanges().isEmpty()) {
                return;
            }
            TransitionRequestInfo.DisplayChange displayChange = (TransitionRequestInfo.DisplayChange) transitionRequestInfo.getDisplayChanges().getFirst();
            if (displayChange.getStartRotation() != displayChange.getEndRotation()) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 2330586253165148821L, 1L, Long.valueOf(this.mInstanceId));
                }
                this.mPendingPauseSnapshotsForCancel = getSnapshotsForPausingTasks();
            }
        }

        public boolean isSyntheticTransition() {
            return this.mTransition == RecentsTransitionHandler.SYNTHETIC_TRANSITION;
        }

        @SuppressLint({"NewApi"})
        public void merge(TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) throws Resources.NotFoundException {
            boolean z;
            ArrayList<TransitionInfo.Change> arrayList;
            ArrayList<RemoteAnimationTarget> arrayList2;
            boolean z2;
            IntArray intArray;
            ArrayList<RemoteAnimationTarget> arrayList3;
            String str;
            int i;
            ArrayList<TransitionInfo.Change> arrayList4;
            ArrayList arrayList5;
            IntArray intArray2;
            int i2;
            TransitionInfo.Root root;
            boolean z3;
            int i3;
            SurfaceControl.Transaction transaction3;
            int i4;
            TransitionInfo.Change change;
            boolean z4;
            TransitionUtil.LeafTaskFilter leafTaskFilter;
            int i5;
            int i6;
            ArrayList<TransitionInfo.Change> arrayList6;
            ArrayList arrayList7;
            boolean z5;
            String str2;
            int i7;
            IntArray intArray3;
            ArrayList arrayList8;
            RecentsController recentsController = this;
            TransitionInfo transitionInfo2 = transitionInfo;
            SurfaceControl.Transaction transaction4 = transaction;
            TransitionLog.always("RecentsTransitionHandler recent handler merge");
            int i8 = 0;
            if (recentsController.mFinishCB == null) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, -7300394669171000003L, 1L, Long.valueOf(recentsController.mInstanceId));
                }
                recentsController.refuseMerge(transaction4, null);
                return;
            }
            if (transitionInfo2.getType() == 1022) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, -2607787384636883557L, 1L, Long.valueOf(recentsController.mInstanceId));
                }
                consumeMerge(transitionInfo, transaction, transaction2, transitionFinishCallback);
                return;
            }
            int i9 = 1;
            if (recentsController.mPendingFinishTransition != null) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 7410163675184838309L, 1L, Long.valueOf(recentsController.mInstanceId));
                }
                RecentsTransitionHandler$$ExternalSyntheticLambda0 recentsTransitionHandler$$ExternalSyntheticLambda0 = new RecentsTransitionHandler$$ExternalSyntheticLambda0(i9);
                recentsTransitionHandler$$ExternalSyntheticLambda0.f$0 = recentsController;
                VarHandle.storeStoreFence();
                recentsController.refuseMerge(transaction4, recentsTransitionHandler$$ExternalSyntheticLambda0);
                return;
            }
            if (transitionInfo2.getType() == 11) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, -7354179705593446965L, 1L, Long.valueOf(recentsController.mInstanceId));
                }
                recentsController.cancel("transit_wake");
                return;
            }
            if (transitionInfo2.getType() == 12) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, -4265385298039391224L, 1L, Long.valueOf(recentsController.mInstanceId));
                }
                if (AdaptiveSmoothShellAnimManager.getInstance().isDeferCommit() && recentsController.mWillFinishToHome) {
                    recentsController.mState = 1;
                    AdaptiveSmoothShellAnimManager.getInstance().flushOneShotDeferCommitToWm();
                    RecentsTransitionHandler$$ExternalSyntheticLambda0 recentsTransitionHandler$$ExternalSyntheticLambda02 = new RecentsTransitionHandler$$ExternalSyntheticLambda0(4);
                    recentsTransitionHandler$$ExternalSyntheticLambda02.f$0 = recentsController;
                    VarHandle.storeStoreFence();
                    recentsController.refuseMerge(transaction4, recentsTransitionHandler$$ExternalSyntheticLambda02);
                    return;
                }
                if (AdaptiveSmoothShellAnimManager.getInstance().isDeferCommit()) {
                    AdaptiveSmoothShellAnimManager.getInstance().setDeferCommit(false);
                }
                AdaptiveSmoothShellAnimManager.getInstance().flushOneShotDeferCommitToWm();
                RecentsTransitionHandler$$ExternalSyntheticLambda0 recentsTransitionHandler$$ExternalSyntheticLambda03 = new RecentsTransitionHandler$$ExternalSyntheticLambda0(5);
                recentsTransitionHandler$$ExternalSyntheticLambda03.f$0 = recentsController;
                VarHandle.storeStoreFence();
                recentsController.refuseMerge(transaction4, recentsTransitionHandler$$ExternalSyntheticLambda03);
                return;
            }
            if (transitionInfo2.getType() == 1003 || transitionInfo2.getType() == 1016) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 48838142551928897L, 1L, Long.valueOf(recentsController.mInstanceId));
                }
                RecentsTransitionHandler$$ExternalSyntheticLambda0 recentsTransitionHandler$$ExternalSyntheticLambda04 = new RecentsTransitionHandler$$ExternalSyntheticLambda0(6);
                recentsTransitionHandler$$ExternalSyntheticLambda04.f$0 = recentsController;
                VarHandle.storeStoreFence();
                recentsController.refuseMerge(transaction4, recentsTransitionHandler$$ExternalSyntheticLambda04);
                return;
            }
            if (recentsController.mKeyguardLocked || (transitionInfo2.getFlags() & 47360) != 0) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 1951248095232933372L, 1L, Long.valueOf(recentsController.mInstanceId));
                }
                transitionInfo2.setFlags(transitionInfo2.getFlags() | 536870912);
                if (AdaptiveSmoothShellAnimManager.getInstance().isDeferCommit() && recentsController.mWillFinishToHome) {
                    recentsController.mState = 1;
                    AdaptiveSmoothShellAnimManager.getInstance().flushOneShotDeferCommitToWm();
                    RecentsTransitionHandler$$ExternalSyntheticLambda0 recentsTransitionHandler$$ExternalSyntheticLambda05 = new RecentsTransitionHandler$$ExternalSyntheticLambda0(7);
                    recentsTransitionHandler$$ExternalSyntheticLambda05.f$0 = recentsController;
                    VarHandle.storeStoreFence();
                    recentsController.refuseMerge(transaction4, recentsTransitionHandler$$ExternalSyntheticLambda05);
                    return;
                }
                if (AdaptiveSmoothShellAnimManager.getInstance().isDeferCommit()) {
                    AdaptiveSmoothShellAnimManager.getInstance().setDeferCommit(false);
                }
                AdaptiveSmoothShellAnimManager.getInstance().flushOneShotDeferCommitToWm();
                RecentsTransitionHandler$$ExternalSyntheticLambda0 recentsTransitionHandler$$ExternalSyntheticLambda06 = new RecentsTransitionHandler$$ExternalSyntheticLambda0(8);
                recentsTransitionHandler$$ExternalSyntheticLambda06.f$0 = recentsController;
                VarHandle.storeStoreFence();
                recentsController.refuseMerge(transaction4, recentsTransitionHandler$$ExternalSyntheticLambda06);
                return;
            }
            boolean zIsPreemptedAndHasSameNonHomeTask = AdaptiveSmoothShellAnimManager.getInstance().isPreemptedAndHasSameNonHomeTask(recentsController.mInfo, transitionInfo2);
            if (AdaptiveSmoothShellAnimManager.getInstance().skipMergeIntoRecentsIfNeed(transitionInfo2, recentsController.mMergedToken, recentsController.mRecentsTask, recentsController)) {
                return;
            }
            recentsController.mMergingInfo = transitionInfo2;
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 1317693307849553962L, 1L, Long.valueOf(recentsController.mInstanceId));
            }
            recentsController.mOpeningSeparateHome = false;
            TransitionUtil.LeafTaskFilter leafTaskFilter2 = new TransitionUtil.LeafTaskFilter(transitionInfo2);
            boolean zTransitionInPreReadyRemote = AdaptiveSmoothShellAnimManager.getInstance().transitionInPreReadyRemote(transitionInfo2);
            TransitionInfo.Change change2 = null;
            IntArray intArray4 = null;
            ArrayList<TransitionInfo.Change> arrayList9 = null;
            ArrayList arrayList10 = null;
            int i10 = 0;
            boolean z6 = false;
            boolean z7 = false;
            boolean z8 = false;
            int i11 = 0;
            int iIntValue = -1;
            while (true) {
                int i12 = i8;
                int i13 = 3;
                if (i10 >= transitionInfo2.getChanges().size()) {
                    boolean z9 = zIsPreemptedAndHasSameNonHomeTask;
                    ArrayList<TransitionInfo.Change> arrayList11 = arrayList9;
                    ArrayList arrayList12 = arrayList10;
                    if (z6 && z7) {
                        RecentsTransitionHandler$$ExternalSyntheticLambda0 recentsTransitionHandler$$ExternalSyntheticLambda07 = new RecentsTransitionHandler$$ExternalSyntheticLambda0(3);
                        recentsTransitionHandler$$ExternalSyntheticLambda07.f$0 = recentsController;
                        VarHandle.storeStoreFence();
                        recentsController.refuseMerge(transaction4, recentsTransitionHandler$$ExternalSyntheticLambda07);
                        return;
                    }
                    if (change2 != null && !AdaptiveSmoothShellAnimManager.getInstance().isPredictiveBackAnimation(transitionInfo2)) {
                        if (recentsController.mState == 0) {
                            Slog.e(RecentsTransitionHandler.TAG, "Returning to recents while recents is already idle.");
                        }
                        if (arrayList11 == null || arrayList11.size() == 0) {
                            Slog.e(RecentsTransitionHandler.TAG, "Returning to recents without closing any opening tasks.");
                        }
                        transaction4.show(change2.getLeash());
                        transaction4.setAlpha(change2.getLeash(), 1.0f);
                        recentsController.mState = 0;
                    }
                    String str3 = "leaf ";
                    if (arrayList11 != null) {
                        int i14 = 0;
                        z = false;
                        recentsController = recentsController;
                        while (i14 < arrayList11.size()) {
                            TransitionInfo.Change change3 = arrayList11.get(i14);
                            int iIndexOf = TaskState.indexOf(recentsController.mPausingTasks, change3);
                            if (iIndexOf >= 0) {
                                recentsController.mClosingTasks.add(recentsController.mPausingTasks.remove(iIndexOf));
                                if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, -8004858446668286751L, 1L, Long.valueOf(change3.getTaskInfo().taskId));
                                }
                                recentsController = this;
                            } else {
                                int iIndexOf2 = TaskState.indexOf(recentsController.mOpeningTasks, change3);
                                if (iIndexOf2 < 0) {
                                    Slog.w(RecentsTransitionHandler.TAG, "Closing a task that wasn't opening, this may be split or something unexpected: " + change3.getTaskInfo().taskId);
                                    recentsController = recentsController;
                                } else {
                                    TaskState taskStateRemove = recentsController.mOpeningTasks.remove(iIndexOf2);
                                    if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                                        z4 = zTransitionInPreReadyRemote;
                                        ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 1357141655006297500L, 4L, taskStateRemove.isLeaf() ? "leaf " : "", Long.valueOf(taskStateRemove.mTaskInfo.taskId));
                                    } else {
                                        z4 = zTransitionInPreReadyRemote;
                                    }
                                    recentsController.mPausingTasks.add(taskStateRemove);
                                    i14++;
                                    zTransitionInPreReadyRemote = z4;
                                    z = true;
                                    recentsController = recentsController;
                                }
                            }
                            z4 = zTransitionInPreReadyRemote;
                            i14++;
                            zTransitionInPreReadyRemote = z4;
                            z = true;
                            recentsController = recentsController;
                        }
                    } else {
                        z = false;
                    }
                    boolean z10 = zTransitionInPreReadyRemote;
                    if (arrayList12 == null || arrayList12.size() <= 0) {
                        arrayList = arrayList11;
                        arrayList2 = null;
                    } else {
                        int size = recentsController.mInfo.getChanges().size() * 3;
                        int i15 = 0;
                        while (true) {
                            intArray = intArray4;
                            if (i15 >= intArray4.size()) {
                                arrayList3 = null;
                                break;
                            } else if (intArray.get(i15) > 0) {
                                arrayList3 = new ArrayList<>();
                                break;
                            } else {
                                i15++;
                                intArray4 = intArray;
                            }
                        }
                        int i16 = recentsController.mPausingDeskId;
                        int i17 = (i16 == -1 || iIntValue == -1 || i16 != iIntValue) ? -1 : iIntValue;
                        int i18 = 0;
                        boolean z11 = false;
                        boolean z12 = true;
                        while (i18 < arrayList12.size()) {
                            TransitionInfo.Change change4 = (TransitionInfo.Change) arrayList12.get(i18);
                            boolean zIsOldFlexibleTask = OplusPanoramaWorkBranchAnimController.getInstance().isOldFlexibleTask(change4);
                            int i19 = size;
                            int i20 = i18;
                            boolean z13 = intArray.get(i18) == 1;
                            int iIndexOf3 = TaskState.indexOf(recentsController.mClosingTasks, change4);
                            boolean z14 = z13;
                            if (iIndexOf3 >= 0) {
                                recentsController.mClosingTasks.remove(iIndexOf3);
                            }
                            int iIndexOf4 = TaskState.indexOf(recentsController.mPausingTasks, change4);
                            if (iIndexOf4 >= 0) {
                                if (z14) {
                                    if (recentsController.mTmpRemote == null || z10 || z9) {
                                        str = str3;
                                        arrayList4 = arrayList11;
                                        transaction3 = transaction4;
                                        i4 = i19;
                                        arrayList5 = arrayList12;
                                        change = change4;
                                        if (z10 || z9) {
                                            arrayList3.add(TransitionUtil.newTarget(change, i4, change.getLeash(), false));
                                            TransitionLog.always("recents merge pause change: " + change + " has preready or is preempted by recents, task surface as target leash");
                                        } else {
                                            arrayList3.add(TransitionUtil.newTarget(change, i4, recentsController.mPausingTasks.get(iIndexOf4).mLeash));
                                        }
                                    } else {
                                        str = str3;
                                        arrayList4 = arrayList11;
                                        arrayList5 = arrayList12;
                                        SurfaceControl.Transaction transaction5 = transaction4;
                                        RemoteAnimationTarget remoteAnimationTargetInitTargetWithTaskLeash = AdaptiveSmoothShellAnimManager.getInstance().initTargetWithTaskLeash(change4, i19, transitionInfo, transaction5, recentsController.mLeashMap, recentsController.mInfo);
                                        change = change4;
                                        transitionInfo2 = transitionInfo;
                                        i4 = i19;
                                        transaction3 = transaction5;
                                        arrayList3.add(remoteAnimationTargetInitTargetWithTaskLeash);
                                        TransitionLog.always("recents merge, taskIsChangeMode, reparent task to new transition-leash");
                                    }
                                    transaction3.setPosition(change.getLeash(), 0.0f, 0.0f);
                                } else {
                                    str = str3;
                                    arrayList4 = arrayList11;
                                    transaction3 = transaction4;
                                    i4 = i19;
                                    arrayList5 = arrayList12;
                                    change = change4;
                                }
                                if (transitionInfo2.getDebugId() >= recentsController.mInfo.getDebugId() || !z12) {
                                    TaskState taskStateRemove2 = recentsController.mPausingTasks.remove(iIndexOf4);
                                    if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                                        ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 251565571246734032L, 4L, z14 ? str : "non-leaf ", Long.valueOf(taskStateRemove2.mTaskInfo.taskId));
                                    }
                                    recentsController.mOpeningTasks.add(taskStateRemove2);
                                    z12 = false;
                                } else {
                                    TransitionLog.always("RecentsTransitionHandler merge id: " + transitionInfo2.getDebugId() + " < recents id: " + recentsController.mInfo.getDebugId() + ", open pause task: " + change);
                                    z11 = true;
                                }
                                transaction3.show(change.getLeash());
                                transaction3.setAlpha(change.getLeash(), 1.0f);
                                i = i17;
                                intArray2 = intArray;
                                i2 = i4;
                                transaction4 = transaction3;
                            } else {
                                str = str3;
                                i = i17;
                                arrayList4 = arrayList11;
                                SurfaceControl.Transaction transaction6 = transaction4;
                                arrayList5 = arrayList12;
                                if (!z14) {
                                    intArray2 = intArray;
                                    i2 = i19;
                                    transaction4 = transaction6;
                                    if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                                        ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 381285223370931163L, 1L, Long.valueOf(change4.getTaskInfo().taskId));
                                    }
                                    transaction4.setLayer(change4.getLeash(), i2);
                                    transaction4.show(change4.getLeash());
                                    recentsController.mOpeningTasks.add(recentsController.updateTaskState(change4, null));
                                } else if (z10 || zIsOldFlexibleTask) {
                                    intArray2 = intArray;
                                    transaction4 = transaction6;
                                    SurfaceControl leash = change4.getLeash();
                                    transaction4.setAlpha(leash, 1.0f);
                                    ArrayMap<SurfaceControl, SurfaceControl> arrayMap = recentsController.mLeashMap;
                                    if (arrayMap != null) {
                                        arrayMap.put(change4.getLeash(), leash);
                                    }
                                    i2 = i19;
                                    RemoteAnimationTarget remoteAnimationTargetNewTarget = TransitionUtil.newTarget(change4, i2, leash, false);
                                    arrayList3.add(remoteAnimationTargetNewTarget);
                                    if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                                        ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, -2170860222877910339L, 1L, Long.valueOf(remoteAnimationTargetNewTarget.taskId));
                                    }
                                    recentsController.mOpeningTasks.add(new TaskState(change4, remoteAnimationTargetNewTarget.leash));
                                } else {
                                    RemoteAnimationTarget remoteAnimationTargetNewTarget2 = TransitionUtil.newTarget(change4, i19, transitionInfo2, transaction6, recentsController.mLeashMap);
                                    arrayList3.add(remoteAnimationTargetNewTarget2);
                                    TransitionInfo.Root rootFor = TransitionUtil.getRootFor(change4, recentsController.mInfo);
                                    if (iIndexOf3 >= 0) {
                                        root = rootFor;
                                        z3 = true;
                                    } else {
                                        root = rootFor;
                                        z3 = false;
                                    }
                                    transaction6.reparent(remoteAnimationTargetNewTarget2.leash, root.getLeash());
                                    transaction6.setPosition(remoteAnimationTargetNewTarget2.leash, change4.getStartAbsBounds().left - r26.getOffset().x, change4.getStartAbsBounds().top - r26.getOffset().y);
                                    transaction6.setLayer(remoteAnimationTargetNewTarget2.leash, i19);
                                    intArray2 = intArray;
                                    boolean zShouldShowLeashWhenMergeToRecents = AdaptiveSmoothShellAnimManager.getInstance().shouldShowLeashWhenMergeToRecents(recentsController.mMergedToken, transitionInfo, "QuickstepLaunch", change4, z3);
                                    transitionInfo2 = transitionInfo;
                                    SurfaceControl surfaceControl = remoteAnimationTargetNewTarget2.leash;
                                    if (zShouldShowLeashWhenMergeToRecents) {
                                        transaction6.show(surfaceControl);
                                        transaction6.setAlpha(remoteAnimationTargetNewTarget2.leash, 1.0f);
                                        transaction6.setAlpha(change4.getLeash(), 1.0f);
                                        transaction4 = transaction6;
                                    } else {
                                        transaction4 = transaction6;
                                        transaction4.hide(surfaceControl);
                                    }
                                    recentsController.mOpeningTasks.add(recentsController.updateTaskState(change4, remoteAnimationTargetNewTarget2.leash));
                                    boolean z15 = i != -1 && RecentsTransitionHandler.this.mDesksOrganizer.getDeskAtEnd(change4).intValue() == i;
                                    if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                                        int i21 = remoteAnimationTargetNewTarget2.taskId;
                                        i3 = i19;
                                        ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 8180342295395055539L, 61L, Long.valueOf(i21), Boolean.valueOf(z3), Boolean.valueOf(z15));
                                    } else {
                                        i3 = i19;
                                    }
                                    if (!z15) {
                                        z12 = false;
                                    }
                                    i2 = i3;
                                }
                                z12 = false;
                            }
                            i18 = i20 + 1;
                            i17 = i;
                            arrayList11 = arrayList4;
                            size = i2;
                            arrayList12 = arrayList5;
                            intArray = intArray2;
                            str3 = str;
                        }
                        arrayList = arrayList11;
                        if (!z12) {
                            if (z11) {
                                recentsController.mState = 0;
                            } else {
                                recentsController.mState = 1;
                            }
                        }
                        arrayList2 = arrayList3;
                        z = true;
                    }
                    if (recentsController.mPausingTasks.isEmpty() && ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                        ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, -1544826506645848243L, 1L, Long.valueOf(recentsController.mInstanceId));
                    }
                    if (i11 == 0 || AdaptiveSmoothShellAnimManager.getInstance().hookForceMergeActivityOnly(transitionInfo2, recentsController.mInfo)) {
                        Slog.d(RecentsTransitionHandler.TAG, "Got an activity only transition during recents, so apply directly");
                        mergeActivityOnly(transitionInfo, transaction);
                    } else if (!z && !AdaptiveSmoothShellAnimManager.getInstance().isPredictiveBackAnimation(transitionInfo2) && !z8) {
                        StringBuilder sbM = RowView$$ExternalSyntheticOutline0.m("Don't know how to merge this transition, recentsChanging=", " recentsTaskId=", change2 != null || z7);
                        ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0.m(recentsController.mRecentsTaskId, " foundRecentsClosing:", " willFinishToHome:", sbM, z7);
                        sbM.append(recentsController.mWillFinishToHome);
                        Slog.w(RecentsTransitionHandler.TAG, sbM.toString());
                        boolean z16 = z7 && !AdaptiveSmoothShellAnimManager.getInstance().needCancelToHome(recentsController.mInfo, transitionInfo2);
                        recentsController.mWillFinishToHome = !z16;
                        RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda4 recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda4 = new RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda4(1);
                        recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda4.f$0 = recentsController;
                        recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda4.f$1 = z16;
                        VarHandle.storeStoreFence();
                        recentsController.refuseMerge(transaction4, recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda4);
                        return;
                    }
                    AdaptiveSmoothShellAnimManager.getInstance().hookRecentsMerge(transitionInfo2, recentsController.mInfo, transaction4, arrayList2, recentsController.mMergedToken);
                    if (AdaptiveSmoothShellAnimManager.getInstance().isToHomeAnimation(transitionInfo2, recentsController.mInfo) && arrayList2 == null) {
                        arrayList2 = new ArrayList<>();
                        AdaptiveSmoothShellAnimManager.getInstance().constructCloseRemoteAnimationTarget(arrayList2, arrayList);
                        if (arrayList2.isEmpty()) {
                            arrayList2.add(null);
                        }
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    consumeMerge(transitionInfo, transaction, transaction2, transitionFinishCallback);
                    if (arrayList2 != null) {
                        try {
                            if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 833931798120511255L, 1L, Long.valueOf(recentsController.mInstanceId));
                            }
                            RemoteAnimationTarget[] remoteAnimationTargetArr = (RemoteAnimationTarget[]) arrayList2.toArray(new RemoteAnimationTarget[0]);
                            if (ShellContinuousTransitionUtils.ENABLE_ADAPTIVE_SMOOTH_ANIM_TRANSITION) {
                                if (AdaptiveSmoothShellAnimManager.getInstance().isPredictiveBackAnimation(transitionInfo2)) {
                                    AdaptiveSmoothShellAnimManager.getInstance().setTaskLeashForRemoteAnimationTargets(remoteAnimationTargetArr, transitionInfo2);
                                }
                                AdaptiveSmoothShellAnimManager.getInstance().setActivityOrientationForRemoteAnimationTargets(remoteAnimationTargetArr, transitionInfo2);
                                OplusPanoramaWorkBranchAnimController.getInstance().fillExtraInfoForRemoteAnimationTargets(arrayList2, transitionInfo2);
                                OplusUIFirstManager.getInstance().setBinderThreadUxFlag(-1, 1);
                                recentsController.mListener.onTasksAppearedCallback(remoteAnimationTargetArr, RecentsTransitionHandler.this.mIRemoteTransitionFinishedCallback);
                                OplusUIFirstManager.getInstance().setBinderThreadUxFlag(-1, 0);
                            } else {
                                recentsController.mListener.onTasksAppeared(remoteAnimationTargetArr, transitionInfo2);
                            }
                        } catch (RemoteException e) {
                            Slog.e(RecentsTransitionHandler.TAG, "Error sending appeared tasks to recents animation", e);
                        }
                    }
                    if (!ShellContinuousTransitionUtils.ENABLE_CONTINUOUS_REMOTE) {
                        transitionFinishCallback.onTransitionFinished(null);
                        return;
                    } else {
                        if (AdaptiveSmoothShellAnimManager.getInstance().ifInvokeCallBackInContinuous(z2, arrayList2, recentsController.mMergedToken, transitionInfo2)) {
                            transitionFinishCallback.onTransitionFinished(null);
                            return;
                        }
                        return;
                    }
                }
                TransitionInfo.Change change5 = (TransitionInfo.Change) transitionInfo2.getChanges().get(i10);
                ActivityManager.RunningTaskInfo taskInfo = change5.getTaskInfo();
                if (taskInfo != null && RecentsTransitionHandler.this.mBubbleHelper.isBubbleTask(taskInfo)) {
                    if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[i12]) {
                        ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 927892350139314326L, 1L, Long.valueOf(recentsController.mInstanceId));
                    }
                    RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda1 recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda1 = new RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda1(i9);
                    recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda1.f$0 = recentsController;
                    recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda1.f$1 = taskInfo;
                    VarHandle.storeStoreFence();
                    recentsController.refuseMerge(transaction4, recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda1);
                    return;
                }
                int i22 = 2;
                if (taskInfo != null && taskInfo.configuration.windowConfiguration.isAlwaysOnTop()) {
                    if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[i12]) {
                        ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, -3739727716987552573L, 1L, Long.valueOf(recentsController.mInstanceId));
                    }
                    RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda1 recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda12 = new RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda1(i22);
                    recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda12.f$0 = recentsController;
                    recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda12.f$1 = taskInfo;
                    VarHandle.storeStoreFence();
                    recentsController.refuseMerge(transaction4, recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda12);
                    return;
                }
                if (TransitionUtil.isClosingType(change5.getMode()) && taskInfo != null && taskInfo.lastParentTaskIdBeforePip > 0) {
                    if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[i12]) {
                        ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, -529529729914227681L, 1L, Long.valueOf(recentsController.mInstanceId));
                    }
                    RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda1 recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda13 = new RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda1(i13);
                    recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda13.f$0 = recentsController;
                    recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda13.f$1 = taskInfo;
                    VarHandle.storeStoreFence();
                    recentsController.refuseMerge(transaction4, recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda13);
                    return;
                }
                int i23 = (taskInfo == null || !TransitionInfo.isIndependent(change5, transitionInfo2)) ? i12 : 1;
                WindowContainerToken windowContainerToken = recentsController.mRecentsTask;
                int i24 = (windowContainerToken == null || !windowContainerToken.equals(change5.getContainer())) ? i12 : 1;
                boolean zTest2 = leafTaskFilter2.test(change5);
                boolean z17 = zIsPreemptedAndHasSameNonHomeTask;
                int i25 = i24;
                if (change5.getMode() != 6 || (change5.getFlags() & ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE) == 0) {
                    leafTaskFilter = leafTaskFilter2;
                    i5 = i10;
                    i6 = 0;
                } else {
                    leafTaskFilter = leafTaskFilter2;
                    i5 = i10;
                    i6 = ((!RecentsTransitionHandler.this.isOnlyTask(recentsController.mPausingTasks, change5, recentsController.mMergedToken, "mPausingTasks") && (TaskState.indexOf(recentsController.mOpeningTasks, change5) == -1 ? 1 : i12) != 0) || ShellContinuousTransitionUtils.isStartFromShorcut(transitionInfo2) || OplusPanoramaWorkBranchAnimController.getInstance().isPanoramaOpenAnimation(transitionInfo2)) ? 1 : i12;
                    if (i6 == 0 && TransitionUtil.isOrderOnly(change5)) {
                        Boolean bool = (Boolean) OplusTransitionReflectionHelper.methodInvokeOnExt(transitionInfo2, "getMergeSecondTaskAnimation", null, new Object[i12]);
                        z8 = (transitionInfo2.getType() == 1 || transitionInfo2.getType() == 3) && transitionInfo2.getChanges().size() == 1 && !RecentsTransitionHandler.this.mInputConsumerEnabled && bool != null && bool.booleanValue();
                    }
                }
                if (TransitionUtil.isOpeningType(change5.getMode()) || (TransitionUtil.isOrderOnly(change5) && i6 != 0)) {
                    arrayList6 = arrayList9;
                    arrayList7 = arrayList10;
                    z5 = z6;
                    String str4 = TransitionUtil.isOpeningType(change5.getMode()) ? "Opening" : "Changing";
                    if (i25 != 0) {
                        if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 7407137588573649129L, 1L, Long.valueOf(recentsController.mInstanceId), str4);
                        }
                        change2 = change5;
                    } else if (i23 != 0 || zTest2) {
                        String str5 = "task=" + taskInfo.taskId;
                        if (zTest2 && taskInfo.topActivityType == 2) {
                            recentsController.mOpeningSeparateHome = true;
                        }
                        if (arrayList7 == null) {
                            arrayList7 = new ArrayList();
                            intArray4 = new IntArray();
                        }
                        ArrayList arrayList13 = arrayList7;
                        IntArray intArray5 = intArray4;
                        arrayList13.add(change5);
                        boolean zIsDeskChange = RecentsTransitionHandler.this.mDesksOrganizer.isDeskChange(change5);
                        RecentsTransitionHandler recentsTransitionHandler = RecentsTransitionHandler.this;
                        if (zIsDeskChange) {
                            iIntValue = recentsTransitionHandler.mDesksOrganizer.getDeskIdFromChange(change5).intValue();
                            str2 = "desk";
                        } else {
                            if (recentsTransitionHandler.mDesksOrganizer.getDeskAtEnd(change5) != null) {
                                iIntValue = RecentsTransitionHandler.this.mDesksOrganizer.getDeskAtEnd(change5).intValue();
                            }
                            str2 = str5;
                        }
                        intArray5.add(zTest2 ? 1 : 0);
                        if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, -5334961600827933833L, 1L, Long.valueOf(recentsController.mInstanceId), str4, str2);
                        }
                        intArray4 = intArray5;
                        arrayList7 = arrayList13;
                    }
                } else {
                    if (TransitionUtil.isClosingType(change5.getMode())) {
                        if (i25 != 0) {
                            if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 7212551814276333433L, 1L, Long.valueOf(recentsController.mInstanceId));
                            }
                            z7 = true;
                        } else if (i23 != 0 || zTest2) {
                            if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, -1721887507383635397L, 5L, Long.valueOf(recentsController.mInstanceId), Long.valueOf(taskInfo.taskId));
                            }
                            ArrayList<TransitionInfo.Change> arrayList14 = arrayList9;
                            ArrayList<TransitionInfo.Change> arrayList15 = arrayList14 == null ? new ArrayList<>() : arrayList14;
                            arrayList15.add(change5);
                            arrayList9 = arrayList15;
                        } else {
                            arrayList6 = arrayList9;
                            arrayList7 = arrayList10;
                            z5 = z6;
                        }
                        i11 |= i23;
                        i10 = i5 + 1;
                        zIsPreemptedAndHasSameNonHomeTask = z17;
                        leafTaskFilter2 = leafTaskFilter;
                        i8 = 0;
                        i9 = 1;
                    } else {
                        arrayList6 = arrayList9;
                        if (change5.getMode() != 6) {
                            arrayList7 = arrayList10;
                            z5 = z6;
                        } else {
                            if (change5.hasFlags(32) && transitionInfo2.getType() == 6) {
                                if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, -1454836927754913172L, 1L, Long.valueOf(recentsController.mInstanceId));
                                }
                                if ((transitionInfo2.getFlags() & 536870912) != 0) {
                                    recentsController.mState = 1;
                                    TransitionLog.always("RecentsTransitionHandler change mState to STATE_NEW_TASK");
                                }
                                RecentsTransitionHandler$$ExternalSyntheticLambda0 recentsTransitionHandler$$ExternalSyntheticLambda08 = new RecentsTransitionHandler$$ExternalSyntheticLambda0(2);
                                recentsTransitionHandler$$ExternalSyntheticLambda08.f$0 = recentsController;
                                VarHandle.storeStoreFence();
                                recentsController.refuseMerge(transaction4, recentsTransitionHandler$$ExternalSyntheticLambda08);
                                return;
                            }
                            if (!zTest2 || TransitionUtil.isStationary(change5)) {
                                arrayList7 = arrayList10;
                                if (zTest2) {
                                    i7 = i6;
                                    if (taskInfo.topActivityType == 2 && i25 == 0) {
                                        if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                                            z5 = z6;
                                            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, -1253862258153146253L, 1L, Long.valueOf(recentsController.mInstanceId));
                                        } else {
                                            z5 = z6;
                                        }
                                        if (arrayList7 == null) {
                                            ArrayList arrayList16 = new ArrayList();
                                            intArray4 = new IntArray();
                                            arrayList7 = arrayList16;
                                        }
                                        intArray3 = intArray4;
                                        arrayList7.add(change5);
                                        intArray3.add(1);
                                    }
                                    intArray4 = intArray3;
                                } else {
                                    i7 = i6;
                                }
                                z5 = z6;
                                if (zTest2 && (change5.getFlags() & ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE) != 0 && i7 != 0) {
                                    if (arrayList7 == null) {
                                        ArrayList arrayList17 = new ArrayList();
                                        intArray4 = new IntArray();
                                        arrayList7 = arrayList17;
                                    }
                                    intArray3 = intArray4;
                                    TransitionLog.always("RecentsTransitionHandler add to opening tasks, taskId = " + taskInfo.taskId);
                                    arrayList7.add(change5);
                                    intArray3.add(1);
                                    intArray4 = intArray3;
                                } else if (zTest2) {
                                    if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                                        ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, -8556493829613865817L, 5L, Long.valueOf(recentsController.mInstanceId), Long.valueOf(taskInfo.taskId));
                                    }
                                    arrayList9 = arrayList6;
                                    z6 = z5;
                                    i23 = 0;
                                }
                            } else {
                                boolean zIsOldFlexibleTask2 = OplusPanoramaWorkBranchAnimController.getInstance().isOldFlexibleTask(change5);
                                if (!zIsOldFlexibleTask2 && !OplusFlexibleTaskRotationController.getInstance().isFlexibleFixRotationScene(change5)) {
                                    z6 = true;
                                }
                                if (((change5.getFlags() & ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE) == 0 && !zIsOldFlexibleTask2) || taskInfo == null || taskInfo.getWindowingMode() != 1) {
                                    arrayList8 = arrayList10;
                                } else if (recentsController.mOpeningTasks.isEmpty() || ((TaskState) recentsController.mOpeningTasks.getLast()).mTaskInfo.taskId != taskInfo.taskId) {
                                    if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                                        ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 5956503499756024403L, 1L, Long.valueOf(recentsController.mInstanceId));
                                    }
                                    arrayList8 = arrayList10;
                                    if (arrayList8 == null) {
                                        ArrayList arrayList18 = new ArrayList();
                                        intArray4 = new IntArray();
                                        arrayList8 = arrayList18;
                                    }
                                    IntArray intArray6 = intArray4;
                                    arrayList8.add(change5);
                                    intArray6.add(1);
                                    intArray4 = intArray6;
                                } else {
                                    TransitionLog.always("RecentsTransitionHandler already in top of mOpeningTasks, taskId = " + taskInfo.taskId);
                                    arrayList9 = arrayList6;
                                    i10 = i5 + 1;
                                    zIsPreemptedAndHasSameNonHomeTask = z17;
                                    leafTaskFilter2 = leafTaskFilter;
                                    i8 = 0;
                                    i9 = 1;
                                }
                                arrayList10 = arrayList8;
                                arrayList9 = arrayList6;
                                i11 |= i23;
                                i10 = i5 + 1;
                                zIsPreemptedAndHasSameNonHomeTask = z17;
                                leafTaskFilter2 = leafTaskFilter;
                                i8 = 0;
                                i9 = 1;
                            }
                        }
                    }
                    arrayList10 = arrayList7;
                    i11 |= i23;
                    i10 = i5 + 1;
                    zIsPreemptedAndHasSameNonHomeTask = z17;
                    leafTaskFilter2 = leafTaskFilter;
                    i8 = 0;
                    i9 = 1;
                }
                arrayList9 = arrayList6;
                z6 = z5;
                arrayList10 = arrayList7;
                i11 |= i23;
                i10 = i5 + 1;
                zIsPreemptedAndHasSameNonHomeTask = z17;
                leafTaskFilter2 = leafTaskFilter;
                i8 = 0;
                i9 = 1;
            }
        }

        @Override // com.android.wm.shell.recents.IRecentsAnimationController
        public void notifyRecentsTransitionScene(int i) {
            if (OplusFlexibleRotationHelper.isSupportFlexibleFixRotationSeamlessV2()) {
                StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "notifyRecentsTransitionScene scene:", " ,callingPid:");
                sbM.append(Binder.getCallingPid());
                TransitionLog.w(sbM.toString());
                ShellExecutor shellExecutor = RecentsTransitionHandler.this.mExecutor;
                RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda6 recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda6 = new RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda6();
                recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda6.f$0 = this;
                recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda6.f$1 = i;
                VarHandle.storeStoreFence();
                shellExecutor.execute(recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda6);
            }
        }

        @Override // com.android.wm.shell.recents.IRecentsAnimationController
        public boolean removeTask(int i) {
            updateOpeningTasksForRemoveTask(i);
            AdaptiveSmoothShellAnimManager.getInstance().notifyTransitionRemoveTask(this.mPlayingToken, true, this.mMergedToken, this.mMergedInfo, i, RecentsTransitionHandler.this.mTransitions.getShellTaskOrganizer());
            return false;
        }

        @Override // com.android.wm.shell.recents.IRecentsAnimationController
        public void setFinishTaskTransaction(int i, PictureInPictureSurfaceTransaction pictureInPictureSurfaceTransaction, SurfaceControl surfaceControl) {
            ShellExecutor shellExecutor = RecentsTransitionHandler.this.mExecutor;
            RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda29 recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda29 = new RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda29();
            recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda29.f$0 = this;
            recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda29.f$1 = i;
            recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda29.f$2 = pictureInPictureSurfaceTransaction;
            recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda29.f$3 = surfaceControl;
            VarHandle.storeStoreFence();
            shellExecutor.execute(recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda29);
        }

        @Override // com.android.wm.shell.recents.IRecentsAnimationController
        public void setInputConsumerEnabled(boolean z) {
            StringBuilder sbM = RowView$$ExternalSyntheticOutline0.m("setInputConsumerEnabled, enabled=", ", mInputConsumerEnabled=", z);
            sbM.append(RecentsTransitionHandler.this.mInputConsumerEnabled);
            TransitionLog.debug(sbM.toString());
            RecentsTransitionHandler.this.mInputConsumerEnabled = z;
            OplusUIFirstManager.getInstance().setBinderThreadUxFlag(-1, 2);
            ReflectionHelper.OplusActivityManager_setInputConsumerEnabled(z);
            OplusUIFirstManager.getInstance().setBinderThreadUxFlag(-1, 0);
            ShellExecutor shellExecutor = RecentsTransitionHandler.this.mExecutor;
            RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda4 recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda4 = new RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda4(0);
            recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda4.f$0 = this;
            recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda4.f$1 = z;
            VarHandle.storeStoreFence();
            shellExecutor.execute(recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda4);
        }

        public void setTmpRemote(Transitions.ActiveTransition activeTransition) {
            this.mTmpRemote = activeTransition;
        }

        public void setTransition(IBinder iBinder) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, -254510363185693942L, 1L, Long.valueOf(this.mInstanceId), String.valueOf(iBinder));
            }
            this.mTransition = iBinder;
        }

        @Override // com.android.wm.shell.recents.IRecentsAnimationController
        public void setTriggerPreBootLimitSize(int i) {
            AdaptiveSmoothShellAnimManager.getInstance().setTriggerPreBootLimitSize(i, RecentsTransitionHandler.this.mTransitions.getShellTaskOrganizer(), this.mPlayingToken);
        }

        @Override // com.android.wm.shell.recents.IRecentsAnimationController
        public void setWillFinishToHome(boolean z) {
            ShellExecutor shellExecutor = RecentsTransitionHandler.this.mExecutor;
            RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda4 recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda4 = new RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda4(2);
            recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda4.f$0 = this;
            recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda4.f$1 = z;
            VarHandle.storeStoreFence();
            shellExecutor.execute(recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda4);
        }

        public boolean start(TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) throws Resources.NotFoundException {
            int i;
            ArrayList arrayList;
            TransitionUtil.LeafTaskFilter leafTaskFilter;
            int i2;
            int i3;
            char c;
            RemoteAnimationTarget remoteAnimationTargetNewTarget;
            int i4;
            char c2;
            SurfaceControl.Transaction transaction3 = transaction;
            boolean z = false;
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 1280866729087811123L, 1L, Long.valueOf(this.mInstanceId));
            }
            TransitionLog.always("Recents start, finishCB = " + transitionFinishCallback + ", mTransition=" + this.mTransition);
            boolean z2 = true;
            if (this.mListener == null || this.mTransition == null) {
                StringBuilder sb = new StringBuilder("Missing listener or transition, hasListener=");
                sb.append(this.mListener != null);
                sb.append(" hasTransition=");
                sb.append(this.mTransition != null);
                Slog.e(RecentsTransitionHandler.TAG, sb.toString());
                StringBuilder sb2 = new StringBuilder("No listener (");
                sb2.append(this.mListener == null);
                sb2.append(") or no transition (");
                sb2.append(this.mTransition == null);
                sb2.append(")");
                cancel(sb2.toString());
                return false;
            }
            int i5 = 0;
            boolean z3 = false;
            boolean z4 = false;
            while (i5 < transitionInfo.getChanges().size()) {
                TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(i5);
                if (!TransitionUtil.isWallpaper(change)) {
                    if (TransitionUtil.isClosingType(change.getMode())) {
                        if (FlexibleUtils.isFlexibleContainerAndImeAttachTda(change.getTaskInfo())) {
                            OplusInputMethodManager.getInstance().hideCurrentInputMethod();
                        }
                        z3 = true;
                    } else if (OplusPanoramaWorkBranchAnimController.isPanoramaFlexibleTaskChange(change)) {
                        z4 = true;
                    } else {
                        ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
                        if (taskInfo != null && taskInfo.topActivityType == 3) {
                            this.mRecentsTask = taskInfo.token;
                            this.mRecentsTaskId = taskInfo.taskId;
                        } else if (taskInfo != null && taskInfo.topActivityType == 2) {
                            this.mRecentsTask = taskInfo.token;
                            this.mRecentsTaskId = taskInfo.taskId;
                        }
                    }
                }
                i5++;
                z3 = z3;
                z4 = z4;
            }
            if (this.mRecentsTask != null) {
                AdaptiveSmoothShellAnimManager.getInstance().setOneShotClearToken(this.mRecentsTask);
            }
            if (this.mRecentsTask == null && !z3 && !z4) {
                Slog.e(RecentsTransitionHandler.TAG, "Tried to start recents while it is already running.");
                cancel("No recents task and no pausing tasks");
                return false;
            }
            this.mInfo = transitionInfo;
            this.mFinishCB = transitionFinishCallback;
            this.mFinishTransaction = transaction2;
            this.mPausingTasks = new ArrayList<>();
            this.mPausingDeskId = -1;
            this.mClosingTasks = new ArrayList<>();
            this.mOpeningTasks = new ArrayList<>();
            this.mLeashMap = new ArrayMap<>();
            this.mKeyguardLocked = (transitionInfo.getFlags() & 64) != 0;
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            TransitionUtil.LeafTaskFilter leafTaskFilter2 = new TransitionUtil.LeafTaskFilter(transitionInfo);
            int size = transitionInfo.getChanges().size();
            int size2 = transitionInfo.getChanges().size() * 2;
            int size3 = transitionInfo.getChanges().size() * 3;
            if (RecentsTransitionHandler.this.mBackgroundColor != null) {
                Stream stream = transitionInfo.getChanges().stream();
                RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda9 recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda9 = new RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda9();
                recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda9.f$0 = transitionInfo;
                VarHandle.storeStoreFence();
                IntStream intStreamDistinct = stream.mapToInt(recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda9).distinct();
                RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda10 recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda10 = new RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda10();
                recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda10.f$0 = transitionInfo;
                VarHandle.storeStoreFence();
                Stream streamMapToObj = intStreamDistinct.mapToObj(recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda10);
                RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda11 recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda11 = new RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda11();
                recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda11.f$0 = this;
                recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda11.f$1 = transaction3;
                recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda11.f$2 = size2;
                VarHandle.storeStoreFence();
                streamMapToObj.forEach(recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda11);
            }
            int i6 = 0;
            int i7 = -1;
            while (i6 < transitionInfo.getChanges().size()) {
                TransitionInfo.Change change2 = (TransitionInfo.Change) transitionInfo.getChanges().get(i6);
                ActivityManager.RunningTaskInfo taskInfo2 = change2.getTaskInfo();
                OplusPanoramaWorkBranchAnimController.getInstance().hookSetFlexibleWindowIfNeed(change2, z2);
                if (TransitionUtil.isWallpaper(change2)) {
                    RemoteAnimationTarget remoteAnimationTargetNewTarget2 = TransitionUtil.newTarget(change2, size - i6, transitionInfo, transaction3, this.mLeashMap);
                    arrayList3.add(remoteAnimationTargetNewTarget2);
                    transaction3.setAlpha(remoteAnimationTargetNewTarget2.leash, 1.0f);
                    i = i7;
                    arrayList = arrayList3;
                    leafTaskFilter = leafTaskFilter2;
                    i2 = size2;
                    i3 = i6;
                    c = 2;
                } else if (leafTaskFilter2.test(change2)) {
                    AdaptiveSmoothShellAnimManager adaptiveSmoothShellAnimManager = AdaptiveSmoothShellAnimManager.getInstance();
                    if (adaptiveSmoothShellAnimManager.isRemoteToRecentContinuous()) {
                        SurfaceControl surfaceControlAdjustLeashAtRecentStart = adaptiveSmoothShellAnimManager.adjustLeashAtRecentStart(change2, transaction3, this.mLeashMap);
                        TransitionLog.always("recents continuous, don't reparent leash");
                        i = i7;
                        remoteAnimationTargetNewTarget = TransitionUtil.newTarget(change2, size - i6, surfaceControlAdjustLeashAtRecentStart, false);
                    } else {
                        i = i7;
                        RemoteAnimationTarget remoteAnimationTargetTakePreReadyTarget = AdaptiveSmoothShellAnimManager.getInstance().takePreReadyTarget(change2.getContainer());
                        ArrayMap<SurfaceControl, SurfaceControl> arrayMap = this.mLeashMap;
                        if (remoteAnimationTargetTakePreReadyTarget == null) {
                            remoteAnimationTargetTakePreReadyTarget = TransitionUtil.newTarget(change2, size - i6, transitionInfo, transaction3, arrayMap);
                        } else {
                            arrayMap.put(change2.getLeash(), remoteAnimationTargetTakePreReadyTarget.leash);
                        }
                        remoteAnimationTargetNewTarget = remoteAnimationTargetTakePreReadyTarget;
                        AdaptiveSmoothShellAnimManager.getInstance().reparentTaskSurface(transitionInfo, remoteAnimationTargetNewTarget, transaction3);
                        OplusPanoramaWorkBranchAnimController.getInstance().adjustChangeInfo(change2, transaction3);
                    }
                    arrayList2.add(remoteAnimationTargetNewTarget);
                    if (TransitionUtil.isClosingType(change2.getMode())) {
                        this.mPausingTasks.add(updateTaskState(change2, remoteAnimationTargetNewTarget.leash));
                        int i8 = change2.getTaskInfo().taskId;
                        if (taskInfo2.topActivityType == 2) {
                            if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                                leafTaskFilter = leafTaskFilter2;
                                i2 = size2;
                                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 5813780011434128264L, 1L, Long.valueOf(taskInfo2.taskId));
                            } else {
                                leafTaskFilter = leafTaskFilter2;
                                i2 = size2;
                            }
                            this.mPausingSeparateHome = true;
                            i = i8;
                        } else {
                            leafTaskFilter = leafTaskFilter2;
                            i2 = size2;
                            int i9 = size3 - i6;
                            if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                                i = i8;
                                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 3698060777107697665L, 5L, Long.valueOf(taskInfo2.taskId), Long.valueOf(i9));
                            } else {
                                i = i8;
                            }
                            transaction3.setLayer(remoteAnimationTargetNewTarget.leash, i9);
                        }
                        PictureInPictureParams pictureInPictureParams = taskInfo2.pictureInPictureParams;
                        if (pictureInPictureParams != null && pictureInPictureParams.isAutoEnterEnabled()) {
                            this.mPipTask = taskInfo2.token;
                        }
                        i4 = size;
                        i3 = i6;
                    } else {
                        leafTaskFilter = leafTaskFilter2;
                        i2 = size2;
                        if (taskInfo2 == null || taskInfo2.topActivityType != 3) {
                            i4 = size;
                            i3 = i6;
                            if (taskInfo2 != null) {
                                c2 = 2;
                                if (taskInfo2.topActivityType == 2) {
                                    if (TransitionUtil.isOpeningType(change2.getMode()) && RecentsTransitionHandler.containsDisplayRotationChange(transitionInfo)) {
                                        int i10 = i2 - i3;
                                        TransitionLog.always("raising opening home taskId=" + taskInfo2.taskId + " to layer=" + i10 + " for display rotation");
                                        transaction3.setLayer(remoteAnimationTargetNewTarget.leash, i10);
                                    }
                                }
                                c = c2;
                                size = i4;
                                arrayList = arrayList3;
                                SurfaceControl.Transaction transaction4 = transaction3;
                                OplusPanoramaWorkBranchAnimController.getInstance().putFlexibleWindowChangeToTopIfNeeded(change2, transaction4, remoteAnimationTargetNewTarget.leash, size, i3);
                                transaction3 = transaction4;
                            } else {
                                c2 = 2;
                            }
                            if (TransitionUtil.isOpeningType(change2.getMode())) {
                                if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 5439651840349387650L, 1L, Long.valueOf(taskInfo2.taskId));
                                }
                                this.mOpeningTasks.add(updateTaskState(change2, remoteAnimationTargetNewTarget.leash));
                            }
                            c = c2;
                            size = i4;
                            arrayList = arrayList3;
                            SurfaceControl.Transaction transaction42 = transaction3;
                            OplusPanoramaWorkBranchAnimController.getInstance().putFlexibleWindowChangeToTopIfNeeded(change2, transaction42, remoteAnimationTargetNewTarget.leash, size, i3);
                            transaction3 = transaction42;
                        } else {
                            int i11 = i2 - i6;
                            if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                                i4 = size;
                                i3 = i6;
                                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, -4244189887162074998L, 1L, Long.valueOf(i11));
                            } else {
                                i4 = size;
                                i3 = i6;
                            }
                            transaction3.setLayer(remoteAnimationTargetNewTarget.leash, i11);
                        }
                    }
                    c2 = 2;
                    c = c2;
                    size = i4;
                    arrayList = arrayList3;
                    SurfaceControl.Transaction transaction422 = transaction3;
                    OplusPanoramaWorkBranchAnimController.getInstance().putFlexibleWindowChangeToTopIfNeeded(change2, transaction422, remoteAnimationTargetNewTarget.leash, size, i3);
                    transaction3 = transaction422;
                } else {
                    i = i7;
                    arrayList = arrayList3;
                    leafTaskFilter = leafTaskFilter2;
                    i2 = size2;
                    i3 = i6;
                    c = 2;
                    if (taskInfo2 == null || !TransitionInfo.isIndependent(change2, transitionInfo)) {
                        if (TransitionUtil.isDividerBar(change2)) {
                            arrayList2.add(TransitionUtil.newTarget(change2, size - i3, transitionInfo, transaction3, this.mLeashMap));
                        } else if (TransitionUtil.isDimLayer(change2)) {
                            arrayList2.add(TransitionUtil.newTarget(change2, size - i3, change2.getLeash()));
                        } else if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, -8477821708665405557L, 1L, Long.valueOf(taskInfo2 != null ? taskInfo2.taskId : -1L));
                        }
                    } else if (TransitionUtil.isClosingType(change2.getMode())) {
                        int i12 = size3 - i3;
                        transaction3.setLayer(change2.getLeash(), i12);
                        this.mPausingTasks.add(updateTaskState(change2, null));
                        if (RecentsTransitionHandler.this.mDesksOrganizer.isDeskChange(change2)) {
                            int i13 = taskInfo2.taskId;
                            this.mPausingDeskId = i13;
                            if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, -7162092053604714318L, 5L, Long.valueOf(i13), Long.valueOf(i12));
                            }
                        } else if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, -3712724663189422270L, 5L, Long.valueOf(taskInfo2.taskId), Long.valueOf(i12));
                        }
                    } else if (TransitionUtil.isOpeningType(change2.getMode())) {
                        int i14 = size - i3;
                        if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, -1232595227583365651L, 5L, Long.valueOf(taskInfo2.taskId), Long.valueOf(i14));
                        }
                        transaction3.setLayer(change2.getLeash(), i14);
                        this.mOpeningTasks.add(updateTaskState(change2, null));
                    } else if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                        ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, -5178238118308399519L, 1L, Long.valueOf(taskInfo2.taskId));
                    }
                }
                OplusPanoramaWorkBranchAnimController.getInstance().hookSetFlexibleWindowIfNeed(change2, false);
                i6 = i3 + 1;
                arrayList3 = arrayList;
                z = false;
                leafTaskFilter2 = leafTaskFilter;
                i7 = i;
                size2 = i2;
                z2 = true;
            }
            int i15 = i7;
            ArrayList arrayList4 = arrayList3;
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[z ? 1 : 0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, -9075571057287285555L, 1L, Long.valueOf(transaction3.getId()));
            }
            Bundle bundle = new Bundle(3);
            AdaptiveSmoothShellAnimManager.getInstance().hookRecentStart(bundle, transitionInfo, this.mLeashMap, transaction3, transaction2);
            transaction.apply();
            this.mTakeoverHandler = RecentsTransitionHandler.this.mTransitions.getHandlerForTakeover(this.mTransition, transitionInfo);
            bundle.putParcelable(SplitBounds.KEY_EXTRA_SPLIT_BOUNDS, RecentsTransitionHandler.this.mRecentTasksController.getSplitBoundsForTaskId(i15));
            bundle.putBoolean(ShellSharedConstants.KEY_EXTRA_SHELL_CAN_HAND_OFF_ANIMATION, this.mTakeoverHandler != null);
            try {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 4637593205120250810L, 5L, Long.valueOf(this.mInstanceId), Long.valueOf(arrayList2.size()));
                }
                OplusUIFirstManager.getInstance().setBinderThreadUxFlag(-1, 1);
                AdaptiveSmoothShellAnimManager.getInstance().onRecentsControlStart();
                this.mListener.onAnimationStart(this, (RemoteAnimationTarget[]) arrayList2.toArray(new RemoteAnimationTarget[arrayList2.size()]), (RemoteAnimationTarget[]) arrayList4.toArray(new RemoteAnimationTarget[arrayList4.size()]), new Rect(), bundle, transitionInfo);
                OplusUIFirstManager.getInstance().setBinderThreadUxFlag(-1, 0);
                for (int i16 = 0; i16 < RecentsTransitionHandler.this.mStateListeners.size(); i16++) {
                    ((RecentsTransitionStateListener) RecentsTransitionHandler.this.mStateListeners.get(i16)).onTransitionStateChanged(3, this.mDisplayId);
                }
                return true;
            } catch (RemoteException e) {
                OplusFlexibleTaskRotationController.getInstance().onTransitionStartResult(this.mTransition, false);
                Slog.e(RecentsTransitionHandler.TAG, "Error starting recents animation", e);
                cancel("onAnimationStart() failed");
                return true;
            }
        }

        public void startSyntheticTransition(int i) throws Resources.NotFoundException {
            RecentsController recentsController;
            RemoteException remoteException;
            this.mTransition = RecentsTransitionHandler.SYNTHETIC_TRANSITION;
            ActivityManager.RunningTaskInfo runningTaskInfo = (ActivityManager.RunningTaskInfo) RecentsTransitionHandler.this.mShellTaskOrganizer.getRunningTasks(i).stream().filter(new RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda8()).findFirst().get();
            RemoteAnimationTarget remoteAnimationTargetNewSyntheticTarget = TransitionUtil.newSyntheticTarget(runningTaskInfo, RecentsTransitionHandler.this.mShellTaskOrganizer.getHomeTaskSurface(i), 1, 0, true);
            RemoteAnimationTarget remoteAnimationTargetNewSyntheticTarget2 = TransitionUtil.newSyntheticTarget(runningTaskInfo, RecentsTransitionHandler.this.mShellTaskOrganizer.getHomeTaskSurface(i), 2, 0, true);
            ArrayList arrayList = new ArrayList();
            arrayList.add(remoteAnimationTargetNewSyntheticTarget);
            arrayList.add(remoteAnimationTargetNewSyntheticTarget2);
            try {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                    try {
                        ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, -2332718526331209113L, 21L, Long.valueOf(this.mInstanceId), Long.valueOf(arrayList.size()), Long.valueOf(i));
                    } catch (RemoteException e) {
                        remoteException = e;
                        recentsController = this;
                        Slog.e(RecentsTransitionHandler.TAG, "Error starting recents animation", remoteException);
                        recentsController.cancel("startSynthetricTransition() failed");
                    }
                }
                recentsController = this;
            } catch (RemoteException e2) {
                e = e2;
                recentsController = this;
            }
            try {
                this.mListener.onAnimationStart(recentsController, (RemoteAnimationTarget[]) arrayList.toArray(new RemoteAnimationTarget[arrayList.size()]), new RemoteAnimationTarget[0], new Rect(), new Bundle(), null);
                for (int i2 = 0; i2 < RecentsTransitionHandler.this.mStateListeners.size(); i2++) {
                    ((RecentsTransitionStateListener) RecentsTransitionHandler.this.mStateListeners.get(i2)).onTransitionStateChanged(3, i);
                }
            } catch (RemoteException e3) {
                e = e3;
                remoteException = e;
                Slog.e(RecentsTransitionHandler.TAG, "Error starting recents animation", remoteException);
                recentsController.cancel("startSynthetricTransition() failed");
            }
        }

        public void updateFinishT(SurfaceControl.Transaction transaction) {
            Log.d(RecentsTransitionHandler.TAG, this.mInstanceId + " updateFinishT : " + transaction);
        }

        public void updateOpeningTasksForRemoveTask(int i) {
            TaskState taskState = null;
            for (int i2 = 0; i2 < this.mOpeningTasks.size(); i2++) {
                TaskState taskState2 = this.mOpeningTasks.get(i2);
                if (taskState2.mTaskInfo.taskId == i) {
                    taskState = taskState2;
                }
            }
            if (taskState != null) {
                Log.d(RecentsTransitionHandler.TAG, "remove openingTasks item for remove task scene, " + taskState);
                this.mOpeningTasks.remove(taskState);
                if (this.mOpeningTasks.isEmpty()) {
                    Log.d(RecentsTransitionHandler.TAG, "openingTasks is empty, set STATE_NORMAL");
                    this.mState = 0;
                }
                AdaptiveSmoothShellAnimManager.getInstance().hideMergedToRecentsTask(this.mInfo, i);
            }
        }

        public void cancel(String str) throws Resources.NotFoundException {
            cancel(true, false, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void finishInner(boolean z, boolean z2, IResultReceiver iResultReceiver, String str) throws Resources.NotFoundException {
            finishInner(z, z2, iResultReceiver, str, 0L, null);
        }
    }
}
