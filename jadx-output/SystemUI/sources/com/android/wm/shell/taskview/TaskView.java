package com.android.wm.shell.taskview;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.app.ActivityManager;
import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ShortcutInfo;
import android.graphics.Insets;
import android.graphics.Rect;
import android.graphics.Region;
import android.os.Binder;
import android.os.Handler;
import android.view.SurfaceControl;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewTreeObserver;
import com.android.internal.annotations.VisibleForTesting;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class TaskView extends SurfaceView implements SurfaceHolder.Callback, ViewTreeObserver.OnComputeInternalInsetsListener, TaskViewBase {
    private final Rect mBoundsOnScreen;
    private Insets mCaptionInsets;
    private final Handler mHandler;
    private boolean mIsMovingWindows;
    private Region mObscuredTouchRegion;
    private final TaskViewController mTaskViewController;
    private final TaskViewTaskController mTaskViewTaskController;
    private final int[] mTmpLocation;
    private final Rect mTmpRect;
    private final Rect mTmpRootRect;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public interface Listener {
        default void onBackPressedOnTaskRoot(int i) {
        }

        default void onInitialized() {
        }

        default void onReleased() {
        }

        default void onSurfaceAlreadyCreated() {
        }

        default void onTaskCreated(int i, ComponentName componentName) {
        }

        default void onTaskInfoChanged(ActivityManager.RunningTaskInfo runningTaskInfo) {
        }

        default void onTaskRemovalStarted(int i) {
        }

        default void onTaskVisibilityChanged(int i, boolean z) {
        }
    }

    public TaskView(Context context, TaskViewController taskViewController, TaskViewTaskController taskViewTaskController, Handler handler, boolean z) {
        super(context, null, 0, 0, z);
        this.mTmpRect = new Rect();
        this.mTmpRootRect = new Rect();
        this.mTmpLocation = new int[2];
        this.mBoundsOnScreen = new Rect();
        this.mTaskViewController = taskViewController;
        this.mTaskViewTaskController = taskViewTaskController;
        taskViewTaskController.setTaskViewBase(this);
        this.mHandler = handler;
        getHolder().addCallback(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onTaskInfoChanged$0(int i) {
        setResizeBackgroundColor(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setResizeBgColor$1(SurfaceControl.Transaction transaction, int i) {
        setResizeBackgroundColor(transaction, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setResizeBgColor$2(int i) {
        setResizeBackgroundColor(i);
    }

    private void runOnViewThread(Runnable runnable) {
        if (this.mHandler.getLooper().isCurrentThread()) {
            runnable.run();
        } else {
            this.mHandler.post(runnable);
        }
    }

    @Nullable
    public Binder getCaptionInsetsOwner() {
        return this.mTaskViewTaskController.getCaptionInsetsOwner();
    }

    public TaskViewTaskController getController() {
        return this.mTaskViewTaskController;
    }

    @Override // com.android.wm.shell.taskview.TaskViewBase
    public Rect getCurrentBoundsOnScreen() {
        getBoundsOnScreen(this.mTmpRect);
        return this.mTmpRect;
    }

    @Nullable
    public ActivityManager.RunningTaskInfo getTaskInfo() {
        return this.mTaskViewTaskController.getTaskInfo();
    }

    @VisibleForTesting
    public boolean isMovingWindows() {
        return this.mIsMovingWindows;
    }

    public boolean isSurfaceCreated() {
        return this.mTaskViewTaskController.isSurfaceCreated();
    }

    public void moveToFullscreen() {
        this.mTaskViewController.moveTaskViewToFullscreen(this.mTaskViewTaskController);
    }

    @Override // android.view.SurfaceView, android.view.View
    public void onAttachedToWindow() {
        if (this.mIsMovingWindows) {
            return;
        }
        super.onAttachedToWindow();
        getViewTreeObserver().addOnComputeInternalInsetsListener(this);
    }

    public void onComputeInternalInsets(ViewTreeObserver.InternalInsetsInfo internalInsetsInfo) {
        if (internalInsetsInfo.touchableRegion.isEmpty()) {
            internalInsetsInfo.setTouchableInsets(3);
            View rootView = getRootView();
            rootView.getLocationInWindow(this.mTmpLocation);
            Rect rect = this.mTmpRootRect;
            int[] iArr = this.mTmpLocation;
            rect.set(iArr[0], iArr[1], rootView.getWidth(), rootView.getHeight());
            internalInsetsInfo.touchableRegion.set(this.mTmpRootRect);
        }
        getLocationInWindow(this.mTmpLocation);
        Rect rect2 = this.mTmpRect;
        int[] iArr2 = this.mTmpLocation;
        int i = iArr2[0];
        rect2.set(i, iArr2[1], getWidth() + i, getHeight() + this.mTmpLocation[1]);
        Insets insets = this.mCaptionInsets;
        if (insets != null) {
            this.mTmpRect.inset(insets);
            getBoundsOnScreen(this.mBoundsOnScreen);
            TaskViewTaskController taskViewTaskController = this.mTaskViewTaskController;
            Rect rect3 = this.mBoundsOnScreen;
            taskViewTaskController.setCaptionInsets(new Rect(rect3.left, rect3.top, getWidth() + rect3.right, this.mBoundsOnScreen.top + this.mCaptionInsets.top));
        }
        internalInsetsInfo.touchableRegion.op(this.mTmpRect, Region.Op.DIFFERENCE);
        Region region = this.mObscuredTouchRegion;
        if (region != null) {
            internalInsetsInfo.touchableRegion.op(region, Region.Op.UNION);
        }
    }

    @Override // android.view.SurfaceView, android.view.View
    public void onDetachedFromWindow() {
        if (this.mIsMovingWindows) {
            return;
        }
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnComputeInternalInsetsListener(this);
    }

    public void onLocationChanged() {
        getBoundsOnScreen(this.mTmpRect);
        this.mTaskViewController.setTaskBounds(this.mTaskViewTaskController, this.mTmpRect);
    }

    @Override // com.android.wm.shell.taskview.TaskViewBase
    public void onTaskInfoChanged(ActivityManager.RunningTaskInfo runningTaskInfo) {
        ActivityManager.TaskDescription taskDescription = runningTaskInfo.taskDescription;
        if (taskDescription != null) {
            int backgroundColor = taskDescription.getBackgroundColor();
            TaskView$$ExternalSyntheticLambda1 taskView$$ExternalSyntheticLambda1 = new TaskView$$ExternalSyntheticLambda1(1);
            taskView$$ExternalSyntheticLambda1.f$0 = this;
            taskView$$ExternalSyntheticLambda1.f$1 = backgroundColor;
            VarHandle.storeStoreFence();
            runOnViewThread(taskView$$ExternalSyntheticLambda1);
        }
    }

    @Override // android.view.SurfaceView, android.view.View
    public void onWindowVisibilityChanged(int i) {
        if (this.mIsMovingWindows) {
            return;
        }
        super.onWindowVisibilityChanged(i);
    }

    public void release() {
        getHolder().removeCallback(this);
        this.mTaskViewTaskController.release();
    }

    public void removeTask() {
        this.mTaskViewController.removeTaskView(this.mTaskViewTaskController, null);
    }

    public void setCaptionInsets(Insets insets) {
        this.mCaptionInsets = insets;
        if (insets == null) {
            this.mTaskViewTaskController.setCaptionInsets(null);
        }
    }

    public void setIsMovingWindows(boolean z) {
        if (z == this.mIsMovingWindows) {
            return;
        }
        this.mIsMovingWindows = z;
        if (z || !isAttachedToWindow()) {
            getViewTreeObserver().removeOnComputeInternalInsetsListener(this);
        } else {
            getViewTreeObserver().addOnComputeInternalInsetsListener(this);
        }
    }

    public void setListener(@NonNull Executor executor, Listener listener) {
        this.mTaskViewTaskController.setListener(executor, listener);
    }

    public void setObscuredTouchRect(Rect rect) {
        this.mObscuredTouchRegion = rect != null ? new Region(rect) : null;
        invalidate();
    }

    public void setObscuredTouchRegion(Region region) {
        this.mObscuredTouchRegion = region;
    }

    @Override // com.android.wm.shell.taskview.TaskViewBase
    public void setResizeBgColor(SurfaceControl.Transaction transaction, int i) {
        if (!this.mHandler.getLooper().isCurrentThread()) {
            TaskView$$ExternalSyntheticLambda1 taskView$$ExternalSyntheticLambda1 = new TaskView$$ExternalSyntheticLambda1(0);
            taskView$$ExternalSyntheticLambda1.f$0 = this;
            taskView$$ExternalSyntheticLambda1.f$1 = i;
            VarHandle.storeStoreFence();
            runOnViewThread(taskView$$ExternalSyntheticLambda1);
            return;
        }
        TaskView$$ExternalSyntheticLambda0 taskView$$ExternalSyntheticLambda0 = new TaskView$$ExternalSyntheticLambda0();
        taskView$$ExternalSyntheticLambda0.f$0 = this;
        taskView$$ExternalSyntheticLambda0.f$1 = transaction;
        taskView$$ExternalSyntheticLambda0.f$2 = i;
        VarHandle.storeStoreFence();
        runOnViewThread(taskView$$ExternalSyntheticLambda0);
    }

    @Override // com.android.wm.shell.taskview.TaskViewBase
    public boolean shouldHideSurfaceWhileClosing() {
        return getAlpha() == 0.0f || getVisibility() != 0;
    }

    public void startActivity(@NonNull PendingIntent pendingIntent, @Nullable Intent intent, @NonNull ActivityOptions activityOptions, @Nullable Rect rect) {
        this.mTaskViewController.startActivity(this.mTaskViewTaskController, pendingIntent, intent, activityOptions, rect);
    }

    public void startShortcutActivity(@NonNull ShortcutInfo shortcutInfo, @NonNull ActivityOptions activityOptions, @Nullable Rect rect) {
        this.mTaskViewController.startShortcutActivity(this.mTaskViewTaskController, shortcutInfo, activityOptions, rect);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        getBoundsOnScreen(this.mTmpRect);
        this.mTaskViewController.setTaskBounds(this.mTaskViewTaskController, this.mTmpRect);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        this.mTaskViewTaskController.surfaceCreated(getSurfaceControl());
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        this.mTaskViewTaskController.surfaceDestroyed();
    }

    @Override // android.view.View
    public String toString() {
        return this.mTaskViewTaskController.toString();
    }

    public void unregisterTask() {
        this.mTaskViewController.unregisterTaskView(this.mTaskViewTaskController);
    }

    public void onLocationChanged(Rect rect) {
        this.mTaskViewController.setTaskBounds(this.mTaskViewTaskController, rect);
    }

    public TaskView(Context context, TaskViewController taskViewController, TaskViewTaskController taskViewTaskController, Handler handler) {
        this(context, taskViewController, taskViewTaskController, handler, true);
    }

    public TaskView(Context context, TaskViewController taskViewController, TaskViewTaskController taskViewTaskController) {
        this(context, taskViewController, taskViewTaskController, Handler.getMain());
    }
}
