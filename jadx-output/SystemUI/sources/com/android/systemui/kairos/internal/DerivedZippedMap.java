package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.internal.store.FastIterable;
import com.android.systemui.kairos.internal.store.MapK;
import com.android.systemui.kairos.internal.store.MutableMapK;
import com.android.systemui.kairos.internal.util.HashStringKt;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.TaggingKt;
import java.lang.invoke.VarHandle;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Ref$LongRef;
import kotlin.jvm.internal.Reflection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DerivedZippedMap extends StateDerived {
    private final NameData nameData;
    public final int numStates;
    private final MutableMapK.Factory storeFactory;
    private final Init upstream;

    public DerivedZippedMap(NameData nameData, int i, Init init, MutableMapK.Factory factory) {
        this.nameData = nameData;
        this.numStates = i;
        this.upstream = init;
        this.storeFactory = factory;
        TaggingKt.forceInit(nameData);
    }

    public final NameData getNameData() {
        return this.nameData;
    }

    public final int getNumStates() {
        return this.numStates;
    }

    public final MutableMapK.Factory getStoreFactory() {
        return this.storeFactory;
    }

    public final Init getUpstream() {
        return this.upstream;
    }

    @Override // com.android.systemui.kairos.internal.StateDerived
    public Pair<MapK, Long> recalc(EvalScope evalScope) {
        Ref$LongRef ref$LongRef = new Ref$LongRef();
        MutableMapK mutableMapKCreate = this.storeFactory.create(Integer.valueOf(this.numStates));
        FastIterable fastIterable = (FastIterable) this.upstream.connect(evalScope);
        DerivedZippedMap$$ExternalSyntheticLambda0 derivedZippedMap$$ExternalSyntheticLambda0 = new DerivedZippedMap$$ExternalSyntheticLambda0();
        derivedZippedMap$$ExternalSyntheticLambda0.f$0 = evalScope;
        derivedZippedMap$$ExternalSyntheticLambda0.f$1 = ref$LongRef;
        derivedZippedMap$$ExternalSyntheticLambda0.f$2 = mutableMapKCreate;
        VarHandle.storeStoreFence();
        fastIterable.forEach(derivedZippedMap$$ExternalSyntheticLambda0);
        if (ref$LongRef.element > getValidatedEpoch()) {
            return TuplesKt.to(mutableMapKCreate, Long.valueOf(ref$LongRef.element));
        }
        return null;
    }

    public String toString() {
        return Reflection.getOrCreateKotlinClass(DerivedZippedMap.class).getSimpleName() + "@" + HashStringKt.getHashString(this) + "[" + this.nameData + "]";
    }
}
