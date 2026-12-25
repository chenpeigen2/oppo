package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.internal.util.HashStringKt;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.TaggingKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Reflection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DerivedMap extends StateDerived {
    private final NameData nameData;
    private final Function2 transform;
    private final Function1 upstream;

    public DerivedMap(NameData nameData, Function1 function1, Function2 function2) {
        this.nameData = nameData;
        this.upstream = function1;
        this.transform = function2;
        TaggingKt.forceInit(nameData);
    }

    public final NameData getNameData() {
        return this.nameData;
    }

    public final Function1 getUpstream() {
        return this.upstream;
    }

    @Override // com.android.systemui.kairos.internal.StateDerived
    public Pair<Object, Long> recalc(EvalScope evalScope) {
        Pair<Object, Long> currentWithEpoch = ((StateImpl) this.upstream.invoke(evalScope)).getStore().getCurrentWithEpoch(evalScope);
        Object objComponent1 = currentWithEpoch.component1();
        long jLongValue = ((Number) currentWithEpoch.component2()).longValue();
        if (jLongValue > getValidatedEpoch()) {
            return TuplesKt.to(this.transform.invoke(evalScope, objComponent1), Long.valueOf(jLongValue));
        }
        return null;
    }

    public String toString() {
        return Reflection.getOrCreateKotlinClass(DerivedMap.class).getSimpleName() + "@" + HashStringKt.getHashString(this) + "[" + this.nameData + "]";
    }
}
