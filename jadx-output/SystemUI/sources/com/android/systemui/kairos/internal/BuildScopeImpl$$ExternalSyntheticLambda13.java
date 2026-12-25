package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.CoalescingMutableEvents;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class BuildScopeImpl$$ExternalSyntheticLambda13 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ BuildScopeImpl$$ExternalSyntheticLambda13(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                Unit unit = Unit.INSTANCE;
                ((CoalescingMutableEvents) obj2).emit(unit);
                return unit;
            default:
                ((EvalScope) obj).scheduleDeactivation((Output) obj2);
                return Unit.INSTANCE;
        }
    }
}
