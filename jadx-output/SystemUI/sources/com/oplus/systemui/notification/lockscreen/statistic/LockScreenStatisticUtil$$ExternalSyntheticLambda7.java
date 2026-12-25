package com.oplus.systemui.notification.lockscreen.statistic;

import android.content.Context;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import oplus.util.OplusStatistics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class LockScreenStatisticUtil$$ExternalSyntheticLambda7 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ LockScreenStatisticUtil$$ExternalSyntheticLambda7(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                break;
            case 1:
                ((Function0) obj).invoke();
                break;
            default:
                Context context = (Context) obj;
                LockScreenStatisticUtil lockScreenStatisticUtil = LockScreenStatisticUtil.INSTANCE;
                context.getClass();
                Map sinkCommonMap = lockScreenStatisticUtil.getSinkCommonMap(context);
                sinkCommonMap.put("type", "4");
                OplusStatistics.onCommon(context, "20082", "20082003", "capsule_expose", sinkCommonMap, true);
                break;
        }
        return Unit.INSTANCE;
    }
}
