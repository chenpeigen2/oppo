package com.oplus.systemui.statusbar;

import android.app.ActivityManager;
import com.android.systemui.plugins.statusbar.TaskStackChangeController;
import com.android.systemui.shared.system.TaskStackChangeListener;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class TaskStackChangeControllerImpl$taskStackChangeListener$1 implements TaskStackChangeListener {
    public /* synthetic */ TaskStackChangeControllerImpl this$0;

    @Override // com.android.systemui.shared.system.TaskStackChangeListener
    public final void onTaskMovedToFront(ActivityManager.RunningTaskInfo runningTaskInfo) {
        super.onTaskMovedToFront(runningTaskInfo);
        Iterator it = this.this$0.listeners.iterator();
        while (it.hasNext()) {
            ((TaskStackChangeController.ITaskChangedListener) it.next()).onTaskMovedToFront(runningTaskInfo);
        }
    }

    @Override // com.android.systemui.shared.system.TaskStackChangeListener
    public final void onTaskRemoved(int i) {
        Iterator it = this.this$0.listeners.iterator();
        while (it.hasNext()) {
            ((TaskStackChangeController.ITaskChangedListener) it.next()).onTaskRemoved(i);
        }
    }
}
