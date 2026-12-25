package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.CoalescingMutableEvents;
import com.android.systemui.kairos.util.Maybe;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class BuildScopeImpl$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ BuildScopeImpl$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                return BuildScopeImpl.m5823$r8$lambda$0iRHkTNOQgQcA4E4wQDDmazKck((BuildScopeImpl) obj);
            case 1:
                ((AtomicReference) obj).set(new Maybe(Maybe.Companion.m5872getAbsentf9iE5qs()));
                return Unit.INSTANCE;
            case 2:
                return ((Function1) obj).invoke(NoScope.INSTANCE);
            default:
                Unit unit = Unit.INSTANCE;
                ((CoalescingMutableEvents) obj).emit(unit);
                return unit;
        }
    }
}
