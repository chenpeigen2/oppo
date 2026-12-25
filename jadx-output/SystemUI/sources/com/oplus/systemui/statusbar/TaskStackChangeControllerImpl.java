package com.oplus.systemui.statusbar;

import com.android.systemui.plugins.statusbar.TaskStackChangeController;
import com.android.systemui.shared.system.TaskStackChangeListeners;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class TaskStackChangeControllerImpl implements TaskStackChangeController {
    public static final Companion Companion = new Companion();
    private static final String TAG = "TaskStackChangeControllerImpl";
    private final List<TaskStackChangeController.ITaskChangedListener> listeners = new ArrayList();
    private final TaskStackChangeControllerImpl$taskStackChangeListener$1 taskStackChangeListener;
    private final TaskStackChangeListeners taskStackChangeListeners;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public TaskStackChangeControllerImpl(TaskStackChangeListeners taskStackChangeListeners) {
        this.taskStackChangeListeners = taskStackChangeListeners;
        TaskStackChangeControllerImpl$taskStackChangeListener$1 taskStackChangeControllerImpl$taskStackChangeListener$1 = new TaskStackChangeControllerImpl$taskStackChangeListener$1();
        taskStackChangeControllerImpl$taskStackChangeListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.taskStackChangeListener = taskStackChangeControllerImpl$taskStackChangeListener$1;
        taskStackChangeListeners.registerTaskStackListener(taskStackChangeControllerImpl$taskStackChangeListener$1);
    }

    @Override // com.android.systemui.plugins.statusbar.TaskStackChangeController
    public void addListener(TaskStackChangeController.ITaskChangedListener iTaskChangedListener) {
        if (this.listeners.contains(iTaskChangedListener)) {
            return;
        }
        this.listeners.add(iTaskChangedListener);
    }

    @Override // com.android.systemui.plugins.statusbar.TaskStackChangeController
    public void removeListener(TaskStackChangeController.ITaskChangedListener iTaskChangedListener) {
        this.listeners.remove(iTaskChangedListener);
    }
}
