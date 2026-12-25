package com.android.wm.shell.startingsurface;

import android.annotation.NonNull;
import android.app.ActivityManager;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.RemoteException;
import android.os.Trace;
import android.view.IWindowSession;
import android.view.SurfaceControl;
import android.view.ViewRootImpl;
import android.view.WindowManager;
import android.view.WindowManagerGlobal;
import android.view.WindowRelayoutResult;
import android.window.SnapshotDrawerUtils;
import android.window.TaskSnapshot;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.internal.view.BaseIWindow;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.oplus.uifirst.OplusUIFirstManager;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class TaskSnapshotWindow {
    private static final String TAG = "ShellStartingWindow";
    private static final String TITLE_FORMAT = "SnapshotStartingWindow for taskId=";
    private final Paint mBackgroundPaint;
    private final Runnable mClearWindowHandler;
    private boolean mHasDrawn;
    private final boolean mHasImeSurface;
    private final WindowManager.LayoutParams mLayoutParams;
    private final int mOrientationOnCreation;
    private SurfaceControl mRootSurface;
    private int mSeqId;
    private final IWindowSession mSession;
    private final ShellExecutor mSplashScreenExecutor;
    private final Window mWindow;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class Window extends BaseIWindow {
        private final WeakReference<TaskSnapshotWindow> mOuter;

        public Window(TaskSnapshotWindow taskSnapshotWindow) {
            this.mOuter = new WeakReference<>(taskSnapshotWindow);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$resized$0(WindowRelayoutResult windowRelayoutResult, TaskSnapshotWindow taskSnapshotWindow, boolean z) {
            boolean z2 = (windowRelayoutResult.mergedConfiguration == null || taskSnapshotWindow.mOrientationOnCreation == windowRelayoutResult.mergedConfiguration.getMergedConfiguration().orientation) ? false : true;
            if (z2) {
                taskSnapshotWindow.clearWindowSynced();
            } else if (!ViewRootImpl.NoPreloadHolder.sAlwaysSeqId && z && taskSnapshotWindow.mHasDrawn) {
                taskSnapshotWindow.reportDrawn();
            }
            if (!ViewRootImpl.NoPreloadHolder.sAlwaysSeqId || windowRelayoutResult.syncSeqId <= taskSnapshotWindow.mSeqId) {
                return;
            }
            taskSnapshotWindow.mSeqId = windowRelayoutResult.syncSeqId;
            if (taskSnapshotWindow.mHasDrawn || z2) {
                taskSnapshotWindow.reportDrawn();
            }
        }

        public void resized(WindowRelayoutResult windowRelayoutResult, boolean z, boolean z2, int i, boolean z3, boolean z4) {
            TaskSnapshotWindow taskSnapshotWindow = this.mOuter.get();
            if (taskSnapshotWindow == null) {
                return;
            }
            ShellExecutor shellExecutor = taskSnapshotWindow.mSplashScreenExecutor;
            TaskSnapshotWindow$Window$$ExternalSyntheticLambda0 taskSnapshotWindow$Window$$ExternalSyntheticLambda0 = new TaskSnapshotWindow$Window$$ExternalSyntheticLambda0();
            taskSnapshotWindow$Window$$ExternalSyntheticLambda0.f$0 = windowRelayoutResult;
            taskSnapshotWindow$Window$$ExternalSyntheticLambda0.f$1 = taskSnapshotWindow;
            taskSnapshotWindow$Window$$ExternalSyntheticLambda0.f$2 = z;
            VarHandle.storeStoreFence();
            shellExecutor.execute(taskSnapshotWindow$Window$$ExternalSyntheticLambda0);
        }
    }

    public TaskSnapshotWindow(TaskSnapshot taskSnapshot, ActivityManager.TaskDescription taskDescription, int i, Runnable runnable, ShellExecutor shellExecutor, WindowManager.LayoutParams layoutParams) {
        Paint paint = new Paint();
        this.mBackgroundPaint = paint;
        this.mSeqId = -1;
        this.mSplashScreenExecutor = shellExecutor;
        IWindowSession windowSession = WindowManagerGlobal.getWindowSession();
        this.mSession = windowSession;
        Window window = new Window(this);
        this.mWindow = window;
        window.setSession(windowSession);
        int backgroundColor = taskDescription.getBackgroundColor();
        paint.setColor(backgroundColor != 0 ? backgroundColor : -1);
        this.mOrientationOnCreation = i;
        this.mClearWindowHandler = runnable;
        this.mHasImeSurface = taskSnapshot.hasImeSurface();
        this.mLayoutParams = layoutParams;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearWindowSynced() {
        this.mSplashScreenExecutor.executeDelayed(this.mClearWindowHandler, 0L);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x017d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.android.wm.shell.startingsurface.TaskSnapshotWindow create(android.window.StartingWindowInfo r25, android.os.IBinder r26, android.window.TaskSnapshot r27, com.android.wm.shell.common.ShellExecutor r28, @android.annotation.NonNull java.lang.Runnable r29) {
        /*
            Method dump skipped, instructions count: 513
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.startingsurface.TaskSnapshotWindow.create(android.window.StartingWindowInfo, android.os.IBinder, android.window.TaskSnapshot, com.android.wm.shell.common.ShellExecutor, java.lang.Runnable):com.android.wm.shell.startingsurface.TaskSnapshotWindow");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$create$0(TaskSnapshotWindow taskSnapshotWindow, WindowManager.LayoutParams layoutParams, SurfaceControl surfaceControl) {
        try {
            try {
                Trace.traceBegin(32L, "TaskSnapshot#relayoutAsync2");
                taskSnapshotWindow.mSession.relayoutAsync2(taskSnapshotWindow.mWindow, layoutParams, -1, -1, 0, 0, 0, 0, surfaceControl);
                taskSnapshotWindow.mHasDrawn = true;
                taskSnapshotWindow.reportDrawn();
            } catch (Throwable unused) {
                taskSnapshotWindow.clearWindowSynced();
            }
        } finally {
            Trace.traceEnd(32L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reportDrawn() {
        try {
            if (!WindowManager.useClientSurface()) {
                OplusUIFirstManager.getInstance().setBinderThreadUxFlag(-1, 2);
            }
            this.mSession.finishDrawing(this.mWindow, (SurfaceControl.Transaction) null, ViewRootImpl.NoPreloadHolder.sAlwaysSeqId ? this.mSeqId : Integer.MAX_VALUE);
            if (WindowManager.useClientSurface()) {
                return;
            }
            OplusUIFirstManager.getInstance().setBinderThreadUxFlag(-1, 0);
        } catch (RemoteException unused) {
            clearWindowSynced();
        }
    }

    public int getBackgroundColor() {
        return this.mBackgroundPaint.getColor();
    }

    public boolean hasImeSurface() {
        return this.mHasImeSurface;
    }

    public void redrawSnapshot(@NonNull TaskSnapshot taskSnapshot, @NonNull Rect rect) {
        SurfaceControl surfaceControl = this.mRootSurface;
        if (surfaceControl == null || !surfaceControl.isValid()) {
            return;
        }
        SnapshotDrawerUtils.drawSnapshotOnSurface(this.mLayoutParams, this.mRootSurface, taskSnapshot, rect, false);
        this.mRootSurface.release();
    }

    public void removeImmediately() {
        SurfaceControl surfaceControl = this.mRootSurface;
        if (surfaceControl != null && surfaceControl.isValid()) {
            this.mRootSurface.release();
        }
        try {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_STARTING_WINDOW_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_STARTING_WINDOW, -2148041522326587115L, 3L, Boolean.valueOf(this.mHasDrawn));
            }
            this.mSession.remove(this.mWindow.asBinder());
        } catch (RemoteException unused) {
        }
    }
}
