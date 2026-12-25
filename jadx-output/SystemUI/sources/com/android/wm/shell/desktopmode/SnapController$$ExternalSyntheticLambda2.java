package com.android.wm.shell.desktopmode;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SnapController$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SnapController f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;

    public /* synthetic */ SnapController$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return SnapController.removeTaskIfTiled$lambda$2(this.f$0, this.f$1, this.f$2);
            case 1:
                return SnapController.onDeskActivated$lambda$10(this.f$0, this.f$1, this.f$2);
            case 2:
                return SnapController.onDeskSwitchAnimationEnded$lambda$17(this.f$0, this.f$1, this.f$2);
            default:
                return SnapController.notifyTilingOfExplodedViewReorder$lambda$12(this.f$0, this.f$1, this.f$2);
        }
    }
}
