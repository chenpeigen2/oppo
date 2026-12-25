package com.android.wm.shell.windowdecor;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Rect;
import android.hardware.input.InputManager;
import android.os.IBinder;
import android.os.SystemClock;
import android.util.Log;
import android.view.KeyEvent;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import com.android.wm.shell.freeform.FreeformTaskTransitionStarter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class TaskOperations {
    private static final String TAG = "TaskOperations";
    private final Context mContext;
    private final FreeformTaskTransitionStarter mTransitionStarter;

    public TaskOperations(FreeformTaskTransitionStarter freeformTaskTransitionStarter, Context context) {
        this.mTransitionStarter = freeformTaskTransitionStarter;
        this.mContext = context;
    }

    private void sendBackEvent(int i, int i2) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        KeyEvent keyEvent = new KeyEvent(jUptimeMillis, jUptimeMillis, i, 4, 0, 0, -1, 0, 72, 257);
        keyEvent.setDisplayId(i2);
        if (((InputManager) this.mContext.getSystemService(InputManager.class)).injectInputEvent(keyEvent, 0)) {
            return;
        }
        Log.e(TAG, "Inject input event fail");
    }

    public IBinder closeTask(WindowContainerToken windowContainerToken, WindowContainerTransaction windowContainerTransaction) {
        windowContainerTransaction.removeTask(windowContainerToken);
        return this.mTransitionStarter.startRemoveTransition(windowContainerTransaction);
    }

    public void injectBackKey(int i) {
        sendBackEvent(0, i);
        sendBackEvent(1, i);
    }

    public void maximizeTask(ActivityManager.RunningTaskInfo runningTaskInfo, int i) {
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        int i2 = runningTaskInfo.getWindowingMode() != 1 ? 1 : 5;
        windowContainerTransaction.setWindowingMode(runningTaskInfo.token, i2 == i ? 0 : i2);
        if (i2 == 1) {
            windowContainerTransaction.setBounds(runningTaskInfo.token, (Rect) null);
        }
        this.mTransitionStarter.startWindowingModeTransition(i2, windowContainerTransaction);
    }

    public IBinder minimizeTask(WindowContainerToken windowContainerToken, int i, boolean z, WindowContainerTransaction windowContainerTransaction) {
        windowContainerTransaction.reorder(windowContainerToken, false);
        return this.mTransitionStarter.startMinimizedModeTransition(windowContainerTransaction, i, z);
    }

    public void closeTask(WindowContainerToken windowContainerToken) {
        closeTask(windowContainerToken, new WindowContainerTransaction());
    }

    public IBinder minimizeTask(WindowContainerToken windowContainerToken, int i, boolean z) {
        return minimizeTask(windowContainerToken, i, z, new WindowContainerTransaction());
    }
}
