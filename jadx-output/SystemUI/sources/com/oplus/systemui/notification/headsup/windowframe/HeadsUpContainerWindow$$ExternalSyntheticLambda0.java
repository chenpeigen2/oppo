package com.oplus.systemui.notification.headsup.windowframe;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class HeadsUpContainerWindow$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ HeadsUpContainerWindow f$0;

    public /* synthetic */ HeadsUpContainerWindow$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        HeadsUpContainerWindow headsUpContainerWindow = this.f$0;
        switch (i) {
            case 0:
                return headsUpContainerWindow.getView();
            case 1:
                headsUpContainerWindow.notifySizeOrLocationChanged(null);
                return Unit.INSTANCE;
            case 2:
                return HeadsUpContainerWindow.$r8$lambda$cmsM9WJ_brVkYFsf0YyrHYhsS6U(headsUpContainerWindow);
            default:
                return HeadsUpContainerWindow.m10295$r8$lambda$KmrlM24zAWPkoRTgPXqLvpsHi0(headsUpContainerWindow);
        }
    }
}
