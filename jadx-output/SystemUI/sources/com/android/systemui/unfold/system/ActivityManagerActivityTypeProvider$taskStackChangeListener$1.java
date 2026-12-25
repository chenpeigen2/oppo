package com.android.systemui.unfold.system;

import android.app.ActivityManager;
import com.android.systemui.shared.system.TaskStackChangeListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ActivityManagerActivityTypeProvider$taskStackChangeListener$1 implements TaskStackChangeListener {
    public /* synthetic */ ActivityManagerActivityTypeProvider this$0;

    @Override // com.android.systemui.shared.system.TaskStackChangeListener
    public final void onTaskMovedToFront(ActivityManager.RunningTaskInfo runningTaskInfo) {
        this.this$0._isHomeActivity = Boolean.valueOf(runningTaskInfo.topActivityType == 2);
    }
}
