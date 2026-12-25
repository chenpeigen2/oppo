package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.internal.util.HashStringKt;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.TaggingKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Reflection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DerivedZipped4 extends StateDerived {
    private final NameData nameData;
    private final Init sa;
    private final Init sb;
    private final Init sc;
    private final Init sd;
    private final Function5 transform;

    public DerivedZipped4(NameData nameData, Init init, Init init2, Init init3, Init init4, Function5 function5) {
        this.nameData = nameData;
        this.sa = init;
        this.sb = init2;
        this.sc = init3;
        this.sd = init4;
        this.transform = function5;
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

    public final Init getSc() {
        return this.sc;
    }

    public final Init getSd() {
        return this.sd;
    }

    public final Function5 getTransform() {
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
        Pair<Object, Long> currentWithEpoch3 = ((StateImpl) this.sc.connect(evalScope)).getStore().getCurrentWithEpoch(evalScope);
        Object objComponent13 = currentWithEpoch3.component1();
        long jMax3 = Math.max(jMax2, ((Number) currentWithEpoch3.component2()).longValue());
        Pair<Object, Long> currentWithEpoch4 = ((StateImpl) this.sd.connect(evalScope)).getStore().getCurrentWithEpoch(evalScope);
        Object objComponent14 = currentWithEpoch4.component1();
        long jMax4 = Math.max(jMax3, ((Number) currentWithEpoch4.component2()).longValue());
        if (jMax4 > getValidatedEpoch()) {
            return TuplesKt.to(this.transform.invoke(evalScope, objComponent1, objComponent12, objComponent13, objComponent14), Long.valueOf(jMax4));
        }
        return null;
    }

    public String toString() {
        return Reflection.getOrCreateKotlinClass(DerivedZipped4.class).getSimpleName() + "@" + HashStringKt.getHashString(this) + "[" + this.nameData + "]";
    }
}
