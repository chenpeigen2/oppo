package com.android.wm.shell.transition;

import android.annotation.NonNull;
import android.app.ActivityManager;
import android.os.RemoteException;
import android.util.ArraySet;
import android.util.IndentingPrintWriter;
import android.util.Slog;
import android.util.SparseArray;
import android.window.DesktopExperienceFlags;
import android.window.TransitionInfo;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.FocusTransitionListener;
import com.android.wm.shell.shared.IFocusTransitionListener;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellInit;
import com.oplus.transition.ShellContinuousTransitionController;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class FocusTransitionObserver {
    private static final String TAG = "FocusTransitionObserver";
    private int mFocusedDisplayId;
    private final SparseArray<ActivityManager.RunningTaskInfo> mFocusedTaskOnDisplay;
    private final Map<FocusTransitionListener, Executor> mLocalListeners;
    private IFocusTransitionListener mRemoteListener;
    private final ShellCommandHandler mShellCommandHandler;
    private final ArraySet<ActivityManager.RunningTaskInfo> mTmpTasksToBeNotified;

    public FocusTransitionObserver(@NonNull ShellInit shellInit, @NonNull ShellCommandHandler shellCommandHandler) {
        this.mLocalListeners = new HashMap();
        this.mFocusedDisplayId = 0;
        this.mFocusedTaskOnDisplay = new SparseArray<>();
        this.mTmpTasksToBeNotified = new ArraySet<>();
        this.mShellCommandHandler = shellCommandHandler;
        FocusTransitionObserver$$ExternalSyntheticLambda0 focusTransitionObserver$$ExternalSyntheticLambda0 = new FocusTransitionObserver$$ExternalSyntheticLambda0();
        focusTransitionObserver$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(focusTransitionObserver$$ExternalSyntheticLambda0, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyFocusedDisplayChanged$3(FocusTransitionListener focusTransitionListener) {
        focusTransitionListener.onFocusedDisplayChanged(this.mFocusedDisplayId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyFocusedDisplayChanged$4(FocusTransitionListener focusTransitionListener, Executor executor) {
        FocusTransitionObserver$$ExternalSyntheticLambda4 focusTransitionObserver$$ExternalSyntheticLambda4 = new FocusTransitionObserver$$ExternalSyntheticLambda4(1);
        focusTransitionObserver$$ExternalSyntheticLambda4.f$0 = this;
        focusTransitionObserver$$ExternalSyntheticLambda4.f$1 = focusTransitionListener;
        VarHandle.storeStoreFence();
        executor.execute(focusTransitionObserver$$ExternalSyntheticLambda4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$notifyTaskFocusChanged$2(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, boolean z2, FocusTransitionListener focusTransitionListener, Executor executor) {
        FocusTransitionObserver$$ExternalSyntheticLambda3 focusTransitionObserver$$ExternalSyntheticLambda3 = new FocusTransitionObserver$$ExternalSyntheticLambda3();
        focusTransitionObserver$$ExternalSyntheticLambda3.f$0 = focusTransitionListener;
        focusTransitionObserver$$ExternalSyntheticLambda3.f$1 = runningTaskInfo;
        focusTransitionObserver$$ExternalSyntheticLambda3.f$2 = z;
        focusTransitionObserver$$ExternalSyntheticLambda3.f$3 = z2;
        VarHandle.storeStoreFence();
        executor.execute(focusTransitionObserver$$ExternalSyntheticLambda3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setLocalFocusTransitionListener$0(FocusTransitionListener focusTransitionListener) {
        focusTransitionListener.onFocusedDisplayChanged(this.mFocusedDisplayId);
        ArraySet<ActivityManager.RunningTaskInfo> arraySet = this.mTmpTasksToBeNotified;
        FocusTransitionObserver$$ExternalSyntheticLambda5 focusTransitionObserver$$ExternalSyntheticLambda5 = new FocusTransitionObserver$$ExternalSyntheticLambda5();
        focusTransitionObserver$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        arraySet.forEach(focusTransitionObserver$$ExternalSyntheticLambda5);
    }

    private void notifyFocusedDisplayChanged() {
        notifyFocusedDisplayChangedToRemote();
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -8798334817829833457L, 4L, String.valueOf(TAG), Long.valueOf(this.mFocusedDisplayId));
        }
        Map<FocusTransitionListener, Executor> map = this.mLocalListeners;
        FocusTransitionObserver$$ExternalSyntheticLambda2 focusTransitionObserver$$ExternalSyntheticLambda2 = new FocusTransitionObserver$$ExternalSyntheticLambda2(1);
        focusTransitionObserver$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        map.forEach(focusTransitionObserver$$ExternalSyntheticLambda2);
    }

    private void notifyFocusedDisplayChangedToRemote() {
        IFocusTransitionListener iFocusTransitionListener = this.mRemoteListener;
        if (iFocusTransitionListener != null) {
            try {
                iFocusTransitionListener.onFocusedDisplayChanged(this.mFocusedDisplayId);
            } catch (RemoteException e) {
                Slog.w(TAG, "Failed call notifyFocusedDisplayChangedToRemote", e);
            }
        }
    }

    private void notifyFocusedTaskChangedToRemote(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, boolean z2) {
        IFocusTransitionListener iFocusTransitionListener = this.mRemoteListener;
        if (iFocusTransitionListener != null) {
            try {
                iFocusTransitionListener.onFocusedTaskChanged(runningTaskInfo, z, z2);
            } catch (RemoteException e) {
                Slog.w(TAG, "Failed call notifyFocusedTaskChangedToRemote", e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyTaskFocusChanged(ActivityManager.RunningTaskInfo runningTaskInfo) {
        boolean zIsFocusedOnDisplay = isFocusedOnDisplay(runningTaskInfo);
        boolean zHasGlobalFocus = hasGlobalFocus(runningTaskInfo);
        notifyFocusedTaskChangedToRemote(runningTaskInfo, zIsFocusedOnDisplay, zHasGlobalFocus);
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -3705321007476886504L, 244L, String.valueOf(TAG), Long.valueOf(runningTaskInfo.taskId), Boolean.valueOf(zIsFocusedOnDisplay), Boolean.valueOf(zHasGlobalFocus));
        }
        Map<FocusTransitionListener, Executor> map = this.mLocalListeners;
        FocusTransitionObserver$$ExternalSyntheticLambda1 focusTransitionObserver$$ExternalSyntheticLambda1 = new FocusTransitionObserver$$ExternalSyntheticLambda1();
        focusTransitionObserver$$ExternalSyntheticLambda1.f$0 = runningTaskInfo;
        focusTransitionObserver$$ExternalSyntheticLambda1.f$1 = zIsFocusedOnDisplay;
        focusTransitionObserver$$ExternalSyntheticLambda1.f$2 = zHasGlobalFocus;
        VarHandle.storeStoreFence();
        map.forEach(focusTransitionObserver$$ExternalSyntheticLambda1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onInit() {
        ShellCommandHandler shellCommandHandler = this.mShellCommandHandler;
        FocusTransitionObserver$$ExternalSyntheticLambda2 focusTransitionObserver$$ExternalSyntheticLambda2 = new FocusTransitionObserver$$ExternalSyntheticLambda2(0);
        focusTransitionObserver$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        shellCommandHandler.addDumpCallback(focusTransitionObserver$$ExternalSyntheticLambda2, this);
    }

    private void updateFocusedDisplay(int i) {
        ActivityManager.RunningTaskInfo runningTaskInfo = this.mFocusedTaskOnDisplay.get(this.mFocusedDisplayId);
        if (runningTaskInfo != null) {
            this.mTmpTasksToBeNotified.add(runningTaskInfo);
        }
        this.mFocusedDisplayId = i;
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -5350385579209573417L, 4L, String.valueOf(TAG), Long.valueOf(i));
        }
        notifyFocusedDisplayChanged();
        ActivityManager.RunningTaskInfo runningTaskInfo2 = this.mFocusedTaskOnDisplay.get(this.mFocusedDisplayId);
        if (runningTaskInfo2 != null) {
            this.mTmpTasksToBeNotified.add(runningTaskInfo2);
        }
    }

    private void updateFocusedTaskPerDisplay(ActivityManager.RunningTaskInfo runningTaskInfo, int i) {
        ActivityManager.RunningTaskInfo runningTaskInfo2 = this.mFocusedTaskOnDisplay.get(i);
        this.mFocusedTaskOnDisplay.put(i, runningTaskInfo);
        if ((runningTaskInfo2 != null ? runningTaskInfo2.taskId : -1) == runningTaskInfo.taskId) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -1808882389757120303L, 20L, String.valueOf(TAG), Long.valueOf(runningTaskInfo.taskId), Long.valueOf(i));
            }
        } else {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 7446406345423860584L, 20L, String.valueOf(TAG), Long.valueOf(i), Long.valueOf(runningTaskInfo.taskId));
            }
            if (runningTaskInfo2 != null) {
                this.mTmpTasksToBeNotified.add(runningTaskInfo2);
            }
            this.mTmpTasksToBeNotified.add(runningTaskInfo);
        }
    }

    public void dump(PrintWriter printWriter, String str) {
        IndentingPrintWriter indentingPrintWriter = new IndentingPrintWriter(printWriter, "    ", str);
        indentingPrintWriter.println("FocusTransitionObserver:");
        indentingPrintWriter.increaseIndent();
        indentingPrintWriter.printf("currentFocusedDisplayId=%d\n", new Object[]{Integer.valueOf(this.mFocusedDisplayId)});
        indentingPrintWriter.println("currentFocusedTaskOnDisplay:");
        indentingPrintWriter.increaseIndent();
        for (int i = 0; i < this.mFocusedTaskOnDisplay.size(); i++) {
            indentingPrintWriter.printf("Display #%d: taskId=%d topActivity=%s\n", new Object[]{Integer.valueOf(this.mFocusedTaskOnDisplay.keyAt(i)), Integer.valueOf(this.mFocusedTaskOnDisplay.valueAt(i).taskId), this.mFocusedTaskOnDisplay.valueAt(i).topActivity});
        }
    }

    public int getFocusedTaskIdOnDisplay(int i) {
        ActivityManager.RunningTaskInfo runningTaskInfo = this.mFocusedTaskOnDisplay.get(i);
        if (runningTaskInfo != null) {
            return runningTaskInfo.taskId;
        }
        return -1;
    }

    public int getGloballyFocusedDisplayId() {
        int i = this.mFocusedDisplayId;
        if (i == -1) {
            return -1;
        }
        return i;
    }

    public int getGloballyFocusedTaskId() {
        ActivityManager.RunningTaskInfo runningTaskInfo;
        int i = this.mFocusedDisplayId;
        if (i == -1 || (runningTaskInfo = this.mFocusedTaskOnDisplay.get(i)) == null) {
            return -1;
        }
        return runningTaskInfo.taskId;
    }

    public boolean hasGlobalFocus(@NonNull ActivityManager.RunningTaskInfo runningTaskInfo) {
        return runningTaskInfo.displayId == this.mFocusedDisplayId && isFocusedOnDisplay(runningTaskInfo);
    }

    public boolean isFocusedOnDisplay(@NonNull ActivityManager.RunningTaskInfo runningTaskInfo) {
        ActivityManager.RunningTaskInfo runningTaskInfo2 = this.mFocusedTaskOnDisplay.get(runningTaskInfo.displayId);
        return runningTaskInfo2 != null && runningTaskInfo2.taskId == runningTaskInfo.taskId;
    }

    public void onDisplayDisconnected(int i, int i2) {
    }

    public void setFocusedTaskIdsPerDisplay(Map<Integer, Integer> map) {
        map.clear();
        for (int i = 0; i < this.mFocusedTaskOnDisplay.size(); i++) {
            map.put(Integer.valueOf(this.mFocusedTaskOnDisplay.keyAt(i)), Integer.valueOf(this.mFocusedTaskOnDisplay.valueAt(i).taskId));
        }
    }

    public void setLocalFocusTransitionListener(FocusTransitionListener focusTransitionListener, Executor executor) {
        this.mLocalListeners.put(focusTransitionListener, executor);
        FocusTransitionObserver$$ExternalSyntheticLambda4 focusTransitionObserver$$ExternalSyntheticLambda4 = new FocusTransitionObserver$$ExternalSyntheticLambda4(0);
        focusTransitionObserver$$ExternalSyntheticLambda4.f$0 = this;
        focusTransitionObserver$$ExternalSyntheticLambda4.f$1 = focusTransitionListener;
        VarHandle.storeStoreFence();
        executor.execute(focusTransitionObserver$$ExternalSyntheticLambda4);
    }

    public void setRemoteFocusTransitionListener(Transitions transitions, IFocusTransitionListener iFocusTransitionListener) {
        this.mRemoteListener = iFocusTransitionListener;
        notifyFocusedDisplayChangedToRemote();
    }

    public void unsetLocalFocusTransitionListener(FocusTransitionListener focusTransitionListener) {
        this.mLocalListeners.remove(focusTransitionListener);
    }

    public void updateFocusState(@NonNull TransitionInfo transitionInfo) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -3956342986405300864L, 4L, String.valueOf(TAG), Long.valueOf(transitionInfo.getDebugId()));
        }
        SparseArray<ActivityManager.RunningTaskInfo> sparseArrayClone = this.mFocusedTaskOnDisplay.clone();
        ArrayList arrayList = new ArrayList();
        TransitionUtil.LeafTaskFilter leafTaskFilter = new TransitionUtil.LeafTaskFilter(transitionInfo);
        for (int i = 0; i < transitionInfo.getChanges().size(); i++) {
            TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(i);
            if (leafTaskFilter.test(change)) {
                arrayList.add(Integer.valueOf(change.getTaskInfo().taskId));
            }
        }
        List changes = transitionInfo.getChanges();
        for (int size = changes.size() - 1; size >= 0; size--) {
            TransitionInfo.Change change2 = (TransitionInfo.Change) changes.get(size);
            ActivityManager.RunningTaskInfo taskInfo = change2.getTaskInfo();
            if (taskInfo != null && arrayList.contains(Integer.valueOf(taskInfo.taskId))) {
                if ((DesktopExperienceFlags.ENABLE_INTERACTIVE_PICTURE_IN_PICTURE.isTrue() && taskInfo.isFocused) || change2.hasFlags(ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE) || change2.getMode() == 1) {
                    updateFocusedTaskPerDisplay(taskInfo, taskInfo.displayId);
                } else {
                    boolean z = (change2.getStartDisplayId() == -1 || change2.getEndDisplayId() == -1 || change2.getStartDisplayId() == change2.getEndDisplayId()) ? false : true;
                    ActivityManager.RunningTaskInfo runningTaskInfo = sparseArrayClone.get(change2.getStartDisplayId());
                    boolean z2 = runningTaskInfo != null && taskInfo.taskId == runningTaskInfo.taskId;
                    if (change2.getMode() == 6 && z && z2) {
                        updateFocusedTaskPerDisplay(taskInfo, change2.getEndDisplayId());
                    }
                }
            }
            if (change2.hasFlags(32) && change2.hasFlags(ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE) && this.mFocusedDisplayId != change2.getEndDisplayId()) {
                updateFocusedDisplay(change2.getEndDisplayId());
            }
        }
        ArraySet<ActivityManager.RunningTaskInfo> arraySet = this.mTmpTasksToBeNotified;
        FocusTransitionObserver$$ExternalSyntheticLambda5 focusTransitionObserver$$ExternalSyntheticLambda5 = new FocusTransitionObserver$$ExternalSyntheticLambda5();
        focusTransitionObserver$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        arraySet.forEach(focusTransitionObserver$$ExternalSyntheticLambda5);
        this.mTmpTasksToBeNotified.clear();
    }

    public FocusTransitionObserver() {
        this.mLocalListeners = new HashMap();
        this.mFocusedDisplayId = 0;
        this.mFocusedTaskOnDisplay = new SparseArray<>();
        this.mTmpTasksToBeNotified = new ArraySet<>();
        this.mShellCommandHandler = null;
    }
}
