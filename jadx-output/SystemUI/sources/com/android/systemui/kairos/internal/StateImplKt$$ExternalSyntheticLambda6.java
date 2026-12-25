package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.internal.store.FastIterable;
import com.android.systemui.kairos.internal.store.MapKKt$asFastIterable$1;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class StateImplKt$$ExternalSyntheticLambda6 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ StateImplKt$$ExternalSyntheticLambda6(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                Iterable iterable = (Iterable) ((Init) obj2).connect((EvalScope) obj);
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(((StateImpl) it.next()).getChanges());
                }
                MapKKt$asFastIterable$1 mapKKt$asFastIterable$1 = new MapKKt$asFastIterable$1();
                mapKKt$asFastIterable$1.$this_asFastIterable = arrayList;
                VarHandle.storeStoreFence();
                return mapKKt$asFastIterable$1;
            case 1:
                FastIterable fastIterable = (FastIterable) ((Init) obj2).connect((EvalScope) obj);
                StateImplKt$zipStateMap$lambda$44$$inlined$map$1 stateImplKt$zipStateMap$lambda$44$$inlined$map$1 = new StateImplKt$zipStateMap$lambda$44$$inlined$map$1();
                stateImplKt$zipStateMap$lambda$44$$inlined$map$1.$this_map = fastIterable;
                VarHandle.storeStoreFence();
                return stateImplKt$zipStateMap$lambda$44$$inlined$map$1;
            default:
                return (StateImpl) obj2;
        }
    }
}
