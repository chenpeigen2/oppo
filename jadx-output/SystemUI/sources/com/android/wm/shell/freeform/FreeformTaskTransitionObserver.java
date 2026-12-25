package com.android.wm.shell.freeform;

import android.app.ActivityManager;
import android.os.IBinder;
import android.view.SurfaceControl;
import android.window.DesktopExperienceFlags;
import android.window.TransitionInfo;
import android.window.WindowContainerToken;
import com.android.wm.shell.desktopmode.DesktopInOrderTransitionObserver;
import com.android.wm.shell.desktopmode.FreeformFallbackTransitionObserver;
import com.android.wm.shell.desktopmode.multidesks.DesksOrganizer;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.WindowDecorViewModel;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class FreeformTaskTransitionObserver implements Transitions.TransitionObserver {
    private final DesksOrganizer mDesksOrganizer;
    private final Optional<DesktopInOrderTransitionObserver> mDesktopInOrderTransitionObserver;
    private final Optional<FreeformFallbackTransitionObserver> mFreeformFallbackTransitionObserver;
    private final Optional<TaskChangeListener> mTaskChangeListener;
    private IBinder mTransientTransition;
    private final Transitions mTransitions;
    private final WindowDecorViewModel mWindowDecorViewModel;
    private final Map<IBinder, List<ActivityManager.RunningTaskInfo>> mTransitionToTaskInfo = new HashMap();
    private final Map<Integer, ActivityManager.RunningTaskInfo> mPendingHiddenTasks = new HashMap();

    public FreeformTaskTransitionObserver(ShellInit shellInit, Transitions transitions, WindowDecorViewModel windowDecorViewModel, Optional<TaskChangeListener> optional, DesksOrganizer desksOrganizer, DesktopState desktopState, Optional<DesktopInOrderTransitionObserver> optional2, Optional<FreeformFallbackTransitionObserver> optional3) {
        this.mTransitions = transitions;
        this.mWindowDecorViewModel = windowDecorViewModel;
        this.mTaskChangeListener = optional;
        this.mDesksOrganizer = desksOrganizer;
        this.mDesktopInOrderTransitionObserver = optional2;
        this.mFreeformFallbackTransitionObserver = optional3;
        if (FreeformComponents.requiresFreeformComponents(desktopState)) {
            FreeformTaskTransitionObserver$$ExternalSyntheticLambda4 freeformTaskTransitionObserver$$ExternalSyntheticLambda4 = new FreeformTaskTransitionObserver$$ExternalSyntheticLambda4();
            freeformTaskTransitionObserver$$ExternalSyntheticLambda4.f$0 = this;
            VarHandle.storeStoreFence();
            shellInit.addInitCallback(freeformTaskTransitionObserver$$ExternalSyntheticLambda4, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onChangeTransitionReady$4(TransitionInfo.Change change, TaskChangeListener taskChangeListener) {
        taskChangeListener.onTaskChanging(change.getTaskInfo());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onCloseTransitionReady$3(TransitionInfo.Change change, TaskChangeListener taskChangeListener) {
        taskChangeListener.onTaskClosing(change.getTaskInfo());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onOpenTransitionReady$2(TransitionInfo.Change change, TaskChangeListener taskChangeListener) {
        taskChangeListener.onTaskOpening(change.getTaskInfo());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onToBackTransitionReady$6(TransitionInfo.Change change, TaskChangeListener taskChangeListener) {
        taskChangeListener.onTaskMovingToBack(change.getTaskInfo());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onToFrontTransitionReady$5(TransitionInfo.Change change, TaskChangeListener taskChangeListener) {
        taskChangeListener.onTaskMovingToFront(change.getTaskInfo());
    }

    private void notifyChange(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, TransitionInfo.Change change, ArrayList<ActivityManager.RunningTaskInfo> arrayList) {
        int mode = change.getMode();
        if (mode == 1) {
            onOpenTransitionReady(change, transaction, transaction2);
            return;
        }
        if (mode == 2) {
            arrayList.add(change.getTaskInfo());
            onCloseTransitionReady(change, transaction, transaction2);
            return;
        }
        if (mode == 3) {
            onToFrontTransitionReady(change, transaction, transaction2);
            return;
        }
        if (mode != 4) {
            if (mode != 6) {
                return;
            }
            onChangeTransitionReady(change, transaction, transaction2);
        } else {
            if (transitionInfo.getType() == 1021) {
                this.mTransientTransition = iBinder;
            }
            onToBackTransitionReady(change, transaction, transaction2);
        }
    }

    private void onChangeTransitionReady(TransitionInfo.Change change, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        Optional<TaskChangeListener> optional = this.mTaskChangeListener;
        FreeformTaskTransitionObserver$$ExternalSyntheticLambda3 freeformTaskTransitionObserver$$ExternalSyntheticLambda3 = new FreeformTaskTransitionObserver$$ExternalSyntheticLambda3(3);
        freeformTaskTransitionObserver$$ExternalSyntheticLambda3.f$0 = change;
        VarHandle.storeStoreFence();
        optional.ifPresent(freeformTaskTransitionObserver$$ExternalSyntheticLambda3);
        this.mWindowDecorViewModel.onTaskChanging(change.getTaskInfo(), change.getLeash(), transaction, transaction2);
        this.mPendingHiddenTasks.remove(Integer.valueOf(change.getTaskInfo().taskId));
    }

    private void onCloseTransitionReady(TransitionInfo.Change change, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        Optional<TaskChangeListener> optional = this.mTaskChangeListener;
        FreeformTaskTransitionObserver$$ExternalSyntheticLambda3 freeformTaskTransitionObserver$$ExternalSyntheticLambda3 = new FreeformTaskTransitionObserver$$ExternalSyntheticLambda3(0);
        freeformTaskTransitionObserver$$ExternalSyntheticLambda3.f$0 = change;
        VarHandle.storeStoreFence();
        optional.ifPresent(freeformTaskTransitionObserver$$ExternalSyntheticLambda3);
        this.mWindowDecorViewModel.onTaskClosing(change.getTaskInfo(), transaction, transaction2);
    }

    private void onOpenTransitionReady(TransitionInfo.Change change, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        Optional<TaskChangeListener> optional = this.mTaskChangeListener;
        FreeformTaskTransitionObserver$$ExternalSyntheticLambda3 freeformTaskTransitionObserver$$ExternalSyntheticLambda3 = new FreeformTaskTransitionObserver$$ExternalSyntheticLambda3(1);
        freeformTaskTransitionObserver$$ExternalSyntheticLambda3.f$0 = change;
        VarHandle.storeStoreFence();
        optional.ifPresent(freeformTaskTransitionObserver$$ExternalSyntheticLambda3);
        this.mWindowDecorViewModel.onTaskOpening(change.getTaskInfo(), change.getLeash(), transaction, transaction2);
        this.mPendingHiddenTasks.remove(Integer.valueOf(change.getTaskInfo().taskId));
    }

    private void onToBackTransitionReady(TransitionInfo.Change change, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        if (this.mTransientTransition != null) {
            this.mPendingHiddenTasks.put(Integer.valueOf(change.getTaskInfo().taskId), change.getTaskInfo());
        } else {
            Optional<TaskChangeListener> optional = this.mTaskChangeListener;
            FreeformTaskTransitionObserver$$ExternalSyntheticLambda3 freeformTaskTransitionObserver$$ExternalSyntheticLambda3 = new FreeformTaskTransitionObserver$$ExternalSyntheticLambda3(4);
            freeformTaskTransitionObserver$$ExternalSyntheticLambda3.f$0 = change;
            VarHandle.storeStoreFence();
            optional.ifPresent(freeformTaskTransitionObserver$$ExternalSyntheticLambda3);
        }
        this.mWindowDecorViewModel.onTaskChanging(change.getTaskInfo(), change.getLeash(), transaction, transaction2);
    }

    private void onToFrontTransitionReady(TransitionInfo.Change change, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        Optional<TaskChangeListener> optional = this.mTaskChangeListener;
        FreeformTaskTransitionObserver$$ExternalSyntheticLambda3 freeformTaskTransitionObserver$$ExternalSyntheticLambda3 = new FreeformTaskTransitionObserver$$ExternalSyntheticLambda3(2);
        freeformTaskTransitionObserver$$ExternalSyntheticLambda3.f$0 = change;
        VarHandle.storeStoreFence();
        optional.ifPresent(freeformTaskTransitionObserver$$ExternalSyntheticLambda3);
        this.mWindowDecorViewModel.onTaskChanging(change.getTaskInfo(), change.getLeash(), transaction, transaction2);
        this.mPendingHiddenTasks.remove(Integer.valueOf(change.getTaskInfo().taskId));
    }

    private boolean shouldSkipChange(TransitionInfo transitionInfo, TransitionInfo.Change change, ArrayList<WindowContainerToken> arrayList) {
        ActivityManager.RunningTaskInfo taskInfo;
        if ((change.getFlags() & 2) != 0 || this.mDesksOrganizer.isDeskChange(change) || (taskInfo = change.getTaskInfo()) == null || taskInfo.taskId == -1) {
            return true;
        }
        if (DesktopExperienceFlags.ENABLE_ADD_WINDOW_DECORATION_TO_ALL_TASKS.isTrue() && taskInfo.getActivityType() != 1) {
            return true;
        }
        if (change.getParent() != null && transitionInfo.getChange(change.getParent()) != null && transitionInfo.getChange(change.getParent()).getTaskInfo() != null) {
            arrayList.add(change.getParent());
        }
        return arrayList.contains(change.getContainer());
    }

    public void onInit() {
        this.mTransitions.registerObserver(this);
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public void onTransitionFinished(IBinder iBinder, boolean z) {
        Optional<DesktopInOrderTransitionObserver> optional = this.mDesktopInOrderTransitionObserver;
        FreeformTaskTransitionObserver$$ExternalSyntheticLambda1 freeformTaskTransitionObserver$$ExternalSyntheticLambda1 = new FreeformTaskTransitionObserver$$ExternalSyntheticLambda1();
        freeformTaskTransitionObserver$$ExternalSyntheticLambda1.f$0 = iBinder;
        freeformTaskTransitionObserver$$ExternalSyntheticLambda1.f$1 = z;
        VarHandle.storeStoreFence();
        optional.ifPresent(freeformTaskTransitionObserver$$ExternalSyntheticLambda1);
        List<ActivityManager.RunningTaskInfo> orDefault = this.mTransitionToTaskInfo.getOrDefault(iBinder, Collections.EMPTY_LIST);
        this.mTransitionToTaskInfo.remove(iBinder);
        int i = 0;
        for (int i2 = 0; i2 < orDefault.size(); i2++) {
            this.mWindowDecorViewModel.destroyWindowDecoration(orDefault.get(i2));
        }
        if (iBinder == this.mTransientTransition) {
            for (ActivityManager.RunningTaskInfo runningTaskInfo : this.mPendingHiddenTasks.values()) {
                Optional<TaskChangeListener> optional2 = this.mTaskChangeListener;
                FreeformTaskTransitionObserver$$ExternalSyntheticLambda2 freeformTaskTransitionObserver$$ExternalSyntheticLambda2 = new FreeformTaskTransitionObserver$$ExternalSyntheticLambda2(i);
                freeformTaskTransitionObserver$$ExternalSyntheticLambda2.f$0 = runningTaskInfo;
                VarHandle.storeStoreFence();
                optional2.ifPresent(freeformTaskTransitionObserver$$ExternalSyntheticLambda2);
            }
            this.mPendingHiddenTasks.clear();
            this.mTransientTransition = null;
        }
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public void onTransitionMerged(IBinder iBinder, IBinder iBinder2) {
        Optional<DesktopInOrderTransitionObserver> optional = this.mDesktopInOrderTransitionObserver;
        FreeformTaskTransitionObserver$$ExternalSyntheticLambda0 freeformTaskTransitionObserver$$ExternalSyntheticLambda0 = new FreeformTaskTransitionObserver$$ExternalSyntheticLambda0();
        freeformTaskTransitionObserver$$ExternalSyntheticLambda0.f$0 = iBinder;
        freeformTaskTransitionObserver$$ExternalSyntheticLambda0.f$1 = iBinder2;
        VarHandle.storeStoreFence();
        optional.ifPresent(freeformTaskTransitionObserver$$ExternalSyntheticLambda0);
        List<ActivityManager.RunningTaskInfo> list = this.mTransitionToTaskInfo.get(iBinder);
        if (list == null) {
            return;
        }
        this.mTransitionToTaskInfo.remove(iBinder);
        List<ActivityManager.RunningTaskInfo> list2 = this.mTransitionToTaskInfo.get(iBinder2);
        if (list2 != null) {
            list2.addAll(list);
        } else {
            this.mTransitionToTaskInfo.put(iBinder2, list);
        }
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public void onTransitionReady(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        Optional<DesktopInOrderTransitionObserver> optional = this.mDesktopInOrderTransitionObserver;
        FreeformTaskTransitionObserver$$ExternalSyntheticLambda10 freeformTaskTransitionObserver$$ExternalSyntheticLambda10 = new FreeformTaskTransitionObserver$$ExternalSyntheticLambda10();
        freeformTaskTransitionObserver$$ExternalSyntheticLambda10.f$0 = iBinder;
        freeformTaskTransitionObserver$$ExternalSyntheticLambda10.f$1 = transitionInfo;
        freeformTaskTransitionObserver$$ExternalSyntheticLambda10.f$2 = transaction;
        freeformTaskTransitionObserver$$ExternalSyntheticLambda10.f$3 = transaction2;
        VarHandle.storeStoreFence();
        optional.ifPresent(freeformTaskTransitionObserver$$ExternalSyntheticLambda10);
        ArrayList<ActivityManager.RunningTaskInfo> arrayList = new ArrayList<>();
        ArrayList<WindowContainerToken> arrayList2 = new ArrayList<>();
        ArrayList arrayList3 = new ArrayList();
        for (TransitionInfo.Change change : transitionInfo.getChanges()) {
            if (!shouldSkipChange(transitionInfo, change, arrayList2)) {
                arrayList3.add(change);
            }
        }
        Iterator it = arrayList3.reversed().iterator();
        while (it.hasNext()) {
            notifyChange(iBinder, transitionInfo, transaction, transaction2, (TransitionInfo.Change) it.next(), arrayList);
        }
        Optional<FreeformFallbackTransitionObserver> optional2 = this.mFreeformFallbackTransitionObserver;
        FreeformTaskTransitionObserver$$ExternalSyntheticLambda2 freeformTaskTransitionObserver$$ExternalSyntheticLambda2 = new FreeformTaskTransitionObserver$$ExternalSyntheticLambda2(1);
        freeformTaskTransitionObserver$$ExternalSyntheticLambda2.f$0 = transitionInfo;
        VarHandle.storeStoreFence();
        optional2.ifPresent(freeformTaskTransitionObserver$$ExternalSyntheticLambda2);
        this.mTransitionToTaskInfo.put(iBinder, arrayList);
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public void onTransitionStarting(IBinder iBinder) {
        Optional<DesktopInOrderTransitionObserver> optional = this.mDesktopInOrderTransitionObserver;
        FreeformTaskTransitionObserver$$ExternalSyntheticLambda2 freeformTaskTransitionObserver$$ExternalSyntheticLambda2 = new FreeformTaskTransitionObserver$$ExternalSyntheticLambda2(2);
        freeformTaskTransitionObserver$$ExternalSyntheticLambda2.f$0 = iBinder;
        VarHandle.storeStoreFence();
        optional.ifPresent(freeformTaskTransitionObserver$$ExternalSyntheticLambda2);
    }
}
