package com.oplus.systemui.statusbar.notification.collection.coordinator;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class OplusHeadsUpCoordinator$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusHeadsUpCoordinator f$0;

    public /* synthetic */ OplusHeadsUpCoordinator$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        OplusHeadsUpCoordinator oplusHeadsUpCoordinator = this.f$0;
        switch (i) {
            case 0:
                return Boolean.valueOf(OplusHeadsUpCoordinator.$r8$lambda$8uGWlZ4QqxTilioZZi1BT2YTVD0(oplusHeadsUpCoordinator));
            default:
                oplusHeadsUpCoordinator.tryCloseAonCamera();
                return Unit.INSTANCE;
        }
    }
}
