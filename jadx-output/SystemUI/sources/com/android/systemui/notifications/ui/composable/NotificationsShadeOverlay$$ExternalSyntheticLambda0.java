package com.android.systemui.notifications.ui.composable;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class NotificationsShadeOverlay$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NotificationsShadeOverlay f$0;

    public /* synthetic */ NotificationsShadeOverlay$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        NotificationsShadeOverlay notificationsShadeOverlay = this.f$0;
        switch (i) {
            case 0:
                return notificationsShadeOverlay.contentViewModelFactory.create();
            default:
                return notificationsShadeOverlay.actionsViewModelFactory.create();
        }
    }
}
