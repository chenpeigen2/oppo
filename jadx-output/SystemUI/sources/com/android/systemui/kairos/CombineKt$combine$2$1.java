package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.InitScope;
import com.android.systemui.kairos.internal.StateImpl;
import com.android.systemui.kairos.internal.store.MapHolderK;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CombineKt$combine$2$1 implements Function1 {
    public /* synthetic */ Map $this_combine;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        InitScope initScope = (InitScope) obj;
        Map map = this.$this_combine;
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMap.put(entry.getKey(), (StateImpl) ((State) entry.getValue()).getInit$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos().connect(initScope));
        }
        return new MapHolderK(MapHolderK.m5858constructorimpl(linkedHashMap));
    }
}
