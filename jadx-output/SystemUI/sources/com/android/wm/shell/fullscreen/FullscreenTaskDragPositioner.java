package com.android.wm.shell.fullscreen;

import android.app.ActivityManager;
import android.content.Context;
import android.util.Slog;
import android.view.MotionEvent;
import android.view.SurfaceControl;
import com.android.wm.shell.ShellTaskOrganizer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class FullscreenTaskDragPositioner {
    private static final String TAG = "FullscreenDrag";
    private final Context mContext;
    private int mDragStartPositionX;
    private int mDragStartPositionY;
    private OplusDragTaskAnimationController mDragTaskAnimationController;
    private final ActivityManager.RunningTaskInfo mTaskInfo;

    public FullscreenTaskDragPositioner(Context context, ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, ShellTaskOrganizer shellTaskOrganizer) {
        this.mContext = context;
        this.mTaskInfo = runningTaskInfo;
        this.mDragTaskAnimationController = OplusDragTaskAnimationController.getInstance(context, runningTaskInfo, surfaceControl, shellTaskOrganizer);
    }

    public int getDragTaskId() {
        ActivityManager.RunningTaskInfo runningTaskInfo = this.mTaskInfo;
        if (runningTaskInfo != null) {
            return runningTaskInfo.taskId;
        }
        return 0;
    }

    public void interruptDrag() {
        this.mDragTaskAnimationController.interruptDrag();
    }

    public void onDragEnd(MotionEvent motionEvent) {
        Slog.d(TAG, "onDragEnd for " + motionEvent.getRawX() + " " + motionEvent.getRawY());
        this.mDragTaskAnimationController.handleUp((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
    }

    public void onDragMove(MotionEvent motionEvent) {
        this.mDragTaskAnimationController.handleMove((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
    }

    public void onDragStart(MotionEvent motionEvent, boolean z) {
        Slog.d(TAG, "onDragStart for " + this.mTaskInfo.taskId + " thread_name:" + Thread.currentThread().getName() + " " + motionEvent.getRawX() + " " + motionEvent.getRawY());
        this.mDragStartPositionX = (int) motionEvent.getRawX();
        int rawY = (int) motionEvent.getRawY();
        this.mDragStartPositionY = rawY;
        this.mDragTaskAnimationController.handleDown(this.mDragStartPositionX, rawY, z);
    }

    public void onTaskVanished(ActivityManager.RunningTaskInfo runningTaskInfo) {
        this.mDragTaskAnimationController.onTaskVanished(runningTaskInfo);
    }
}
