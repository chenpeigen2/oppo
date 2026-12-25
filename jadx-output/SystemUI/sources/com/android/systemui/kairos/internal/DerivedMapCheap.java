package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.internal.util.HashStringKt;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.TaggingKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Reflection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DerivedMapCheap extends StateStore {
    private final NameData nameData;
    private final Function2 transform;
    private final Init upstream;

    public DerivedMapCheap(NameData nameData, Init init, Function2 function2) {
        this.nameData = nameData;
        this.upstream = init;
        this.transform = function2;
        TaggingKt.forceInit(nameData);
    }

    @Override // com.android.systemui.kairos.internal.StateStore
    public Pair<Object, Long> getCurrentWithEpoch(EvalScope evalScope) {
        Pair<Object, Long> currentWithEpoch = ((StateImpl) this.upstream.connect(evalScope)).getStore().getCurrentWithEpoch(evalScope);
        return TuplesKt.to(this.transform.invoke(evalScope, currentWithEpoch.component1()), Long.valueOf(((Number) currentWithEpoch.component2()).longValue()));
    }

    public final NameData getNameData() {
        return this.nameData;
    }

    public final Init getUpstream() {
        return this.upstream;
    }

    public String toString() {
        return Reflection.getOrCreateKotlinClass(DerivedMapCheap.class).getSimpleName() + "@" + HashStringKt.getHashString(this) + "[" + this.nameData + "]";
    }
}
