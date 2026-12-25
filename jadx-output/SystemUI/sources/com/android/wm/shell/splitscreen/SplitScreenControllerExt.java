package com.android.wm.shell.splitscreen;

import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.graphics.Rect;
import android.hardware.HardwareBuffer;
import android.hardware.devicestate.DeviceStateManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.UserHandle;
import android.provider.Settings;
import android.util.Log;
import android.util.Slog;
import android.view.SurfaceControl;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.ClipRectAnimation;
import android.view.animation.PathInterpolator;
import android.view.animation.Transformation;
import android.window.TransitionInfo;
import android.window.WindowContainerTransaction;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0;
import com.android.wm.shell.R;
import com.android.wm.shell.ShellBackgroundThread;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.common.split.SplitLayout;
import com.android.wm.shell.pip.PipSurfaceTransactionHelper;
import com.android.wm.shell.shared.TransactionPool;
import com.android.wm.shell.shared.animation.Interpolators;
import com.android.wm.shell.transition.Transitions;
import com.oplus.OplusTrackManager;
import com.oplus.common.observer.AggregationSettingsObserver;
import com.oplus.settings.OplusSettings;
import com.oplus.settings.OplusSettingsChangeListener;
import com.oplus.splitscreen.DividerUtils;
import com.oplus.splitscreen.OplusAmEncryptionUtils;
import com.oplus.splitscreen.ReflectionHelper;
import com.oplus.splitscreen.SplitScreenAppConfig;
import com.oplus.splitscreen.SplitScreenAppConfig$$ExternalSyntheticLambda0;
import com.oplus.splitscreen.SplitScreenFingerGuideDialog;
import com.oplus.splitscreen.SplitScreenGuideManager;
import com.oplus.splitscreen.SplitScreenStateChangedDispatcher;
import com.oplus.splitscreen.SplitToggleHelper;
import com.oplus.splitscreen.StackDividerService;
import com.oplus.splitscreen.applock.AppLockManager;
import com.oplus.splitscreen.applock.PendingStartInfo;
import com.oplus.splitscreen.observer.AppSwitchObserver;
import com.oplus.splitscreen.observer.DisplayFoldObserver;
import com.oplus.splitscreen.observer.DisplayFoldObserver$$ExternalSyntheticLambda0;
import com.oplus.splitscreen.observer.MultiUserObserver;
import com.oplus.splitscreen.observer.SplitScreenEnterpriseObserver;
import com.oplus.splitscreen.observer.SplitScreenFingersObserver;
import com.oplus.splitscreen.observer.SplitScreenObserver;
import com.oplus.splitscreen.util.LogUtil;
import com.oplus.splitscreen.util.OplusActivityManagerWrapper;
import com.oplus.splitscreen.util.SplitScreenUtils;
import com.oplus.splitscreen.util.SplitTrack;
import com.oplus.splitscreen.util.StackDividerStatisticUtils;
import com.oplus.systemui.navigationbar.gesture.proxy.NavBarSettingsValueProxy;
import com.oplus.util.OplusTrackProxyUtil;
import com.oplusos.appswitch.OplusAppSwitchManagerWrapper;
import java.lang.invoke.VarHandle;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class SplitScreenControllerExt {
    private static final int DEFAULT_SCREENSHOT_ALPHA_DURATION = 100;
    private static final int DEFAULT_SCREENSHOT_RECT_DELAY = 70;
    private static final int DEFAULT_SPLIT_MINI_DURATION = 417;
    private static final String TAG = "SplitScreenControllerExt";
    private int mCornerRadius;
    private SplitScreenController mDivider;
    private ShellExecutor mMainExecutor;
    private StageCoordinator mStageCoordinator;
    private final PipSurfaceTransactionHelper mSurfaceHelper;
    private SyncTransactionQueue mSyncQueue;
    private ShellTaskOrganizer mTaskOrganizer;
    private TransactionPool mTransactionPool;
    private final PathInterpolator mCOUIEaseInterpolator = new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f);
    private final PathInterpolator mCOUIMoveEaseInterpolator = new PathInterpolator(0.3f, 0.0f, 0.1f, 1.0f);
    private final PathInterpolator mCOUIOtherInterpolator = new PathInterpolator(0.3f, 0.0f, 0.18f, 1.0f);
    private final Transformation mTmpTransformation = new Transformation();
    private final SplitSurfaceAnimationHelper mSurfaceAnimationHelper = new SplitSurfaceAnimationHelper();
    private StageCoordinatorExt mStageCoordinatorExt = null;
    public String START_SPLIT_PAIR_IN_MINIMIZED = "startSplitPairInMinimized";
    private ArrayList<Integer> mMaintainLayerStateList = new ArrayList<>();
    private boolean mNeedToRestoreSideStageAlpha = false;
    private final BroadcastReceiver mBroadcastReceiver = new AnonymousClass1();
    private final boolean mEnable = SplitToggleHelper.getInstance().mHasColorSplitFeature;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.splitscreen.SplitScreenControllerExt$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass1 extends BroadcastReceiver {
        public AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onReceive$0(Context context, Intent intent) {
            SplitScreenControllerExt.this.handleLauncherRecommendAppClick(context, intent);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(final Context context, Intent intent) {
            String action = intent.getAction();
            if ("android.intent.action.SCREEN_OFF".equals(action)) {
                new Thread(new Runnable(this) { // from class: com.android.wm.shell.splitscreen.SplitScreenControllerExt.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        ConcurrentHashMap concurrentHashMap;
                        Context context2 = context;
                        Method method = SplitScreenUtils.sSetDarkFilterMethod;
                        if (SplitToggleHelper.getInstance().mHasLargeScreenFeature) {
                            SharedPreferences sharedPreferences = context2.getSharedPreferences("recommendApps_" + ActivityManager.getCurrentUser(), 0);
                            if (sharedPreferences == null || (concurrentHashMap = SplitScreenUtils.mRecommendMap) == null || concurrentHashMap.isEmpty()) {
                                return;
                            }
                            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                            for (String str : concurrentHashMap.keySet()) {
                                HashSet hashSet = new HashSet();
                                List<SplitScreenUtils.Record> list = (List) SplitScreenUtils.mRecommendMap.get(str);
                                if (list == null || list.isEmpty()) {
                                    break;
                                }
                                for (SplitScreenUtils.Record record : list) {
                                    hashSet.add(record.packageName + "|" + record.count + "|" + record.accessTime);
                                    Slog.d("SplitScreenUtils", "save in user " + ActivityManager.getCurrentUser() + " sidepkg = " + str + " record is mainpkg is " + record.packageName + "  count is " + record.count + " accesstime is " + record.accessTime + " to  xml");
                                }
                                editorEdit.putStringSet(str, hashSet);
                            }
                            editorEdit.apply();
                        }
                    }
                }).start();
                return;
            }
            if ("android.intent.action.USER_SWITCHED".equals(action)) {
                SplitScreenUtils.initRecommendAppList(context);
                return;
            }
            if ("launcher_docker_expend_item_click".equals(action)) {
                ShellExecutor shellExecutor = SplitScreenControllerExt.this.mMainExecutor;
                SplitScreenControllerExt$1$$ExternalSyntheticLambda0 splitScreenControllerExt$1$$ExternalSyntheticLambda0 = new SplitScreenControllerExt$1$$ExternalSyntheticLambda0();
                splitScreenControllerExt$1$$ExternalSyntheticLambda0.f$0 = this;
                splitScreenControllerExt$1$$ExternalSyntheticLambda0.f$1 = context;
                splitScreenControllerExt$1$$ExternalSyntheticLambda0.f$2 = intent;
                VarHandle.storeStoreFence();
                shellExecutor.execute(splitScreenControllerExt$1$$ExternalSyntheticLambda0);
            }
        }
    }

    public SplitScreenControllerExt(Context context) {
        this.mSurfaceHelper = new PipSurfaceTransactionHelper(context);
    }

    private void animateTopTaskScreenshot(SurfaceControl surfaceControl, Rect rect, Rect rect2, boolean z, AnimatorListenerAdapter animatorListenerAdapter) {
        if (rect2 == null || rect2.isEmpty()) {
            return;
        }
        Animation animationCreateScreenshotAnimation = createScreenshotAnimation(rect, rect2, z);
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(animationCreateScreenshotAnimation.computeDurationHint());
        valueAnimatorOfFloat.setInterpolator(Interpolators.TOUCH_RESPONSE);
        SplitScreenControllerExt$$ExternalSyntheticLambda1 splitScreenControllerExt$$ExternalSyntheticLambda1 = new SplitScreenControllerExt$$ExternalSyntheticLambda1();
        splitScreenControllerExt$$ExternalSyntheticLambda1.f$0 = this;
        splitScreenControllerExt$$ExternalSyntheticLambda1.f$1 = animationCreateScreenshotAnimation;
        splitScreenControllerExt$$ExternalSyntheticLambda1.f$2 = valueAnimatorOfFloat;
        splitScreenControllerExt$$ExternalSyntheticLambda1.f$3 = surfaceControl;
        splitScreenControllerExt$$ExternalSyntheticLambda1.f$4 = rect2;
        splitScreenControllerExt$$ExternalSyntheticLambda1.f$5 = z;
        splitScreenControllerExt$$ExternalSyntheticLambda1.f$6 = transaction;
        splitScreenControllerExt$$ExternalSyntheticLambda1.f$7 = rect;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(splitScreenControllerExt$$ExternalSyntheticLambda1);
        if (animatorListenerAdapter != null) {
            valueAnimatorOfFloat.addListener(animatorListenerAdapter);
        }
        valueAnimatorOfFloat.start();
    }

    private Animation createScreenshotAnimation(Rect rect, Rect rect2, boolean z) {
        Animation clipRectAnimation = new ClipRectAnimation(rect, rect2);
        clipRectAnimation.setDuration(z ? 417L : 0L);
        clipRectAnimation.setStartOffset(70L);
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(100L);
        alphaAnimation.setStartOffset(487L);
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.addAnimation(clipRectAnimation);
        animationSet.addAnimation(alphaAnimation);
        animationSet.initialize(0, 0, 0, 0);
        return animationSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: enterSplitScreenInner, reason: merged with bridge method [inline-methods] */
    public void lambda$enterSplitScreen$0(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl.Transaction transaction) {
    }

    private boolean isGestureNavMode() {
        int i = Settings.Secure.getInt(this.mDivider.getContext().getContentResolver(), NavBarSettingsValueProxy.KEY_NAV_STATE, 0);
        return i == 2 || i == 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$animateTopTaskScreenshot$1(Animation animation, ValueAnimator valueAnimator, SurfaceControl surfaceControl, Rect rect, boolean z, SurfaceControl.Transaction transaction, Rect rect2, ValueAnimator valueAnimator2) {
        animation.getTransformation(Math.min(valueAnimator.getCurrentPlayTime(), valueAnimator.getDuration()), this.mTmpTransformation);
        if (surfaceControl == null || !surfaceControl.isValid()) {
            return;
        }
        Rect clipRect = this.mTmpTransformation.getClipRect();
        float alpha = this.mTmpTransformation.getAlpha();
        if (Math.abs(rect.bottom - clipRect.bottom) <= 3 && !this.mNeedToRestoreSideStageAlpha) {
            this.mNeedToRestoreSideStageAlpha = true;
        }
        LogUtil.debugD(TAG, "animateTopTaskScreenshot, clipRect=" + clipRect + ", alpha=" + alpha);
        if (z) {
            transaction.setAlpha(surfaceControl, alpha);
            this.mSurfaceHelper.scale(transaction, surfaceControl, rect2, clipRect);
        } else {
            transaction.setAlpha(surfaceControl, 0.0f);
            transaction.setPosition(surfaceControl, clipRect.left, clipRect.top);
        }
        transaction.apply();
    }

    private boolean needBlockStartRecentsTransition() {
        if (!SplitToggleHelper.getInstance().mIsSnappingToDismiss) {
            return false;
        }
        Slog.d(TAG, "It's snappingToDismiss, may need block or cancel startRecentsTransition.");
        return true;
    }

    private SurfaceControl peekHomeSurface() {
        try {
            ShellTaskOrganizer shellTaskOrganizer = this.mTaskOrganizer;
            return shellTaskOrganizer.peekTaskLeash(((ActivityManager.RunningTaskInfo) ((ArrayList) DividerUtils.getHomeAndRecentsTasks(shellTaskOrganizer)).get(0)).taskId);
        } catch (Exception unused) {
            return null;
        }
    }

    private void registerScreenOffandUserSwitchBroadcastReceiver(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.USER_SWITCHED");
        intentFilter.addAction("launcher_docker_expend_item_click");
        context.registerReceiver(this.mBroadcastReceiver, intentFilter, 4);
    }

    public boolean addSplitStatusListener(SplitScreenStateChangedDispatcher.SplitStatusListener splitStatusListener) {
        SplitScreenStateChangedDispatcher.getInstance().addListener(splitStatusListener);
        return true;
    }

    public void breakPairedTaskInRecent(int i, int i2) {
        this.mStageCoordinator.getExtImpl().breakPairedTaskInRecent(i, i2);
    }

    public boolean canDropAtPosition(int i) {
        StageCoordinatorExt stageCoordinatorExt = this.mStageCoordinatorExt;
        if (stageCoordinatorExt != null) {
            return stageCoordinatorExt.canDropAtPosition(i);
        }
        return true;
    }

    public Bundle createExtraBundleForEnterMinizied(int i, Bundle bundle) {
        ActivityManager.RunningTaskInfo runningTaskInfo = getTaskOrganizer().getRunningTaskInfo(i);
        if (runningTaskInfo == null) {
            return bundle;
        }
        PendingStartInfo pendingStartInfo = new PendingStartInfo();
        pendingStartInfo.enterSplitType = 3;
        pendingStartInfo.toType = 0;
        pendingStartInfo.sidePosition = 0;
        pendingStartInfo.mainIntent = runningTaskInfo.baseIntent;
        pendingStartInfo.mainUser = runningTaskInfo.userId;
        pendingStartInfo.mainTaskId = runningTaskInfo.taskId;
        return AppLockManager.createExtraBundle(pendingStartInfo, bundle);
    }

    public boolean disableForceSyncIfNeed(int i, IBinder iBinder, IBinder iBinder2, Transitions.TransitionHandler transitionHandler, Transitions.TransitionHandler transitionHandler2, TransitionInfo transitionInfo, TransitionInfo transitionInfo2) {
        LogUtil.debugD(TAG, "disableForceSyncIfNeed, tolerance=" + i + ", reasonTransition=" + iBinder + ", playingTransition=" + iBinder2 + ", reasonHandler=" + transitionHandler + ", playingHandler=" + transitionHandler2 + "\nreasonInfo=" + transitionInfo + "\nplayingInfo=" + transitionInfo2);
        if (transitionHandler2 != this.mStageCoordinator || i != 120 || transitionInfo2 == null) {
            return false;
        }
        Method method = SplitScreenUtils.sSetDarkFilterMethod;
        for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo2, 1); iM >= 0; iM--) {
            TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo2.getChanges().get(iM);
            if (change.getStartRotation() != change.getEndRotation()) {
                Slog.d(TAG, "disableForceSync");
                return false;
            }
        }
        return false;
    }

    public void enterSplitScreen(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z) {
        if (SplitToggleHelper.getInstance().getPendingEnterSplitTaskId() == runningTaskInfo.taskId) {
            Slog.d(TAG, "runningTaskInfo:" + runningTaskInfo + " already pending enter minimized");
            return;
        }
        SplitToggleHelper.getInstance().setPendingEnterSplitTaskId(runningTaskInfo.taskId);
        SplitToggleHelper.getInstance().setPendingEnterSplitTaskInfo(runningTaskInfo);
        if (z) {
            WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
            Iterator it = DividerUtils.getHomeAndRecentsTasks(this.mTaskOrganizer).iterator();
            while (it.hasNext()) {
                windowContainerTransaction.reorder(((ActivityManager.RunningTaskInfo) it.next()).token, true);
            }
            windowContainerTransaction.reorder(runningTaskInfo.token, true);
            this.mSyncQueue.queue(windowContainerTransaction);
        }
        SplitToggleHelper splitToggleHelper = SplitToggleHelper.getInstance();
        if (splitToggleHelper.getStartType() == 1 && splitToggleHelper.mHasLargeScreenFeature && (!splitToggleHelper.mIsFoldDevice || !DisplayFoldObserver.getInstance().mDisplayFolded)) {
            enterSplitScreenInLargeScreen(runningTaskInfo);
            return;
        }
        SyncTransactionQueue syncTransactionQueue = this.mSyncQueue;
        SplitScreenControllerExt$$ExternalSyntheticLambda0 splitScreenControllerExt$$ExternalSyntheticLambda0 = new SplitScreenControllerExt$$ExternalSyntheticLambda0();
        splitScreenControllerExt$$ExternalSyntheticLambda0.f$0 = this;
        splitScreenControllerExt$$ExternalSyntheticLambda0.f$1 = runningTaskInfo;
        VarHandle.storeStoreFence();
        syncTransactionQueue.runInSync(splitScreenControllerExt$$ExternalSyntheticLambda0);
    }

    public void enterSplitScreenInLargeScreen(ActivityManager.RunningTaskInfo runningTaskInfo) {
    }

    public void exitFlexibleEmbeddedTask(String str) {
        ActivityManager.RunningTaskInfo smartBackendTask = OplusActivityManagerWrapper.getInstance().getSmartBackendTask();
        if (smartBackendTask != null) {
            ReflectionHelper.FlexibleWindowManager_exitFlexibleEmbeddedTask(smartBackendTask.taskId);
            LogUtil.debugD(TAG, "sidebar exit smartBackend taskid = " + smartBackendTask.taskId + ",splitPkg=" + str);
        }
    }

    public void exitSplitScreen(StageCoordinator stageCoordinator, boolean z, boolean z2) {
    }

    public void exitSplitScreenAndGoHome(StageCoordinator stageCoordinator) {
    }

    public void exitSplitScreenByType(int i, int i2) {
        this.mStageCoordinator.getExtImpl().exitSplitScreenByType(i, i2);
    }

    public HashMap getSplitAppName() {
        StageCoordinatorExt stageCoordinatorExt = this.mStageCoordinatorExt;
        if (stageCoordinatorExt != null) {
            return stageCoordinatorExt.getSplitAppName();
        }
        return null;
    }

    public SplitLayout getSplitLayout() {
        StageCoordinatorExt stageCoordinatorExt = this.mStageCoordinatorExt;
        if (stageCoordinatorExt != null) {
            return stageCoordinatorExt.getSplitLayout();
        }
        return null;
    }

    public int getSplitRatio() {
        StageCoordinatorExt stageCoordinatorExt = this.mStageCoordinatorExt;
        if (stageCoordinatorExt == null) {
            return 0;
        }
        return stageCoordinatorExt.getSplitRatio();
    }

    public ActivityManager.RunningTaskInfo getTargetPosTask(boolean z) {
        StageCoordinatorExt stageCoordinatorExt = this.mStageCoordinatorExt;
        if (stageCoordinatorExt != null) {
            return stageCoordinatorExt.getTargetPosTask(z);
        }
        return null;
    }

    public ShellTaskOrganizer getTaskOrganizer() {
        return this.mTaskOrganizer;
    }

    public SurfaceControl getZoomTaskSurface() {
        StageCoordinatorExt stageCoordinatorExt = this.mStageCoordinatorExt;
        if (stageCoordinatorExt != null) {
            return stageCoordinatorExt.getZoomTaskSurface();
        }
        return null;
    }

    public void handleLauncherRecommendAppClick(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        String stringExtra = intent.getStringExtra("click_pkg");
        StageCoordinatorExt stageCoordinatorExt = this.mStageCoordinatorExt;
        String stagePackageName = stageCoordinatorExt != null ? stageCoordinatorExt.getStagePackageName(true) : null;
        StageCoordinatorExt stageCoordinatorExt2 = this.mStageCoordinatorExt;
        String stagePackageName2 = stageCoordinatorExt2 != null ? stageCoordinatorExt2.getStagePackageName(false) : null;
        String str = (stagePackageName != null && (stagePackageName2 == null || !stagePackageName.equals(stringExtra))) ? stagePackageName : stagePackageName2;
        String str2 = TAG;
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("handleLauncherRecommendAppClick pkg=", stringExtra, ",miniPkg=", str, ",mainStagePkg=");
        sbM.append(stagePackageName);
        sbM.append(",sideStagePkg=");
        sbM.append(stagePackageName2);
        LogUtil.debugD(str2, sbM.toString());
        Context context2 = this.mDivider.getContext();
        StackDividerStatisticUtils.SplitScreenMenuOperationInfo splitScreenMenuOperationInfo = StackDividerStatisticUtils.sSplitScreenMenuOperationInfo;
        HashMap map = new HashMap();
        map.put("pkg", OplusAmEncryptionUtils.getPackageNameHash(stringExtra));
        map.put("next_pkg", OplusAmEncryptionUtils.getPackageNameHash(str));
        LogUtil.debugD("SplitScreeenStaticsUtils", "onSplitScreenRecommend(), eventID:split_screen_recommend,logMap" + map);
        try {
            OplusTrackProxyUtil.onCommonSplitScreen(context2, "split_screen_recommend", map);
        } catch (NoSuchMethodError unused) {
            Log.e("StackDividerStatisticUtils", "onSplitScreenRecommend no method onCommon!!");
        }
    }

    public boolean hasChildTask(boolean z) {
        StageCoordinatorExt stageCoordinatorExt = this.mStageCoordinatorExt;
        if (stageCoordinatorExt != null) {
            return stageCoordinatorExt.hasChildTask(z);
        }
        return false;
    }

    public void hideImeDimLayerWhenRemoveImeSurface() {
        StageCoordinatorExt stageCoordinatorExt = this.mStageCoordinatorExt;
        if (stageCoordinatorExt != null) {
            stageCoordinatorExt.hideImeDimLayerWhenRemoveImeSurface();
        }
    }

    public int hookStartRecentsTransition() {
        boolean zNeedBlockStartRecentsTransition = needBlockStartRecentsTransition();
        boolean zIsGestureNavMode = isGestureNavMode();
        if (zNeedBlockStartRecentsTransition && !zIsGestureNavMode) {
            Slog.d(TAG, "Need cancel recents transition.");
            return 2;
        }
        if (!zNeedBlockStartRecentsTransition) {
            return 0;
        }
        Slog.d(TAG, "Need block recents transition.");
        return 1;
    }

    public void init(StageCoordinatorExt stageCoordinatorExt) {
        this.mStageCoordinatorExt = stageCoordinatorExt;
    }

    public boolean isKeyguardShowing() {
        return false;
    }

    public boolean isLandscape() {
        StageCoordinatorExt stageCoordinatorExt = this.mStageCoordinatorExt;
        if (stageCoordinatorExt != null) {
            return stageCoordinatorExt.isLandscape();
        }
        return false;
    }

    public boolean isMaintainLayerTask(int i) {
        return this.mMaintainLayerStateList.contains(Integer.valueOf(i));
    }

    public boolean isNeedToRestoreSideStageAlpha() {
        return this.mNeedToRestoreSideStageAlpha;
    }

    public boolean isSplitDecorManagerIdle(boolean z) {
        StageCoordinatorExt stageCoordinatorExt = this.mStageCoordinatorExt;
        if (stageCoordinatorExt != null) {
            return stageCoordinatorExt.isSplitDecorManagerIdle(z);
        }
        return true;
    }

    public void matainSplitState(boolean z) {
        this.mStageCoordinatorExt.setAnimationState(z);
    }

    public void moveTaskToSplitStage(StageCoordinator stageCoordinator, ShellTaskOrganizer shellTaskOrganizer, int i, boolean z, SyncTransactionQueue.TransactionRunnable transactionRunnable) {
    }

    public void moveTasksToSplitStages(StageCoordinator stageCoordinator, ShellTaskOrganizer shellTaskOrganizer, int i, int i2, int i3, int i4, SyncTransactionQueue.TransactionRunnable transactionRunnable) {
    }

    public void moveToSplitScreen(ActivityManager.RunningTaskInfo runningTaskInfo, HardwareBuffer hardwareBuffer, int i, boolean z, int i2, PendingIntent pendingIntent, Intent intent, Bundle bundle, int i3) {
        int i4 = i3;
        if (i4 != 0 && i4 != 1) {
            i4 = 0;
        }
        this.mStageCoordinator.getExtImpl().startIntentAndTaskWithSlideAnim(runningTaskInfo, hardwareBuffer, i, z, i2, pendingIntent, (pendingIntent == null || intent != null) ? intent : new Intent(), bundle, i4);
    }

    public void onDividerStartDrag() {
        StageCoordinatorExt stageCoordinatorExt = this.mStageCoordinatorExt;
        if (stageCoordinatorExt != null) {
            stageCoordinatorExt.onDividerStartDrag();
        }
    }

    public void onOrganizerRegistered(Context context, SplitScreenController splitScreenController, StageCoordinator stageCoordinator, ShellTaskOrganizer shellTaskOrganizer, SyncTransactionQueue syncTransactionQueue, TransactionPool transactionPool, ShellExecutor shellExecutor, Handler handler) {
        SplitToggleHelper splitToggleHelper = SplitToggleHelper.getInstance();
        if (!splitToggleHelper.mInit) {
            splitToggleHelper.mInit = true;
            splitToggleHelper.mDivider = splitScreenController;
            splitToggleHelper.mMainExecutor = splitScreenController.getRemoteCallExecutor();
            SplitScreenObserver splitScreenObserver = SplitScreenObserver.getInstance();
            Context context2 = splitToggleHelper.mContext;
            splitScreenObserver.getClass();
            SplitScreenObserver.checkValidity(context2);
            context2.getContentResolver().registerContentObserver(Settings.Secure.getUriFor("allow_resizeable_screen"), false, splitScreenObserver, -1);
            LogUtil.debugD("SplitScreenObserver", "split screen observer registered");
            splitScreenObserver.updateSplitScreenValue();
            SplitScreenFingersObserver splitScreenFingersObserver = SplitScreenFingersObserver.getInstance();
            Context context3 = splitToggleHelper.mContext;
            splitScreenFingersObserver.getClass();
            SplitScreenFingersObserver.checkValidity(context3);
            context3.getContentResolver().registerContentObserver(Settings.Secure.getUriFor("double_finger_split_screen_enable"), false, splitScreenFingersObserver, -1);
            LogUtil.debugD("SplitScreenObserver", "split screen fingers observer registered");
            splitScreenFingersObserver.updateSplitScreenFingersValue();
            MultiUserObserver multiUserObserver = MultiUserObserver.getInstance();
            Context context4 = splitToggleHelper.mContext;
            multiUserObserver.getClass();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.USER_SWITCHED");
            context4.registerReceiverAsUser(multiUserObserver, UserHandle.ALL, intentFilter, null, null);
            LogUtil.debugD("MultiUserObserver", "multi user observer registered");
            SplitScreenEnterpriseObserver splitScreenEnterpriseObserver = SplitScreenEnterpriseObserver.getInstance();
            Context context5 = splitToggleHelper.mContext;
            splitScreenEnterpriseObserver.getClass();
            IntentFilter intentFilter2 = new IntentFilter();
            intentFilter2.addAction("enterprise.intent.action.DISABLE_SPLITSCREEN");
            context5.registerReceiver(splitScreenEnterpriseObserver, intentFilter2, 4);
            LogUtil.debugD("SplitScreenEnterpriseObserver", "split screen enterprise observer registered");
            SplitScreenGuideManager splitScreenGuideManager = SplitScreenGuideManager.getInstance();
            SplitScreenController splitScreenController2 = splitToggleHelper.mDivider;
            splitScreenGuideManager.getClass();
            Context applicationContext = splitScreenController2.getContext().getApplicationContext();
            splitScreenGuideManager.mUiContext = applicationContext;
            splitScreenGuideManager.mMainExecutor = applicationContext.getMainExecutor();
            Context context6 = splitScreenGuideManager.mUiContext;
            SplitScreenFingerGuideDialog splitScreenFingerGuideDialog = new SplitScreenFingerGuideDialog();
            splitScreenFingerGuideDialog.mBottomSheetDialog = null;
            splitScreenFingerGuideDialog.mContext = context6;
            splitScreenFingerGuideDialog.mSplitScreenGuideManager = splitScreenGuideManager;
            splitScreenGuideManager.mFingerGuideDialog = splitScreenFingerGuideDialog;
            Context context7 = splitToggleHelper.mContext;
            AppSwitchObserver appSwitchObserver = AppSwitchObserver.LazyHolder.INSTANCE;
            if (appSwitchObserver.mContext == null) {
                appSwitchObserver.mContext = context7;
                appSwitchObserver.mMainExecutor = context7.getMainExecutor();
            }
            OplusAppSwitchManagerWrapper.getInstance().addObserver(appSwitchObserver.mContext, appSwitchObserver);
            SplitScreenAppConfig splitScreenAppConfig = SplitScreenAppConfig.getInstance();
            Context context8 = splitToggleHelper.mContext;
            if (!splitScreenAppConfig.mInit) {
                splitScreenAppConfig.mInit = true;
                splitScreenAppConfig.mContext = context8;
                OplusSettings.registerChangeListener(splitScreenAppConfig.mContext, "config/sys_wms_split_app.xml", 0, new OplusSettingsChangeListener() { // from class: com.oplus.splitscreen.SplitScreenAppConfig.1
                    public AnonymousClass1() {
                    }

                    public final void onSettingsChange(boolean z, String str, int i) {
                        SplitScreenAppConfig splitScreenAppConfig2 = SplitScreenAppConfig.this;
                        ShellExecutor executor = ShellBackgroundThread.getExecutor();
                        if (executor != null) {
                            SplitScreenAppConfig$$ExternalSyntheticLambda0 splitScreenAppConfig$$ExternalSyntheticLambda0 = new SplitScreenAppConfig$$ExternalSyntheticLambda0();
                            splitScreenAppConfig$$ExternalSyntheticLambda0.f$0 = splitScreenAppConfig2;
                            VarHandle.storeStoreFence();
                            executor.execute(splitScreenAppConfig$$ExternalSyntheticLambda0);
                        }
                    }
                });
                ShellExecutor executor = ShellBackgroundThread.getExecutor();
                if (executor != null) {
                    SplitScreenAppConfig$$ExternalSyntheticLambda0 splitScreenAppConfig$$ExternalSyntheticLambda0 = new SplitScreenAppConfig$$ExternalSyntheticLambda0();
                    splitScreenAppConfig$$ExternalSyntheticLambda0.f$0 = splitScreenAppConfig;
                    VarHandle.storeStoreFence();
                    executor.execute(splitScreenAppConfig$$ExternalSyntheticLambda0);
                }
            }
            splitToggleHelper.getProcessInfo();
            Context context9 = splitToggleHelper.mContext;
            HandlerThread handlerThread = new HandlerThread("StackDividerStatisticUtils");
            handlerThread.start();
            OplusTrackManager oplusTrackManager = OplusTrackManager.getInstance(context9, new Handler(handlerThread.getLooper()));
            SplitTrack splitTrack = new SplitTrack();
            splitTrack.mMaps = new ConcurrentHashMap();
            StackDividerStatisticUtils.sSplitTrack = splitTrack;
            StackDividerStatisticUtils.updateSplitSwitchStatus();
            oplusTrackManager.addTrackListener(StackDividerStatisticUtils.sSplitTrack);
            AggregationSettingsObserver.getInstance().observe(splitToggleHelper.mContext);
            LogUtil.debugD("SplitToggleHelper", "SplitToggleHelper is ready");
        }
        DisplayFoldObserver displayFoldObserver = DisplayFoldObserver.getInstance();
        displayFoldObserver.getClass();
        if (SplitToggleHelper.getInstance().mIsFoldDevice) {
            DeviceStateManager deviceStateManager = (DeviceStateManager) context.getSystemService(DeviceStateManager.class);
            DisplayFoldObserver$$ExternalSyntheticLambda0 displayFoldObserver$$ExternalSyntheticLambda0 = new DisplayFoldObserver$$ExternalSyntheticLambda0();
            displayFoldObserver$$ExternalSyntheticLambda0.f$0 = displayFoldObserver;
            VarHandle.storeStoreFence();
            DisplayFoldObserver.FoldStateListener foldStateListener = new DisplayFoldObserver.FoldStateListener();
            foldStateListener.mFoldedDeviceStates = new int[]{0, 1, 100};
            foldStateListener.mDelegate = displayFoldObserver$$ExternalSyntheticLambda0;
            VarHandle.storeStoreFence();
            deviceStateManager.registerCallback(shellExecutor, foldStateListener);
        } else {
            Log.d("DisplayFoldObserver", "No need registerDisplayFoldListener on non-fold device");
        }
        StackDividerService.getInstance().registerStackDivider(context, handler);
        this.mDivider = splitScreenController;
        this.mTaskOrganizer = shellTaskOrganizer;
        this.mSyncQueue = syncTransactionQueue;
        this.mStageCoordinator = stageCoordinator;
        this.mTransactionPool = transactionPool;
        this.mMainExecutor = shellExecutor;
        this.mCornerRadius = context.getResources().getDimensionPixelSize(R.dimen.split_rounded_corner_size);
        if (SplitToggleHelper.getInstance().mHasLargeScreenFeature) {
            registerScreenOffandUserSwitchBroadcastReceiver(context);
            SplitScreenUtils.initRecommendAppList(context);
        }
    }

    public void onStartTaskToSplit() {
        StageCoordinatorExt stageCoordinatorExt = this.mStageCoordinatorExt;
        if (stageCoordinatorExt != null) {
            stageCoordinatorExt.onStartTaskToSplit();
        }
    }

    public void prepareEnterMinimize(boolean z) {
        StageCoordinatorExt stageCoordinatorExt = this.mStageCoordinatorExt;
        if (stageCoordinatorExt == null || !z) {
            return;
        }
        stageCoordinatorExt.setNeedEnterMinimizedSplit();
    }

    public boolean prepareEnterNormal(boolean z) {
        return false;
    }

    public boolean removeSplitStatusListener(SplitScreenStateChangedDispatcher.SplitStatusListener splitStatusListener) {
        SplitScreenStateChangedDispatcher splitScreenStateChangedDispatcher = SplitScreenStateChangedDispatcher.getInstance();
        synchronized (splitScreenStateChangedDispatcher.mListenersLock) {
            splitScreenStateChangedDispatcher.mListeners.remove(splitStatusListener);
        }
        return true;
    }

    public void setDividerShow(StageCoordinator stageCoordinator, boolean z) {
    }

    public void setDropAnimalStatus(boolean z) {
        StageCoordinatorExt stageCoordinatorExt = this.mStageCoordinatorExt;
        if (stageCoordinatorExt != null) {
            stageCoordinatorExt.setDropAnimalStatus(z);
        }
    }

    public void setMaintainLayerTask(int i, boolean z) {
        ArrayList<Integer> arrayList = this.mMaintainLayerStateList;
        if (z) {
            if (arrayList.contains(Integer.valueOf(i))) {
                return;
            }
            this.mMaintainLayerStateList.add(Integer.valueOf(i));
        } else if (arrayList.contains(Integer.valueOf(i))) {
            this.mMaintainLayerStateList.remove(Integer.valueOf(i));
        }
    }

    public boolean startIntentInMinimize(PendingIntent pendingIntent, Intent intent, int i, Bundle bundle) {
        return this.mStageCoordinatorExt.startIntentInMinimize(pendingIntent, intent, i, bundle);
    }

    public boolean startIntentToFullScreen(PendingIntent pendingIntent, Intent intent, Bundle bundle, ActivityManager.RunningTaskInfo runningTaskInfo) {
        return this.mStageCoordinator.getExtImpl().startIntentToFullScreen(pendingIntent, intent, bundle, runningTaskInfo);
    }

    public void startPairIntent(Intent intent, Intent intent2, int i, int i2, int i3, Bundle bundle) {
        this.mStageCoordinator.getExtImpl().startPairIntent(intent, intent2, i, i2, i3, bundle);
    }

    public void updateMinimizedVisibleSize() {
        StageCoordinatorExt stageCoordinatorExt = this.mStageCoordinatorExt;
        if (stageCoordinatorExt != null) {
            stageCoordinatorExt.updateMinimizedVisibleSize();
        }
    }

    public boolean moveToSplitScreen(int i, PendingIntent pendingIntent, Intent intent, Bundle bundle, int i2) {
        return this.mStageCoordinator.getExtImpl().moveToSplitScreen(i, pendingIntent, intent, bundle, i2);
    }
}
