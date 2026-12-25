package com.oplus.systemui.notification.lockscreen.statistic;

import android.content.Context;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import oplus.util.OplusStatistics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class LockScreenStatisticUtil$$ExternalSyntheticLambda5 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Context f$0;
    public /* synthetic */ HashMap f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                OplusStatistics.onCommon(this.f$0, "20082", "20082003", "lockscreen_stack_expand_daily", this.f$1, true);
                break;
            default:
                OplusStatistics.onCommon(this.f$0, "20082", "20082003", "lockscreen_static_to_dynamic_daily", this.f$1, true);
                break;
        }
        return Unit.INSTANCE;
    }
}
