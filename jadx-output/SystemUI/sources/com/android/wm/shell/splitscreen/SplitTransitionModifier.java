package com.android.wm.shell.splitscreen;

import android.app.ActivityManager;
import android.graphics.Rect;
import android.util.Slog;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import android.window.WindowContainerToken;
import com.android.wm.shell.shared.TransitionUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SplitTransitionModifier {
    private final String TAG = "SplitTransitionModifier";

    private final boolean anySplitChangesToFront(TransitionInfo transitionInfo, final StageTaskListener stageTaskListener, final StageTaskListener stageTaskListener2) {
        return transitionInfo.getChanges().stream().anyMatch(new Predicate() { // from class: com.android.wm.shell.splitscreen.SplitTransitionModifier.anySplitChangesToFront.1
            @Override // java.util.function.Predicate
            public final boolean test(TransitionInfo.Change change) {
                int i;
                boolean zIsOpeningMode = TransitionUtil.isOpeningMode(change.getMode());
                ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
                return zIsOpeningMode && (taskInfo != null && ((i = taskInfo.parentTaskId) == stageTaskListener.mRootTaskInfo.taskId || i == stageTaskListener2.mRootTaskInfo.taskId));
            }
        });
    }

    private final TransitionInfo.Change getChangeForSplitRoot(int i, ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, Rect rect) {
        TransitionInfo.Change change = new TransitionInfo.Change(runningTaskInfo.token, surfaceControl);
        change.setTaskInfo(runningTaskInfo);
        change.setMode(i);
        change.setStartAbsBounds(rect);
        change.setEndAbsBounds(rect);
        return change;
    }

    private final TransitionInfo.Change getChangeForStageRoot(StageTaskListener stageTaskListener, Rect rect, int i, WindowContainerToken windowContainerToken) {
        TransitionInfo.Change change = new TransitionInfo.Change(stageTaskListener.mRootTaskInfo.token, stageTaskListener.mRootLeash);
        change.setTaskInfo(stageTaskListener.mRootTaskInfo);
        change.setParent(windowContainerToken);
        change.setMode(i);
        change.setStartAbsBounds(rect);
        change.setEndAbsBounds(rect);
        return change;
    }

    private final List<TransitionInfo.Change> getChildrenForParent(TransitionInfo transitionInfo, final TransitionInfo.Change change, final boolean z) {
        final ArrayList arrayList = new ArrayList();
        transitionInfo.getChanges().stream().filter(new Predicate() { // from class: com.android.wm.shell.splitscreen.SplitTransitionModifier.getChildrenForParent.1
            @Override // java.util.function.Predicate
            public final boolean test(TransitionInfo.Change change2) {
                if (change2.getTaskInfo() == null) {
                    return false;
                }
                ActivityManager.RunningTaskInfo taskInfo = change2.getTaskInfo();
                Integer numValueOf = taskInfo != null ? Integer.valueOf(taskInfo.parentTaskId) : null;
                ActivityManager.RunningTaskInfo taskInfo2 = change.getTaskInfo();
                return Intrinsics.areEqual(numValueOf, taskInfo2 != null ? Integer.valueOf(taskInfo2.taskId) : null);
            }
        }).forEach(new Consumer() { // from class: com.android.wm.shell.splitscreen.SplitTransitionModifier.getChildrenForParent.2
            @Override // java.util.function.Consumer
            public final void accept(TransitionInfo.Change change2) {
                if (z) {
                    ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
                    change2.setParent(taskInfo != null ? taskInfo.token : null);
                }
                arrayList.add(change2);
            }
        });
        return arrayList;
    }

    public final void addDimLayerToTransition(TransitionInfo transitionInfo, boolean z, StageTaskListener stageTaskListener, Rect rect, SurfaceControl.Transaction transaction) {
        WindowContainerToken container;
        int i = stageTaskListener.getRunningTaskInfo().taskId;
        SurfaceControl surfaceControl = stageTaskListener.mDimLayer;
        if (surfaceControl == null || !surfaceControl.isValid()) {
            Slog.w(this.TAG, "addDimLayerToTransition but leash was released or not created");
            return;
        }
        Iterator it = transitionInfo.getChanges().iterator();
        while (true) {
            if (!it.hasNext()) {
                container = null;
                break;
            }
            TransitionInfo.Change change = (TransitionInfo.Change) it.next();
            ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
            if (taskInfo != null && taskInfo.parentTaskId == i) {
                container = change.getContainer();
                break;
            }
        }
        if (container == null) {
            Slog.w(this.TAG, "addDimLayerToTransition but no app layer found");
            return;
        }
        SurfaceControl surfaceControl2 = new SurfaceControl(surfaceControl, "addDimLayerToTransition");
        TransitionInfo.Change change2 = new TransitionInfo.Change((WindowContainerToken) null, surfaceControl2);
        change2.setParent(container);
        change2.setStartAbsBounds(rect);
        change2.setEndAbsBounds(rect);
        change2.setMode(z ? 3 : 4);
        change2.setFlags(134217728);
        transitionInfo.addChange(change2);
        TransitionInfo.Change change3 = transitionInfo.getChange(container);
        transaction.reparent(surfaceControl2, change3 != null ? change3.getLeash() : null);
        transaction.setLayer(surfaceControl2, Integer.MAX_VALUE);
        transaction.setPosition(surfaceControl2, 0.0f, 0.0f);
        transaction.setCrop(surfaceControl2, new Rect(0, 0, rect.width(), rect.height())).getClass();
    }

    public final void addStageRootsToTransition(TransitionInfo transitionInfo, StageTaskListener stageTaskListener, StageTaskListener stageTaskListener2, Rect rect, Rect rect2, ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, Rect rect3) {
        TransitionInfo.Change changeForStageRoot;
        List<TransitionInfo.Change> childrenForParent;
        TransitionInfo.Change changeForStageRoot2;
        List<TransitionInfo.Change> childrenForParent2;
        final TransitionInfo.Change changeForSplitRoot;
        if (stageTaskListener == null || stageTaskListener2 == null) {
            return;
        }
        int i = anySplitChangesToFront(transitionInfo, stageTaskListener, stageTaskListener2) ? 3 : 4;
        if (transitionInfo.getChange(stageTaskListener.mRootTaskInfo.token) != null) {
            changeForStageRoot = transitionInfo.getChange(stageTaskListener.mRootTaskInfo.token);
            if (changeForStageRoot == null) {
                Path$$ExternalSyntheticBUOutline0.m$1("Required value was null.");
                return;
            }
            childrenForParent = getChildrenForParent(transitionInfo, changeForStageRoot, false);
        } else {
            changeForStageRoot = getChangeForStageRoot(stageTaskListener, rect, i, runningTaskInfo.token);
            childrenForParent = getChildrenForParent(transitionInfo, changeForStageRoot, true);
        }
        if (transitionInfo.getChange(stageTaskListener2.mRootTaskInfo.token) != null) {
            changeForStageRoot2 = transitionInfo.getChange(stageTaskListener2.mRootTaskInfo.token);
            if (changeForStageRoot2 == null) {
                Path$$ExternalSyntheticBUOutline0.m$1("Required value was null.");
                return;
            }
            childrenForParent2 = getChildrenForParent(transitionInfo, changeForStageRoot2, false);
        } else {
            changeForStageRoot2 = getChangeForStageRoot(stageTaskListener2, rect2, i, runningTaskInfo.token);
            childrenForParent2 = getChildrenForParent(transitionInfo, changeForStageRoot2, true);
        }
        if (transitionInfo.getChange(runningTaskInfo.token) != null) {
            changeForSplitRoot = transitionInfo.getChange(runningTaskInfo.token);
            if (changeForSplitRoot == null) {
                Path$$ExternalSyntheticBUOutline0.m$1("Required value was null.");
                return;
            }
        } else {
            changeForSplitRoot = getChangeForSplitRoot(i, runningTaskInfo, surfaceControl, rect3);
        }
        changeForStageRoot.setParent(runningTaskInfo.token);
        changeForStageRoot2.setParent(runningTaskInfo.token);
        List list = transitionInfo.getChanges().stream().filter(new Predicate() { // from class: com.android.wm.shell.splitscreen.SplitTransitionModifier.addStageRootsToTransition.1
            @Override // java.util.function.Predicate
            public final boolean test(TransitionInfo.Change change) {
                ActivityManager.RunningTaskInfo taskInfo;
                if (change.getTaskInfo() != null && ((taskInfo = change.getTaskInfo()) == null || taskInfo.parentTaskId != -1)) {
                    return false;
                }
                ActivityManager.RunningTaskInfo taskInfo2 = change.getTaskInfo();
                Integer numValueOf = taskInfo2 != null ? Integer.valueOf(taskInfo2.taskId) : null;
                ActivityManager.RunningTaskInfo taskInfo3 = changeForSplitRoot.getTaskInfo();
                return !Intrinsics.areEqual(numValueOf, taskInfo3 != null ? Integer.valueOf(taskInfo3.taskId) : null);
            }
        }).toList();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(childrenForParent);
        arrayList.add(changeForStageRoot);
        arrayList.addAll(childrenForParent2);
        arrayList.add(changeForStageRoot2);
        arrayList.add(changeForSplitRoot);
        arrayList.addAll(list);
        transitionInfo.getChanges().size();
        arrayList.size();
        transitionInfo.getChanges().clear();
        transitionInfo.getChanges().addAll(arrayList);
    }
}
