package com.oplus.splitscreen;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.os.UserHandle;
import android.util.SparseArray;
import android.view.DragEvent;
import android.view.SurfaceControl;
import android.view.animation.PathInterpolator;
import android.window.TaskAppearedInfo;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.android.wm.shell.transition.TransitionAnimationUtil;
import com.oplus.splitscreen.SplitScreenStateChangedDispatcher;
import com.oplus.splitscreen.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SplitScreenDragIconPanel {
    public static final /* synthetic */ int $r8$clinit = 0;
    public Context mContext;
    public DragItemInfo mDragItemInfo;
    public AnonymousClass2 mDropTimeoutRunnable;
    public AnonymousClass3 mHandler;
    public boolean mIsDragSupportSplit;
    public boolean mIsDragSupportZoom;
    public boolean mIsDragToSplitMiniZed;
    public SplitScreenController mSplitScreen;
    public AnonymousClass1 mSplitStatusListener;
    public SplitScreenDragIconPanel$$ExternalSyntheticLambda0 mTimeOutRunnable;
    public SurfaceControl.Transaction mTransaction;
    public SurfaceControl mZoomTextPanelSurface;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.splitscreen.SplitScreenDragIconPanel$1, reason: invalid class name */
    public final class AnonymousClass1 implements SplitScreenStateChangedDispatcher.SplitStatusListener {
        public /* synthetic */ SplitScreenDragIconPanel this$0;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.splitscreen.SplitScreenDragIconPanel$2, reason: invalid class name */
    public final class AnonymousClass2 implements Runnable {
        public /* synthetic */ SplitScreenDragIconPanel this$0;

        @Override // java.lang.Runnable
        public final void run() {
            int i = SplitScreenDragIconPanel.$r8$clinit;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class DragItemInfo {
        public final ComponentName componentName;
        public final int displayId;
        public final boolean isMirageBackgroundTask;
        public final boolean isRunning;
        public final boolean isVisible;
        public final PendingIntent pendingIntent;
        public final int tagId;
        public final ActivityManager.RunningTaskInfo taskInfo;
        public final UserHandle userHandle;

        public DragItemInfo(SplitScreenDragIconPanel splitScreenDragIconPanel, ComponentName componentName, int i, UserHandle userHandle, PendingIntent pendingIntent) {
            this.tagId = -1;
            this.isVisible = false;
            this.isRunning = false;
            this.displayId = -1;
            this.componentName = componentName;
            this.userHandle = userHandle;
            ActivityManager.RunningTaskInfo runningTaskInfoM10128$$Nest$mfindDragRunningTask = SplitScreenDragIconPanel.m10128$$Nest$mfindDragRunningTask(splitScreenDragIconPanel, this);
            this.taskInfo = runningTaskInfoM10128$$Nest$mfindDragRunningTask;
            if (runningTaskInfoM10128$$Nest$mfindDragRunningTask != null && runningTaskInfoM10128$$Nest$mfindDragRunningTask.displayId >= 10000) {
                this.isMirageBackgroundTask = true;
            }
            if (runningTaskInfoM10128$$Nest$mfindDragRunningTask != null) {
                this.isVisible = runningTaskInfoM10128$$Nest$mfindDragRunningTask.isVisible;
                this.isRunning = runningTaskInfoM10128$$Nest$mfindDragRunningTask.isRunning;
                this.displayId = runningTaskInfoM10128$$Nest$mfindDragRunningTask.displayId;
                if (ReflectionHelper.FlexibleWindowManager_isInFlexibleEmbedded(runningTaskInfoM10128$$Nest$mfindDragRunningTask)) {
                    this.isVisible = false;
                    this.isRunning = false;
                    LogUtil.debugD("SplitScreenDragIconPanel", " DragItemInfo isInFlexibleEmbedded " + componentName);
                }
            }
            this.tagId = i;
            this.pendingIntent = pendingIntent;
        }

        public String getPackName() {
            return this.componentName.getPackageName();
        }

        public int getTagId() {
            return this.tagId;
        }

        public int getUserId() {
            return this.userHandle.getIdentifier();
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("DragItemInfo{");
            sb.append(this.componentName);
            sb.append(",");
            sb.append(this.userHandle);
            sb.append(",isMirageTask");
            sb.append(this.isMirageBackgroundTask);
            sb.append(",taskInfo=");
            sb.append(this.taskInfo);
            sb.append(" ,tagId=");
            sb.append(this.tagId);
            sb.append(",isVisible=");
            sb.append(this.isVisible);
            sb.append(",isRunning=");
            sb.append(this.isRunning);
            sb.append(",displayId=");
            return SurfaceContainer$$ExternalSyntheticOutline0.m(this.displayId, "}", sb);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DropAnimationListener extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {
        public boolean canceled;

        public DropAnimationListener() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            this.canceled = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            int i = SplitScreenDragIconPanel.$r8$clinit;
            LogUtil.debugD("SplitScreenDragIconPanel", "DropAnimation::onAnimationEnd   canceled=" + this.canceled);
            SplitScreenDragIconPanel splitScreenDragIconPanel = SplitScreenDragIconPanel.this;
            if (!this.canceled) {
                splitScreenDragIconPanel.mHandler.sendEmptyMessageDelayed(1, 100L);
            }
            SplitScreenController splitScreenController = SplitScreenDragIconPanel.this.mSplitScreen;
            if (splitScreenController == null || splitScreenController.getExtImpl() == null) {
                return;
            }
            SplitScreenDragIconPanel.this.mSplitScreen.getExtImpl().setDropAnimalStatus(false);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            int i = SplitScreenDragIconPanel.$r8$clinit;
            LogUtil.debugD("SplitScreenDragIconPanel", "DropAnimation::onAnimationStart");
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            ((Float) valueAnimator.getAnimatedValue()).getClass();
            int i = SplitScreenDragIconPanel.$r8$clinit;
            LogUtil.debugD("SplitScreenDragIconPanel", "DropAnimation::onAnimationUpdate    mAnimSurfaceControl null");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ScalePaneListener extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {
        public ScalePaneListener() {
        }

        public int getPanelHeight() {
            return 0;
        }

        public int getPanelWidth() {
            return 0;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            int i = SplitScreenDragIconPanel.$r8$clinit;
            LogUtil.debugD("SplitScreenDragIconPanel", "ScaleAnimation:onAnimationEnd mPanelSurface=null");
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            ((Float) valueAnimator.getAnimatedValue()).getClass();
            int i = SplitScreenDragIconPanel.$r8$clinit;
            LogUtil.debugD("SplitScreenDragIconPanel", "mAnimSurfaceControl is null animEnlarge ");
        }
    }

    /* renamed from: -$$Nest$mfindDragRunningTask, reason: not valid java name */
    public static ActivityManager.RunningTaskInfo m10128$$Nest$mfindDragRunningTask(SplitScreenDragIconPanel splitScreenDragIconPanel, DragItemInfo dragItemInfo) {
        SparseArray<TaskAppearedInfo> runningTasks;
        ComponentName componentName;
        splitScreenDragIconPanel.getClass();
        String packName = dragItemInfo.getPackName();
        int userId = dragItemInfo.getUserId();
        ActivityManager.RunningTaskInfo runningTaskInfo = null;
        if (packName != null && userId >= 0 && (runningTasks = splitScreenDragIconPanel.getRunningTasks()) != null && runningTasks.size() != 0) {
            int size = runningTasks.size() - 1;
            ActivityManager.RunningTaskInfo runningTaskInfo2 = null;
            while (true) {
                if (size < 0) {
                    break;
                }
                ActivityManager.RunningTaskInfo taskInfo = runningTasks.valueAt(size).getTaskInfo();
                LogUtil.debugD("SplitScreenDragIconPanel", "findDragRunningTask [" + size + "]" + taskInfo);
                if (taskInfo != null && (componentName = taskInfo.realActivity) != null) {
                    String packageName = componentName.getPackageName();
                    int i = taskInfo.userId;
                    if (packName.equals(packageName) && userId == i && (TransitionAnimationUtil.getScenario(taskInfo.getConfiguration()) != 1 || !ReflectionHelper.FlexibleWindowManager_isInFlexibleEmbedded(taskInfo))) {
                        int i2 = taskInfo.displayId;
                        if (i2 == 0) {
                            runningTaskInfo = taskInfo;
                            break;
                        }
                        if (runningTaskInfo2 == null && i2 != 0) {
                            runningTaskInfo2 = taskInfo;
                        }
                    }
                }
                size--;
            }
            if (runningTaskInfo == null) {
                runningTaskInfo = runningTaskInfo2;
            }
        }
        LogUtil.debugD("SplitScreenDragIconPanel", "findDragRunningTask " + dragItemInfo + "," + runningTaskInfo);
        return runningTaskInfo;
    }

    static {
        new PathInterpolator(0.3f, 0.0f, 0.1f, 1.0f);
        new PathInterpolator(0.3f, 0.0f, 0.1f, 1.0f);
    }

    private SparseArray<TaskAppearedInfo> getRunningTasks() {
        SplitScreenController splitScreenController = this.mSplitScreen;
        ShellTaskOrganizer taskOrganizer = splitScreenController != null ? splitScreenController.getExtImpl().getTaskOrganizer() : null;
        if (taskOrganizer != null) {
            return taskOrganizer.getTasks();
        }
        return null;
    }

    public DragItemInfo getDragItemInfo() {
        return this.mDragItemInfo;
    }

    public ActivityManager.RunningTaskInfo getDragTaskinfo() {
        DragItemInfo dragItemInfo = this.mDragItemInfo;
        if (dragItemInfo != null) {
            return dragItemInfo.taskInfo;
        }
        return null;
    }

    public final boolean isInSideBarRegion(DragEvent dragEvent) {
        int x = dragEvent != null ? (int) dragEvent.getX() : 0;
        int y = dragEvent != null ? (int) dragEvent.getY() : 0;
        StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m("isInSideBarRegion() res=", x, ",region=null,x=", ",y=", false);
        sbM.append(y);
        sbM.append(",mIsDragging:false");
        LogUtil.debugD("SplitScreenDragIconPanel", sbM.toString());
        return false;
    }

    public final void releasePanelSurface(String str) {
        LogUtil.debugD("SplitScreenDragIconPanel", "releasePanelSurface   -E reason=".concat(str));
        try {
            AnonymousClass3 anonymousClass3 = this.mHandler;
            if (anonymousClass3 != null) {
                anonymousClass3.removeCallbacks(this.mTimeOutRunnable);
            }
            SurfaceControl surfaceControl = this.mZoomTextPanelSurface;
            if (surfaceControl == null || !surfaceControl.isValid()) {
                return;
            }
            this.mTransaction.remove(this.mZoomTextPanelSurface).apply();
            this.mZoomTextPanelSurface = null;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void releaseSurface(String str) {
        LogUtil.debugD("SplitScreenDragIconPanel", "releaseSurface   -E reason=" + str);
        boolean z = SplitToggleHelper.getInstance().mIsTabletDevice;
    }

    public void setIsEnterNoSupportMode(boolean z) {
    }

    public void setStatusDragToSplitMiniZed(boolean z) {
        this.mIsDragToSplitMiniZed = z;
    }
}
