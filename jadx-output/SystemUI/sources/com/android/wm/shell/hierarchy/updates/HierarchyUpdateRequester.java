package com.android.wm.shell.hierarchy.updates;

import android.window.TaskCreationParams;
import android.window.WindowContainerTransaction;
import com.android.wm.shell.hierarchy.containers.Container;
import com.android.wm.shell.hierarchy.modes.Mode;
import com.coe.expr.Expressions$28$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface HierarchyUpdateRequester {
    static /* synthetic */ Container createTask$default(HierarchyUpdateRequester hierarchyUpdateRequester, TaskCreationParams taskCreationParams, Mode mode, int i, Object obj) {
        if (obj != null) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: createTask");
            return null;
        }
        if ((i & 2) != 0) {
            mode = null;
        }
        return hierarchyUpdateRequester.createTask(taskCreationParams, mode);
    }

    default Container createTask(TaskCreationParams taskCreationParams, Mode mode) {
        throw new IllegalStateException("Requesting update before initialization");
    }

    default void removeTask(Container container) {
        throw new IllegalStateException("Requesting update before initialization");
    }

    default void updateDisplay(int i, WindowContainerTransaction windowContainerTransaction) {
        throw new IllegalStateException("Requesting update before initialization");
    }

    default void wm(String str, int i, WindowContainerTransaction windowContainerTransaction) {
        throw new IllegalStateException("Requesting update before initialization");
    }
}
