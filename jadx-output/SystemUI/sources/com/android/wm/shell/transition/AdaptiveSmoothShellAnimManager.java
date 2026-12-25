package com.android.wm.shell.transition;

import android.animation.ValueAnimator;
import android.annotation.NonNull;
import android.annotation.Nullable;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Process;
import android.os.ServiceManager;
import android.os.SystemClock;
import android.os.SystemProperties;
import android.provider.Settings;
import android.util.ArrayMap;
import android.view.RemoteAnimationTarget;
import android.view.SurfaceControl;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.window.BackAnimationAdapter;
import android.window.BackNavigationInfo;
import android.window.RemoteTransition;
import android.window.TransitionFilter;
import android.window.TransitionInfo;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import android.window.WindowOrganizer;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.activityembedding.OplusEmbedReflectionUtils;
import com.android.wm.shell.back.BackAnimationController;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler;
import com.android.wm.shell.flexibletask.FlexibleTaskTransitionUtils;
import com.android.wm.shell.flexiblewindow.FlexibleWindowTransitionHandler;
import com.android.wm.shell.putt.OnePuttTransitionHandler;
import com.android.wm.shell.recents.RecentsTransitionHandler;
import com.android.wm.shell.shared.TransactionPool;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.android.wm.shell.startingsurface.OplusShellStartingWindowUtils;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.FullscreenTaskWindowDecorController;
import com.google.android.collect.Sets;
import com.oplus.flexibleactivity.FlexibleActivityTransitionHandler;
import com.oplus.flexibletask.animation.OplusFlexibleTaskRotationController;
import com.oplus.flexibletask.seekbar.FlexibleSeekBarManager;
import com.oplus.flexiblewindow.FlexibleWindowManager;
import com.oplus.foldswitch.OplusFoldingSwitchAnimationController;
import com.oplus.pip.util.LogUtil;
import com.oplus.pip2.OplusPipShellExt;
import com.oplus.splitscreen.SplitToggleHelper;
import com.oplus.transition.FlexibleSubDisplayTransition;
import com.oplus.transition.OplusAnimationController;
import com.oplus.transition.OplusCompatModeAnimationController;
import com.oplus.transition.OplusRotationAnimationController;
import com.oplus.transition.OplusShellLightOSTransition;
import com.oplus.transition.OplusTransitionReflectionHelper;
import com.oplus.transition.SharedReflectionHelper;
import com.oplus.transition.ShellContinuousTransitionController;
import com.oplus.transition.ShellContinuousTransitionUtils;
import com.oplus.transition.ShellPreReadyController;
import com.oplus.transition.SpringSlideAnimationController;
import com.oplus.uifirst.OplusUIFirstManager;
import com.oplus.view.inputmethod.OplusInputMethodManager;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class AdaptiveSmoothShellAnimManager {
    private static final String ALIPAY_PACKAGE = "com.eg.android.AlipayGphone";
    private static final long CLEAR_ONESHOT_DEFER_COMMIT_SEQ = Long.MIN_VALUE;
    static final int DELAY_RELEASE_TIME = 1000;
    private static final int EVENT_LAUNCHER_CAN_CANCEL_ANIMATION = 100;
    private static final String FEATURE_TABLET = "oplus.hardware.type.tablet";
    private static final int FLAG_LAUNCHER_FROM_WIDGET = 32768;
    private static final int FLAG_TRANSITION_FINISH_RELEASE = 1073741824;
    private static final int GC_THREAD_PRIORITY = -20;
    private static final String GET_FLAGS = "getFlags";
    private static final String GET_PROMOTE_TASK_WHEN_KEYGUARD = "getPromoteTaskWhenKeyguard";
    private static final String KEY_WINDOW_NOT_FILL_TASK = "window-not-fill-task";
    private static final long MARK_ONESHOT_DEFER_COMMIT_SEQ = -9223372036854775807L;
    private static final String SETTINGS_PACKAGE = "com.android.settings";
    private static final int SURFACE_FLINGER_HDR_CAPTURE_SKIP = 25011;
    private static final String SURFACE_FLINGER_INTFACE_TOKEN = "android.ui.ISurfaceComposer";
    private static final int TRANSITION_PENDING_TIMEOUT = 60000;
    private static final long WM_ONESHOT_DEFER_COMMIT_DEBOUNCE_MS = 200;
    private static volatile AdaptiveSmoothShellAnimManager sInstance;
    private OplusAnimationController mAnimationController;
    private Context mContext;
    private ShellContinuousTransitionController mContinuousTransitionController;
    private final Runnable mDebouncedWmOneShotSync;
    private DisplayController mDisplayController;
    private FlexibleSubDisplayTransition mFlexibleSubDisplayTransition;
    private FlexibleTaskTransitionHandler mFlexibleTaskTransitionHandler;
    private FlexibleWindowTransitionHandler mFlexibleWindowTransitionHandler;
    private OplusFoldingSwitchAnimationController mFoldSwitchAnimation;
    private FullscreenTaskWindowDecorController mFullscreenTaskWindowDecorController;
    private Handler mHandler;
    private OplusShellLightOSTransition mLightOSTransition;
    private ShellExecutor mMainExecutor;
    private WindowContainerToken mOneShotClearToken;
    private boolean mOneShotDeferCommitRequested;
    private OplusCompatModeAnimationController mOplusCompatModeAnimationController;
    private boolean mPendingWmOneShotSync;
    private ShellPreReadyController mPreReadyController;
    private OplusRotationAnimationController mRotationAnimation;
    private Runnable mSetHdrCaptureSkipRunnable;
    private SpringSlideAnimationController mSpringSlideAnimationController;
    private TransactionPool mTransactionPool;
    private Transitions mTransitions;
    private boolean mWmOneShotLatchApplied;
    private static final boolean ENABLE_FLEXIBLE_SKIP_FINISH_SYNC = SystemProperties.getBoolean("persist.flexible.skip_finishSync", false);
    private static final int CaptureSkipHdrSupport = SystemProperties.getInt("ro.oplus.display.capture_skip_hdr_support", 0);
    private int mGCThreadId = -1;
    private int mGCThreadPriority = Integer.MIN_VALUE;
    private boolean mSkipHdrSupportState = true;
    private IBinder mSurfaceFlinger = null;
    public Set<Integer> mLargeScreenAnim = Sets.newHashSet();
    private boolean mDeferCommit = false;

    public AdaptiveSmoothShellAnimManager() {
        AdaptiveSmoothShellAnimManager$$ExternalSyntheticLambda3 adaptiveSmoothShellAnimManager$$ExternalSyntheticLambda3 = new AdaptiveSmoothShellAnimManager$$ExternalSyntheticLambda3();
        adaptiveSmoothShellAnimManager$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        this.mDebouncedWmOneShotSync = adaptiveSmoothShellAnimManager$$ExternalSyntheticLambda3;
        this.mSetHdrCaptureSkipRunnable = new Runnable() { // from class: com.android.wm.shell.transition.AdaptiveSmoothShellAnimManager.2
            @Override // java.lang.Runnable
            public void run() {
                AdaptiveSmoothShellAnimManager.this.setHdrCaptureSkip(true);
            }
        };
    }

    private void applyWmOneShotDeferCommit(boolean z) {
        Transitions transitions = this.mTransitions;
        if (transitions == null || transitions.getShellTaskOrganizer() == null) {
            return;
        }
        WindowContainerToken windowContainerToken = this.mOneShotClearToken;
        if (windowContainerToken == null) {
            TransitionLog.always("applyWmOneShotDeferCommit skip: no token active=" + z);
            return;
        }
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        windowContainerTransaction.setFocusable(windowContainerToken, true);
        recordRecentFinishState(windowContainerTransaction, z, z ? MARK_ONESHOT_DEFER_COMMIT_SEQ : CLEAR_ONESHOT_DEFER_COMMIT_SEQ, false, z);
        TransitionLog.always("applyWmOneShotDeferCommit active=" + z);
        this.mTransitions.getShellTaskOrganizer().applyTransaction(windowContainerTransaction);
        this.mWmOneShotLatchApplied = z;
    }

    private void cancelDebouncedWmOneShotSync() {
        this.mPendingWmOneShotSync = false;
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.removeCallbacks(this.mDebouncedWmOneShotSync);
        }
    }

    private static boolean flexibleSkipFinishForSyncIfNeed(Transitions.ActiveTransition activeTransition, Transitions.TransitionHandler transitionHandler) {
        TransitionInfo transitionInfo;
        if (transitionHandler == null || !(transitionHandler instanceof FlexibleTaskTransitionHandler) || (transitionInfo = activeTransition.mInfo) == null) {
            return false;
        }
        if (transitionInfo.getType() == 1107) {
            TransitionLog.w("skipFinishForSync for exchange to flexible.");
            return true;
        }
        if (transitionInfo.getType() == 6 && ((Boolean) OplusTransitionReflectionHelper.methodInvokeOnExt(transitionInfo, OplusAnimationController.METHOD_NAME_TRANSITION_EXTENDED_INFO_HAS_FLAG, new Class[]{Integer.TYPE}, 512)).booleanValue()) {
            TransitionLog.w("skipFinishForSync for exchange to full.");
            return true;
        }
        return false;
    }

    private int getGcThreadId() throws Throwable {
        StringBuilder sb;
        BufferedReader bufferedReader;
        String line;
        File[] fileArrListFiles = new File(ActionsConstraints$$ExternalSyntheticOutline0.m(Process.myPid(), "/proc/", "/task")).listFiles();
        if (fileArrListFiles == null) {
            return -1;
        }
        for (File file : fileArrListFiles) {
            BufferedReader bufferedReader2 = null;
            try {
                try {
                    bufferedReader = new BufferedReader(new FileReader(new File(file, "comm")));
                } catch (Exception e) {
                    e = e;
                }
            } catch (Throwable th) {
                th = th;
            }
            try {
                line = bufferedReader.readLine();
            } catch (Exception e2) {
                e = e2;
                bufferedReader2 = bufferedReader;
                TransitionLog.always("Exception: " + e);
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (IOException e3) {
                        e = e3;
                        sb = new StringBuilder("IOException: ");
                        sb.append(e);
                        TransitionLog.always(sb.toString());
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                bufferedReader2 = bufferedReader;
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (IOException e4) {
                        TransitionLog.always("IOException: " + e4);
                    }
                }
                throw th;
            }
            if (line == null) {
                try {
                    bufferedReader.close();
                } catch (IOException e5) {
                    TransitionLog.always("IOException: " + e5);
                }
                return -1;
            }
            String strTrim = line.trim();
            if (strTrim.contains("GC") || strTrim.equals("HeapTaskDaemon")) {
                int i = Integer.parseInt(file.getName());
                TransitionLog.always("Found GC thread: TID=" + i + ", Name=" + strTrim);
                try {
                    bufferedReader.close();
                } catch (IOException e6) {
                    TransitionLog.always("IOException: " + e6);
                }
                return i;
            }
            try {
                bufferedReader.close();
            } catch (IOException e7) {
                e = e7;
                sb = new StringBuilder("IOException: ");
                sb.append(e);
                TransitionLog.always(sb.toString());
            }
        }
        return -1;
    }

    public static AdaptiveSmoothShellAnimManager getInstance() {
        if (sInstance == null) {
            synchronized (AdaptiveSmoothShellAnimManager.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new AdaptiveSmoothShellAnimManager();
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    private void initDisplayListener() {
        this.mDisplayController.addDisplayWindowListener(new DisplayController.OnDisplaysChangedListener() { // from class: com.android.wm.shell.transition.AdaptiveSmoothShellAnimManager.1
            @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
            public void onDisplayConfigurationChanged(int i, Configuration configuration) {
                AdaptiveSmoothShellAnimManager.this.mRotationAnimation.onConfigurationChanged(configuration);
                if (AdaptiveSmoothShellAnimManager.this.mLightOSTransition != null) {
                    AdaptiveSmoothShellAnimManager.this.mLightOSTransition.onConfigurationChanged(configuration);
                }
                if (AdaptiveSmoothShellAnimManager.this.mAnimationController != null) {
                    AdaptiveSmoothShellAnimManager.this.mAnimationController.onConfigurationChanged(i, AdaptiveSmoothShellAnimManager.this.mDisplayController);
                }
            }
        });
    }

    private boolean isCustomRotate(int i) {
        return i == 1 || i == 2;
    }

    private boolean isOpenMergedIntoPredictiveBackToHome(TransitionInfo transitionInfo, Transitions.ActiveTransition activeTransition) {
        Transitions.ActiveTransition activeTransition2;
        Transitions transitions = this.mTransitions;
        boolean zIsOpenMergedIntoPredictiveBackToHome = false;
        if (transitions != null && activeTransition != null && (activeTransition2 = transitions.getActiveTransition(activeTransition.getTrack())) != null && activeTransition2 != activeTransition && (zIsOpenMergedIntoPredictiveBackToHome = ShellContinuousTransitionUtils.isOpenMergedIntoPredictiveBackToHome(transitionInfo, activeTransition2.mInfo))) {
            TransitionLog.always("open merged into predict back to home, ready: " + activeTransition + ", playing: " + activeTransition2 + ", readyInfo: " + transitionInfo);
        }
        return zIsOpenMergedIntoPredictiveBackToHome;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyLauncherStateChange$2(int i) {
        FullscreenTaskWindowDecorController fullscreenTaskWindowDecorController;
        if (i == 100 && (fullscreenTaskWindowDecorController = this.mFullscreenTaskWindowDecorController) != null) {
            fullscreenTaskWindowDecorController.notifyOpenTransitionCanBeCancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startRotationAnimation$0(AppSelfRotationAnimation appSelfRotationAnimation, SurfaceControl.Transaction transaction, Consumer consumer, WindowAnimation windowAnimation) {
        TransitionLog.always("startAppSelfRotationIfNeed finish ");
        appSelfRotationAnimation.kill(transaction);
        consumer.accept(windowAnimation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startRotationSpringAnimation$1(ScreenRotationSpringAnimation screenRotationSpringAnimation, SurfaceControl.Transaction transaction, Consumer consumer, WindowAnimation windowAnimation) {
        setHdrCaptureSkipTrue();
        TransitionLog.always("startRotationSpringAnimation finish ");
        screenRotationSpringAnimation.kill(transaction);
        consumer.accept(windowAnimation);
    }

    private void modifyFlexibleLeashAlpha(Animation animation, boolean z, TransitionInfo transitionInfo, TransitionInfo.Change change, SurfaceControl.Transaction transaction) {
        if (z && animation.hasAlpha() && change != null && transaction != null && transitionInfo.getType() == 2 && change.getMode() == 3 && change.getTaskInfo() == null && change.getActivityTransitionInfo() != null) {
            if (FlexibleSeekBarManager.getInstance().getAlpha(change.getActivityTransitionInfo().getTaskId()) < 1.0f) {
                transaction.setAlpha(change.getLeash(), 0.0f);
            }
        }
    }

    private void scheduleDebouncedWmOneShotSync() {
        this.mPendingWmOneShotSync = true;
        Handler handler = this.mHandler;
        if (handler == null) {
            flushOneShotDeferCommitToWm();
        } else {
            handler.removeCallbacks(this.mDebouncedWmOneShotSync);
            this.mHandler.postDelayed(this.mDebouncedWmOneShotSync, 200L);
        }
    }

    public static boolean shouldSkipTranslucentActivityAnim(@NonNull TransitionInfo transitionInfo, @NonNull TransitionInfo.Change change, int i, int i2) {
        Bundle windowInfoBundleFromChange;
        TransitionInfo.Change change2;
        if (TransitionAnimationUtil.isTabletDevice() && transitionInfo.getType() == 2 && TransitionUtil.isOpeningType(change.getMode()) && change.getTaskInfo() == null && change.getActivityComponent() != null && (i & 4) != 0 && change.getActivityComponent() != null && (windowInfoBundleFromChange = OplusTransitionReflectionHelper.getWindowInfoBundleFromChange(change)) != null && windowInfoBundleFromChange.getBoolean(KEY_WINDOW_NOT_FILL_TASK, false)) {
            for (int i3 = 0; i3 < transitionInfo.getChanges().size() && (change2 = (TransitionInfo.Change) transitionInfo.getChanges().get(i3)) != change; i3++) {
                if ((change2.getFlags() & 4) == 0 && change2.getActivityComponent() != null) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    private boolean shouldSpringRotationAnimation(TransitionInfo.Change change, int i) {
        return (isCustomRotate(i) || change.getStartRotation() == change.getEndRotation()) ? false : true;
    }

    private WindowAnimation startRotationAnimation(TransactionPool transactionPool, SurfaceControl.Transaction transaction, TransitionInfo.Change change, TransitionInfo.Change change2, TransitionInfo transitionInfo, Consumer<WindowAnimation> consumer, SurfaceControl.Transaction transaction2, @NonNull ShellExecutor shellExecutor) {
        AppSelfRotationAnimation appSelfRotationAnimation = new AppSelfRotationAnimation(transactionPool, transaction, change, change2, transitionInfo.getRoot(TransitionUtil.rootIndexFor(change, transitionInfo)).getLeash(), transitionInfo);
        AdaptiveSmoothShellAnimManager$$ExternalSyntheticLambda2 adaptiveSmoothShellAnimManager$$ExternalSyntheticLambda2 = new AdaptiveSmoothShellAnimManager$$ExternalSyntheticLambda2();
        adaptiveSmoothShellAnimManager$$ExternalSyntheticLambda2.f$0 = appSelfRotationAnimation;
        adaptiveSmoothShellAnimManager$$ExternalSyntheticLambda2.f$1 = transaction2;
        adaptiveSmoothShellAnimManager$$ExternalSyntheticLambda2.f$2 = consumer;
        VarHandle.storeStoreFence();
        return appSelfRotationAnimation.buildAnimation(adaptiveSmoothShellAnimManager$$ExternalSyntheticLambda2, shellExecutor);
    }

    public boolean abortTransitionIfNeeded(Transitions.ActiveTransition activeTransition, Transitions.ActiveTransition activeTransition2, Transitions transitions) {
        return this.mContinuousTransitionController.abortTransitionIfNeeded(activeTransition, activeTransition2, transitions);
    }

    public void addBackgroundColorOnTask(TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        this.mContinuousTransitionController.addBackgroundColorOnTask(transitionInfo, transaction, transaction2);
    }

    public void adjustBackAnimChangeLeashStateIfNeed(RemoteAnimationTarget remoteAnimationTarget, SurfaceControl surfaceControl, IBinder iBinder, TransitionInfo.Change change, SurfaceControl.Transaction transaction) {
        this.mContinuousTransitionController.adjustBackAnimChangeLeashStateIfNeed(remoteAnimationTarget, surfaceControl, iBinder, change, transaction);
    }

    public void adjustDefaultTransitionStartState(int i, Animation animation, TransitionInfo.Change change, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction) {
        this.mAnimationController.adjustAnimHierarchyLayer(i, animation, change, transitionInfo, transaction);
        this.mAnimationController.adjustAnimStartAlpha(transitionInfo, change, transaction);
        this.mAnimationController.adjustAnimHierarchyLayerForDefaultContinue(transitionInfo, i, change, transaction);
    }

    public SurfaceControl.Transaction adjustFinishTransactionForPredictive(IBinder iBinder, int i, SurfaceControl.Transaction transaction) {
        return this.mContinuousTransitionController.adjustFinishTransactionForPredictive(iBinder, i, transaction);
    }

    public SurfaceControl adjustLeashAtRecentStart(TransitionInfo.Change change, SurfaceControl.Transaction transaction, ArrayMap<SurfaceControl, SurfaceControl> arrayMap) {
        return this.mContinuousTransitionController.adjustLeashAtRecentStart(change, transaction, arrayMap);
    }

    public void adjustNoAnimChangeStartAlpha(TransitionInfo transitionInfo, SurfaceControl.Transaction transaction) {
        this.mAnimationController.adjustNoAnimChangeStartAlpha(transitionInfo, transaction);
    }

    public void adjustWsnHierarchyLayer(TransitionInfo transitionInfo, SurfaceControl.Transaction transaction) {
        this.mAnimationController.adjustWsnHierarchyLayer(transitionInfo, transaction);
    }

    public void adjustZBoostForLayer(@NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction) {
        this.mAnimationController.adjustZBoostForLayer(transitionInfo, transaction);
    }

    public void applyDefaultContinueTransformation(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, ValueAnimator valueAnimator, Animation animation, Bundle bundle) {
        this.mContinuousTransitionController.applyDefaultContinueTransformation(transaction, surfaceControl, valueAnimator, animation, bundle);
    }

    public void applyStartTransactionOnAbortIfNeed(@NonNull Transitions.ActiveTransition activeTransition, @NonNull Transitions.ActiveTransition activeTransition2) {
        this.mContinuousTransitionController.applyStartTransactionOnAbortIfNeed(activeTransition, activeTransition2);
    }

    public boolean avoidDelegateToRemote(RemoteTransition remoteTransition, TransitionInfo transitionInfo) {
        FlexibleSubDisplayTransition flexibleSubDisplayTransition = this.mFlexibleSubDisplayTransition;
        if (flexibleSubDisplayTransition == null || !flexibleSubDisplayTransition.avoidDelegateToSecondHomeRemote(transitionInfo, remoteTransition)) {
            return this.mAnimationController.avoidDelegateToRemote(remoteTransition, transitionInfo);
        }
        return true;
    }

    public boolean avoidReturningToAppIfNeed(int i) {
        return this.mContinuousTransitionController.avoidReturningToAppIfNeed(i);
    }

    public void buildAlphaAnimationForBackground(TransitionInfo transitionInfo, IBinder iBinder, @NonNull ArrayList<WindowAnimation> arrayList, Consumer<WindowAnimation> consumer, @NonNull TransactionPool transactionPool, @NonNull ShellExecutor shellExecutor) {
        this.mContinuousTransitionController.buildAlphaAnimationForBackground(transitionInfo, iBinder, arrayList, consumer, transactionPool, shellExecutor);
    }

    public void cacheBgSurface(TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, List<SurfaceControl> list) {
        this.mContinuousTransitionController.cacheBgSurface(transitionInfo, transaction, list);
    }

    public boolean canCustomizeAppTransition(TransitionInfo transitionInfo, TransitionInfo.AnimationOptions animationOptions, int i, TransitionInfo.Change change) {
        boolean zIsGlobalSearchPageSwitch = OplusAnimationController.isGlobalSearchPageSwitch(transitionInfo);
        boolean zIsSwipeUpBrowserPageSwitch = OplusAnimationController.isSwipeUpBrowserPageSwitch(transitionInfo);
        if (change.getTaskInfo() != null) {
            if (!TransitionAnimationUtil.isLowPlatform() && zIsGlobalSearchPageSwitch) {
                TransitionLog.always("Task override anim not support in globalSearch scene");
                return false;
            }
            if (!zIsSwipeUpBrowserPageSwitch) {
                return animationOptions.getOverrideTaskTransition() || TransitionAnimationUtil.isSystemApp(animationOptions.getPackageName()) || ((i == 2 || i == 4) && (change.getFlags() & 4) != 0);
            }
            TransitionLog.always("Task override anim not support in swipeUpBrowserPageSwitch scene");
            return false;
        }
        boolean zOnlyHasTranslucentActivity = TransitionAnimationUtil.onlyHasTranslucentActivity(transitionInfo);
        StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("canCustomizeAppTransition, isGlobalSearchPageSwitch = ", ", swipeUpBrowserPageSwitch = ", ", onlyHasTranslucentActivity = ", zIsGlobalSearchPageSwitch, zIsSwipeUpBrowserPageSwitch);
        sbM.append(zOnlyHasTranslucentActivity);
        sbM.append(", pkgName = ");
        sbM.append(animationOptions.getPackageName());
        TransitionLog.always(sbM.toString());
        if (zIsSwipeUpBrowserPageSwitch) {
            return false;
        }
        return !zIsGlobalSearchPageSwitch || OplusAnimationController.PKG_GLOBAL_SEARCH.contains(animationOptions.getPackageName()) || zOnlyHasTranslucentActivity;
    }

    public boolean cancelAnimationIfNeedWhenFolding(TransitionInfo transitionInfo) {
        if (this.mFoldSwitchAnimation.cancelAnimationIfNeedWhenFolding(transitionInfo)) {
            return true;
        }
        FlexibleSubDisplayTransition flexibleSubDisplayTransition = this.mFlexibleSubDisplayTransition;
        if (flexibleSubDisplayTransition != null) {
            return flexibleSubDisplayTransition.cancelAnimationForGalleryMovedFromSubDisplay(transitionInfo) || this.mFlexibleSubDisplayTransition.shouldSkipSecondaryHomeToFrontAnimation(transitionInfo);
        }
        return false;
    }

    public boolean cancelAnimationMergingForDesktopShortcut(TransitionInfo transitionInfo) {
        return this.mAnimationController.cancelAnimationMergingForDesktopShortcut(transitionInfo);
    }

    public void constructCloseRemoteAnimationTarget(ArrayList<RemoteAnimationTarget> arrayList, ArrayList<TransitionInfo.Change> arrayList2) {
        this.mContinuousTransitionController.constructCloseRemoteAnimationTarget(arrayList, arrayList2);
    }

    public boolean containMultiDisplay(TransitionInfo transitionInfo) {
        if (transitionInfo != null && transitionInfo.getType() == 6) {
            boolean z = false;
            boolean z2 = false;
            for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM >= 0; iM--) {
                TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
                if (change.getMode() == 6 && change.hasFlags(32) && change.getStartRotation() != change.getEndRotation() && change.getRotationAnimation() != 3) {
                    if (change.getStartDisplayId() == 0) {
                        z = true;
                    } else {
                        z2 = true;
                    }
                }
            }
            TransitionLog.debug("containDefaultDisplay: " + z + "containVirtualDisplay" + z2);
            if (z && z2) {
                return true;
            }
        }
        return false;
    }

    public void continueRecents(Transitions.ActiveTransition activeTransition, Transitions.ActiveTransition activeTransition2, RecentsTransitionHandler recentsTransitionHandler, WindowOrganizer windowOrganizer) {
        if (recentsTransitionHandler == null) {
            TransitionLog.debug("continueRecents playing =" + activeTransition + ",ready = " + activeTransition2);
        }
        this.mContinuousTransitionController.continueRecents(activeTransition, activeTransition2, recentsTransitionHandler, windowOrganizer);
    }

    public void deleteTimeoutPendingTransitions(ArrayList<Transitions.ActiveTransition> arrayList, ArrayMap<IBinder, Transitions.ActiveTransition> arrayMap, boolean z) {
        IBinder iBinder;
        if (z || arrayList.isEmpty()) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        new ArrayList();
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (jElapsedRealtime - arrayList.get(size).mStartTime > 60000) {
                Transitions.ActiveTransition activeTransitionRemove = arrayList.remove(size);
                if (activeTransitionRemove != null && (iBinder = activeTransitionRemove.mToken) != null) {
                    arrayMap.remove(iBinder);
                }
                TransitionLog.always("deleteTimeoutPendingTransitions ActiveTransition#" + activeTransitionRemove);
            }
        }
    }

    public boolean disableForceSyncIfNeed(int i, IBinder iBinder, IBinder iBinder2, Transitions.TransitionHandler transitionHandler, Transitions.TransitionHandler transitionHandler2, TransitionInfo transitionInfo, TransitionInfo transitionInfo2) {
        SplitScreenController splitScreenController = SplitToggleHelper.getInstance().mDivider;
        if (splitScreenController == null || splitScreenController.getExtImpl() == null) {
            return false;
        }
        return splitScreenController.getExtImpl().disableForceSyncIfNeed(i, iBinder, iBinder2, transitionHandler, transitionHandler2, transitionInfo, transitionInfo2);
    }

    public boolean disableTaskBackgroundColor() {
        TransitionLog.debug("disable task background color");
        return true;
    }

    public void finishTmpRemoteTransition(Transitions.ActiveTransition activeTransition, Transitions.ActiveTransition activeTransition2, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, RecentsTransitionHandler recentsTransitionHandler, WindowContainerTransaction windowContainerTransaction, ArrayList<Transitions.TransitionObserver> arrayList, ShellTaskOrganizer shellTaskOrganizer) {
        this.mContinuousTransitionController.finishTmpRemoteTransition(activeTransition, transaction, recentsTransitionHandler, windowContainerTransaction, arrayList, shellTaskOrganizer);
        if (activeTransition2.mInfo != null) {
            OplusPanoramaWorkBranchAnimController.getInstance().updateFlexibleTask(activeTransition2.mInfo, transaction2, windowContainerTransaction);
        }
    }

    public void flushOneShotDeferCommitToWm() {
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.removeCallbacks(this.mDebouncedWmOneShotSync);
        }
        this.mPendingWmOneShotSync = false;
        boolean z = this.mDeferCommit;
        if (z == this.mWmOneShotLatchApplied) {
            return;
        }
        applyWmOneShotDeferCommit(z);
    }

    public boolean forceTransitionChange(TransitionInfo transitionInfo, TransitionInfo.Change change) {
        if (transitionInfo == null || change == null || !((change.getTaskInfo() == null || change.getTaskInfo().configuration.smallestScreenWidthDp <= 600) && "com.android.settings".equals(OplusEmbedReflectionUtils.getPkgNameFromChange(change)) && transitionInfo.getType() == 1 && change.hasAllFlags(16896))) {
            return false;
        }
        TransitionLog.debug("dont't skip change when AE & fold");
        return true;
    }

    public Bundle getAnimExtraBundle(TransitionInfo transitionInfo, TransitionInfo.Change change) {
        FlexibleSubDisplayTransition flexibleSubDisplayTransition = this.mFlexibleSubDisplayTransition;
        if (flexibleSubDisplayTransition != null) {
            return flexibleSubDisplayTransition.getAnimExtraBundle(change);
        }
        return null;
    }

    public Animation getAnimationFromAnimator(ValueAnimator valueAnimator) {
        return this.mContinuousTransitionController.getAnimationFromAnimator(valueAnimator);
    }

    public boolean getBackAnimContinuous(WindowContainerTransaction windowContainerTransaction) {
        return this.mContinuousTransitionController.getBackAnimContinuous(windowContainerTransaction);
    }

    public boolean getDeviceFolding() {
        return this.mFoldSwitchAnimation.getDeviceFolding();
    }

    public RecentsTransitionHandler.RecentsController getFinishRecentsController(int i, RecentsTransitionHandler recentsTransitionHandler) {
        return this.mContinuousTransitionController.getRecentsController(i, recentsTransitionHandler);
    }

    public void getGcThreadInfo() {
        int gcThreadId = getGcThreadId();
        this.mGCThreadId = gcThreadId;
        if (gcThreadId != -1) {
            this.mGCThreadPriority = Process.getThreadPriority(gcThreadId);
        }
    }

    public boolean getIgnoreUpdateToAnimator(ValueAnimator valueAnimator) {
        return this.mContinuousTransitionController.getIgnoreUpdateToAnimator(valueAnimator);
    }

    public int getModeFromAnimator(ValueAnimator valueAnimator) {
        return this.mContinuousTransitionController.getModeFromAnimator(valueAnimator);
    }

    public float getRoundedCornersIfNeed(TransitionInfo transitionInfo, int i, int i2, boolean z, Animation animation, TransitionInfo.AnimationOptions animationOptions) {
        return this.mAnimationController.getRoundedCornersIfNeed(transitionInfo, i, i2, z, animation, animationOptions);
    }

    public SpringSlideAnimationController getSpringSlideAnimationController() {
        return this.mSpringSlideAnimationController;
    }

    public Bundle getTaskAnimExtraBundle(TransitionInfo transitionInfo) {
        return this.mFlexibleSubDisplayTransition.getTaskAnimExtraBundle(transitionInfo);
    }

    public boolean getWallPaperChangeRemoved(TransitionInfo transitionInfo) {
        return this.mContinuousTransitionController.getWallPaperChangeRemoved(transitionInfo);
    }

    public float getWindowCornerRadiusForPredictBack() {
        return this.mAnimationController.getWindowCornerRadiusForPredictBack();
    }

    public RecentsTransitionHandler.RecentsController getZoomFinishRecentsController(Bundle bundle, RecentsTransitionHandler recentsTransitionHandler) {
        return this.mContinuousTransitionController.getZoomFinishRecentsController(bundle, recentsTransitionHandler);
    }

    public boolean hasBgAlready(int i) {
        return this.mContinuousTransitionController.hasBackgroundAlready(i);
    }

    public void hideMergedToRecentsTask(TransitionInfo transitionInfo, int i) {
        this.mContinuousTransitionController.hideMergedToRecentsTask(transitionInfo, i);
    }

    public void hideOpenTaskInFinishIfNeeded() {
        this.mContinuousTransitionController.hideOpenTaskInFinishIfNeeded();
    }

    public Animation hookCustomAnimation(TransitionInfo.AnimationOptions animationOptions, int i, boolean z) {
        return this.mAnimationController.checkAndLoadCustomAnimation(animationOptions, i, z);
    }

    public void hookDefaultMerge(TransitionInfo transitionInfo, TransitionInfo transitionInfo2) {
        this.mContinuousTransitionController.hookDefaultMerge(transitionInfo2);
        this.mContinuousTransitionController.keepBgSurfaceForContinuous(transitionInfo, transitionInfo2);
    }

    public boolean hookForceMergeActivityOnly(TransitionInfo transitionInfo, TransitionInfo transitionInfo2) {
        return this.mContinuousTransitionController.hookForceMergeActivityOnly(transitionInfo, transitionInfo2);
    }

    public boolean hookIsOpening(TransitionInfo transitionInfo, TransitionInfo.Change change) {
        if (transitionInfo.getType() == 1021 && change.getMode() == 6 && change.getTaskInfo() != null && change.getTaskInfo().topActivity != null && ShellContinuousTransitionUtils.LAUNCHER_CMP.equals(change.getTaskInfo().topActivity.flattenToShortString())) {
            return true;
        }
        return OplusPanoramaWorkBranchAnimController.isFunctionEnable() && transitionInfo.getType() == 1021 && FlexibleTaskTransitionUtils.isFlexibleTask(FlexibleTaskTransitionUtils.getFlexibleTaskBundleFromChange(change));
    }

    public void hookMergeRemote(SurfaceControl.Transaction transaction, IBinder iBinder, RemoteTransitionHandler remoteTransitionHandler, RecentsTransitionHandler recentsTransitionHandler, TransitionInfo transitionInfo) {
        this.mContinuousTransitionController.markFullSceneContinuousType(transaction, iBinder, recentsTransitionHandler, transitionInfo);
        sendRecentsController(iBinder, recentsTransitionHandler, transitionInfo);
        this.mContinuousTransitionController.setRemoteTransitionToInfo(iBinder, remoteTransitionHandler, transitionInfo);
    }

    public void hookProcessReady() {
        this.mContinuousTransitionController.resetRemoteToRemoteContinuous();
        this.mContinuousTransitionController.setBackPredictiveToRemoteContinuous(false);
        this.mContinuousTransitionController.setDefaultContinuous(false);
    }

    public void hookRecentFinish() {
        OplusCompatModeAnimationController oplusCompatModeAnimationController = this.mOplusCompatModeAnimationController;
        if (oplusCompatModeAnimationController != null) {
            oplusCompatModeAnimationController.onRecentAnimationEnd();
        }
    }

    public void hookRecentStart(Bundle bundle, TransitionInfo transitionInfo, ArrayMap<SurfaceControl, SurfaceControl> arrayMap, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        boolean z = false;
        for (int i = 0; i < transitionInfo.getChanges().size(); i++) {
            TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(i);
            this.mContinuousTransitionController.fixAlphaInRecentStart(change, arrayMap, transaction);
            if (!z && change.getTaskInfo() != null && TransitionAnimationUtil.getScenario(change.getTaskInfo().getConfiguration()) == 3) {
                OplusInputMethodManager.getInstance().hideCurrentInputMethod();
                z = true;
            }
        }
        OplusCompatModeAnimationController oplusCompatModeAnimationController = this.mOplusCompatModeAnimationController;
        if (oplusCompatModeAnimationController != null) {
            oplusCompatModeAnimationController.onRecentAnimationStart();
        }
        FullscreenTaskWindowDecorController fullscreenTaskWindowDecorController = this.mFullscreenTaskWindowDecorController;
        if (fullscreenTaskWindowDecorController != null) {
            fullscreenTaskWindowDecorController.onRecentAnimationStart(transitionInfo);
        }
        this.mContinuousTransitionController.resetRemoteContinuous();
        this.mContinuousTransitionController.passExtraDataOnBundleIfNeed(transitionInfo, bundle);
    }

    public void hookRecentsMerge(TransitionInfo transitionInfo, TransitionInfo transitionInfo2, SurfaceControl.Transaction transaction, ArrayList<RemoteAnimationTarget> arrayList, IBinder iBinder) {
        this.mContinuousTransitionController.hookRecentsMerge(transitionInfo, transitionInfo2, transaction, arrayList, iBinder);
        OplusPanoramaWorkBranchAnimController.getInstance().hookRecentsMerge(transitionInfo, transitionInfo2, arrayList);
    }

    public void hookRemoteStart(TransitionInfo transitionInfo) {
        this.mContinuousTransitionController.setShellApplyToken(transitionInfo, SurfaceControl.Transaction.getDefaultApplyToken());
        this.mContinuousTransitionController.logFullSceneContinuousData(transitionInfo);
    }

    public Animation[] hookRotationAnimation(int i, int i2, int i3, int i4, int i5, SurfaceControl surfaceControl, TransitionInfo transitionInfo, Rect rect) {
        int i6 = i3;
        int i7 = i2;
        int i8 = i;
        int i9 = i5;
        int i10 = i4;
        Animation[] defaultRotationAnimations = this.mRotationAnimation.getDefaultRotationAnimations(i8, i7, i6, i10, i9);
        if (TransitionAnimationUtil.isFoldDevice() && !TransitionAnimationUtil.isFlipDevice() && isFoldChangeOpen(transitionInfo)) {
            defaultRotationAnimations = this.mFoldSwitchAnimation.getDeviceFoldingRotationAnimations(i8, i7, i6, i10, i9);
            i8 = i8;
            i7 = i7;
            i6 = i6;
            i10 = i10;
            i9 = i9;
        }
        if (rect.isEmpty() || !(i8 == 1 || i8 == 3)) {
            return defaultRotationAnimations;
        }
        TransitionLog.always("do SurfaceView rotation animation, delta: " + i8 + ", rect: " + rect);
        return OplusTransitionReflectionHelper.getSurfaceViewRotateAnimations(i8, i7, i6, i10, i9, rect, defaultRotationAnimations);
    }

    public boolean hookScreenRotateBackColor(TransitionInfo transitionInfo, TransitionInfo.Change change) {
        return ((!TransitionAnimationUtil.isFoldDevice() || TransitionAnimationUtil.isFlipDevice()) && !TransitionAnimationUtil.isTabletDevice()) || !change.hasFlags(1) || SharedReflectionHelper.isForceUseBackgroundColor(transitionInfo);
    }

    public boolean hookScreenRotateBackColorAnimation(float[] fArr, Animation animation, SurfaceControl surfaceControl, TransactionPool transactionPool) {
        return this.mRotationAnimation.startScreenRotateBackColorAnimation(fArr, animation, surfaceControl, transactionPool);
    }

    public boolean hookStartRecentsTransiton(RecentsTransitionHandler.RecentsController recentsController, WindowContainerTransaction windowContainerTransaction, Bundle bundle) {
        if (this.mContinuousTransitionController.cancelStartRecentsTransition(recentsController, this.mTransitions)) {
            return false;
        }
        if (bundle != null) {
            boolean z = bundle.getBoolean("deferCommit", false);
            setOneShotDeferCommitRequested(z);
            cancelDebouncedWmOneShotSync();
            this.mDeferCommit = z;
            this.mWmOneShotLatchApplied = z;
        } else {
            setOneShotDeferCommitRequested(false);
            cancelDebouncedWmOneShotSync();
            this.mDeferCommit = false;
            if (this.mWmOneShotLatchApplied) {
                applyWmOneShotDeferCommit(false);
            }
        }
        this.mPreReadyController.requestRecentsTransition(recentsController, bundle);
        SharedReflectionHelper.setWCTExtOnRecents(windowContainerTransaction, true, bundle);
        return true;
    }

    public Animation hookTransitionAnimation(TransitionInfo transitionInfo, @NonNull TransitionInfo.Change change, boolean z, int i, int i2, boolean z2) {
        boolean z3;
        TransitionInfo transitionInfo2;
        TransitionInfo.Change change2;
        int i3;
        boolean z4;
        Animation animationLoadLightCompactWindowAnimation;
        Animation animationLoadLargeScreenTaskSwitchAnimation;
        Animation animationLoadWsnTaskSwitchAnimation;
        boolean z5 = change.getTaskInfo() != null;
        boolean zIsOpeningType = TransitionUtil.isOpeningType(change.getMode());
        if (this.mAnimationController.useOriginalAnimRes(transitionInfo)) {
            TransitionLog.debug("hookTransitionAnimation use original anim res transition#" + transitionInfo.getType());
            return null;
        }
        if (this.mAnimationController.isWsnSwitch(transitionInfo.getType(), change) && !z2 && (animationLoadWsnTaskSwitchAnimation = this.mAnimationController.loadWsnTaskSwitchAnimation(transitionInfo.getType(), zIsOpeningType)) != null) {
            return animationLoadWsnTaskSwitchAnimation;
        }
        if (z2 && (animationLoadLargeScreenTaskSwitchAnimation = this.mAnimationController.loadLargeScreenTaskSwitchAnimation(transitionInfo.getType(), zIsOpeningType)) != null) {
            this.mLargeScreenAnim.add(Integer.valueOf(transitionInfo.getDebugId()));
            return animationLoadLargeScreenTaskSwitchAnimation;
        }
        OplusShellLightOSTransition oplusShellLightOSTransition = this.mLightOSTransition;
        if (oplusShellLightOSTransition != null && (animationLoadLightCompactWindowAnimation = oplusShellLightOSTransition.loadLightCompactWindowAnimation(change.getAnimationOptions(), zIsOpeningType)) != null) {
            return animationLoadLightCompactWindowAnimation;
        }
        OplusCompatModeAnimationController oplusCompatModeAnimationController = this.mOplusCompatModeAnimationController;
        if (oplusCompatModeAnimationController != null) {
            Animation oplusCompatModeAnimation = oplusCompatModeAnimationController.getOplusCompatModeAnimation(transitionInfo, zIsOpeningType, z5, z, i);
            z3 = zIsOpeningType;
            if (oplusCompatModeAnimation != null) {
                return oplusCompatModeAnimation;
            }
        } else {
            z3 = zIsOpeningType;
        }
        if (!OplusAnimationController.isGlobalSearchPageSwitch(transitionInfo) || this.mAnimationController.shouldKeepOverride(transitionInfo)) {
            boolean zIsAssistStreamPageSwitch = OplusAnimationController.isAssistStreamPageSwitch(transitionInfo);
            OplusAnimationController oplusAnimationController = this.mAnimationController;
            if (zIsAssistStreamPageSwitch) {
                return oplusAnimationController.forceLoadOplusAnim(transitionInfo, change, false, z3, i);
            }
            boolean zShouldLoadOplusAnimForSwipeUpBrowser = oplusAnimationController.shouldLoadOplusAnimForSwipeUpBrowser(transitionInfo, change);
            OplusAnimationController oplusAnimationController2 = this.mAnimationController;
            return zShouldLoadOplusAnimForSwipeUpBrowser ? oplusAnimationController2.forceLoadOplusAnim(transitionInfo, change, false, z3, i) : oplusAnimationController2.getOplusDefaultTransition(transitionInfo, change, z3, z, i, i2);
        }
        Boolean bool = (Boolean) OplusTransitionReflectionHelper.methodInvokeOnExt(transitionInfo, OplusAnimationController.NEED_NO_ALPHA_GLOBAL_SEARCH_SCENE, null, new Object[0]);
        boolean z6 = bool != null && bool.booleanValue();
        boolean zIsTaskLevelTransition = TransitionAnimationUtil.isTaskLevelTransition(transitionInfo);
        OplusAnimationController oplusAnimationController3 = this.mAnimationController;
        if (z6 || zIsTaskLevelTransition) {
            transitionInfo2 = transitionInfo;
            change2 = change;
            i3 = i;
            z4 = false;
        } else {
            transitionInfo2 = transitionInfo;
            change2 = change;
            i3 = i;
            z4 = true;
        }
        return oplusAnimationController3.forceLoadOplusAnim(transitionInfo2, change2, z4, z3, i3);
    }

    public SurfaceControl.Transaction hookTransitionFinish(TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, Transitions.ActiveTransition activeTransition, WindowContainerTransaction windowContainerTransaction, WindowOrganizer windowOrganizer) {
        if (windowOrganizer != null) {
            ShellTaskOrganizer shellTaskOrganizer = (ShellTaskOrganizer) windowOrganizer;
            if (shellTaskOrganizer.getStageCoordinator() != null) {
                shellTaskOrganizer.getStageCoordinator().hookFinishTransactionOnFinish(transitionInfo, transaction);
            }
        }
        return this.mContinuousTransitionController.adjustFinishTAndAnimState(transitionInfo, transaction, activeTransition, windowContainerTransaction);
    }

    public void hookTransitionFinishForFlexibleMinimize(Transitions.ActiveTransition activeTransition, SurfaceControl.Transaction transaction) {
        SplitScreenController splitScreenController = SplitToggleHelper.getInstance().mDivider;
        if (splitScreenController != null) {
            splitScreenController.adjustChangeForFlexibleMinimizeIfNeed(activeTransition, transaction);
        }
    }

    public boolean ifInvokeCallBackInContinuous(boolean z, ArrayList<RemoteAnimationTarget> arrayList, IBinder iBinder, TransitionInfo transitionInfo) {
        return this.mContinuousTransitionController.ifInvokeCallBackInContinuous(z, arrayList, iBinder, transitionInfo);
    }

    public boolean ifMergeIntoKeyguard(TransitionInfo transitionInfo, TransitionInfo transitionInfo2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        return this.mContinuousTransitionController.ifMergeIntoKeyguard(transitionInfo, transitionInfo2, transitionFinishCallback);
    }

    public boolean ifMergeIntoRemote(@NonNull IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, Transitions.TransitionFinishCallback transitionFinishCallback, boolean z, RemoteTransition remoteTransition) {
        if (OplusPanoramaWorkBranchAnimController.getInstance().ifMergeIntoRemote(remoteTransition, transitionInfo)) {
            return true;
        }
        return (this.mContinuousTransitionController.ifMergeIntoRemote(iBinder, transitionInfo, transaction, transitionFinishCallback, z, remoteTransition) || this.mContinuousTransitionController.shouldMergeToRemote(transitionInfo, this.mTransitions)) ? false : true;
    }

    public boolean ignoreAbort(@NonNull TransitionInfo transitionInfo) {
        return this.mContinuousTransitionController.ignoreAbort(transitionInfo);
    }

    public void init(Context context, Handler handler, DisplayController displayController, ShellExecutor shellExecutor, ShellExecutor shellExecutor2, TransactionPool transactionPool) {
        this.mContext = context;
        this.mHandler = handler;
        this.mMainExecutor = shellExecutor;
        this.mDisplayController = displayController;
        this.mTransactionPool = transactionPool;
        initDisplayListener();
        this.mAnimationController = new OplusAnimationController(context);
        this.mRotationAnimation = new OplusRotationAnimationController(context, shellExecutor, shellExecutor2);
        if (OplusShellLightOSTransition.IS_LIGHTOS) {
            this.mLightOSTransition = new OplusShellLightOSTransition(context);
        }
        this.mFlexibleTaskTransitionHandler = new FlexibleTaskTransitionHandler(shellExecutor, shellExecutor2, transactionPool, context, this.mTransitions, displayController);
        OplusFoldingSwitchAnimationController oplusFoldingSwitchAnimationController = new OplusFoldingSwitchAnimationController(context, shellExecutor);
        this.mFoldSwitchAnimation = oplusFoldingSwitchAnimationController;
        oplusFoldingSwitchAnimationController.registerOplusFoldSwitchStateObserver();
        this.mTransitions.addHandler(new OnePuttTransitionHandler(shellExecutor, shellExecutor2, transactionPool, displayController));
        if (FlexibleWindowManager.getInstance().isSupportPocketStudio(context)) {
            this.mFlexibleWindowTransitionHandler = new FlexibleWindowTransitionHandler(shellExecutor, shellExecutor2, transactionPool, context, this.mTransitions);
        }
        this.mTransitions.addHandler(new FlexibleActivityTransitionHandler(shellExecutor, shellExecutor2, transactionPool, displayController, context));
        this.mFlexibleSubDisplayTransition = new FlexibleSubDisplayTransition(context);
        this.mOplusCompatModeAnimationController = new OplusCompatModeAnimationController(context);
        ShellContinuousTransitionController shellContinuousTransitionController = new ShellContinuousTransitionController();
        this.mContinuousTransitionController = shellContinuousTransitionController;
        shellContinuousTransitionController.init(this.mTransitions);
        this.mPreReadyController = new ShellPreReadyController(this.mTransitions);
        this.mSpringSlideAnimationController = new SpringSlideAnimationController(shellExecutor, shellExecutor2, transactionPool);
        this.mSurfaceFlinger = ServiceManager.getService("SurfaceFlinger");
    }

    public void initAnimLayerWhenFolding(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, TransitionInfo transitionInfo, int i, int i2) {
        this.mFoldSwitchAnimation.initAnimLayerWhenFolding(transaction, surfaceControl, transitionInfo, i, i2);
    }

    public RemoteAnimationTarget initTargetWithTaskLeash(TransitionInfo.Change change, int i, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, ArrayMap<SurfaceControl, SurfaceControl> arrayMap, TransitionInfo transitionInfo2) {
        return this.mContinuousTransitionController.initTargetWithTaskLeash(change, i, transitionInfo, transaction, arrayMap, transitionInfo2);
    }

    public boolean isDefaultContinuous() {
        return this.mContinuousTransitionController.isDefaultContinuous();
    }

    public boolean isDeferCommit() {
        return this.mDeferCommit;
    }

    public boolean isDeviceFolded() {
        return this.mFoldSwitchAnimation.getDeviceFolded();
    }

    public boolean isDisplayChangeTransition(IBinder iBinder) {
        return this.mContinuousTransitionController.isDisplayChangeTransition(iBinder);
    }

    public boolean isFoldChangeOpen(TransitionInfo transitionInfo) {
        return this.mFoldSwitchAnimation.getFoldChangeType(transitionInfo) == 2;
    }

    public boolean isLandScapeExitScene(IBinder iBinder, Transitions.TransitionHandler transitionHandler, ShellTaskOrganizer shellTaskOrganizer, RemoteTransitionHandler remoteTransitionHandler, TransitionInfo transitionInfo, Context context) {
        return this.mContinuousTransitionController.isLandScapeExitScene(iBinder, transitionHandler, shellTaskOrganizer, remoteTransitionHandler, transitionInfo, context);
    }

    public boolean isLargeScreenTaskSwitch(TransitionInfo transitionInfo) {
        return this.mAnimationController.isLargeScreenTaskSwitch(transitionInfo);
    }

    public boolean isLauncherRotation(@NonNull TransitionInfo transitionInfo) {
        return this.mAnimationController.isLauncherSelfRotationSupport(transitionInfo);
    }

    public boolean isOneShotDeferCommitRequested() {
        return this.mOneShotDeferCommitRequested;
    }

    public boolean isPredictiveBackAnimation(TransitionInfo transitionInfo) {
        return ShellContinuousTransitionUtils.isPredictiveBackAnimation(transitionInfo);
    }

    public boolean isPredictiveToBackAnimation(TransitionInfo transitionInfo) {
        return ShellContinuousTransitionUtils.isPredictiveToBackAnimation(transitionInfo);
    }

    public boolean isPreemptedAndHasSameNonHomeTask(TransitionInfo transitionInfo, TransitionInfo transitionInfo2) {
        return this.mContinuousTransitionController.isPreemptedAndHasSameNonHomeTask(transitionInfo, transitionInfo2);
    }

    public boolean isRecentFinishToHome() {
        return this.mContinuousTransitionController.isRecentFinishToHome();
    }

    public boolean isRemoteContinuous() {
        return this.mContinuousTransitionController.isRemoteToRemoteContinuous();
    }

    public boolean isRemoteFrom(IBinder iBinder, TransitionInfo transitionInfo, String str) {
        return this.mContinuousTransitionController.isRemoteFrom(iBinder, transitionInfo, str);
    }

    public boolean isRemoteReadyMergeToRecents(IBinder iBinder, String str) {
        return this.mContinuousTransitionController.isRemoteReadyMergeToRecents(iBinder, str);
    }

    public boolean isRemoteToRecentContinuous() {
        return this.mContinuousTransitionController.isRemoteToRecentContinuous();
    }

    public boolean isTaskInTransition(int i) {
        ArrayList<Transitions.ActiveTransition> playingTransitions = this.mTransitions.getPlayingTransitions();
        for (int i2 = 0; i2 < playingTransitions.size(); i2++) {
            for (TransitionInfo.Change change : playingTransitions.get(i2).mInfo.getChanges()) {
                if (change.getTaskInfo() != null && change.getTaskInfo().taskId == i) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean isToHomeAnimation(TransitionInfo transitionInfo, TransitionInfo transitionInfo2) {
        return this.mContinuousTransitionController.isToHomeAnimation(transitionInfo, transitionInfo2);
    }

    public boolean isTransitionAnimating() {
        return this.mTransitions.isTransitionAnimating();
    }

    public boolean isTransitionsIdle() {
        return this.mTransitions.isTransitionsIdle();
    }

    public boolean isWallpaperTransitionIntraClose(@NonNull TransitionInfo transitionInfo) {
        return this.mContinuousTransitionController.isWallpaperTransitionIntraClose(transitionInfo);
    }

    public boolean loadLightScreenRotationAnimations() {
        return OplusShellLightOSTransition.IS_LIGHTOS;
    }

    public void markUserIdTransition(@NonNull RemoteTransition remoteTransition) {
        this.mAnimationController.markUserIdTransition(remoteTransition);
    }

    public boolean matchCustomFilter(@NonNull TransitionInfo transitionInfo) {
        return this.mContinuousTransitionController.isCustomFilter(transitionInfo);
    }

    public boolean matchRemoteFilter(@NonNull TransitionInfo transitionInfo) {
        return this.mContinuousTransitionController.matchRemoteFilter(transitionInfo);
    }

    public boolean matchSecondaryContinuous(TransitionInfo transitionInfo, TransitionInfo.Change change, Animation animation) {
        return this.mContinuousTransitionController.matchSecondaryContinuous(transitionInfo, change, animation);
    }

    public boolean mergeContinuousBackTransitionIfNeed(IBinder iBinder, TransitionInfo transitionInfo, ArrayList<WindowAnimation> arrayList, BackAnimationController.BackTransitionHandler backTransitionHandler, IBinder iBinder2, TransitionInfo transitionInfo2) {
        return this.mContinuousTransitionController.mergeContinuousBackTransitionIfNeed(iBinder, transitionInfo, arrayList, backTransitionHandler, iBinder2, transitionInfo2);
    }

    public void modifyFlexibleLeashIfNeed(Animation animation, boolean z, TransitionInfo transitionInfo, TransitionInfo.Change change, float f, float f2, SurfaceControl.Transaction transaction) {
        if (animation != null) {
            modifyFlexibleLeashAlpha(animation, z, transitionInfo, change, transaction);
        } else {
            this.mAnimationController.modifyFlexibleLeashIfNeed(z, transitionInfo, change, f, f2, transaction);
        }
    }

    public boolean needCancelToHome(TransitionInfo transitionInfo, TransitionInfo transitionInfo2) {
        return this.mContinuousTransitionController.needCancelToHome(transitionInfo, transitionInfo2);
    }

    public boolean needShowLeash(TransitionInfo transitionInfo) {
        TransitionInfo transitionInfo2;
        if (transitionInfo != null && this.mTransitions != null && transitionInfo.getType() == 1021) {
            ArrayList<Transitions.ActiveTransition> playingTransitions = this.mTransitions.getPlayingTransitions();
            if (playingTransitions.size() == 1 && (transitionInfo2 = playingTransitions.get(0).mInfo) != null && (((Integer) OplusTransitionReflectionHelper.methodInvokeOnExt(transitionInfo2, GET_FLAGS, null, new Object[0])).intValue() & 32768) != 0) {
                TransitionLog.debug("needShowLeash for: " + transitionInfo);
                return true;
            }
        }
        return false;
    }

    public boolean notReparentLeashOnSetupHierarchy(TransitionInfo transitionInfo, SurfaceControl surfaceControl, SurfaceControl surfaceControl2, TransitionInfo.Change change, Transitions.ActiveTransition activeTransition) {
        return this.mContinuousTransitionController.notReparentLeash(surfaceControl, surfaceControl2) || isRemoteToRecentContinuous() || transitionInPreReadyRecents(transitionInfo, activeTransition.mToken) || OplusPanoramaWorkBranchAnimController.getInstance().skipSetPosition(change, transitionInfo, activeTransition, 2);
    }

    public boolean notifyLauncherStartActivity(TransitionInfo transitionInfo, ShellTaskOrganizer shellTaskOrganizer, IBinder iBinder, RemoteTransitionHandler remoteTransitionHandler) {
        return this.mContinuousTransitionController.notifyLauncherStartActivity(transitionInfo, shellTaskOrganizer, iBinder, remoteTransitionHandler);
    }

    public void notifyLauncherStateChange(int i, Bundle bundle) {
        ShellExecutor shellExecutor = this.mMainExecutor;
        AdaptiveSmoothShellAnimManager$$ExternalSyntheticLambda1 adaptiveSmoothShellAnimManager$$ExternalSyntheticLambda1 = new AdaptiveSmoothShellAnimManager$$ExternalSyntheticLambda1();
        adaptiveSmoothShellAnimManager$$ExternalSyntheticLambda1.f$0 = this;
        adaptiveSmoothShellAnimManager$$ExternalSyntheticLambda1.f$1 = i;
        VarHandle.storeStoreFence();
        shellExecutor.execute(adaptiveSmoothShellAnimManager$$ExternalSyntheticLambda1);
    }

    public void notifyTransitionLogicEnd(IBinder iBinder, WindowOrganizer windowOrganizer) {
        OplusUIFirstManager.getInstance().setBinderThreadUxFlag(-1, 1);
        try {
            windowOrganizer.notifyTransitionLogicEnd(iBinder);
        } finally {
            OplusUIFirstManager.getInstance().setBinderThreadUxFlag(-1, 0);
        }
    }

    public void notifyTransitionMerged(IBinder iBinder, IBinder iBinder2, boolean z, WindowOrganizer windowOrganizer) {
        this.mContinuousTransitionController.notifyTransitionMerged(iBinder, iBinder2, z, windowOrganizer);
    }

    public void notifyTransitionRemoveTask(IBinder iBinder, boolean z, IBinder iBinder2, TransitionInfo transitionInfo, int i, WindowOrganizer windowOrganizer) {
        this.mContinuousTransitionController.notifyTransitionRemoveTask(iBinder, z, iBinder2, transitionInfo, i, windowOrganizer);
    }

    public void onBackAnimationAbort(TransitionInfo transitionInfo) {
        this.mContinuousTransitionController.onBackAnimationAbort(transitionInfo);
    }

    public void onRecentsCancel(RecentsTransitionHandler.RecentsController recentsController) {
        this.mPreReadyController.cancelRecents(recentsController);
    }

    public void onRecentsCleanup(RecentsTransitionHandler.RecentsController recentsController) {
        this.mPreReadyController.onRecentsCleanup(recentsController);
    }

    public void onRecentsControlStart() {
        this.mPreReadyController.onRecentsControlStart();
    }

    public boolean partialMatchFilter(TransitionFilter transitionFilter, TransitionInfo transitionInfo) {
        return this.mContinuousTransitionController.partialMatchFilter(transitionFilter, transitionInfo);
    }

    public void prepareBackAnimContinueIfNeed(IBinder iBinder, RemoteAnimationTarget[] remoteAnimationTargetArr, TransitionInfo transitionInfo) {
        this.mContinuousTransitionController.prepareBackAnimContinueIfNeed(iBinder, remoteAnimationTargetArr, transitionInfo);
    }

    public void recordRecentFinishState(WindowContainerTransaction windowContainerTransaction, boolean z, long j, boolean z2, boolean z3) {
        this.mContinuousTransitionController.recordRecentFinishState(windowContainerTransaction, z, j, z2, z3);
    }

    public void registerReceiverForPkgRemoved() {
        this.mAnimationController.registerReceiverForPkgRemoved();
    }

    public void releaseSurfaces(TransitionInfo transitionInfo) {
        if (transitionInfo == null) {
            return;
        }
        for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM >= 0; iM--) {
            TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
            if (change.hasFlags(1073741824) && change.getLeash() != null && change.getLeash().isValid() && transitionInfo.getType() <= 1021 && (change.getTaskInfo() == null || change.getTaskInfo().getWindowingMode() == 1)) {
                change.getLeash().release();
            }
        }
    }

    public void removeTransitionBackground(TransitionInfo transitionInfo, SurfaceControl.Transaction transaction) {
        this.mContinuousTransitionController.removeTransitionBackground(transitionInfo, transaction);
    }

    public void reorderHomeWhenFinish(int i, WindowContainerToken windowContainerToken, int i2, WindowContainerTransaction windowContainerTransaction) {
        this.mContinuousTransitionController.reorderHomeWhenFinish(i, windowContainerToken, i2, windowContainerTransaction);
    }

    public void reparentTaskSurface(TransitionInfo transitionInfo, RemoteAnimationTarget remoteAnimationTarget, SurfaceControl.Transaction transaction) {
        this.mContinuousTransitionController.reparentTaskSurface(transitionInfo, remoteAnimationTarget, transaction);
    }

    public void requestRecentsTransitionResult(IBinder iBinder) {
        this.mPreReadyController.requestRecentsTransitionResult(iBinder);
    }

    public void resetBackTransitionHandler(Transitions.ActiveTransition activeTransition) {
        this.mContinuousTransitionController.resetBackTransitionHandler(activeTransition);
    }

    public void resetGcThreadPriority() {
        if (this.mGCThreadId == -1 || this.mGCThreadPriority == Integer.MIN_VALUE) {
            return;
        }
        TransitionLog.debug("onFinish and reset thread priority, thread id is: " + this.mGCThreadId + " thread priority is: " + this.mGCThreadPriority);
        Process.setThreadPriority(this.mGCThreadId, this.mGCThreadPriority);
    }

    public void resetSurfacePositionForAnimationLeash(@NonNull SurfaceControl.Transaction transaction, TransitionInfo transitionInfo) {
        this.mContinuousTransitionController.resetSurfacePositionForAnimationLeash(transaction, transitionInfo);
    }

    public void restoreCompactActivityScaleIfNeeded(@NonNull Transitions.ActiveTransition activeTransition, @NonNull Transitions.ActiveTransition activeTransition2) {
        this.mContinuousTransitionController.restoreCompactActivityScaleIfNeeded(activeTransition, activeTransition2);
    }

    public boolean returningToAppWhenKeyGuardLocked(RecentsTransitionHandler recentsTransitionHandler) {
        Transitions transitions;
        Transitions.ActiveTransition playingRecents;
        if (recentsTransitionHandler != null && !recentsTransitionHandler.getInputConsumerEnabled() && (transitions = this.mTransitions) != null && (playingRecents = transitions.getPlayingRecents()) != null && playingRecents.mMerged == null) {
            Transitions.ActiveTransition activeTransitionNextReadyTransition = this.mTransitions.nextReadyTransition(playingRecents.getTrack());
            TransitionInfo transitionInfo = activeTransitionNextReadyTransition == null ? null : activeTransitionNextReadyTransition.mInfo;
            if (transitionInfo != null && (transitionInfo.getFlags() & 536870912) != 0 && ((Integer) OplusTransitionReflectionHelper.methodInvokeOnExt(transitionInfo, GET_PROMOTE_TASK_WHEN_KEYGUARD, null, new Object[0])).intValue() != -1) {
                TransitionLog.debug("returningToAppWhenKeyGuardLocked " + transitionInfo);
                return true;
            }
        }
        return false;
    }

    public void saveAnimationToAnimator(ValueAnimator valueAnimator, Animation animation) {
        this.mContinuousTransitionController.saveAnimationToAnimator(valueAnimator, animation);
    }

    public void saveIgnoreUpdateToAnimator(ValueAnimator valueAnimator, boolean z) {
        this.mContinuousTransitionController.saveIgnoreUpdateToAnimator(valueAnimator, z);
    }

    public void saveModeToAnimator(ValueAnimator valueAnimator, int i) {
        this.mContinuousTransitionController.saveModeToAnimator(valueAnimator, i);
    }

    public void sendRecentsController(IBinder iBinder, RecentsTransitionHandler recentsTransitionHandler, TransitionInfo transitionInfo) {
        this.mContinuousTransitionController.sendRecentsController(iBinder, recentsTransitionHandler, transitionInfo);
    }

    public void setActivityOrientationForRemoteAnimationTargets(RemoteAnimationTarget[] remoteAnimationTargetArr, TransitionInfo transitionInfo) {
        this.mContinuousTransitionController.setActivityOrientationForRemoteAnimationTargets(remoteAnimationTargetArr, transitionInfo);
    }

    public void setAlphaForCustom(@NonNull TransitionInfo transitionInfo, @NonNull TransitionInfo.Change change, SurfaceControl.Transaction transaction, Animation animation) {
        this.mAnimationController.setAlphaForCustom(transitionInfo, change, transaction, animation);
    }

    public void setBackAnimClosingLeash(TransitionInfo transitionInfo) {
        this.mContinuousTransitionController.setBackAnimClosingLeash(transitionInfo);
    }

    public void setBackAnimContinuous(WindowContainerTransaction windowContainerTransaction, boolean z) {
        this.mContinuousTransitionController.setBackAnimContinuous(windowContainerTransaction, z);
    }

    public void setBackAnimTransitionHandler(BackAnimationController.BackTransitionHandler backTransitionHandler) {
        this.mContinuousTransitionController.setBackAnimTransitionHandler(backTransitionHandler);
    }

    public void setBackPredictiveToRemoteContinuous(boolean z) {
        this.mContinuousTransitionController.setBackPredictiveToRemoteContinuous(z);
    }

    public void setDefaultContinuous(boolean z) {
        this.mContinuousTransitionController.setDefaultContinuous(z);
    }

    public void setDeferCommit(boolean z) {
        if (this.mDeferCommit == z) {
            return;
        }
        this.mDeferCommit = z;
        if (!z) {
            scheduleDebouncedWmOneShotSync();
            return;
        }
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.removeCallbacks(this.mDebouncedWmOneShotSync);
        }
        this.mPendingWmOneShotSync = false;
        if (this.mWmOneShotLatchApplied) {
            TransitionLog.debug("applyWmOneShotDeferCommit skip: coalesce true, wm already marked");
        } else {
            flushOneShotDeferCommitToWm();
        }
    }

    public void setFullscreenTaskWindowDecorController(FullscreenTaskWindowDecorController fullscreenTaskWindowDecorController) {
        this.mFullscreenTaskWindowDecorController = fullscreenTaskWindowDecorController;
    }

    public void setGcThreadPriority() {
        if (this.mGCThreadId == -1 || this.mGCThreadPriority == Integer.MIN_VALUE) {
            return;
        }
        TransitionLog.debug("onTransitionReady: mGCThreadId= " + this.mGCThreadId + "mGCThreadPriority= " + this.mGCThreadPriority);
        Process.setThreadPriority(this.mGCThreadId, -20);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0042 A[Catch: all -> 0x0046, PHI: r4
  0x0042: PHI (r4v3 android.os.Parcel) = (r4v4 android.os.Parcel), (r4v5 android.os.Parcel) binds: [B:22:0x0057, B:16:0x0040] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0046, blocks: (B:27:0x0060, B:28:0x0063, B:17:0x0042), top: B:32:0x000e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setHdrCaptureSkip(boolean r10) {
        /*
            r9 = this;
            java.lang.String r0 = "Failed to setHdrCaptureSkip:"
            java.lang.String r1 = "Success to setHdrCaptureSkip:"
            boolean r2 = r9.mSkipHdrSupportState
            if (r2 != r10) goto L9
            return
        L9:
            long r2 = android.os.Binder.clearCallingIdentity()
            r4 = 0
            android.os.IBinder r5 = r9.mSurfaceFlinger     // Catch: java.lang.Throwable -> L3e android.os.RemoteException -> L48
            if (r5 == 0) goto L40
            android.os.Parcel r5 = android.os.Parcel.obtain()     // Catch: java.lang.Throwable -> L3e android.os.RemoteException -> L48
            java.lang.String r6 = "android.ui.ISurfaceComposer"
            r5.writeInterfaceToken(r6)     // Catch: java.lang.Throwable -> L39 android.os.RemoteException -> L3c
            r5.writeInt(r10)     // Catch: java.lang.Throwable -> L39 android.os.RemoteException -> L3c
            android.os.IBinder r6 = r9.mSurfaceFlinger     // Catch: java.lang.Throwable -> L39 android.os.RemoteException -> L3c
            r7 = 25011(0x61b3, float:3.5048E-41)
            r8 = 0
            r6.transact(r7, r5, r4, r8)     // Catch: java.lang.Throwable -> L39 android.os.RemoteException -> L3c
            r9.mSkipHdrSupportState = r10     // Catch: java.lang.Throwable -> L39 android.os.RemoteException -> L3c
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L39 android.os.RemoteException -> L3c
            r9.<init>(r1)     // Catch: java.lang.Throwable -> L39 android.os.RemoteException -> L3c
            r9.append(r10)     // Catch: java.lang.Throwable -> L39 android.os.RemoteException -> L3c
            java.lang.String r9 = r9.toString()     // Catch: java.lang.Throwable -> L39 android.os.RemoteException -> L3c
            com.android.wm.shell.transition.TransitionLog.debug(r9)     // Catch: java.lang.Throwable -> L39 android.os.RemoteException -> L3c
            r4 = r5
            goto L40
        L39:
            r9 = move-exception
            r4 = r5
            goto L5e
        L3c:
            r4 = r5
            goto L48
        L3e:
            r9 = move-exception
            goto L5e
        L40:
            if (r4 == 0) goto L5a
        L42:
            r4.recycle()     // Catch: java.lang.Throwable -> L46
            goto L5a
        L46:
            r9 = move-exception
            goto L64
        L48:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L3e
            r9.<init>(r0)     // Catch: java.lang.Throwable -> L3e
            r9.append(r10)     // Catch: java.lang.Throwable -> L3e
            java.lang.String r9 = r9.toString()     // Catch: java.lang.Throwable -> L3e
            com.android.wm.shell.transition.TransitionLog.always(r9)     // Catch: java.lang.Throwable -> L3e
            if (r4 == 0) goto L5a
            goto L42
        L5a:
            android.os.Binder.restoreCallingIdentity(r2)
            return
        L5e:
            if (r4 == 0) goto L63
            r4.recycle()     // Catch: java.lang.Throwable -> L46
        L63:
            throw r9     // Catch: java.lang.Throwable -> L46
        L64:
            android.os.Binder.restoreCallingIdentity(r2)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.transition.AdaptiveSmoothShellAnimManager.setHdrCaptureSkip(boolean):void");
    }

    public void setHdrCaptureSkipFalse() {
        if (CaptureSkipHdrSupport == 0) {
            return;
        }
        setHdrCaptureSkip(false);
        this.mHandler.postDelayed(this.mSetHdrCaptureSkipRunnable, 1000L);
    }

    public void setHdrCaptureSkipTrue() {
        if (CaptureSkipHdrSupport == 0) {
            return;
        }
        setHdrCaptureSkip(true);
        this.mHandler.removeCallbacks(this.mSetHdrCaptureSkipRunnable);
    }

    public void setIsEdgeLeftInAdapter(boolean z, BackAnimationAdapter backAnimationAdapter) {
        SharedReflectionHelper.setIsEdgeLeftInAdapter(z, backAnimationAdapter);
    }

    public void setOneShotClearToken(WindowContainerToken windowContainerToken) {
        this.mOneShotClearToken = windowContainerToken;
    }

    public void setOneShotDeferCommitRequested(boolean z) {
        this.mOneShotDeferCommitRequested = z;
    }

    public void setRecentFinishToHome(boolean z) {
        this.mContinuousTransitionController.setRecentFinishToHome(z);
    }

    public void setRemoteToBackAnimContinuous(boolean z) {
        this.mContinuousTransitionController.setRemoteToBackAnimContinuous(z);
    }

    public void setRemoteTransitionToInfo(IBinder iBinder, RemoteTransitionHandler remoteTransitionHandler, TransitionInfo transitionInfo) {
        this.mContinuousTransitionController.setRemoteTransitionToInfo(iBinder, remoteTransitionHandler, transitionInfo);
    }

    public void setRemoteTransitionToken(IBinder iBinder) {
        this.mContinuousTransitionController.setRemoteTransitionToken(iBinder);
    }

    public void setTaskLeashForRemoteAnimationTargets(RemoteAnimationTarget[] remoteAnimationTargetArr, TransitionInfo transitionInfo) {
        this.mContinuousTransitionController.setTaskLeashForRemoteAnimationTargets(remoteAnimationTargetArr, transitionInfo);
    }

    public void setTransitions(Transitions transitions) {
        this.mTransitions = transitions;
    }

    public void setTriggerPreBootLimitSize(int i, WindowOrganizer windowOrganizer, IBinder iBinder) {
        this.mContinuousTransitionController.setTriggerPreBootLimitSize(i, windowOrganizer, iBinder);
    }

    public void setWallPaperChangeRemoved(TransitionInfo.Change change, TransitionInfo transitionInfo) {
        this.mContinuousTransitionController.setWallPaperChangeRemoved(change, transitionInfo);
    }

    public boolean shouldApplyStartTInAdvance(TransitionInfo transitionInfo, TransitionInfo transitionInfo2, SurfaceControl.Transaction transaction) {
        return this.mContinuousTransitionController.shouldApplyStartTInAdvance(transitionInfo, transitionInfo2, transaction);
    }

    public boolean shouldAvoidSetAlpha(TransitionInfo transitionInfo, TransitionInfo.Change change, Transitions.ActiveTransition activeTransition) {
        boolean z = change.getTaskInfo() != null && change.getTaskInfo().topActivity != null && ShellContinuousTransitionUtils.LAUNCHER_CMP.equals(change.getTaskInfo().topActivity.flattenToShortString()) && (isPredictiveToBackAnimation(transitionInfo) || isOpenMergedIntoPredictiveBackToHome(transitionInfo, activeTransition));
        boolean z2 = ((change.getFlags() & 2) == 0 || change.getEndDisplayId() == 0 || !FlexibleWindowManager.getInstance().isConnectedDisplaySupported()) ? false : true;
        if (z) {
            TransitionLog.always("avoid hide launcher when predict back to home!");
        }
        if (z2) {
            TransitionLog.always("avoid hide wallpaper for desktop display!");
        }
        boolean zTransitionInPreReadyRecents = transitionInPreReadyRecents(transitionInfo, activeTransition.mToken);
        if (zTransitionInPreReadyRecents) {
            TransitionLog.always("avoid hide surface: " + change.getLeash() + " when transition in preready recents");
        }
        Transitions transitions = this.mTransitions;
        return z || zTransitionInPreReadyRecents || z2 || this.mContinuousTransitionController.shouldAvoidSetAlpha(transitionInfo, change, activeTransition, transitions != null ? transitions.getActiveTransition(activeTransition.getTrack()) : null);
    }

    public boolean shouldCancelAnimationForDefaultOpen(TransitionInfo transitionInfo, BackNavigationInfo backNavigationInfo) {
        return this.mContinuousTransitionController.shouldCancelAnimationForDefaultOpen(transitionInfo, backNavigationInfo);
    }

    public boolean shouldHideSurface(@NonNull TransitionInfo.Change change) {
        return this.mAnimationController.shouldHideSurface(change);
    }

    public boolean shouldLoadCustomAnimation(TransitionInfo.Change change, int i) {
        return TransitionAnimationUtil.shouldLoadCustomAnimation(change, i);
    }

    public boolean shouldMergeAnimationForPredictive(TransitionInfo transitionInfo, BackNavigationInfo backNavigationInfo, boolean z) {
        return this.mContinuousTransitionController.shouldMergeAnimationForPredictive(transitionInfo, backNavigationInfo, z);
    }

    public boolean shouldMergeToRecents(IBinder iBinder, String str) {
        return this.mContinuousTransitionController.isRemoteReadyMergeToRecents(iBinder, str) || this.mContinuousTransitionController.isOpenReadyMergeToRecents(iBinder);
    }

    public boolean shouldShowLeashWhenMergeToRecents(IBinder iBinder, TransitionInfo transitionInfo, String str, TransitionInfo.Change change, boolean z) {
        if (!z || isRemoteReadyMergeToRecents(iBinder, str) || this.mContinuousTransitionController.isSecondTaskAnimationToRecents(transitionInfo)) {
            return this.mAnimationController.showTargetLeashWhenMergeToRecentIfNeed(transitionInfo, change);
        }
        return true;
    }

    public boolean shouldShowOpeningSurface(@NonNull TransitionInfo.Change change, @NonNull TransitionInfo transitionInfo) {
        return this.mContinuousTransitionController.shouldShowOpeningSurface(change, transitionInfo);
    }

    public boolean shouldSkipMergeForEncryption(TransitionInfo transitionInfo, TransitionInfo transitionInfo2) {
        return this.mContinuousTransitionController.shouldSkipMergeForEncryption(transitionInfo, transitionInfo2);
    }

    public boolean shouldSkipMergePendingTransitions(TransitionInfo transitionInfo, TransitionInfo transitionInfo2) {
        return this.mContinuousTransitionController.shouldSkipMergePendingTransitions(transitionInfo, transitionInfo2);
    }

    public boolean shouldSkipRemoteTransition(IBinder iBinder, TransitionInfo transitionInfo, RemoteTransition remoteTransition) {
        if (this.mContinuousTransitionController.shouldSkipRemoteTransition(iBinder, transitionInfo, remoteTransition)) {
            return true;
        }
        FlexibleSubDisplayTransition flexibleSubDisplayTransition = this.mFlexibleSubDisplayTransition;
        return flexibleSubDisplayTransition != null && flexibleSubDisplayTransition.shouldSkipSecondaryHomeToFrontAnimation(transitionInfo);
    }

    public boolean shouldSkipRemoveChangeForBackAnimation(TransitionInfo transitionInfo, TransitionInfo.Change change) {
        return this.mContinuousTransitionController.shouldSkipRemoveChangeForBackAnimation(transitionInfo, change);
    }

    public boolean shouldSkipSetupWallpaper(TransitionInfo transitionInfo) {
        return this.mAnimationController.shouldSkipSetupWallpaper(transitionInfo);
    }

    public void showLeashOnFinishIfNeed(SurfaceControl.Transaction transaction, TransitionInfo.Change change) {
        ShellContinuousTransitionController shellContinuousTransitionController = this.mContinuousTransitionController;
        if (shellContinuousTransitionController != null) {
            shellContinuousTransitionController.showLeashOnFinishIfNeed(transaction, change);
        }
    }

    public boolean showOpenTaskInFinishIfNeeded(int i, WindowContainerToken windowContainerToken, IBinder iBinder) {
        return this.mContinuousTransitionController.showOpenTaskInFinishIfNeeded(i, windowContainerToken, iBinder);
    }

    public boolean skipDefaultTransition(TransitionInfo transitionInfo, TransitionInfo.Change change) {
        StringBuilder sb = new StringBuilder("load DefaultTransition, info.getType = ");
        sb.append(WindowManager.transitTypeToString(transitionInfo.getType()));
        sb.append(", info.flag = ");
        sb.append(Integer.toHexString(transitionInfo.getFlags()));
        sb.append(", isTask = ");
        sb.append(change.getTaskInfo() != null);
        sb.append("\n-- change = ");
        sb.append(change);
        sb.append(" ");
        sb.append(change.getFlags());
        sb.append("\n-- animationoptions = ");
        sb.append(change.getAnimationOptions());
        TransitionLog.debug(sb.toString());
        if (change.getLeash() == null || !change.getLeash().isValid()) {
            TransitionLog.w("skipDefaultTransition, leash has been released");
            return true;
        }
        if (this.mContinuousTransitionController.skipDefaultTransitionIfNeed(transitionInfo, change) || this.mFoldSwitchAnimation.skipDefaultTransitionIfNeed(transitionInfo, change)) {
            return true;
        }
        FlexibleWindowTransitionHandler flexibleWindowTransitionHandler = this.mFlexibleWindowTransitionHandler;
        if (flexibleWindowTransitionHandler != null) {
            return flexibleWindowTransitionHandler.skipDefaultTransition(transitionInfo, change);
        }
        return false;
    }

    public boolean skipDefaultTransitionForFlexibleTask(TransitionInfo transitionInfo, TransitionInfo.Change change, SurfaceControl.Transaction transaction, ArrayList<Object> arrayList, Consumer<WindowAnimation> consumer, ArrayList<WindowAnimation> arrayList2) {
        FlexibleTaskTransitionHandler flexibleTaskTransitionHandler;
        if (transitionInfo == null || change == null || transaction == null || arrayList == null || consumer == null || arrayList2 == null || (flexibleTaskTransitionHandler = this.mFlexibleTaskTransitionHandler) == null) {
            return false;
        }
        return flexibleTaskTransitionHandler.adjustAnimationForChanges(transitionInfo, change, transaction, arrayList, consumer, arrayList2);
    }

    public boolean skipFinishForSync(Transitions.ActiveTransition activeTransition, TransitionInfo transitionInfo) {
        if (transitionInfo.getTrack() == 10) {
            TransitionLog.always("skipFinishForSync when continuous track");
            return true;
        }
        Transitions.TransitionHandler transitionHandler = activeTransition != null ? activeTransition.mHandler : null;
        if (transitionHandler != null && (transitionHandler instanceof RecentsTransitionHandler) && (transitionInfo.getType() == 3 || transitionInfo.getType() == 1)) {
            TransitionLog.w("skipFinishForSync readyInfo.getType:" + transitionInfo.getType());
            return true;
        }
        if (ENABLE_FLEXIBLE_SKIP_FINISH_SYNC && flexibleSkipFinishForSyncIfNeed(activeTransition, transitionHandler)) {
            return true;
        }
        if (!TransitionAnimationUtil.transitionWillAbort(transitionInfo)) {
            return false;
        }
        TransitionLog.w("skipFinishForSync will abort transition: #" + transitionInfo.getDebugId());
        return true;
    }

    public boolean skipHideLauncher(TransitionInfo transitionInfo, TransitionInfo transitionInfo2, TransitionInfo.Change change) {
        return this.mContinuousTransitionController.skipHideLauncher(transitionInfo, transitionInfo2, change);
    }

    public boolean skipMergeIntoRecentsIfNeed(TransitionInfo transitionInfo, IBinder iBinder, WindowContainerToken windowContainerToken, RecentsTransitionHandler.RecentsController recentsController) {
        return this.mContinuousTransitionController.skipMergeIntoRecentsIfNeed(transitionInfo, iBinder, windowContainerToken, recentsController);
    }

    public boolean skipMergeIntoRemoteIfNeed(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback, RemoteTransition remoteTransition) {
        if (this.mContinuousTransitionController.shouldSkipMergeForCanvasTransition(transitionInfo)) {
            return true;
        }
        FlexibleSubDisplayTransition flexibleSubDisplayTransition = this.mFlexibleSubDisplayTransition;
        if (flexibleSubDisplayTransition != null && flexibleSubDisplayTransition.shouldSkipMergeToSecondaryHome(transitionInfo, remoteTransition)) {
            return true;
        }
        FlexibleSubDisplayTransition flexibleSubDisplayTransition2 = this.mFlexibleSubDisplayTransition;
        return flexibleSubDisplayTransition2 != null && flexibleSubDisplayTransition2.cancelAnimationForGalleryMovedFromSubDisplay(transitionInfo);
    }

    public Optional<WindowAnimation> startAppSelfRotationIfNeed(TransactionPool transactionPool, TransitionInfo transitionInfo, TransitionInfo.Change change, Consumer<WindowAnimation> consumer, boolean z, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, @NonNull ShellExecutor shellExecutor) {
        if (z || change.getStartDisplayId() != 0) {
            return Optional.empty();
        }
        if ((this.mAnimationController.getFlags(transitionInfo) & 1) != 1) {
            return Optional.empty();
        }
        transitionInfo.getRoot(TransitionUtil.rootIndexFor(change, transitionInfo)).getLeash();
        TransitionInfo.Change change2 = null;
        for (int size = transitionInfo.getChanges().size() - 1; size >= 0; size--) {
            TransitionInfo.Change change3 = (TransitionInfo.Change) transitionInfo.getChanges().get(size);
            if ((change3.getFlags() & 2) != 0) {
                if (change2 != null) {
                    return Optional.empty();
                }
                change2 = change3;
            }
        }
        if (change2 == null) {
            TransitionLog.always("startAppSelfRotationIfNeed, no wallpaper ");
            return Optional.empty();
        }
        TransitionLog.always("startAppSelfRotationIfNeed:true ");
        return Optional.of(startRotationAnimation(transactionPool, transaction, change, change2, transitionInfo, consumer, transaction2, shellExecutor));
    }

    public void startPreReadyRecents(@Nullable TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        this.mPreReadyController.startPreReadyRecents(transitionInfo, transaction, transaction2);
    }

    public WindowAnimation startRotationSpringAnimation(TransactionPool transactionPool, TransitionInfo.Change change, TransitionInfo transitionInfo, int i, int i2, Consumer<WindowAnimation> consumer, boolean z, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, @NonNull ShellExecutor shellExecutor) {
        int flags = this.mAnimationController.getFlags(transitionInfo);
        if (!TransitionAnimationUtil.isTabletDevice() || !shouldSpringRotationAnimation(change, i) || !OplusShellStartingWindowUtils.HIGH_PERFORMANCE_ANIM_LEVEL || SystemProperties.getBoolean("debug.spring.disable", false) || Settings.System.getInt(this.mContext.getContentResolver(), "useTabletNewLayout", 2) == 1) {
            TransitionLog.debug("startRotationSpringAnimation not support");
            return null;
        }
        if ((flags & 8) != 0) {
            TransitionLog.debug("keyguard unlock showing,spring rotation animtion not support");
            return null;
        }
        setHdrCaptureSkipFalse();
        ScreenRotationSpringAnimation screenRotationSpringAnimation = new ScreenRotationSpringAnimation(transactionPool, transaction, change, !TransitionAnimationUtil.needShowBackEffect(this.mContext) ? 0 : i2, transitionInfo, z);
        AdaptiveSmoothShellAnimManager$$ExternalSyntheticLambda0 adaptiveSmoothShellAnimManager$$ExternalSyntheticLambda0 = new AdaptiveSmoothShellAnimManager$$ExternalSyntheticLambda0();
        adaptiveSmoothShellAnimManager$$ExternalSyntheticLambda0.f$0 = this;
        adaptiveSmoothShellAnimManager$$ExternalSyntheticLambda0.f$1 = screenRotationSpringAnimation;
        adaptiveSmoothShellAnimManager$$ExternalSyntheticLambda0.f$2 = transaction2;
        adaptiveSmoothShellAnimManager$$ExternalSyntheticLambda0.f$3 = consumer;
        VarHandle.storeStoreFence();
        WindowAnimation windowAnimationBuildAnimation = screenRotationSpringAnimation.buildAnimation(adaptiveSmoothShellAnimManager$$ExternalSyntheticLambda0, shellExecutor);
        if (windowAnimationBuildAnimation != null) {
            TransitionLog.debug("startRotationSpringAnimation animator");
            return windowAnimationBuildAnimation;
        }
        setHdrCaptureSkipTrue();
        TransitionLog.always("startRotationSpringAnimation finish animator null");
        screenRotationSpringAnimation.kill(transaction2);
        return null;
    }

    public RemoteAnimationTarget takePreReadyTarget(WindowContainerToken windowContainerToken) {
        return this.mPreReadyController.takePreReadyTarget(windowContainerToken);
    }

    public boolean transitionInPreReadyRecents(TransitionInfo transitionInfo, IBinder iBinder) {
        return this.mPreReadyController.transitionInPreReadyRecents(transitionInfo, iBinder);
    }

    public boolean transitionInPreReadyRemote(TransitionInfo transitionInfo) {
        return this.mPreReadyController.transitionInPreReadyRemote(transitionInfo);
    }

    public void updateAlphaIfNeed(@NonNull TransitionInfo transitionInfo, @NonNull TransitionInfo.Change change, SurfaceControl.Transaction transaction) {
        this.mAnimationController.updateAlphaIfNeed(transitionInfo, change, transaction);
    }

    public void updateMergeRemoteTask(TransitionInfo transitionInfo, TransitionInfo transitionInfo2, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, WindowContainerTransaction windowContainerTransaction) {
        this.mContinuousTransitionController.updateMergeRemoteTaskVisible(transitionInfo, transitionInfo2, transaction);
        OplusPanoramaWorkBranchAnimController.getInstance().updateFlexibleTask(transitionInfo2, transaction2, windowContainerTransaction);
    }

    public void updateRemoteTransitionState(IBinder iBinder, int i) {
        this.mContinuousTransitionController.updateRemoteTransitionState(iBinder, i);
    }

    public boolean wmsAbortedTransition(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, ArrayList<Transitions.ActiveTransition> arrayList) {
        int flags = this.mAnimationController.getFlags(transitionInfo);
        if ((flags & 64) == 0) {
            return false;
        }
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                size = -1;
                break;
            }
            if (arrayList.get(size).mToken == iBinder) {
                break;
            }
            size--;
        }
        TransitionLog.always("wmsAbortedTransition #" + transitionInfo.getDebugId() + ", index: " + size + ", size: " + arrayList.size());
        if (size >= 0) {
            arrayList.remove(size);
            OplusPipShellExt oplusPipShellExt = OplusPipShellExt.getInstance();
            oplusPipShellExt.handleExitingPipOnTransitionAbort(transitionInfo);
            if (oplusPipShellExt.mPipTransitionState.isDisplayChangeScheduled() && (transitionInfo.getType() == 6 || TransitionUtil.hasDisplayChange(transitionInfo))) {
                oplusPipShellExt.mPipTransitionState.setIsDisplayChangeScheduled(false);
                SurfaceControl pinnedTaskLeash = oplusPipShellExt.mPipTransitionState.getPinnedTaskLeash();
                if (pinnedTaskLeash != null && pinnedTaskLeash.isValid()) {
                    Rect bounds = oplusPipShellExt.mPipBoundsState.getBounds();
                    oplusPipShellExt.mSurfaceControlTransactionFactory.getTransaction().setMatrix(pinnedTaskLeash, 1.0f, 0.0f, 0.0f, 1.0f).setPosition(pinnedTaskLeash, bounds.left, bounds.top).apply();
                }
                LogUtil.logD("OplusPipShellExt", "onTransitionAbort info=" + transitionInfo);
            }
            if ((flags & 2048) != 0) {
                OplusFlexibleTaskRotationController.getInstance().onTransitionAbort(transitionInfo);
            }
        }
        return true;
    }

    public boolean hookTransitionAnimation(TransitionInfo transitionInfo, @NonNull TransitionInfo.Change change, boolean z) {
        boolean z2;
        if (z && change.getTaskInfo() != null && TransitionAnimationUtil.isTabletDevice() && "com.eg.android.AlipayGphone".equals(OplusEmbedReflectionUtils.getPkgNameFromChange(change))) {
            int i = 0;
            while (true) {
                if (i >= transitionInfo.getChanges().size()) {
                    z2 = false;
                    break;
                }
                TransitionInfo.Change change2 = (TransitionInfo.Change) transitionInfo.getChanges().get(i);
                if (change2.hasFlags(512) && change2.getAnimationOptions() != null && change2.getAnimationOptions().getType() == 1) {
                    z2 = true;
                    break;
                }
                i++;
            }
            if (z && z2 && change.getTaskInfo().getWindowingMode() == 120 && TransitionUtil.isClosingMode(change.getMode())) {
                return true;
            }
        }
        return false;
    }
}
