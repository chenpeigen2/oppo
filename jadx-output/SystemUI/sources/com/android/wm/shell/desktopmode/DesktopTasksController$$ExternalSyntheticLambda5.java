package com.android.wm.shell.desktopmode;

import android.app.ActivityManager;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DesktopTasksController$$ExternalSyntheticLambda5 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DesktopTasksController f$0;

    public /* synthetic */ DesktopTasksController$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        DesktopTasksController desktopTasksController = this.f$0;
        ActivityManager.RunningTaskInfo runningTaskInfo = (ActivityManager.RunningTaskInfo) obj;
        switch (i) {
            case 0:
                return DesktopTasksController.onInit$lambda$1(desktopTasksController, runningTaskInfo);
            default:
                return DesktopTasksController.onInit$lambda$2(desktopTasksController, runningTaskInfo);
        }
    }
}
