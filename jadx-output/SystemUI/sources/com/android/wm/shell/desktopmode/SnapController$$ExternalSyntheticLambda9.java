package com.android.wm.shell.desktopmode;

import android.app.ActivityManager;
import android.graphics.Rect;
import com.android.wm.shell.desktopmode.DesktopTasksController;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SnapController$$ExternalSyntheticLambda9 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SnapController f$0;
    public /* synthetic */ ActivityManager.RunningTaskInfo f$1;
    public /* synthetic */ Rect f$2;
    public /* synthetic */ DesktopTasksController.SnapPosition f$3;

    public /* synthetic */ SnapController$$ExternalSyntheticLambda9(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean zSnapPersistedTaskToHalfScreen$lambda$1;
        switch (this.$r8$classId) {
            case 0:
                zSnapPersistedTaskToHalfScreen$lambda$1 = SnapController.snapPersistedTaskToHalfScreen$lambda$1(this.f$0, this.f$1, this.f$2, this.f$3);
                break;
            default:
                zSnapPersistedTaskToHalfScreen$lambda$1 = SnapController.snapToHalfScreen$lambda$0(this.f$0, this.f$1, this.f$2, this.f$3);
                break;
        }
        return Boolean.valueOf(zSnapPersistedTaskToHalfScreen$lambda$1);
    }
}
