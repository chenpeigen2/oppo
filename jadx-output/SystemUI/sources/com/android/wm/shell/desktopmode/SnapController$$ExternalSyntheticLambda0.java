package com.android.wm.shell.desktopmode;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SnapController$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SnapController f$0;
    public /* synthetic */ int f$1;

    public /* synthetic */ SnapController$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return SnapController.onUserChange$lambda$3(this.f$0, this.f$1);
            case 1:
                return SnapController.onDisplayDisconnected$lambda$9(this.f$0, this.f$1);
            case 2:
                return SnapController.getRightSnapBoundsIfTiled$lambda$7(this.f$0, this.f$1);
            case 3:
                return SnapController.getLeftSnapBoundsIfTiled$lambda$6(this.f$0, this.f$1);
            case 4:
                return SnapController.onDeskDeactivated$lambda$8(this.f$0, this.f$1);
            case 5:
                return SnapController.getDividerBounds$lambda$13(this.f$0, this.f$1);
            default:
                return SnapController.onDeskRemoved$lambda$11(this.f$0, this.f$1);
        }
    }
}
