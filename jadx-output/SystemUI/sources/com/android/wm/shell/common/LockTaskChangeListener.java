package com.android.wm.shell.common;

import com.android.wm.shell.sysui.ShellInit;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class LockTaskChangeListener implements TaskStackListenerCallback {
    private final LinkedHashSet<LockTaskModeChangedListener> listeners = new LinkedHashSet<>();
    private int lockTaskMode;
    private final TaskStackListenerImpl taskStackListenerImpl;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public interface LockTaskModeChangedListener {
        void onLockTaskModeChanged(int i);
    }

    public LockTaskChangeListener(ShellInit shellInit, TaskStackListenerImpl taskStackListenerImpl) {
        this.taskStackListenerImpl = taskStackListenerImpl;
        shellInit.addInitCallback(new Runnable() { // from class: com.android.wm.shell.common.LockTaskChangeListener.1
            @Override // java.lang.Runnable
            public final void run() {
                LockTaskChangeListener.this.onInit();
            }
        }, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onInit() {
        this.taskStackListenerImpl.addListener(this);
    }

    public final void addListener(LockTaskModeChangedListener lockTaskModeChangedListener) {
        this.listeners.add(lockTaskModeChangedListener);
    }

    public final boolean isTaskLocked() {
        return this.lockTaskMode != 0;
    }

    @Override // com.android.wm.shell.common.TaskStackListenerCallback
    public void onLockTaskModeChanged(int i) {
        this.lockTaskMode = i;
        Iterator<T> it = this.listeners.iterator();
        while (it.hasNext()) {
            ((LockTaskModeChangedListener) it.next()).onLockTaskModeChanged(this.lockTaskMode);
        }
    }

    public final void removeListener(LockTaskModeChangedListener lockTaskModeChangedListener) {
        this.listeners.remove(lockTaskModeChangedListener);
    }
}
