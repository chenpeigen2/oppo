package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.internal.util.HashStringKt;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.TaggingKt;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Reflection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DerivedZippedList extends StateDerived {
    private final NameData nameData;
    private final Init upstream;

    public DerivedZippedList(NameData nameData, Init init) {
        this.nameData = nameData;
        this.upstream = init;
        TaggingKt.forceInit(nameData);
    }

    public final NameData getNameData() {
        return this.nameData;
    }

    public final Init getUpstream() {
        return this.upstream;
    }

    @Override // com.android.systemui.kairos.internal.StateDerived
    public Pair<List<Object>, Long> recalc(EvalScope evalScope) {
        List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
        List list = (List) this.upstream.connect(evalScope);
        int size = list.size();
        long jMax = 0;
        for (int i = 0; i < size; i++) {
            Pair<Object, Long> currentWithEpoch = ((StateImpl) list.get(i)).getStore().getCurrentWithEpoch(evalScope);
            Object objComponent1 = currentWithEpoch.component1();
            jMax = Math.max(jMax, ((Number) currentWithEpoch.component2()).longValue());
            listCreateListBuilder.add(objComponent1);
        }
        return TuplesKt.to(CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder), Long.valueOf(jMax));
    }

    public String toString() {
        return Reflection.getOrCreateKotlinClass(DerivedZippedList.class).getSimpleName() + "@" + HashStringKt.getHashString(this) + "[" + this.nameData + "]";
    }
}
