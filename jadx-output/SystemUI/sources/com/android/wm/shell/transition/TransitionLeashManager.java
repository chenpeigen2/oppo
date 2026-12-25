package com.android.wm.shell.transition;

import android.app.ActivityManager;
import android.os.IBinder;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import android.window.WindowContainerToken;
import com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0;
import com.android.wm.shell.shared.TransitionUtil;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class TransitionLeashManager {
    private final Map<IBinder, SurfaceControl[]> surfaces = new LinkedHashMap();
    private final Map<IBinder, Set<SurfaceControl>> leashes = new LinkedHashMap();

    private final boolean isNestedTaskChange(TransitionInfo.Change change, TransitionInfo transitionInfo) {
        ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
        if ((taskInfo != null ? Integer.valueOf(taskInfo.taskId) : null) == null) {
            return false;
        }
        WindowContainerToken parent = change.getParent();
        if (parent == null) {
            return true;
        }
        TransitionInfo.Change change2 = transitionInfo.getChange(parent);
        return (change2 != null ? change2.getTaskInfo() : null) == null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void setUpLeashes$default(TransitionLeashManager transitionLeashManager, IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, Set set, int i, Object obj) {
        if ((i & 8) != 0) {
            set = null;
        }
        transitionLeashManager.setUpLeashes(iBinder, transitionInfo, transaction, set);
    }

    public final void cleanUp(IBinder iBinder) {
        if (iBinder == null) {
            return;
        }
        this.surfaces.remove(iBinder);
        Set<SurfaceControl> setRemove = this.leashes.remove(iBinder);
        if (setRemove == null) {
            return;
        }
        for (SurfaceControl surfaceControl : setRemove) {
            if (surfaceControl.isValid()) {
                surfaceControl.release();
            }
        }
    }

    public final void detachLeashes(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction) {
        TransitionInfo.Change change;
        SurfaceControl[] surfaceControlArrRemove = this.surfaces.remove(iBinder);
        if (surfaceControlArrRemove == null) {
            return;
        }
        for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); -1 < iM; iM--) {
            TransitionInfo.Change change2 = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
            SurfaceControl surfaceControl = surfaceControlArrRemove[iM];
            if (surfaceControl != null) {
                change2.setLeash(surfaceControl);
            }
        }
        for (int iM2 = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); -1 < iM2; iM2--) {
            TransitionInfo.Change change3 = (TransitionInfo.Change) transitionInfo.getChanges().get(iM2);
            SurfaceControl surfaceControl2 = surfaceControlArrRemove[iM2];
            if (surfaceControl2 != null) {
                WindowContainerToken parent = change3.getParent();
                if (parent != null && (change = transitionInfo.getChange(parent)) != null) {
                    transaction.reparent(surfaceControl2, change.getLeash());
                }
                TransitionUtil.setUpSurface(change3, transitionInfo, iM2, transaction);
            }
        }
    }

    public final void setUpLeashes(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, Set<TransitionInfo.Change> set) {
        SurfaceControl[] surfaceControlArr = new SurfaceControl[transitionInfo.getChanges().size()];
        Set<SurfaceControl> linkedHashSet = this.leashes.get(iBinder);
        if (linkedHashSet == null) {
            linkedHashSet = new LinkedHashSet<>();
            this.leashes.put(iBinder, linkedHashSet);
        }
        for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); -1 < iM; iM--) {
            TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
            if (set == null || !set.contains(change)) {
                surfaceControlArr[iM] = change.getLeash();
                if (!TransitionUtil.skipReparenting(change, transitionInfo) || isNestedTaskChange(change, transitionInfo)) {
                    SurfaceControl surfaceControlCreateLeash = TransitionUtil.createLeash(transitionInfo, change, iM, transaction);
                    if (!Intrinsics.areEqual(surfaceControlCreateLeash, change.getLeash())) {
                        surfaceControlCreateLeash.getClass();
                        linkedHashSet.add(surfaceControlCreateLeash);
                    }
                    change.setLeash(surfaceControlCreateLeash);
                }
            }
        }
        this.surfaces.put(iBinder, surfaceControlArr);
    }

    public final void setUpLeashes(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction) {
        setUpLeashes$default(this, iBinder, transitionInfo, transaction, null, 8, null);
    }
}
