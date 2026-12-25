package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.EvalScope;
import com.android.systemui.kairos.internal.EventsImpl;
import com.android.systemui.kairos.internal.StateImpl;
import com.android.systemui.kairos.internal.store.MapHolderK;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MergeKt$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Incremental f$0;

    public /* synthetic */ MergeKt$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Incremental incremental = this.f$0;
        EvalScope evalScope = (EvalScope) obj;
        switch (i) {
            case 0:
                Map map = (Map) MergeKt$$ExternalSyntheticOutline0.m((StateImpl) incremental.getInit$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos().connect(evalScope), evalScope);
                LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
                for (Map.Entry entry : map.entrySet()) {
                    linkedHashMap.put(entry.getKey(), (EventsImpl) EventsKt.getInit((Events) entry.getValue()).connect(evalScope));
                }
                return new MapHolderK(MapHolderK.m5858constructorimpl(linkedHashMap));
            default:
                Map map2 = (Map) MergeKt$$ExternalSyntheticOutline0.m((StateImpl) incremental.getInit$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos().connect(evalScope), evalScope);
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map2.size()));
                for (Map.Entry entry2 : map2.entrySet()) {
                    linkedHashMap2.put(entry2.getKey(), (EventsImpl) EventsKt.getInit((Events) entry2.getValue()).connect(evalScope));
                }
                return new MapHolderK(MapHolderK.m5858constructorimpl(linkedHashMap2));
        }
    }
}
