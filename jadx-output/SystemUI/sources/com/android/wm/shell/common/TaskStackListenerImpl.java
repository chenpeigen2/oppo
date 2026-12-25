package com.android.wm.shell.common;

import android.app.ActivityManager;
import android.app.ActivityTaskManager;
import android.app.IActivityTaskManager;
import android.app.TaskStackListener;
import android.content.ComponentName;
import android.os.Handler;
import android.os.Message;
import android.os.Trace;
import android.util.Log;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.os.SomeArgs;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class TaskStackListenerImpl extends TaskStackListener implements Handler.Callback {
    private static final int ON_ACTIVITY_DISMISSING_DOCKED_STACK = 6;
    private static final int ON_ACTIVITY_FORCED_RESIZABLE = 5;
    private static final int ON_ACTIVITY_LAUNCH_ON_SECONDARY_DISPLAY_FAILED = 9;
    private static final int ON_ACTIVITY_LAUNCH_ON_SECONDARY_DISPLAY_REROUTED = 14;
    private static final int ON_ACTIVITY_PINNED = 3;
    private static final int ON_ACTIVITY_REQUESTED_ORIENTATION_CHANGE = 13;
    private static final int ON_ACTIVITY_RESTART_ATTEMPT = 4;
    private static final int ON_ACTIVITY_ROTATION = 20;
    private static final int ON_ACTIVITY_UNPINNED = 8;
    private static final int ON_BACK_PRESSED_ON_TASK_ROOT = 15;
    private static final int ON_LOCK_TASK_MODE_CHANGE = 22;
    private static final int ON_RECENT_TASK_REMOVED_FOR_ADD_TASK = 21;
    private static final int ON_TASK_CREATED = 10;
    private static final int ON_TASK_DESCRIPTION_CHANGED = 19;
    private static final int ON_TASK_DISPLAY_CHANGED = 16;
    private static final int ON_TASK_LIST_FROZEN_UNFROZEN = 18;
    private static final int ON_TASK_LIST_UPDATED = 17;
    private static final int ON_TASK_MOVED_TO_FRONT = 12;
    private static final int ON_TASK_PROFILE_LOCKED = 7;
    private static final int ON_TASK_REMOVED = 11;
    private static final int ON_TASK_STACK_CHANGED = 1;
    private static final String TAG = "TaskStackListenerImpl";
    private final IActivityTaskManager mActivityTaskManager;
    private Handler mMainHandler;
    private final List<TaskStackListenerCallback> mTaskStackListeners;
    private final List<TaskStackListenerCallback> mTmpListeners;

    public TaskStackListenerImpl(Handler handler) {
        this.mTaskStackListeners = new ArrayList();
        this.mTmpListeners = new ArrayList();
        this.mActivityTaskManager = ActivityTaskManager.getService();
        this.mMainHandler = new Handler(handler.getLooper(), this);
    }

    public void addListener(TaskStackListenerCallback taskStackListenerCallback) {
        boolean zIsEmpty;
        synchronized (this.mTaskStackListeners) {
            zIsEmpty = this.mTaskStackListeners.isEmpty();
            this.mTaskStackListeners.add(taskStackListenerCallback);
        }
        if (zIsEmpty) {
            try {
                this.mActivityTaskManager.registerTaskStackListener(this);
            } catch (Exception e) {
                Log.w(TAG, "Failed to call registerTaskStackListener", e);
            }
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        synchronized (this.mTaskStackListeners) {
            try {
                switch (message.what) {
                    case 1:
                        Trace.beginSection("onTaskStackChanged");
                        for (int size = this.mTaskStackListeners.size() - 1; size >= 0; size--) {
                            this.mTaskStackListeners.get(size).onTaskStackChanged();
                        }
                        Trace.endSection();
                        break;
                    case 3:
                        SomeArgs someArgs = (SomeArgs) message.obj;
                        for (int size2 = this.mTaskStackListeners.size() - 1; size2 >= 0; size2--) {
                            this.mTaskStackListeners.get(size2).onActivityPinned((String) someArgs.arg1, someArgs.argi1, someArgs.argi2, someArgs.argi3);
                        }
                        break;
                    case 4:
                        SomeArgs someArgs2 = (SomeArgs) message.obj;
                        ActivityManager.RunningTaskInfo runningTaskInfo = (ActivityManager.RunningTaskInfo) someArgs2.arg1;
                        boolean z = someArgs2.argi1 != 0;
                        boolean z2 = someArgs2.argi2 != 0;
                        boolean z3 = someArgs2.argi3 != 0;
                        for (int size3 = this.mTaskStackListeners.size() - 1; size3 >= 0; size3--) {
                            this.mTaskStackListeners.get(size3).onActivityRestartAttempt(runningTaskInfo, z, z2, z3);
                        }
                        break;
                    case 5:
                        for (int size4 = this.mTaskStackListeners.size() - 1; size4 >= 0; size4--) {
                            this.mTaskStackListeners.get(size4).onActivityForcedResizable((String) message.obj, message.arg1, message.arg2);
                        }
                        break;
                    case 6:
                        for (int size5 = this.mTaskStackListeners.size() - 1; size5 >= 0; size5--) {
                            this.mTaskStackListeners.get(size5).onActivityDismissingDockedStack();
                        }
                        break;
                    case 7:
                        ActivityManager.RunningTaskInfo runningTaskInfo2 = (ActivityManager.RunningTaskInfo) message.obj;
                        int i = message.arg1;
                        for (int size6 = this.mTaskStackListeners.size() - 1; size6 >= 0; size6--) {
                            this.mTaskStackListeners.get(size6).onTaskProfileLocked(runningTaskInfo2, i);
                        }
                        break;
                    case 8:
                        for (int size7 = this.mTaskStackListeners.size() - 1; size7 >= 0; size7--) {
                            this.mTaskStackListeners.get(size7).onActivityUnpinned();
                        }
                        break;
                    case 9:
                        ActivityManager.RunningTaskInfo runningTaskInfo3 = (ActivityManager.RunningTaskInfo) message.obj;
                        for (int size8 = this.mTaskStackListeners.size() - 1; size8 >= 0; size8--) {
                            this.mTaskStackListeners.get(size8).onActivityLaunchOnSecondaryDisplayFailed(runningTaskInfo3);
                        }
                        break;
                    case 10:
                        for (int size9 = this.mTaskStackListeners.size() - 1; size9 >= 0; size9--) {
                            this.mTaskStackListeners.get(size9).onTaskCreated(message.arg1, (ComponentName) message.obj);
                        }
                        break;
                    case 11:
                        for (int size10 = this.mTaskStackListeners.size() - 1; size10 >= 0; size10--) {
                            this.mTaskStackListeners.get(size10).onTaskRemoved(message.arg1);
                        }
                        break;
                    case 12:
                        ActivityManager.RunningTaskInfo runningTaskInfo4 = (ActivityManager.RunningTaskInfo) message.obj;
                        for (int size11 = this.mTaskStackListeners.size() - 1; size11 >= 0; size11--) {
                            this.mTaskStackListeners.get(size11).onTaskMovedToFront(runningTaskInfo4);
                        }
                        break;
                    case 13:
                        for (int size12 = this.mTaskStackListeners.size() - 1; size12 >= 0; size12--) {
                            this.mTaskStackListeners.get(size12).onActivityRequestedOrientationChanged(message.arg1, message.arg2);
                        }
                        break;
                    case 14:
                        ActivityManager.RunningTaskInfo runningTaskInfo5 = (ActivityManager.RunningTaskInfo) message.obj;
                        for (int size13 = this.mTaskStackListeners.size() - 1; size13 >= 0; size13--) {
                            this.mTaskStackListeners.get(size13).onActivityLaunchOnSecondaryDisplayRerouted(runningTaskInfo5);
                        }
                        break;
                    case 15:
                        for (int size14 = this.mTaskStackListeners.size() - 1; size14 >= 0; size14--) {
                            this.mTaskStackListeners.get(size14).onBackPressedOnTaskRoot((ActivityManager.RunningTaskInfo) message.obj);
                        }
                        break;
                    case 16:
                        for (int size15 = this.mTaskStackListeners.size() - 1; size15 >= 0; size15--) {
                            this.mTaskStackListeners.get(size15).onTaskDisplayChanged(message.arg1, message.arg2);
                        }
                        break;
                    case 17:
                        for (int size16 = this.mTaskStackListeners.size() - 1; size16 >= 0; size16--) {
                            this.mTaskStackListeners.get(size16).onRecentTaskListUpdated();
                        }
                        break;
                    case 18:
                        for (int size17 = this.mTaskStackListeners.size() - 1; size17 >= 0; size17--) {
                            this.mTaskStackListeners.get(size17).onRecentTaskListFrozenChanged(message.arg1 != 0);
                        }
                        break;
                    case 19:
                        ActivityManager.RunningTaskInfo runningTaskInfo6 = (ActivityManager.RunningTaskInfo) message.obj;
                        for (int size18 = this.mTaskStackListeners.size() - 1; size18 >= 0; size18--) {
                            this.mTaskStackListeners.get(size18).onTaskDescriptionChanged(runningTaskInfo6);
                        }
                        break;
                    case 20:
                        for (int size19 = this.mTaskStackListeners.size() - 1; size19 >= 0; size19--) {
                            this.mTaskStackListeners.get(size19).onActivityRotation(message.arg1);
                        }
                        break;
                    case 21:
                        int iIntValue = ((Integer) message.obj).intValue();
                        for (int size20 = this.mTaskStackListeners.size() - 1; size20 >= 0; size20--) {
                            this.mTaskStackListeners.get(size20).onRecentTaskRemovedForAddTask(iIntValue);
                        }
                        break;
                    case 22:
                        for (int size21 = this.mTaskStackListeners.size() - 1; size21 >= 0; size21--) {
                            this.mTaskStackListeners.get(size21).onLockTaskModeChanged(message.arg1);
                        }
                        break;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Object obj = message.obj;
        if (obj instanceof SomeArgs) {
            ((SomeArgs) obj).recycle();
        }
        return true;
    }

    public void onActivityDismissingDockedTask() {
        this.mMainHandler.sendEmptyMessage(6);
    }

    public void onActivityForcedResizable(String str, int i, int i2) {
        this.mMainHandler.obtainMessage(5, i, i2, str).sendToTarget();
    }

    public void onActivityLaunchOnSecondaryDisplayFailed(ActivityManager.RunningTaskInfo runningTaskInfo, int i) {
        this.mMainHandler.obtainMessage(9, i, 0, runningTaskInfo).sendToTarget();
    }

    public void onActivityLaunchOnSecondaryDisplayRerouted(ActivityManager.RunningTaskInfo runningTaskInfo, int i) {
        this.mMainHandler.obtainMessage(14, i, 0, runningTaskInfo).sendToTarget();
    }

    public void onActivityPinned(String str, int i, int i2, int i3) {
        SomeArgs someArgsObtain = SomeArgs.obtain();
        someArgsObtain.arg1 = str;
        someArgsObtain.argi1 = i;
        someArgsObtain.argi2 = i2;
        someArgsObtain.argi3 = i3;
        this.mMainHandler.removeMessages(3);
        this.mMainHandler.obtainMessage(3, someArgsObtain).sendToTarget();
    }

    public void onActivityRequestedOrientationChanged(int i, int i2) {
        this.mMainHandler.obtainMessage(13, i, i2).sendToTarget();
    }

    public void onActivityRestartAttempt(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, boolean z2, boolean z3) {
        SomeArgs someArgsObtain = SomeArgs.obtain();
        someArgsObtain.arg1 = runningTaskInfo;
        someArgsObtain.argi1 = z ? 1 : 0;
        someArgsObtain.argi2 = z2 ? 1 : 0;
        someArgsObtain.argi3 = z3 ? 1 : 0;
        this.mMainHandler.obtainMessage(4, someArgsObtain).sendToTarget();
    }

    public void onActivityRotation(int i) {
        this.mMainHandler.obtainMessage(20, i, 0).sendToTarget();
    }

    public void onActivityUnpinned() {
        this.mMainHandler.removeMessages(8);
        this.mMainHandler.sendEmptyMessage(8);
    }

    public void onBackPressedOnTaskRoot(ActivityManager.RunningTaskInfo runningTaskInfo) {
        this.mMainHandler.obtainMessage(15, runningTaskInfo).sendToTarget();
    }

    public void onLockTaskModeChanged(int i) {
        this.mMainHandler.obtainMessage(22, i, 0).sendToTarget();
    }

    public void onRecentTaskListFrozenChanged(boolean z) {
        this.mMainHandler.obtainMessage(18, z ? 1 : 0, 0).sendToTarget();
    }

    public void onRecentTaskListUpdated() {
        this.mMainHandler.obtainMessage(17).sendToTarget();
    }

    public void onRecentTaskRemovedForAddTask(int i) {
        this.mMainHandler.obtainMessage(21, Integer.valueOf(i)).sendToTarget();
    }

    public void onTaskCreated(int i, ComponentName componentName) {
        this.mMainHandler.obtainMessage(10, i, 0, componentName).sendToTarget();
    }

    public void onTaskDescriptionChanged(ActivityManager.RunningTaskInfo runningTaskInfo) {
        this.mMainHandler.obtainMessage(19, runningTaskInfo).sendToTarget();
    }

    public void onTaskDisplayChanged(int i, int i2) {
        this.mMainHandler.obtainMessage(16, i, i2).sendToTarget();
    }

    public void onTaskMovedToFront(ActivityManager.RunningTaskInfo runningTaskInfo) {
        this.mMainHandler.obtainMessage(12, runningTaskInfo).sendToTarget();
    }

    public void onTaskProfileLocked(ActivityManager.RunningTaskInfo runningTaskInfo, int i) {
        this.mMainHandler.obtainMessage(7, i, 0, runningTaskInfo).sendToTarget();
    }

    public void onTaskRemoved(int i) {
        this.mMainHandler.obtainMessage(11, i, 0).sendToTarget();
    }

    public void onTaskStackChanged() {
        synchronized (this.mTaskStackListeners) {
            this.mTmpListeners.addAll(this.mTaskStackListeners);
        }
        int size = this.mTmpListeners.size() - 1;
        while (true) {
            List<TaskStackListenerCallback> list = this.mTmpListeners;
            if (size < 0) {
                list.clear();
                this.mMainHandler.removeMessages(1);
                this.mMainHandler.sendEmptyMessage(1);
                return;
            }
            list.get(size).onTaskStackChangedBackground();
            size--;
        }
    }

    public void removeListener(TaskStackListenerCallback taskStackListenerCallback) {
        boolean zIsEmpty;
        boolean zIsEmpty2;
        synchronized (this.mTaskStackListeners) {
            zIsEmpty = this.mTaskStackListeners.isEmpty();
            this.mTaskStackListeners.remove(taskStackListenerCallback);
            zIsEmpty2 = this.mTaskStackListeners.isEmpty();
        }
        if (zIsEmpty || !zIsEmpty2) {
            return;
        }
        try {
            this.mActivityTaskManager.unregisterTaskStackListener(this);
        } catch (Exception e) {
            Log.w(TAG, "Failed to call unregisterTaskStackListener", e);
        }
    }

    @VisibleForTesting
    public void setHandler(Handler handler) {
        this.mMainHandler = handler;
    }

    @VisibleForTesting
    public TaskStackListenerImpl(IActivityTaskManager iActivityTaskManager) {
        this.mTaskStackListeners = new ArrayList();
        this.mTmpListeners = new ArrayList();
        this.mActivityTaskManager = iActivityTaskManager;
    }
}
