package com.android.systemui.scene.data.repository;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DualShadeEducationRepository$repeatWhenPrefsChange$2 implements FlowCollector {
    public /* synthetic */ DualShadeEducationRepository$activateFor$2$$ExternalSyntheticLambda0 $receiver;

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        Map map = (Map) obj;
        DualShadeEducationRepository$activateFor$2$$ExternalSyntheticLambda0 dualShadeEducationRepository$activateFor$2$$ExternalSyntheticLambda0 = this.$receiver;
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMap.put(entry.getKey(), (String) entry.getValue());
        }
        dualShadeEducationRepository$activateFor$2$$ExternalSyntheticLambda0.invoke(linkedHashMap);
        return Unit.INSTANCE;
    }
}
