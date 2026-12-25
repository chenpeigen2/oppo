package com.android.wm.shell.splitscreen;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.util.Log;
import android.view.SurfaceControl;
import android.widget.Toast;
import android.window.ScreenCaptureInternal;
import com.android.wm.shell.R;
import com.android.wm.shell.ShellAnimThread;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.common.split.SplitLayout;
import com.android.wm.shell.shared.TransactionPool;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.splitscreen.SplitScreen;
import com.android.wm.shell.splitscreen.animation.AnimationRunner;
import com.android.wm.shell.splitscreen.animation.ChangeAnimationSpec;
import com.android.wm.shell.splitscreen.animation.SurfaceAnimator;
import com.oplus.splitscreen.DividerRotationTips;
import com.oplus.splitscreen.DividerRotationTips$$ExternalSyntheticLambda0;
import com.oplus.splitscreen.OplusAmEncryptionUtils;
import com.oplus.splitscreen.SplitScreenAppConfig;
import com.oplus.splitscreen.util.LogUtil;
import com.oplus.splitscreen.util.StackDividerSharedPreferenceHelper;
import com.oplus.splitscreen.util.StackDividerStatisticUtils;
import com.oplus.util.OplusTrackProxyUtil;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.function.Supplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class DividerOrientationController {
    private static final String TAG = "DividerOrientationController";
    private final Context mContext;
    private DividerRotationTips mDividerRotationTips;
    private final ShellExecutor mMainExecutor;
    private final StageTaskListener mMainStage;
    private final StageTaskListener mSideStage;
    private final Supplier<SplitLayout> mSplitLayoutSupplier;
    private final StageCoordinator mStageCoordinator;
    private final SyncTransactionQueue mSyncQueue;
    private final TransactionPool mTransactionPool;

    public DividerOrientationController(Context context, StageCoordinator stageCoordinator, StageTaskListener stageTaskListener, StageTaskListener stageTaskListener2, ShellExecutor shellExecutor, Supplier<SplitLayout> supplier, SyncTransactionQueue syncTransactionQueue, TransactionPool transactionPool) {
        this.mContext = context;
        this.mStageCoordinator = stageCoordinator;
        this.mMainStage = stageTaskListener;
        this.mSideStage = stageTaskListener2;
        this.mMainExecutor = shellExecutor;
        this.mSplitLayoutSupplier = supplier;
        this.mSyncQueue = syncTransactionQueue;
        this.mTransactionPool = transactionPool;
    }

    private ComponentName getTopActivity(ActivityManager.RunningTaskInfo runningTaskInfo) {
        ComponentName componentName;
        if (runningTaskInfo == null || (componentName = runningTaskInfo.topActivity) == null) {
            return null;
        }
        return "com.android.permissioncontroller".equals(componentName.getPackageName()) ? runningTaskInfo.baseActivity : componentName;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onStageTopActivityChanged$0() {
        toggleDividerOrientation();
        Toast.makeText(this.mContext, R.string.oplus_split_screen_vertical_orientation_unsupport, 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onStageTopActivityChanged$1(boolean z) {
        if (!DividerOrientation.isHorizontalDivision(this.mContext)) {
            setDividerRotationTipsVisible(z);
            return;
        }
        if (!DividerOrientation.isForceDivision() || z) {
            return;
        }
        ShellExecutor shellExecutor = this.mMainExecutor;
        DividerOrientationController$$ExternalSyntheticLambda0 dividerOrientationController$$ExternalSyntheticLambda0 = new DividerOrientationController$$ExternalSyntheticLambda0(0);
        dividerOrientationController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        shellExecutor.executeDelayed(dividerOrientationController$$ExternalSyntheticLambda0, 250L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$toggleDividerOrientation$2() {
        toggleDividerOrientation(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$toggleDividerOrientation$3(final StageCoordinatorExt stageCoordinatorExt, StageTaskAnimatable stageTaskAnimatable, StageTaskAnimatable stageTaskAnimatable2, AnimationRunner animationRunner, final Runnable runnable, SurfaceControl.Transaction transaction) {
        stageCoordinatorExt.continueUpdateSurfaceBounds();
        this.mStageCoordinator.updateSurfaceBounds(null, transaction, false);
        stageTaskAnimatable.resetSurfacePositionForAnimationLeash(transaction);
        stageTaskAnimatable2.resetSurfacePositionForAnimationLeash(transaction);
        stageCoordinatorExt.deferUpdateSurfaceBounds();
        animationRunner.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.splitscreen.DividerOrientationController.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                stageCoordinatorExt.continueUpdateSurfaceBounds();
                SurfaceControl.Transaction transactionAcquire = DividerOrientationController.this.mTransactionPool.acquire();
                DividerOrientationController.this.mStageCoordinator.updateSurfaceBounds(null, transactionAcquire, false);
                transactionAcquire.apply();
                DividerOrientationController.this.mTransactionPool.release(transactionAcquire);
                if (runnable != null) {
                    DividerOrientationController.this.mMainExecutor.execute(runnable);
                }
                stageCoordinatorExt.showTips();
            }
        });
        animationRunner.start();
    }

    private void onStageTopActivityChanged(boolean z, ComponentName componentName, ComponentName componentName2) {
        ComponentName topActivity = getTopActivity((z ? this.mSideStage : this.mMainStage).mRootTaskInfo);
        boolean zSupportLandscapeOrientation = supportLandscapeOrientation(topActivity);
        boolean z2 = false;
        boolean z3 = zSupportLandscapeOrientation && supportLandscapeOrientation(componentName);
        boolean z4 = zSupportLandscapeOrientation && supportLandscapeOrientation(componentName2);
        if (topActivity != null && componentName == null && componentName2 != null && !z4) {
            z2 = true;
        }
        if (z3 != z4 || z2) {
            ShellExecutor shellExecutor = this.mMainExecutor;
            DividerOrientationController$$ExternalSyntheticLambda1 dividerOrientationController$$ExternalSyntheticLambda1 = new DividerOrientationController$$ExternalSyntheticLambda1();
            dividerOrientationController$$ExternalSyntheticLambda1.f$0 = this;
            dividerOrientationController$$ExternalSyntheticLambda1.f$1 = z4;
            VarHandle.storeStoreFence();
            shellExecutor.executeDelayed(dividerOrientationController$$ExternalSyntheticLambda1, 1L);
        }
    }

    private void setDividerRotationTipsVisible(boolean z) {
        DividerRotationTips dividerRotationTips = this.mDividerRotationTips;
        if (!z) {
            if (dividerRotationTips != null) {
                dividerRotationTips.hide();
                return;
            }
            return;
        }
        if (dividerRotationTips == null) {
            this.mDividerRotationTips = new DividerRotationTips(this.mContext);
            this.mStageCoordinator.registerSplitScreenListener(new SplitScreen.SplitScreenListener() { // from class: com.android.wm.shell.splitscreen.DividerOrientationController.1
                @Override // com.android.wm.shell.splitscreen.SplitScreen.SplitScreenListener
                public void onSplitVisibilityChanged(boolean z2) {
                    if (z2 || DividerOrientationController.this.mDividerRotationTips == null) {
                        return;
                    }
                    DividerOrientationController.this.mDividerRotationTips.hide();
                }
            });
        }
        SplitLayout splitLayout = this.mSplitLayoutSupplier.get();
        if (splitLayout != null) {
            DividerRotationTips dividerRotationTips2 = this.mDividerRotationTips;
            Rect dividerBounds = splitLayout.getDividerBounds();
            SurfaceControl dividerLeash = splitLayout.getDividerLeash();
            if (StackDividerSharedPreferenceHelper.getInstance(dividerRotationTips2.mContext).mSharedPreference.getInt("has_seen_split_screen_rotate_tips_count", 0) < 3) {
                Handler handler = dividerRotationTips2.mMainHandler;
                DividerRotationTips$$ExternalSyntheticLambda0 dividerRotationTips$$ExternalSyntheticLambda0 = new DividerRotationTips$$ExternalSyntheticLambda0();
                dividerRotationTips$$ExternalSyntheticLambda0.f$0 = dividerRotationTips2;
                dividerRotationTips$$ExternalSyntheticLambda0.f$1 = dividerBounds;
                dividerRotationTips$$ExternalSyntheticLambda0.f$2 = dividerLeash;
                VarHandle.storeStoreFence();
                handler.post(dividerRotationTips$$ExternalSyntheticLambda0);
            }
        }
    }

    private boolean supportLandscapeOrientation(ComponentName componentName) {
        boolean zContainsKey;
        if (componentName == null) {
            return false;
        }
        SplitScreenAppConfig splitScreenAppConfig = SplitScreenAppConfig.getInstance();
        splitScreenAppConfig.getClass();
        String packageName = componentName.getPackageName();
        String strFlattenToShortString = componentName.flattenToShortString();
        synchronized (splitScreenAppConfig.mLock) {
            try {
                zContainsKey = ((SplitScreenAppConfig.VerticalSplitItem) splitScreenAppConfig.mMap.get(SplitScreenAppConfig.Item.getTag("vSplit", strFlattenToShortString))) != null ? !r5.mDisable : splitScreenAppConfig.mMap.containsKey(SplitScreenAppConfig.Item.getTag("vSplit", packageName));
            } finally {
            }
        }
        return zContainsKey;
    }

    public boolean canToggleDividerOrientation() {
        return supportLandscapeOrientation(this.mMainStage.mRootTaskInfo) && supportLandscapeOrientation(this.mSideStage.mRootTaskInfo);
    }

    public void onDividerClicked() {
        DividerRotationTips dividerRotationTips = this.mDividerRotationTips;
        if (dividerRotationTips != null) {
            dividerRotationTips.setHasSeenTipsIfNeed();
            dividerRotationTips.hide();
        }
    }

    public void onEnterForceVerticalSplit(String str) {
        Context context = this.mContext;
        String str2 = this.mSideStage.mRootTaskInfo.topActivityInfo.packageName;
        String str3 = this.mMainStage.mRootTaskInfo.topActivityInfo.packageName;
        StackDividerStatisticUtils.SplitScreenMenuOperationInfo splitScreenMenuOperationInfo = StackDividerStatisticUtils.sSplitScreenMenuOperationInfo;
        HashMap map = new HashMap();
        map.put("method", str);
        map.put("pkg", OplusAmEncryptionUtils.getPackageNameHash(str2));
        map.put("next_pkg", OplusAmEncryptionUtils.getPackageNameHash(str3));
        LogUtil.debugD("SplitScreeenStaticsUtils", "onEnterForceVerticalSplit(), eventID:enter_vertical_split_screen,pkg1=" + str2 + ",pkg2=" + str3);
        try {
            OplusTrackProxyUtil.onCommonSplitScreen(context, "enter_vertical_split_screen", map);
        } catch (NoSuchMethodError unused) {
            Log.e("StackDividerStatisticUtils", "onEnterForceVerticalSplit no method onCommon!!");
        }
    }

    public void onStageTaskInfoChanged(boolean z, ActivityManager.RunningTaskInfo runningTaskInfo, ActivityManager.RunningTaskInfo runningTaskInfo2) {
        if (this.mMainStage.isActive() && supportToggleDividerOrientation()) {
            ComponentName topActivity = getTopActivity(runningTaskInfo);
            ComponentName topActivity2 = getTopActivity(runningTaskInfo2);
            LogUtil.debugD(TAG, "onStageTaskInfoChanged, oldValue=" + topActivity + ",newValue=" + topActivity2);
            if (topActivity == null && topActivity2 == null) {
                return;
            }
            if (topActivity == null || !topActivity.equals(topActivity2)) {
                onStageTopActivityChanged(z, topActivity, topActivity2);
            }
        }
    }

    public void setResizingSplits(boolean z) {
        if (supportToggleDividerOrientation() && z) {
            setDividerRotationTipsVisible(false);
        }
    }

    public boolean supportToggleDividerOrientation() {
        return DividerOrientation.isForceDivision() && DividerOrientation.sEnableForceHorizontalDivision;
    }

    @ShellMainThread
    public void toggleDividerOrientation(Runnable runnable) {
        SplitLayout splitLayout = this.mSplitLayoutSupplier.get();
        if (splitLayout == null || !this.mMainStage.isActive()) {
            return;
        }
        DividerOrientation.toggleDividerOrientation();
        StageCoordinatorExt extImpl = this.mStageCoordinator.getExtImpl();
        Rect mainStageBounds = extImpl.getMainStageBounds();
        Rect sideStageBounds = extImpl.getSideStageBounds();
        Rect rect = new Rect();
        rect.set(mainStageBounds);
        rect.offsetTo(0, 0);
        ScreenCaptureInternal.ScreenshotHardwareBuffer screenshotHardwareBufferCaptureLayers = ScreenCaptureInternal.captureLayers(new ScreenCaptureInternal.LayerCaptureArgs.Builder(this.mMainStage.mRootLeash).setSourceCrop(rect).setSecureContentPolicy(1).setProtectedContentPolicy(1).build());
        rect.set(sideStageBounds);
        rect.offsetTo(0, 0);
        ScreenCaptureInternal.ScreenshotHardwareBuffer screenshotHardwareBufferCaptureLayers2 = ScreenCaptureInternal.captureLayers(new ScreenCaptureInternal.LayerCaptureArgs.Builder(this.mSideStage.mRootLeash).setSourceCrop(rect).setSecureContentPolicy(1).setProtectedContentPolicy(1).build());
        extImpl.deferUpdateSurfaceBounds();
        splitLayout.resetDividerPosition();
        SurfaceControl.Transaction transactionAcquire = this.mTransactionPool.acquire();
        splitLayout.update(transactionAcquire, false);
        Rect mainStageBounds2 = extImpl.getMainStageBounds();
        Rect sideStageBounds2 = extImpl.getSideStageBounds();
        AnimationRunner animationRunner = new AnimationRunner(this.mMainExecutor, ShellAnimThread.getExecutor());
        StageTaskAnimatable stageTaskAnimatable = new StageTaskAnimatable(this.mSideStage, false, this.mStageCoordinator);
        StageTaskAnimatable stageTaskAnimatable2 = new StageTaskAnimatable(this.mMainStage, true, this.mStageCoordinator);
        SurfaceAnimator surfaceAnimator = new SurfaceAnimator(stageTaskAnimatable);
        Rect rootBounds = extImpl.getRootBounds();
        surfaceAnimator.startAnimation(transactionAcquire, screenshotHardwareBufferCaptureLayers2, new ChangeAnimationSpec(sideStageBounds, sideStageBounds2, rootBounds, false), new ChangeAnimationSpec(sideStageBounds, sideStageBounds2, rootBounds, true), animationRunner);
        new SurfaceAnimator(stageTaskAnimatable2).startAnimation(transactionAcquire, screenshotHardwareBufferCaptureLayers, new ChangeAnimationSpec(mainStageBounds, mainStageBounds2, rootBounds, false), new ChangeAnimationSpec(mainStageBounds, mainStageBounds2, rootBounds, true), animationRunner);
        transactionAcquire.apply();
        this.mTransactionPool.release(transactionAcquire);
        this.mStageCoordinator.onLayoutSizeChanged(splitLayout);
        SyncTransactionQueue syncTransactionQueue = this.mSyncQueue;
        DividerOrientationController$$ExternalSyntheticLambda2 dividerOrientationController$$ExternalSyntheticLambda2 = new DividerOrientationController$$ExternalSyntheticLambda2();
        dividerOrientationController$$ExternalSyntheticLambda2.f$0 = this;
        dividerOrientationController$$ExternalSyntheticLambda2.f$1 = extImpl;
        dividerOrientationController$$ExternalSyntheticLambda2.f$2 = stageTaskAnimatable;
        dividerOrientationController$$ExternalSyntheticLambda2.f$3 = stageTaskAnimatable2;
        dividerOrientationController$$ExternalSyntheticLambda2.f$4 = animationRunner;
        dividerOrientationController$$ExternalSyntheticLambda2.f$5 = runnable;
        VarHandle.storeStoreFence();
        syncTransactionQueue.runInSync(dividerOrientationController$$ExternalSyntheticLambda2);
    }

    private boolean supportLandscapeOrientation(ActivityManager.RunningTaskInfo runningTaskInfo) {
        return supportLandscapeOrientation(getTopActivity(runningTaskInfo));
    }

    public void toggleDividerOrientation() {
        this.mStageCoordinator.getExtImpl().hideTipsNoRecord();
        SyncTransactionQueue syncTransactionQueue = this.mSyncQueue;
        DividerOrientationController$$ExternalSyntheticLambda0 dividerOrientationController$$ExternalSyntheticLambda0 = new DividerOrientationController$$ExternalSyntheticLambda0(1);
        dividerOrientationController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        syncTransactionQueue.addIdleHandler(dividerOrientationController$$ExternalSyntheticLambda0);
    }
}
