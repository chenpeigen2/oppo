package com.android.wm.shell.desktopmode.education;

import android.app.ActivityManager;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class AppHandleEducationController$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AppHandleEducationController f$0;
    public /* synthetic */ ActivityManager.RunningTaskInfo f$1;

    public /* synthetic */ AppHandleEducationController$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return AppHandleEducationController.showExitWindowingTooltip$lambda$5(this.f$0, this.f$1);
            case 1:
                return AppHandleEducationController.showExitWindowingTooltip$lambda$6(this.f$0, this.f$1);
            case 2:
                return AppHandleEducationController.showEducation$lambda$1(this.f$0, this.f$1);
            case 3:
                return AppHandleEducationController.showEducation$lambda$2(this.f$0, this.f$1);
            case 4:
                return AppHandleEducationController.showWindowingImageButtonTooltip$lambda$3(this.f$0, this.f$1);
            default:
                return AppHandleEducationController.showWindowingImageButtonTooltip$lambda$4(this.f$0, this.f$1);
        }
    }
}
