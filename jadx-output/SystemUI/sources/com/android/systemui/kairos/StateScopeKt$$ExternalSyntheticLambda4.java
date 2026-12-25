package com.android.systemui.kairos;

import androidx.lifecycle.Lifecycle$Event$$ExternalSyntheticBUOutline0;
import com.android.systemui.kairos.util.Maybe;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class StateScopeKt$$ExternalSyntheticLambda4 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ StateScopeKt$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                Map map = (Map) ((DeferredValue) obj2).getValue();
                Unit unit = Unit.INSTANCE;
                if (map.containsKey(unit)) {
                    return MapsKt__MapsKt.getValue(map, unit);
                }
                Lifecycle$Event$$ExternalSyntheticBUOutline0.m((Object) map, "applyLatest: expected initial result, but none present in: ");
                return null;
            case 1:
                StateScope stateScope = (StateScope) obj;
                Map map2 = (Map) stateScope.sample((Incremental) obj2);
                Map mapCreateMapBuilder = MapsKt__MapsJVMKt.createMapBuilder();
                for (Map.Entry entry : map2.entrySet()) {
                    Object objM5871unboximpl = ((Maybe) stateScope.sample((State) entry.getValue())).m5871unboximpl();
                    if (objM5871unboximpl != Maybe.MissingValue.INSTANCE) {
                        mapCreateMapBuilder.put(entry.getKey(), objM5871unboximpl);
                    }
                }
                return MapsKt__MapsJVMKt.build(mapCreateMapBuilder);
            default:
                StateScope stateScope2 = (StateScope) obj;
                Map map3 = (Map) stateScope2.sample((Incremental) obj2);
                LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map3.size()));
                for (Map.Entry entry2 : map3.entrySet()) {
                    Object key = entry2.getKey();
                    entry2.getKey();
                    linkedHashMap.put(key, stateScope2.sample((Transactional) entry2.getValue()));
                }
                return linkedHashMap;
        }
    }
}
