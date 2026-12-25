package com.android.wm.shell.windowdecor.caption;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class AppHeaderController$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AppHeaderController f$0;

    public /* synthetic */ AppHeaderController$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        AppHeaderController appHeaderController = this.f$0;
        switch (i) {
            case 0:
                return AppHeaderController.closeLayoutMenu$lambda$9(appHeaderController);
            case 1:
                return AppHeaderController.createLayoutMenu$lambda$8$lambda$6(appHeaderController);
            case 2:
                return AppHeaderController.createLayoutMenu$lambda$8$lambda$7(appHeaderController);
            case 3:
                return AppHeaderController.createCaptionView$lambda$20(appHeaderController);
            case 4:
                return AppHeaderController.createManageWindowsMenu$lambda$18(appHeaderController);
            case 5:
                return AppHeaderController.notifyCaptionStateChanged$lambda$3(appHeaderController);
            case 6:
                return AppHeaderController.createHandleMenu$lambda$15$lambda$11(appHeaderController);
            case 7:
                return AppHeaderController.createHandleMenu$lambda$15$lambda$12(appHeaderController);
            case 8:
                return AppHeaderController.createHandleMenu$lambda$15$lambda$13(appHeaderController);
            default:
                return AppHeaderController.createHandleMenu$lambda$15$lambda$14(appHeaderController);
        }
    }
}
