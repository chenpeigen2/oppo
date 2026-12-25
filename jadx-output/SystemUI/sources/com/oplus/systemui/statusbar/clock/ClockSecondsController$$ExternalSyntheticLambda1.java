package com.oplus.systemui.statusbar.clock;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ClockSecondsController$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ClockSecondsController f$0;

    public /* synthetic */ ClockSecondsController$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        ClockSecondsController clockSecondsController = this.f$0;
        switch (i) {
            case 0:
                return ClockSecondsController.m10489$r8$lambda$ZZhl5DDOKtNIa5GZuO6Wm1QA0Y(clockSecondsController);
            default:
                ClockSecondsController.access$syncDeadlineOnScreenOnLocked(clockSecondsController);
                return Unit.INSTANCE;
        }
    }
}
