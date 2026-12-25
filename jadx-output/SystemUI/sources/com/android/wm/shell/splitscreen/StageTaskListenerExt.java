package com.android.wm.shell.splitscreen;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Message;
import android.view.SurfaceControl;
import android.view.SurfaceSession;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.common.split.SplitDecorManager;
import com.android.wm.shell.splitscreen.MinimalTaskOverlay;
import com.android.wm.shell.splitscreen.SplitControlBarManager;
import com.oplus.splitscreen.OplusRunningTaskInfo;
import com.oplus.splitscreen.SplitToggleHelper;
import com.oplus.splitscreen.applock.AppLockManager;
import com.oplus.splitscreen.util.LogUtil;
import com.oplus.splitscreen.util.StackDividerStatisticUtils;
import java.lang.invoke.VarHandle;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
class StageTaskListenerExt {
    private static final int MSG_TOAST = 1;
    private static final String SAFECENTER_PASSWORD_ACTIVITY = "com.oplus.safecenter.privacy.view.password.AppUnlockPasswordActivity";
    private static final String TAG = "StageTaskListenerExt";
    private final Context mContext;
    private SplitControlBarManager.ControlBarListener mControlBarListener;
    private MinimalTaskOverlay mMinimalTaskOverlay;
    private SplitControlBarManager mSplitControlBarManager;
    private final StageTaskListener mStageTaskListener;
    private final SyncTransactionQueue mSyncQueue;
    private String mLastNoSupportPkg = "";
    private SplitDecorManager mSplitDecorManager = null;
    private Handler mHandler = new Handler() { // from class: com.android.wm.shell.splitscreen.StageTaskListenerExt.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 1) {
                return;
            }
            StageTaskListenerExt.this.mLastNoSupportPkg = "";
        }
    };
    private final boolean mEnable = SplitToggleHelper.getInstance().mHasColorSplitFeature;

    public StageTaskListenerExt(Context context, StageTaskListener stageTaskListener, SyncTransactionQueue syncTransactionQueue) {
        this.mContext = context;
        this.mStageTaskListener = stageTaskListener;
        this.mSyncQueue = syncTransactionQueue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onRootTaskVisibleChanged$0(SurfaceControl.Transaction transaction) {
        updateControlBarParent(transaction);
        updateMinimalTaskOverlayParent(transaction);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onRootTaskVisibleChanged$1(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl.Transaction transaction) {
        this.mSplitControlBarManager.release(transaction);
        MinimalTaskOverlay minimalTaskOverlay = this.mMinimalTaskOverlay;
        if (minimalTaskOverlay != null) {
            if (runningTaskInfo.isSleeping) {
                updateMinimalTaskOverlayParent(transaction, true);
            } else {
                minimalTaskOverlay.release(transaction);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$relaeseSplitControlBar$2(SurfaceControl.Transaction transaction) {
        this.mSplitControlBarManager.release(transaction);
    }

    private void onRootTaskVisibleChanged(ActivityManager.RunningTaskInfo runningTaskInfo) {
        SplitControlBarManager splitControlBarManager = this.mSplitControlBarManager;
        if (splitControlBarManager == null) {
            return;
        }
        if (!runningTaskInfo.isVisible) {
            SyncTransactionQueue syncTransactionQueue = this.mSyncQueue;
            StageTaskListenerExt$$ExternalSyntheticLambda1 stageTaskListenerExt$$ExternalSyntheticLambda1 = new StageTaskListenerExt$$ExternalSyntheticLambda1();
            stageTaskListenerExt$$ExternalSyntheticLambda1.f$0 = this;
            stageTaskListenerExt$$ExternalSyntheticLambda1.f$1 = runningTaskInfo;
            VarHandle.storeStoreFence();
            syncTransactionQueue.runInSync(stageTaskListenerExt$$ExternalSyntheticLambda1);
            return;
        }
        splitControlBarManager.inflate(this.mContext, this.mStageTaskListener.mRootLeash, runningTaskInfo.configuration.windowConfiguration.getBounds());
        MinimalTaskOverlay minimalTaskOverlay = this.mMinimalTaskOverlay;
        if (minimalTaskOverlay != null) {
            minimalTaskOverlay.reInflateWithLastState(runningTaskInfo, this.mStageTaskListener.mRootLeash);
        }
        SyncTransactionQueue syncTransactionQueue2 = this.mSyncQueue;
        StageTaskListenerExt$$ExternalSyntheticLambda0 stageTaskListenerExt$$ExternalSyntheticLambda0 = new StageTaskListenerExt$$ExternalSyntheticLambda0(0);
        stageTaskListenerExt$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        syncTransactionQueue2.runInSync(stageTaskListenerExt$$ExternalSyntheticLambda0);
    }

    private void updateControlBarParent(int i, SurfaceControl.Transaction transaction) {
        SplitControlBarManager splitControlBarManager = this.mSplitControlBarManager;
        if (splitControlBarManager == null || splitControlBarManager.getControlBarSurface() == null || i != -1) {
            return;
        }
        getTopChildTaskId();
    }

    private void updateMinimalTaskOverlayParent(SurfaceControl.Transaction transaction, boolean z) {
        SurfaceControl leash;
        SurfaceControl backgroundLeash;
        MinimalTaskOverlay minimalTaskOverlay = this.mMinimalTaskOverlay;
        if (minimalTaskOverlay == null || (leash = minimalTaskOverlay.getLeash()) == null || !leash.isValid() || (backgroundLeash = this.mMinimalTaskOverlay.getBackgroundLeash()) == null || !backgroundLeash.isValid()) {
            return;
        }
        if (z) {
            transaction.reparent(leash, this.mStageTaskListener.mRootLeash);
            transaction.reparent(backgroundLeash, this.mStageTaskListener.mRootLeash);
            return;
        }
        int topChildTaskId = getTopChildTaskId();
        if (topChildTaskId > 0) {
            this.mStageTaskListener.reparentChildSurfaceToTask(topChildTaskId, leash, transaction);
            this.mStageTaskListener.reparentChildSurfaceToTask(topChildTaskId, backgroundLeash, transaction);
        }
    }

    public void addControlBarHiddenFlag(SplitControlBarManager.HiddenFlag hiddenFlag, SurfaceControl.Transaction transaction) {
        SplitControlBarManager splitControlBarManager = this.mSplitControlBarManager;
        if (splitControlBarManager == null) {
            return;
        }
        splitControlBarManager.addHiddenFlag(hiddenFlag, transaction);
    }

    public boolean checkSupportsSplitScreen(ActivityManager.RunningTaskInfo runningTaskInfo) {
        ComponentName componentName;
        OplusRunningTaskInfo oplusRunningTaskInfo = new OplusRunningTaskInfo();
        ComponentName componentName2 = runningTaskInfo.topActivity;
        boolean z = componentName2 != null && "com.oplus.safecenter/.privacy.view.password.AppUnlockPasswordActivity".equals(componentName2.flattenToShortString());
        if (oplusRunningTaskInfo.getIsSupportSplitScreenMultiWindow() && !z) {
            return true;
        }
        LogUtil.d(TAG, "checkSupportsSplitScreen, isSupportSplitScreenMultiWindowinfo=" + oplusRunningTaskInfo.getIsSupportSplitScreenMultiWindow() + ", mLastNoSupportPkg=" + this.mLastNoSupportPkg + "\ntaskInfo=" + runningTaskInfo);
        if (z) {
            SplitToggleHelper.getInstance().setExitFromSafeCenter(true);
        }
        String str = this.mLastNoSupportPkg;
        if (str != null && (componentName = runningTaskInfo.topActivity) != null && !str.equals(componentName.getPackageName())) {
            AppLockManager appLockManager = AppLockManager.getInstance();
            String packageName = runningTaskInfo.topActivity.getPackageName();
            appLockManager.getClass();
            if (SplitToggleHelper.getInstance().mIsTabletDevice || !"com.oplus.safecenter".equals(packageName)) {
                this.mLastNoSupportPkg = runningTaskInfo.topActivity.getPackageName();
                this.mHandler.sendMessageDelayed(this.mHandler.obtainMessage(1), 3000L);
                SplitToggleHelper.getInstance().showAppNotSupportWarn(-1, "");
            }
        }
        return false;
    }

    public void disableMinimalTaskOverlay(SurfaceControl.Transaction transaction) {
        MinimalTaskOverlay minimalTaskOverlay = this.mMinimalTaskOverlay;
        if (minimalTaskOverlay != null) {
            minimalTaskOverlay.release(transaction);
            this.mMinimalTaskOverlay = null;
        }
    }

    public void enableMinimalTaskOverlay(Rect rect, Rect rect2, boolean z, SurfaceControl.Transaction transaction, MinimalTaskOverlay.Listener listener) {
        boolean z2;
        if (this.mMinimalTaskOverlay == null) {
            this.mMinimalTaskOverlay = new MinimalTaskOverlay(this.mContext, this.mStageTaskListener.mRootTaskInfo.configuration, new SurfaceSession(), listener);
            z2 = true;
        } else {
            z2 = false;
        }
        MinimalTaskOverlay minimalTaskOverlay = this.mMinimalTaskOverlay;
        Context context = this.mContext;
        StageTaskListener stageTaskListener = this.mStageTaskListener;
        minimalTaskOverlay.inflate(context, stageTaskListener.mRootLeash, rect, rect2, z, stageTaskListener.mRootTaskInfo, transaction);
        if (z2) {
            updateMinimalTaskOverlayParent(transaction);
        }
    }

    public void evictALLChildrenWithoutStartPkg(WindowContainerTransaction windowContainerTransaction, List<String> list) {
        ComponentName componentName;
        for (int size = this.mStageTaskListener.mChildrenTaskInfo.size() - 1; size >= 0; size--) {
            ActivityManager.RunningTaskInfo runningTaskInfoValueAt = this.mStageTaskListener.mChildrenTaskInfo.valueAt(size);
            if (runningTaskInfoValueAt != null && (componentName = runningTaskInfoValueAt.realActivity) != null && !list.contains(componentName.getPackageName())) {
                windowContainerTransaction.reparent(runningTaskInfoValueAt.token, (WindowContainerToken) null, false);
            }
        }
    }

    public void evictAllChildren(WindowContainerTransaction windowContainerTransaction, List<Integer> list) {
        for (int size = this.mStageTaskListener.mChildrenTaskInfo.size() - 1; size >= 0; size--) {
            ActivityManager.RunningTaskInfo runningTaskInfoValueAt = this.mStageTaskListener.mChildrenTaskInfo.valueAt(size);
            if (!list.contains(Integer.valueOf(runningTaskInfoValueAt.taskId))) {
                windowContainerTransaction.reparent(runningTaskInfoValueAt.token, (WindowContainerToken) null, false);
            }
        }
    }

    public ActivityManager.RunningTaskInfo findTaskInfo(int i) {
        for (int size = this.mStageTaskListener.mChildrenTaskInfo.size() - 1; size >= 0; size--) {
            ActivityManager.RunningTaskInfo runningTaskInfoValueAt = this.mStageTaskListener.mChildrenTaskInfo.valueAt(size);
            if (runningTaskInfoValueAt != null && runningTaskInfoValueAt.taskId == i) {
                return runningTaskInfoValueAt;
            }
        }
        return null;
    }

    public Rect getSplitControlBarLocalBounds() {
        SplitControlBarManager splitControlBarManager = this.mSplitControlBarManager;
        if (splitControlBarManager != null) {
            return splitControlBarManager.getControlBarLocalBound();
        }
        return null;
    }

    public Rect getSplitControlBarRootBounds() {
        SplitControlBarManager splitControlBarManager = this.mSplitControlBarManager;
        if (splitControlBarManager != null) {
            return splitControlBarManager.getSplitControlBarRootBounds();
        }
        return null;
    }

    public int getTopChildTaskId() {
        return -1;
    }

    public String getTopChildTaskPackageName() {
        ActivityInfo activityInfo;
        for (int size = this.mStageTaskListener.mChildrenTaskInfo.size() - 1; size >= 0; size--) {
            ActivityManager.RunningTaskInfo runningTaskInfoValueAt = this.mStageTaskListener.mChildrenTaskInfo.valueAt(size);
            if (runningTaskInfoValueAt != null && (activityInfo = runningTaskInfoValueAt.topActivityInfo) != null) {
                return activityInfo.packageName;
            }
        }
        return null;
    }

    public boolean hasChildTask() {
        return this.mStageTaskListener.mChildrenTaskInfo.size() > 0;
    }

    public boolean isIncludeTask(int i) {
        for (int size = this.mStageTaskListener.mChildrenTaskInfo.size() - 1; size >= 0; size--) {
            ActivityManager.RunningTaskInfo runningTaskInfoValueAt = this.mStageTaskListener.mChildrenTaskInfo.valueAt(size);
            if (runningTaskInfoValueAt != null && runningTaskInfoValueAt.taskId == i) {
                return true;
            }
        }
        return false;
    }

    public boolean isMinimalTaskOverlayEnabled() {
        return this.mMinimalTaskOverlay != null;
    }

    public void onChildrenTaskAppeared(int i, SurfaceControl.Transaction transaction) {
        updateControlBarParent(i, transaction);
    }

    public void onChildrenTaskVanished(int i, SurfaceControl.Transaction transaction) {
        updateControlBarParent(transaction);
    }

    public void onResizeStart(Rect rect) {
    }

    public void onResized(Rect rect, SurfaceControl.Transaction transaction) {
        SplitControlBarManager splitControlBarManager = this.mSplitControlBarManager;
        if (splitControlBarManager != null) {
            splitControlBarManager.onResized(rect, transaction);
        }
    }

    public void onRootTaskAppeared(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceSession surfaceSession, SplitDecorManager splitDecorManager) {
        this.mSplitDecorManager = splitDecorManager;
        if (this.mEnable) {
            this.mSplitControlBarManager = new SplitControlBarManager(this.mContext, runningTaskInfo.configuration, surfaceSession, this.mControlBarListener);
        }
    }

    public void onRootTaskInfoChanged(ActivityManager.RunningTaskInfo runningTaskInfo, ActivityManager.RunningTaskInfo runningTaskInfo2) {
        if (runningTaskInfo.isVisible != runningTaskInfo2.isVisible) {
            onRootTaskVisibleChanged(runningTaskInfo2);
        }
    }

    public void onRootTaskVanished(SurfaceControl.Transaction transaction) {
        SplitControlBarManager splitControlBarManager = this.mSplitControlBarManager;
        if (splitControlBarManager != null) {
            splitControlBarManager.release(transaction);
        }
        MinimalTaskOverlay minimalTaskOverlay = this.mMinimalTaskOverlay;
        if (minimalTaskOverlay != null) {
            minimalTaskOverlay.release(transaction);
        }
    }

    public void onTaskInfoChanged(ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (runningTaskInfo == null || new OplusRunningTaskInfo().getIsSupportSplitScreenMultiWindow()) {
            return;
        }
        Context context = this.mContext;
        StackDividerStatisticUtils.SplitScreenMenuOperationInfo splitScreenMenuOperationInfo = StackDividerStatisticUtils.sSplitScreenMenuOperationInfo;
        ActivityInfo activityInfo = runningTaskInfo.topActivityInfo;
        StackDividerStatisticUtils.onSplitScreenUndockInfo(context, 1, activityInfo != null ? activityInfo.packageName : null);
        SplitToggleHelper.getInstance().setExitType(8);
    }

    public void relaeseSplitControlBar() {
        SyncTransactionQueue syncTransactionQueue = this.mSyncQueue;
        StageTaskListenerExt$$ExternalSyntheticLambda0 stageTaskListenerExt$$ExternalSyntheticLambda0 = new StageTaskListenerExt$$ExternalSyntheticLambda0(1);
        stageTaskListenerExt$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        syncTransactionQueue.runInSync(stageTaskListenerExt$$ExternalSyntheticLambda0);
    }

    public void removeControlBarHiddenFlag(SplitControlBarManager.HiddenFlag hiddenFlag, SurfaceControl.Transaction transaction) {
        SplitControlBarManager splitControlBarManager = this.mSplitControlBarManager;
        if (splitControlBarManager == null) {
            return;
        }
        splitControlBarManager.removeHiddenFlag(hiddenFlag, transaction);
    }

    public void setControlBarListener(SplitControlBarManager.ControlBarListener controlBarListener) {
        this.mControlBarListener = controlBarListener;
    }

    public void setDividerShow(boolean z) {
        SplitControlBarManager splitControlBarManager = this.mSplitControlBarManager;
        if (splitControlBarManager == null) {
            return;
        }
        splitControlBarManager.setDividerShow(z);
    }

    public void updateFocusIfNeed(boolean z) {
        SplitControlBarManager splitControlBarManager = this.mSplitControlBarManager;
        if (splitControlBarManager != null) {
            splitControlBarManager.updateFocusIfNeed(z);
        }
    }

    private void updateControlBarParent(SurfaceControl.Transaction transaction) {
        updateControlBarParent(-1, transaction);
    }

    public void evictAllChildren(WindowContainerTransaction windowContainerTransaction, ActivityManager.RunningTaskInfo runningTaskInfo) {
        for (int size = this.mStageTaskListener.mChildrenTaskInfo.size() - 1; size >= 0; size--) {
            ActivityManager.RunningTaskInfo runningTaskInfoValueAt = this.mStageTaskListener.mChildrenTaskInfo.valueAt(size);
            if (runningTaskInfoValueAt != runningTaskInfo) {
                windowContainerTransaction.reparent(runningTaskInfoValueAt.token, (WindowContainerToken) null, false);
            }
        }
    }

    private void updateMinimalTaskOverlayParent(SurfaceControl.Transaction transaction) {
        updateMinimalTaskOverlayParent(transaction, false);
    }
}
