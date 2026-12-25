package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.util.Maybe;
import com.android.systemui.kairos.util.MaybeKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class StateImplKt$distinctChanges$newValues$1 implements Function3 {
    public final /* synthetic */ CachedStateStore $state;

    public StateImplKt$distinctChanges$newValues$1(CachedStateStore cachedStateStore) {
        this.$state = cachedStateStore;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Object objMaybeOf;
        EvalScope evalScope = (EvalScope) obj;
        ((Number) obj3).intValue();
        CachedStateStore cachedStateStore = this.$state;
        if (Intrinsics.areEqual(obj2, cachedStateStore.getCurrentWithEpoch(evalScope).component1())) {
            objMaybeOf = MaybeKt.maybeOf();
        } else {
            cachedStateStore.setCacheFromPush(evalScope.getEpoch(), obj2);
            objMaybeOf = MaybeKt.maybeOf(obj2);
        }
        return new Maybe(objMaybeOf);
    }
}
