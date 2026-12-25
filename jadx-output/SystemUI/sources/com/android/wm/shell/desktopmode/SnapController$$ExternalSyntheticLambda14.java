package com.android.wm.shell.desktopmode;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SnapController$$ExternalSyntheticLambda14 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SnapController f$0;

    public /* synthetic */ SnapController$$ExternalSyntheticLambda14(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        SnapController snapController = this.f$0;
        switch (i) {
            case 0:
                return SnapController.onRecentsAnimationEndedToSameDesk$lambda$4(snapController);
            default:
                return SnapController.onTaskLaunchStarted$lambda$15(snapController);
        }
    }
}
