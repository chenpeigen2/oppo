package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.util.Maybe;
import com.android.systemui.kairos.util.MaybeKt;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class IncrementalImplKt$calmUpdates$maybeChanges$1 implements Function3 {
    public final /* synthetic */ CachedStateStore $state;

    public IncrementalImplKt$calmUpdates$maybeChanges$1(CachedStateStore cachedStateStore) {
        this.$state = cachedStateStore;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        EvalScope evalScope = (EvalScope) obj;
        ((Number) obj3).intValue();
        CachedStateStore cachedStateStore = this.$state;
        Map map = (Map) cachedStateStore.getCurrentWithEpoch(evalScope).component1();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map mutableMap = MapsKt__MapsKt.toMutableMap(map);
        IncrementalImplKt$applyPatchCalm$1 incrementalImplKt$applyPatchCalm$1 = new IncrementalImplKt$applyPatchCalm$1();
        incrementalImplKt$applyPatchCalm$1.$current = map;
        incrementalImplKt$applyPatchCalm$1.$filteredPatch = linkedHashMap;
        incrementalImplKt$applyPatchCalm$1.$new = mutableMap;
        VarHandle.storeStoreFence();
        ((Map) obj2).forEach(incrementalImplKt$applyPatchCalm$1);
        Pair pair = null;
        Pair pair2 = !linkedHashMap.isEmpty() ? TuplesKt.to(linkedHashMap, mutableMap) : null;
        if (pair2 != null) {
            cachedStateStore.setCacheFromPush(evalScope.getEpoch(), (Map) pair2.component2());
            pair = pair2;
        }
        return new Maybe(pair != null ? MaybeKt.maybeOf(pair) : MaybeKt.maybeOf());
    }
}
