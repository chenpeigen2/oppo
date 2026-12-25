package com.android.wm.shell.fullscreen;

import android.app.ActivityManager;
import android.os.IBinder;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.FullscreenTaskWindowDecorController;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class FullscreenTaskTransitionObserver implements Transitions.TransitionObserver {
    private final Transitions mTransitions;
    private final FullscreenTaskWindowDecorController mWindowDecorViewModel;
    private final Map<IBinder, List<ActivityManager.RunningTaskInfo>> mTransitionToTaskInfo = new HashMap();
    private final Map<IBinder, List<ActivityManager.RunningTaskInfo>> mIndicatorTransitionToTaskInfo = new HashMap();

    public FullscreenTaskTransitionObserver(ShellInit shellInit, Transitions transitions, FullscreenTaskWindowDecorController fullscreenTaskWindowDecorController) {
        this.mTransitions = transitions;
        this.mWindowDecorViewModel = fullscreenTaskWindowDecorController;
        if (FullscreenTaskWindowDecorController.fullscreenWindowDecorEnabled()) {
            FullscreenTaskTransitionObserver$$ExternalSyntheticLambda0 fullscreenTaskTransitionObserver$$ExternalSyntheticLambda0 = new FullscreenTaskTransitionObserver$$ExternalSyntheticLambda0();
            fullscreenTaskTransitionObserver$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            shellInit.addInitCallback(fullscreenTaskTransitionObserver$$ExternalSyntheticLambda0, this);
        }
    }

    private void onChangeTransitionReady(TransitionInfo.Change change, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        this.mWindowDecorViewModel.onTaskChanging(change, transaction, transaction2);
    }

    private void onCloseTransitionReady(TransitionInfo.Change change, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        this.mWindowDecorViewModel.onTaskClosing(change.getTaskInfo(), transaction, transaction2);
    }

    private void onOpenTransitionReady(TransitionInfo.Change change, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        this.mWindowDecorViewModel.onTaskOpening(change.getTaskInfo(), change.getLeash(), transaction, transaction2);
    }

    private void onToBackTransitionReady(TransitionInfo.Change change, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        this.mWindowDecorViewModel.onToBacking(change.getTaskInfo(), change.getLeash(), transaction, transaction2);
    }

    private void onToFrontTransitionReady(TransitionInfo.Change change, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        this.mWindowDecorViewModel.onToFronting(change.getTaskInfo(), change.getLeash(), transaction, transaction2);
    }

    public void onInit() {
        this.mTransitions.registerObserver(this);
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public void onTransitionFinished(IBinder iBinder, boolean z) {
        this.mWindowDecorViewModel.finishTransition(iBinder);
        List<ActivityManager.RunningTaskInfo> orDefault = this.mTransitionToTaskInfo.getOrDefault(iBinder, Collections.EMPTY_LIST);
        this.mTransitionToTaskInfo.remove(iBinder);
        for (int i = 0; i < orDefault.size(); i++) {
            this.mWindowDecorViewModel.destroyWindowDecoration(orDefault.get(i));
        }
        List<ActivityManager.RunningTaskInfo> orDefault2 = this.mIndicatorTransitionToTaskInfo.getOrDefault(iBinder, Collections.EMPTY_LIST);
        this.mIndicatorTransitionToTaskInfo.remove(iBinder);
        for (int i2 = 0; i2 < orDefault2.size(); i2++) {
            this.mWindowDecorViewModel.onIndicatorTransitionFinished(orDefault2.get(i2));
        }
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public void onTransitionMerged(IBinder iBinder, IBinder iBinder2) {
        this.mWindowDecorViewModel.updateTransition(iBinder, iBinder2);
        List<ActivityManager.RunningTaskInfo> list = this.mIndicatorTransitionToTaskInfo.get(iBinder);
        if (list != null) {
            this.mIndicatorTransitionToTaskInfo.remove(iBinder);
            List<ActivityManager.RunningTaskInfo> list2 = this.mIndicatorTransitionToTaskInfo.get(iBinder2);
            if (list2 != null) {
                list2.addAll(list);
            } else {
                this.mIndicatorTransitionToTaskInfo.put(iBinder2, list);
            }
        }
        List<ActivityManager.RunningTaskInfo> list3 = this.mTransitionToTaskInfo.get(iBinder);
        if (list3 == null) {
            return;
        }
        this.mTransitionToTaskInfo.remove(iBinder);
        List<ActivityManager.RunningTaskInfo> list4 = this.mTransitionToTaskInfo.get(iBinder2);
        if (list4 != null) {
            list4.addAll(list3);
        } else {
            this.mTransitionToTaskInfo.put(iBinder2, list3);
        }
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public void onTransitionReady(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        ActivityManager.RunningTaskInfo taskInfo;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (TransitionInfo.Change change : transitionInfo.getChanges()) {
            if ((change.getFlags() & 2) == 0 && (taskInfo = change.getTaskInfo()) != null && taskInfo.taskId != -1) {
                if (change.getParent() != null && transitionInfo.getChange(change.getParent()) != null && transitionInfo.getChange(change.getParent()).getTaskInfo() != null) {
                    arrayList3.add(change.getParent());
                }
                if (!arrayList3.contains(change.getContainer())) {
                    int mode = change.getMode();
                    if (mode == 1) {
                        this.mWindowDecorViewModel.startTransition(iBinder);
                        arrayList2.add(change.getTaskInfo());
                        onOpenTransitionReady(change, transaction, transaction2);
                    } else if (mode == 2) {
                        this.mWindowDecorViewModel.startTransition(iBinder);
                        arrayList.add(change.getTaskInfo());
                        arrayList2.add(change.getTaskInfo());
                        onCloseTransitionReady(change, transaction, transaction2);
                    } else if (mode == 3) {
                        this.mWindowDecorViewModel.startTransition(iBinder);
                        arrayList2.add(change.getTaskInfo());
                        onToFrontTransitionReady(change, transaction, transaction2);
                    } else if (mode == 4) {
                        arrayList2.add(change.getTaskInfo());
                        onToBackTransitionReady(change, transaction, transaction2);
                    } else if (mode == 6) {
                        onChangeTransitionReady(change, transaction, transaction2);
                    }
                }
            }
        }
        this.mTransitionToTaskInfo.put(iBinder, arrayList);
        this.mIndicatorTransitionToTaskInfo.put(iBinder, arrayList2);
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public void onTransitionStarting(IBinder iBinder) {
    }
}
