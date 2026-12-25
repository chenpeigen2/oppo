package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.EvalScope;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class CoalescingMutableEvents$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ CoalescingMutableEvents$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                int i2 = CoalescingMutableEvents.$r8$clinit;
                if (((AtomicReference) obj2).compareAndSet(null, ((EvalScope) obj).getNetwork())) {
                    return Unit.INSTANCE;
                }
                Path$$ExternalSyntheticBUOutline0.m$1("Network mismatch");
                return null;
            case 1:
                int i3 = CoalescingMutableEvents.$r8$clinit;
                if (((AtomicReference) obj2).compareAndSet(((EvalScope) obj).getNetwork(), null)) {
                    return Unit.INSTANCE;
                }
                Path$$ExternalSyntheticBUOutline0.m$1("Network mismatch");
                return null;
            default:
                return CoalescingMutableEvents.$r8$lambda$7qO9wLQz2R7l8MMEnEHkc9cEgok((CoalescingMutableEvents) obj2, (EvalScope) obj);
        }
    }
}
