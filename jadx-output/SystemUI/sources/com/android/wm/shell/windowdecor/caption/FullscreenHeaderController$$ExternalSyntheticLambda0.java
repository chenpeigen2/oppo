package com.android.wm.shell.windowdecor.caption;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class FullscreenHeaderController$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FullscreenHeaderController f$0;

    public /* synthetic */ FullscreenHeaderController$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        FullscreenHeaderController fullscreenHeaderController = this.f$0;
        switch (i) {
            case 0:
                return FullscreenHeaderController.notifyCaptionStateChanged$lambda$3(fullscreenHeaderController);
            case 1:
                return FullscreenHeaderController.createCaptionView$lambda$21(fullscreenHeaderController);
            case 2:
                return FullscreenHeaderController.closeLayoutMenu$lambda$10(fullscreenHeaderController);
            case 3:
                return FullscreenHeaderController.createLayoutMenu$lambda$9$lambda$7(fullscreenHeaderController);
            case 4:
                return FullscreenHeaderController.createLayoutMenu$lambda$9$lambda$8(fullscreenHeaderController);
            case 5:
                return FullscreenHeaderController.createManageWindowsMenu$lambda$19(fullscreenHeaderController);
            case 6:
                return FullscreenHeaderController.createHandleMenu$lambda$16$lambda$12(fullscreenHeaderController);
            case 7:
                return FullscreenHeaderController.createHandleMenu$lambda$16$lambda$13(fullscreenHeaderController);
            case 8:
                return FullscreenHeaderController.createHandleMenu$lambda$16$lambda$14(fullscreenHeaderController);
            default:
                return FullscreenHeaderController.createHandleMenu$lambda$16$lambda$15(fullscreenHeaderController);
        }
    }
}
