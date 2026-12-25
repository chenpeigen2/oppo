package com.android.wm.shell.desktopmode;

import android.app.ActivityManager;
import com.android.wm.shell.desktopmode.DesktopTasksController;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DesktopTasksController$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DesktopTasksController f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ DesktopTasksController$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return DesktopTasksController.handleSnapResizingTaskOnDrag$lambda$59(this.f$0, (ActivityManager.RunningTaskInfo) this.f$1);
            case 1:
                return DesktopTasksController.C18171.invoke$lambda$0(this.f$0, (Integer) this.f$1);
            default:
                return DesktopTasksController.AnonymousClass2.invoke$lambda$0(this.f$0, (Integer) this.f$1);
        }
    }
}
