package com.android.wm.shell.startingsurface;

import android.annotation.NonNull;
import android.os.IBinder;
import android.os.RemoteException;
import android.window.StartingWindowInfo;
import android.window.TaskSnapshot;
import android.window.TaskSnapshotManager;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.startingsurface.StartingSurfaceDrawer;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
class SnapshotWindowCreator {
    private static final float REDRAW_HIGH_RES_SCALE_THRESHOLD = 0.5f;
    private final ShellExecutor mBgExecutor;
    private final float mLowResSnapshotScale;
    private final ShellExecutor mMainExecutor;
    private final StartingSurfaceDrawer.StartingWindowRecordManager mStartingWindowRecordManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class SnapshotWindowRecord extends StartingSurfaceDrawer.SnapshotRecord {
        private ShellExecutor mBgExecutor;
        private Runnable mRedrawSnapshotCallback;
        private final TaskSnapshotWindow mTaskSnapshotWindow;

        public SnapshotWindowRecord(TaskSnapshotWindow taskSnapshotWindow, int i, ShellExecutor shellExecutor, int i2, StartingSurfaceDrawer.StartingWindowRecordManager startingWindowRecordManager) {
            super(i, shellExecutor, i2, startingWindowRecordManager);
            this.mTaskSnapshotWindow = taskSnapshotWindow;
            this.mBGColor = taskSnapshotWindow.getBackgroundColor();
        }

        @Override // com.android.wm.shell.startingsurface.StartingSurfaceDrawer.SnapshotRecord
        public boolean hasImeSurface() {
            return this.mTaskSnapshotWindow.hasImeSurface();
        }

        @Override // com.android.wm.shell.startingsurface.StartingSurfaceDrawer.SnapshotRecord
        public void removeImmediately() {
            Runnable runnable;
            super.removeImmediately();
            this.mTaskSnapshotWindow.removeImmediately();
            ShellExecutor shellExecutor = this.mBgExecutor;
            if (shellExecutor == null || (runnable = this.mRedrawSnapshotCallback) == null) {
                return;
            }
            shellExecutor.removeCallbacks(runnable);
            this.mRedrawSnapshotCallback = null;
        }

        public void scheduleRedrawSnapshot(@NonNull ShellExecutor shellExecutor, @NonNull Runnable runnable) {
            this.mBgExecutor = shellExecutor;
            this.mRedrawSnapshotCallback = runnable;
            shellExecutor.execute(runnable);
        }
    }

    public SnapshotWindowCreator(float f, ShellExecutor shellExecutor, ShellExecutor shellExecutor2, StartingSurfaceDrawer.StartingWindowRecordManager startingWindowRecordManager) {
        this.mLowResSnapshotScale = f;
        this.mMainExecutor = shellExecutor;
        this.mBgExecutor = shellExecutor2;
        this.mStartingWindowRecordManager = startingWindowRecordManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$makeTaskSnapshotWindow$0(int i) {
        this.mStartingWindowRecordManager.removeWindow(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$makeTaskSnapshotWindow$1(int i, SnapshotWindowRecord snapshotWindowRecord, TaskSnapshotWindow taskSnapshotWindow, TaskSnapshot taskSnapshot, StartingWindowInfo startingWindowInfo) {
        if (this.mStartingWindowRecordManager.getRecord(i) != snapshotWindowRecord) {
            taskSnapshot.closeBuffer();
            return;
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_STARTING_WINDOW_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_STARTING_WINDOW, 455497039947378845L, 1L, Long.valueOf(i));
        }
        taskSnapshotWindow.redrawSnapshot(taskSnapshot, startingWindowInfo.taskBounds);
    }

    private /* synthetic */ void lambda$makeTaskSnapshotWindow$2(int i, SnapshotWindowRecord snapshotWindowRecord, TaskSnapshotWindow taskSnapshotWindow, StartingWindowInfo startingWindowInfo) {
        try {
            TaskSnapshot taskSnapshot = TaskSnapshotManager.getInstance().getTaskSnapshot(i, 1);
            if (taskSnapshot != null) {
                ShellExecutor shellExecutor = this.mMainExecutor;
                SnapshotWindowCreator$$ExternalSyntheticLambda1 snapshotWindowCreator$$ExternalSyntheticLambda1 = new SnapshotWindowCreator$$ExternalSyntheticLambda1();
                snapshotWindowCreator$$ExternalSyntheticLambda1.f$0 = this;
                snapshotWindowCreator$$ExternalSyntheticLambda1.f$1 = i;
                snapshotWindowCreator$$ExternalSyntheticLambda1.f$2 = snapshotWindowRecord;
                snapshotWindowCreator$$ExternalSyntheticLambda1.f$3 = taskSnapshotWindow;
                snapshotWindowCreator$$ExternalSyntheticLambda1.f$4 = taskSnapshot;
                snapshotWindowCreator$$ExternalSyntheticLambda1.f$5 = startingWindowInfo;
                VarHandle.storeStoreFence();
                shellExecutor.execute(snapshotWindowCreator$$ExternalSyntheticLambda1);
            }
        } catch (RemoteException unused) {
        }
    }

    public void makeTaskSnapshotWindow(StartingWindowInfo startingWindowInfo, TaskSnapshot taskSnapshot) {
        int i = startingWindowInfo.taskInfo.taskId;
        this.mStartingWindowRecordManager.removeWindow(i);
        IBinder iBinder = startingWindowInfo.appToken;
        ShellExecutor shellExecutor = this.mMainExecutor;
        SnapshotWindowCreator$$ExternalSyntheticLambda0 snapshotWindowCreator$$ExternalSyntheticLambda0 = new SnapshotWindowCreator$$ExternalSyntheticLambda0();
        snapshotWindowCreator$$ExternalSyntheticLambda0.f$0 = this;
        snapshotWindowCreator$$ExternalSyntheticLambda0.f$1 = i;
        VarHandle.storeStoreFence();
        TaskSnapshotWindow taskSnapshotWindowCreate = TaskSnapshotWindow.create(startingWindowInfo, iBinder, taskSnapshot, shellExecutor, snapshotWindowCreator$$ExternalSyntheticLambda0);
        if (taskSnapshotWindowCreate != null) {
            this.mStartingWindowRecordManager.addRecord(i, new SnapshotWindowRecord(taskSnapshotWindowCreate, startingWindowInfo.taskInfo.topActivityType, this.mMainExecutor, i, this.mStartingWindowRecordManager));
        }
    }
}
