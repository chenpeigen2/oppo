package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.internal.util.HashStringKt;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.TaggingKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.internal.Reflection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DerivedZipped6 extends StateDerived {
    private final NameData nameData;
    private final Init sa;
    private final Init sb;
    private final Init sc;
    private final Init sd;
    private final Init se;
    private final Init sf;
    private final Function7 transform;

    public DerivedZipped6(NameData nameData, Init init, Init init2, Init init3, Init init4, Init init5, Init init6, Function7 function7) {
        this.nameData = nameData;
        this.sa = init;
        this.sb = init2;
        this.sc = init3;
        this.sd = init4;
        this.se = init5;
        this.sf = init6;
        this.transform = function7;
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

    public final Init getSe() {
        return this.se;
    }

    public final Init getSf() {
        return this.sf;
    }

    public final Function7 getTransform() {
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
        Pair<Object, Long> currentWithEpoch5 = ((StateImpl) this.se.connect(evalScope)).getStore().getCurrentWithEpoch(evalScope);
        Object objComponent15 = currentWithEpoch5.component1();
        long jMax5 = Math.max(jMax4, ((Number) currentWithEpoch5.component2()).longValue());
        Pair<Object, Long> currentWithEpoch6 = ((StateImpl) this.sf.connect(evalScope)).getStore().getCurrentWithEpoch(evalScope);
        Object objComponent16 = currentWithEpoch6.component1();
        long jMax6 = Math.max(jMax5, ((Number) currentWithEpoch6.component2()).longValue());
        if (jMax6 > getValidatedEpoch()) {
            return TuplesKt.to(this.transform.invoke(evalScope, objComponent1, objComponent12, objComponent13, objComponent14, objComponent15, objComponent16), Long.valueOf(jMax6));
        }
        return null;
    }

    public String toString() {
        return Reflection.getOrCreateKotlinClass(DerivedZipped6.class).getSimpleName() + "@" + HashStringKt.getHashString(this) + "[" + this.nameData + "]";
    }
}
