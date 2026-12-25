package com.android.systemui.shared.system;

import android.app.ActivityManager;
import android.app.ActivityTaskManager;
import android.app.TaskStackListener;
import android.content.ComponentName;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Trace;
import android.util.Log;
import android.window.TaskSnapshot;
import android.window.TaskSnapshotListener;
import android.window.TaskSnapshotManager;
import com.android.internal.os.SomeArgs;
import com.android.systemui.shared.recents.model.ThumbnailData;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class TaskStackChangeListeners {
    public static final TaskStackChangeListeners INSTANCE;
    public Impl mImpl;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class PinnedActivityInfo {
        public String mPackageName;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class TestSyncHandler extends Handler {
        public Handler.Callback mCb;

        @Override // android.os.Handler
        public final boolean sendMessageAtTime(Message message, long j) {
            return this.mCb.handleMessage(message);
        }

        public void setCallback(Handler.Callback callback) {
            this.mCb = callback;
        }
    }

    static {
        TaskStackChangeListeners taskStackChangeListeners = new TaskStackChangeListeners();
        taskStackChangeListeners.mImpl = new Impl(taskStackChangeListeners, Looper.getMainLooper(), 0);
        VarHandle.storeStoreFence();
        INSTANCE = taskStackChangeListeners;
    }

    public static TaskStackChangeListeners getInstance() {
        return INSTANCE;
    }

    public static TaskStackChangeListeners getTestInstance() {
        TestSyncHandler testSyncHandler = new TestSyncHandler(Looper.getMainLooper());
        TaskStackChangeListeners taskStackChangeListeners = new TaskStackChangeListeners();
        Impl impl = new Impl(taskStackChangeListeners, testSyncHandler);
        taskStackChangeListeners.mImpl = impl;
        testSyncHandler.setCallback(impl);
        return taskStackChangeListeners;
    }

    public TaskStackListener getListenerImpl() {
        return this.mImpl;
    }

    public final void registerTaskStackListener(TaskStackChangeListener taskStackChangeListener) {
        synchronized (this.mImpl) {
            this.mImpl.addListener(taskStackChangeListener);
        }
    }

    public final void unregisterTaskStackListener(TaskStackChangeListener taskStackChangeListener) {
        synchronized (this.mImpl) {
            this.mImpl.removeListener(taskStackChangeListener);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    class Impl extends TaskStackListener implements Handler.Callback {
        private static final int ON_ACTIVITY_DISMISSING_DOCKED_STACK = 7;
        private static final int ON_ACTIVITY_FORCED_RESIZABLE = 6;
        private static final int ON_ACTIVITY_LAUNCH_ON_SECONDARY_DISPLAY_FAILED = 11;
        private static final int ON_ACTIVITY_LAUNCH_ON_SECONDARY_DISPLAY_REROUTED = 16;
        private static final int ON_ACTIVITY_PINNED = 3;
        private static final int ON_ACTIVITY_REQUESTED_ORIENTATION_CHANGE = 15;
        private static final int ON_ACTIVITY_RESTART_ATTEMPT = 4;
        private static final int ON_ACTIVITY_ROTATION = 22;
        private static final int ON_ACTIVITY_UNPINNED = 10;
        private static final int ON_BACK_PRESSED_ON_TASK_ROOT = 17;
        private static final int ON_LOCK_TASK_MODE_CHANGED = 23;
        private static final int ON_RECENTS_TASK_REMOVED_FOR_ADD_TASK = 25;
        private static final int ON_TASK_CREATED = 12;
        private static final int ON_TASK_DESCRIPTION_CHANGED = 21;
        private static final int ON_TASK_DISPLAY_CHANGED = 18;
        private static final int ON_TASK_LIST_FROZEN_UNFROZEN = 20;
        private static final int ON_TASK_LIST_UPDATED = 19;
        private static final int ON_TASK_MOVED_TO_FRONT = 14;
        private static final int ON_TASK_PROFILE_LOCKED = 8;
        private static final int ON_TASK_REMOVED = 13;
        private static final int ON_TASK_SNAPSHOT_CHANGED = 2;
        private static final int ON_TASK_SNAPSHOT_RELEASED = 24;
        private static final int ON_TASK_STACK_CHANGED = 1;
        private final Handler mHandler;
        private boolean mRegistered;
        private final TaskSnapshotListenerImpl mTaskSnapshotListener;
        private final List<TaskStackChangeListener> mTaskStackListeners;
        private ThumbnailData mThumbnail;
        private final List<TaskStackChangeListener> mTmpListeners;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class TaskSnapshotListenerImpl extends TaskSnapshotListener {
            public TaskSnapshotListenerImpl() {
            }

            public final void onTaskSnapshotChanged(int i, TaskSnapshot taskSnapshot) {
                Impl.this.mHandler.obtainMessage(2, i, 0, taskSnapshot).sendToTarget();
            }

            public final void onTaskSnapshotReleased(int i) {
                Impl.this.mHandler.obtainMessage(24, i, 0).sendToTarget();
            }
        }

        private Impl(TaskStackChangeListeners taskStackChangeListeners, Looper looper) {
            this.mTaskStackListeners = new ArrayList();
            this.mTmpListeners = new ArrayList();
            this.mTaskSnapshotListener = new TaskSnapshotListenerImpl();
            this.mThumbnail = null;
            this.mHandler = new Handler(looper, this);
        }

        private /* synthetic */ ThumbnailData lambda$handleMessage$0(TaskSnapshot taskSnapshot) {
            if (this.mThumbnail == null) {
                this.mThumbnail = ThumbnailData.fromSnapshot(taskSnapshot);
            }
            return this.mThumbnail;
        }

        public void addListener(TaskStackChangeListener taskStackChangeListener) {
            synchronized (this.mTaskStackListeners) {
                this.mTaskStackListeners.add(taskStackChangeListener);
            }
            if (this.mRegistered) {
                return;
            }
            try {
                ActivityTaskManager.getService().registerTaskStackListener(this);
                this.mRegistered = true;
            } catch (Exception e) {
                TaskStackChangeListeners taskStackChangeListeners = TaskStackChangeListeners.INSTANCE;
                Log.w("TaskStackChangeListeners", "Failed to call registerTaskStackListener", e);
            }
            TaskSnapshotManager.getInstance().registerTaskSnapshotListener(this.mTaskSnapshotListener);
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
                        case 2:
                            Trace.beginSection("onTaskSnapshotChanged");
                            TaskSnapshot taskSnapshot = (TaskSnapshot) message.obj;
                            for (int size2 = this.mTaskStackListeners.size() - 1; size2 >= 0; size2--) {
                                this.mTaskStackListeners.get(size2).getClass();
                            }
                            ThumbnailData thumbnailData = this.mThumbnail;
                            if (thumbnailData != null) {
                                thumbnailData.recycleBitmap();
                            } else if (thumbnailData == null) {
                                taskSnapshot.closeBuffer();
                            }
                            this.mThumbnail = null;
                            Trace.endSection();
                            break;
                        case 3:
                            PinnedActivityInfo pinnedActivityInfo = (PinnedActivityInfo) message.obj;
                            for (int size3 = this.mTaskStackListeners.size() - 1; size3 >= 0; size3--) {
                                TaskStackChangeListener taskStackChangeListener = this.mTaskStackListeners.get(size3);
                                String str = pinnedActivityInfo.mPackageName;
                                taskStackChangeListener.onActivityPinned();
                            }
                            break;
                        case 4:
                            for (int size4 = this.mTaskStackListeners.size() - 1; size4 >= 0; size4--) {
                                this.mTaskStackListeners.get(size4).getClass();
                            }
                            break;
                        case 6:
                            for (int size5 = this.mTaskStackListeners.size() - 1; size5 >= 0; size5--) {
                                TaskStackChangeListener taskStackChangeListener2 = this.mTaskStackListeners.get(size5);
                                taskStackChangeListener2.getClass();
                            }
                            break;
                        case 7:
                            for (int size6 = this.mTaskStackListeners.size() - 1; size6 >= 0; size6--) {
                                this.mTaskStackListeners.get(size6).getClass();
                            }
                            break;
                        case 8:
                            ActivityManager.RunningTaskInfo runningTaskInfo = (ActivityManager.RunningTaskInfo) message.obj;
                            int i = message.arg1;
                            for (int size7 = this.mTaskStackListeners.size() - 1; size7 >= 0; size7--) {
                                this.mTaskStackListeners.get(size7).onTaskProfileLocked(runningTaskInfo, i);
                            }
                            break;
                        case 10:
                            for (int size8 = this.mTaskStackListeners.size() - 1; size8 >= 0; size8--) {
                                this.mTaskStackListeners.get(size8).onActivityUnpinned();
                            }
                            break;
                        case 11:
                            for (int size9 = this.mTaskStackListeners.size() - 1; size9 >= 0; size9--) {
                                this.mTaskStackListeners.get(size9).getClass();
                            }
                            break;
                        case 12:
                            for (int size10 = this.mTaskStackListeners.size() - 1; size10 >= 0; size10--) {
                                this.mTaskStackListeners.get(size10).onTaskCreated(message.arg1, (ComponentName) message.obj);
                            }
                            break;
                        case 13:
                            for (int size11 = this.mTaskStackListeners.size() - 1; size11 >= 0; size11--) {
                                this.mTaskStackListeners.get(size11).onTaskRemoved(message.arg1);
                            }
                            break;
                        case 14:
                            ActivityManager.RunningTaskInfo runningTaskInfo2 = (ActivityManager.RunningTaskInfo) message.obj;
                            for (int size12 = this.mTaskStackListeners.size() - 1; size12 >= 0; size12--) {
                                this.mTaskStackListeners.get(size12).onTaskMovedToFront(runningTaskInfo2);
                            }
                            break;
                        case 15:
                            for (int size13 = this.mTaskStackListeners.size() - 1; size13 >= 0; size13--) {
                                this.mTaskStackListeners.get(size13).onActivityRequestedOrientationChanged(message.arg1);
                            }
                            break;
                        case 16:
                            for (int size14 = this.mTaskStackListeners.size() - 1; size14 >= 0; size14--) {
                                this.mTaskStackListeners.get(size14).getClass();
                            }
                            break;
                        case 17:
                            for (int size15 = this.mTaskStackListeners.size() - 1; size15 >= 0; size15--) {
                                TaskStackChangeListener taskStackChangeListener3 = this.mTaskStackListeners.get(size15);
                                taskStackChangeListener3.getClass();
                            }
                            break;
                        case 18:
                            for (int size16 = this.mTaskStackListeners.size() - 1; size16 >= 0; size16--) {
                                this.mTaskStackListeners.get(size16).getClass();
                            }
                            break;
                        case 19:
                            for (int size17 = this.mTaskStackListeners.size() - 1; size17 >= 0; size17--) {
                                this.mTaskStackListeners.get(size17).getClass();
                            }
                            break;
                        case 20:
                            for (int size18 = this.mTaskStackListeners.size() - 1; size18 >= 0; size18--) {
                                this.mTaskStackListeners.get(size18).getClass();
                            }
                            break;
                        case 21:
                            for (int size19 = this.mTaskStackListeners.size() - 1; size19 >= 0; size19--) {
                                this.mTaskStackListeners.get(size19).getClass();
                            }
                            break;
                        case 22:
                            for (int size20 = this.mTaskStackListeners.size() - 1; size20 >= 0; size20--) {
                                this.mTaskStackListeners.get(size20).getClass();
                            }
                            break;
                        case 23:
                            for (int size21 = this.mTaskStackListeners.size() - 1; size21 >= 0; size21--) {
                                this.mTaskStackListeners.get(size21).onLockTaskModeChanged(message.arg1);
                            }
                            break;
                        case 24:
                            Trace.beginSection("onTaskSnapshotReleased");
                            for (int size22 = this.mTaskStackListeners.size() - 1; size22 >= 0; size22--) {
                                this.mTaskStackListeners.get(size22).getClass();
                            }
                            Trace.endSection();
                            break;
                        case 25:
                            for (int size23 = this.mTaskStackListeners.size() - 1; size23 >= 0; size23--) {
                                this.mTaskStackListeners.get(size23).getClass();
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
            this.mHandler.sendEmptyMessage(7);
        }

        public void onActivityForcedResizable(String str, int i, int i2) {
            this.mHandler.obtainMessage(6, i, i2, str).sendToTarget();
        }

        public void onActivityLaunchOnSecondaryDisplayFailed(ActivityManager.RunningTaskInfo runningTaskInfo, int i) {
            this.mHandler.obtainMessage(11, i, 0, runningTaskInfo).sendToTarget();
        }

        public void onActivityLaunchOnSecondaryDisplayRerouted(ActivityManager.RunningTaskInfo runningTaskInfo, int i) {
            this.mHandler.obtainMessage(16, i, 0, runningTaskInfo).sendToTarget();
        }

        public void onActivityPinned(String str, int i, int i2, int i3) {
            this.mHandler.removeMessages(3);
            Handler handler = this.mHandler;
            PinnedActivityInfo pinnedActivityInfo = new PinnedActivityInfo();
            pinnedActivityInfo.mPackageName = str;
            VarHandle.storeStoreFence();
            handler.obtainMessage(3, pinnedActivityInfo).sendToTarget();
        }

        public void onActivityRequestedOrientationChanged(int i, int i2) {
            this.mHandler.obtainMessage(15, i, i2).sendToTarget();
        }

        public void onActivityRestartAttempt(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, boolean z2, boolean z3) {
            SomeArgs someArgsObtain = SomeArgs.obtain();
            someArgsObtain.arg1 = runningTaskInfo;
            someArgsObtain.argi1 = z ? 1 : 0;
            someArgsObtain.argi2 = z2 ? 1 : 0;
            someArgsObtain.argi3 = z3 ? 1 : 0;
            this.mHandler.removeMessages(4);
            this.mHandler.obtainMessage(4, someArgsObtain).sendToTarget();
        }

        public void onActivityRotation(int i) {
            this.mHandler.obtainMessage(22, i, 0).sendToTarget();
        }

        public void onActivityUnpinned() {
            this.mHandler.removeMessages(10);
            this.mHandler.sendEmptyMessage(10);
        }

        public void onBackPressedOnTaskRoot(ActivityManager.RunningTaskInfo runningTaskInfo) {
            this.mHandler.obtainMessage(17, runningTaskInfo).sendToTarget();
        }

        public void onLockTaskModeChanged(int i) {
            this.mHandler.obtainMessage(23, i, 0).sendToTarget();
        }

        public void onRecentTaskListFrozenChanged(boolean z) {
            this.mHandler.obtainMessage(20, z ? 1 : 0, 0).sendToTarget();
        }

        public void onRecentTaskListUpdated() {
            this.mHandler.obtainMessage(19).sendToTarget();
        }

        public void onRecentTaskRemovedForAddTask(int i) {
            this.mHandler.obtainMessage(25, i, 0).sendToTarget();
        }

        public void onTaskCreated(int i, ComponentName componentName) {
            this.mHandler.obtainMessage(12, i, 0, componentName).sendToTarget();
        }

        public void onTaskDescriptionChanged(ActivityManager.RunningTaskInfo runningTaskInfo) {
            this.mHandler.obtainMessage(21, runningTaskInfo).sendToTarget();
        }

        public void onTaskDisplayChanged(int i, int i2) {
            this.mHandler.obtainMessage(18, i, i2).sendToTarget();
        }

        public void onTaskMovedToFront(ActivityManager.RunningTaskInfo runningTaskInfo) {
            this.mHandler.obtainMessage(14, runningTaskInfo).sendToTarget();
        }

        public void onTaskProfileLocked(ActivityManager.RunningTaskInfo runningTaskInfo, int i) {
            this.mHandler.obtainMessage(8, i, 0, runningTaskInfo).sendToTarget();
        }

        public void onTaskRemoved(int i) {
            this.mHandler.obtainMessage(13, i, 0).sendToTarget();
        }

        public void onTaskStackChanged() {
            synchronized (this.mTaskStackListeners) {
                this.mTmpListeners.addAll(this.mTaskStackListeners);
            }
            int size = this.mTmpListeners.size() - 1;
            while (true) {
                List<TaskStackChangeListener> list = this.mTmpListeners;
                if (size < 0) {
                    list.clear();
                    this.mHandler.removeMessages(1);
                    this.mHandler.sendEmptyMessage(1);
                    return;
                }
                list.get(size).onTaskStackChangedBackground();
                size--;
            }
        }

        public void removeListener(TaskStackChangeListener taskStackChangeListener) {
            boolean zIsEmpty;
            synchronized (this.mTaskStackListeners) {
                this.mTaskStackListeners.remove(taskStackChangeListener);
                zIsEmpty = this.mTaskStackListeners.isEmpty();
            }
            if (zIsEmpty && this.mRegistered) {
                try {
                    ActivityTaskManager.getService().unregisterTaskStackListener(this);
                    this.mRegistered = false;
                } catch (Exception e) {
                    TaskStackChangeListeners taskStackChangeListeners = TaskStackChangeListeners.INSTANCE;
                    Log.w("TaskStackChangeListeners", "Failed to call unregisterTaskStackListener", e);
                }
                TaskSnapshotManager.getInstance().unregisterTaskSnapshotListener(this.mTaskSnapshotListener);
            }
        }

        public /* synthetic */ Impl(TaskStackChangeListeners taskStackChangeListeners, TestSyncHandler testSyncHandler) {
            this(taskStackChangeListeners, (Handler) testSyncHandler);
        }

        public /* synthetic */ Impl(TaskStackChangeListeners taskStackChangeListeners, Looper looper, int i) {
            this(taskStackChangeListeners, looper);
        }

        private Impl(TaskStackChangeListeners taskStackChangeListeners, Handler handler) {
            this.mTaskStackListeners = new ArrayList();
            this.mTmpListeners = new ArrayList();
            this.mTaskSnapshotListener = new TaskSnapshotListenerImpl();
            this.mThumbnail = null;
            this.mHandler = handler;
        }
    }
}
