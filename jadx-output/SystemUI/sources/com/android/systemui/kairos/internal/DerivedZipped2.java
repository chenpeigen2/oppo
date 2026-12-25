package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.internal.util.HashStringKt;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.TaggingKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Reflection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DerivedZipped2 extends StateDerived {
    private final NameData nameData;
    private final Init sa;
    private final Init sb;
    private final Function3 transform;

    public DerivedZipped2(NameData nameData, Init init, Init init2, Function3 function3) {
        this.nameData = nameData;
        this.sa = init;
        this.sb = init2;
        this.transform = function3;
        TaggingKt.forceInit(nameData);
    }

    public final NameData getNameData() {
        return this.nameData;
    }

    public final Init getSa() {
        return this.sa;
    }

    public final Init getSb() {
        return this.sb;
    }

    public final Function3 getTransform() {
        return this.transform;
    }

    @Override // com.android.systemui.kairos.internal.StateDerived
    public Pair<Object, Long> recalc(EvalScope evalScope) {
        Pair<Object, Long> currentWithEpoch = ((StateImpl) this.sa.connect(evalScope)).getStore().getCurrentWithEpoch(evalScope);
        Object objComponent1 = currentWithEpoch.component1();
        long jMax = Math.max(0L, ((Number) currentWithEpoch.component2()).longValue());
        Pair<Object, Long> currentWithEpoch2 = ((StateImpl) this.sb.connect(evalScope)).getStore().getCurrentWithEpoch(evalScope);
        Object objComponent12 = currentWithEpoch2.component1();
        long jMax2 = Math.max(jMax, ((Number) currentWithEpoch2.component2()).longValue());
        if (jMax2 > getValidatedEpoch()) {
            return TuplesKt.to(this.transform.invoke(evalScope, objComponent1, objComponent12), Long.valueOf(jMax2));
        }
        return null;
    }

    public String toString() {
        return Reflection.getOrCreateKotlinClass(DerivedZipped2.class).getSimpleName() + "@" + HashStringKt.getHashString(this) + "[" + this.nameData + "]";
    }
}
