package com.android.wm.shell.windowdecor;

import android.annotation.NonNull;
import android.app.ActivityManager;
import android.app.ActivityTaskManager;
import android.app.IActivityTaskManager;
import android.content.Context;
import android.hardware.input.InputManager;
import android.os.Handler;
import android.os.RemoteException;
import android.os.SystemClock;
import android.os.UserHandle;
import android.util.Log;
import android.util.SparseArray;
import android.view.InsetsState;
import android.view.KeyEvent;
import android.view.SurfaceControl;
import android.view.View;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import androidx.window.area.WindowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticOutline0;
import com.android.wm.shell.R;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayInsetsController;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.freeform.FreeformTaskTransitionStarter;
import com.android.wm.shell.shared.FocusTransitionListener;
import com.android.wm.shell.shared.annotations.ShellBackgroundThread;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.FocusTransitionObserver;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.common.viewhost.WindowDecorViewHost;
import com.android.wm.shell.windowdecor.common.viewhost.WindowDecorViewHostSupplier;
import java.lang.invoke.VarHandle;
import java.util.stream.Stream;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class CarWindowDecorViewModel implements WindowDecorViewModel, FocusTransitionListener, DisplayInsetsController.OnInsetsChangedListener {
    private static final String TAG = "CarWindowDecorViewModel";

    @ShellBackgroundThread
    private final ShellExecutor mBgExecutor;
    private final Context mContext;
    private final DisplayController mDisplayController;
    private final DisplayInsetsController mDisplayInsetsController;
    private final FocusTransitionObserver mFocusTransitionObserver;

    @NonNull
    @ShellMainThread
    private final Handler mHandler;
    private final ShellExecutor mMainExecutor;
    private final SyncTransactionQueue mSyncQueue;
    private final ShellTaskOrganizer mTaskOrganizer;

    @NonNull
    private final Transitions mTransitions;
    private final WindowDecorViewHostSupplier<WindowDecorViewHost> mWindowDecorViewHostSupplier;
    private final SparseArray<CarWindowDecoration> mWindowDecorByTaskId = new SparseArray<>();
    private final IActivityTaskManager mActivityTaskManager = ActivityTaskManager.getService();

    public CarWindowDecorViewModel(Context context, @NonNull @ShellMainThread Handler handler, @NonNull Transitions transitions, @ShellMainThread ShellExecutor shellExecutor, @ShellBackgroundThread ShellExecutor shellExecutor2, ShellInit shellInit, ShellTaskOrganizer shellTaskOrganizer, DisplayController displayController, DisplayInsetsController displayInsetsController, SyncTransactionQueue syncTransactionQueue, FocusTransitionObserver focusTransitionObserver, WindowDecorViewHostSupplier<WindowDecorViewHost> windowDecorViewHostSupplier) {
        this.mContext = context;
        this.mHandler = handler;
        this.mTransitions = transitions;
        this.mMainExecutor = shellExecutor;
        this.mBgExecutor = shellExecutor2;
        this.mTaskOrganizer = shellTaskOrganizer;
        this.mDisplayController = displayController;
        this.mDisplayInsetsController = displayInsetsController;
        this.mFocusTransitionObserver = focusTransitionObserver;
        this.mSyncQueue = syncTransactionQueue;
        this.mWindowDecorViewHostSupplier = windowDecorViewHostSupplier;
        CarWindowDecorViewModel$$ExternalSyntheticLambda0 carWindowDecorViewModel$$ExternalSyntheticLambda0 = new CarWindowDecorViewModel$$ExternalSyntheticLambda0();
        carWindowDecorViewModel$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(carWindowDecorViewModel$$ExternalSyntheticLambda0, this);
        displayInsetsController.addGlobalInsetsChangedListener(this);
    }

    private void createWindowDecoration(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        CarWindowDecoration carWindowDecoration = this.mWindowDecorByTaskId.get(runningTaskInfo.taskId);
        if (carWindowDecoration != null) {
            carWindowDecoration.close();
        }
        Context context = this.mContext;
        CarWindowDecoration carWindowDecoration2 = new CarWindowDecoration(context, this.mHandler, this.mTransitions, context.createContextAsUser(UserHandle.of(runningTaskInfo.userId), 0), this.mDisplayController, this.mTaskOrganizer, runningTaskInfo, surfaceControl, this.mBgExecutor, this.mWindowDecorViewHostSupplier, new ButtonClickListener(this, runningTaskInfo, 0));
        this.mWindowDecorByTaskId.put(runningTaskInfo.taskId, carWindowDecoration2);
        carWindowDecoration2.relayout(runningTaskInfo, transaction, transaction2, shouldShowWindowDecor(runningTaskInfo));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$insetsChanged$0(ActivityManager.RunningTaskInfo runningTaskInfo) {
        return runningTaskInfo.isVisible && runningTaskInfo.isRunning;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$insetsChanged$1(SurfaceControl.Transaction transaction, ActivityManager.RunningTaskInfo runningTaskInfo) {
        CarWindowDecoration carWindowDecoration = this.mWindowDecorByTaskId.get(runningTaskInfo.taskId);
        if (carWindowDecoration != null) {
            carWindowDecoration.relayout(runningTaskInfo, transaction, transaction);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onInit() {
        this.mFocusTransitionObserver.setLocalFocusTransitionListener(this, this.mMainExecutor);
    }

    @Override // com.android.wm.shell.windowdecor.WindowDecorViewModel
    public void destroyWindowDecoration(ActivityManager.RunningTaskInfo runningTaskInfo) {
        CarWindowDecoration carWindowDecoration = (CarWindowDecoration) this.mWindowDecorByTaskId.removeReturnOld(runningTaskInfo.taskId);
        if (carWindowDecoration == null) {
            return;
        }
        carWindowDecoration.close();
    }

    @Override // com.android.wm.shell.common.DisplayInsetsController.OnInsetsChangedListener
    public void insetsChanged(int i, InsetsState insetsState) {
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        try {
            Stream streamFilter = this.mActivityTaskManager.getTasks(Integer.MAX_VALUE, false, false, i).stream().filter(new CarWindowDecorViewModel$$ExternalSyntheticLambda1());
            CarWindowDecorViewModel$$ExternalSyntheticLambda2 carWindowDecorViewModel$$ExternalSyntheticLambda2 = new CarWindowDecorViewModel$$ExternalSyntheticLambda2();
            carWindowDecorViewModel$$ExternalSyntheticLambda2.f$0 = this;
            carWindowDecorViewModel$$ExternalSyntheticLambda2.f$1 = transaction;
            VarHandle.storeStoreFence();
            streamFilter.forEach(carWindowDecorViewModel$$ExternalSyntheticLambda2);
        } catch (RemoteException unused) {
            WindowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticOutline0.m(i, "Cannot update decoration on inset change on displayId: ", TAG);
        }
    }

    @Override // com.android.wm.shell.shared.FocusTransitionListener
    public void onFocusedTaskChanged(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, boolean z2) {
    }

    @Override // com.android.wm.shell.windowdecor.WindowDecorViewModel
    public void onTaskChanging(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        CarWindowDecoration carWindowDecoration = this.mWindowDecorByTaskId.get(runningTaskInfo.taskId);
        if (!shouldShowWindowDecor(runningTaskInfo)) {
            if (carWindowDecoration != null) {
                destroyWindowDecoration(runningTaskInfo);
            }
        } else if (carWindowDecoration == null) {
            createWindowDecoration(runningTaskInfo, surfaceControl, transaction, transaction2);
        } else {
            carWindowDecoration.relayout(runningTaskInfo, transaction, transaction2);
        }
    }

    @Override // com.android.wm.shell.windowdecor.WindowDecorViewModel
    public void onTaskClosing(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        CarWindowDecoration carWindowDecoration = this.mWindowDecorByTaskId.get(runningTaskInfo.taskId);
        if (carWindowDecoration == null) {
            return;
        }
        carWindowDecoration.relayout(runningTaskInfo, transaction, transaction2);
    }

    @Override // com.android.wm.shell.windowdecor.WindowDecorViewModel
    public void onTaskInfoChanged(ActivityManager.RunningTaskInfo runningTaskInfo) {
        CarWindowDecoration carWindowDecoration = this.mWindowDecorByTaskId.get(runningTaskInfo.taskId);
        if (carWindowDecoration == null) {
            return;
        }
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        carWindowDecoration.relayout(runningTaskInfo, transaction, transaction, shouldShowWindowDecor(runningTaskInfo));
    }

    @Override // com.android.wm.shell.windowdecor.WindowDecorViewModel
    public boolean onTaskOpening(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        createWindowDecoration(runningTaskInfo, surfaceControl, transaction, transaction2);
        return true;
    }

    @Override // com.android.wm.shell.windowdecor.WindowDecorViewModel
    public void onTaskVanished(ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (this.mTaskOrganizer.getRunningTaskInfo(runningTaskInfo.taskId) == null) {
            destroyWindowDecoration(runningTaskInfo);
        }
    }

    @Override // com.android.wm.shell.windowdecor.WindowDecorViewModel
    public void setFreeformTaskTransitionStarter(FreeformTaskTransitionStarter freeformTaskTransitionStarter) {
    }

    @Override // com.android.wm.shell.windowdecor.WindowDecorViewModel
    public void setSplitScreenController(SplitScreenController splitScreenController) {
    }

    public abstract boolean shouldShowWindowDecor(ActivityManager.RunningTaskInfo runningTaskInfo);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class ButtonClickListener implements View.OnClickListener {
        private final int mDisplayId;
        private final WindowContainerToken mTaskToken;

        private ButtonClickListener(ActivityManager.RunningTaskInfo runningTaskInfo) {
            this.mTaskToken = runningTaskInfo.token;
            this.mDisplayId = runningTaskInfo.displayId;
        }

        private void sendBackEvent(int i, int i2) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            KeyEvent keyEvent = new KeyEvent(jUptimeMillis, jUptimeMillis, i, 4, 0, 0, -1, 0, 72, 257);
            keyEvent.setDisplayId(i2);
            if (((InputManager) CarWindowDecorViewModel.this.mContext.getSystemService(InputManager.class)).injectInputEvent(keyEvent, 0)) {
                return;
            }
            Log.e(CarWindowDecorViewModel.TAG, "Inject input event fail");
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int id = view.getId();
            if (id == R.id.close_window) {
                WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
                windowContainerTransaction.removeTask(this.mTaskToken);
                CarWindowDecorViewModel.this.mSyncQueue.queue(windowContainerTransaction);
            } else if (id == R.id.back_button) {
                sendBackEvent(0, this.mDisplayId);
                sendBackEvent(1, this.mDisplayId);
            }
        }

        public /* synthetic */ ButtonClickListener(CarWindowDecorViewModel carWindowDecorViewModel, ActivityManager.RunningTaskInfo runningTaskInfo, int i) {
            this(runningTaskInfo);
        }
    }
}
