package com.android.wm.shell.windowdecor.caption;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class AppHandleController$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AppHandleController f$0;

    public /* synthetic */ AppHandleController$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        AppHandleController appHandleController = this.f$0;
        switch (i) {
            case 0:
                return AppHandleController.createHandleMenu$lambda$11$lambda$7(appHandleController);
            case 1:
                return AppHandleController.createHandleMenu$lambda$11$lambda$8(appHandleController);
            case 2:
                return AppHandleController.createHandleMenu$lambda$11$lambda$9(appHandleController);
            case 3:
                return AppHandleController.createHandleMenu$lambda$11$lambda$10(appHandleController);
            default:
                return AppHandleController.createManageWindowsMenu$lambda$14(appHandleController);
        }
    }
}
