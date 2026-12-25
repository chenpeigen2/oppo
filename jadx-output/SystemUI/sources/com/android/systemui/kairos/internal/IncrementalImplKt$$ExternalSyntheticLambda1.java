package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.internal.store.StoreEntry;
import com.android.systemui.kairos.util.Maybe;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class IncrementalImplKt$$ExternalSyntheticLambda1 implements Function3 {
    public /* synthetic */ Function2 f$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Function2 function2 = this.f$0;
        EvalScope evalScope = (EvalScope) obj;
        Map map = (Map) obj2;
        ((Integer) obj3).intValue();
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            Object key2 = entry.getKey();
            Object objM5871unboximpl = ((Maybe) entry.getValue()).m5871unboximpl();
            linkedHashMap.put(key, new Maybe(objM5871unboximpl == Maybe.MissingValue.INSTANCE ? Maybe.Companion.m5872getAbsentf9iE5qs() : Maybe.Companion.m5873presentae06X6M(function2.invoke(evalScope, new StoreEntry(key2, objM5871unboximpl)))));
        }
        return linkedHashMap;
    }
}
