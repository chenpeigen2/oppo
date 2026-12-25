package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.EvalScope;
import com.android.systemui.kairos.internal.EventsImpl;
import com.android.systemui.kairos.internal.Init;
import com.android.systemui.kairos.internal.store.MapHolderK;
import com.android.systemui.kairos.util.Maybe;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MergeKt$mergeEventsIncrementally$patches$2 implements Function3 {
    public static final MergeKt$mergeEventsIncrementally$patches$2 INSTANCE = new MergeKt$mergeEventsIncrementally$patches$2(0);
    public static final MergeKt$mergeEventsIncrementally$patches$2 INSTANCE$1 = new MergeKt$mergeEventsIncrementally$patches$2(1);
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ MergeKt$mergeEventsIncrementally$patches$2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Init init;
        Init init2;
        switch (this.$r8$classId) {
            case 0:
                EvalScope evalScope = (EvalScope) obj;
                Map map = (Map) obj2;
                ((Number) obj3).intValue();
                LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
                for (Map.Entry entry : map.entrySet()) {
                    Object key = entry.getKey();
                    Object objM5871unboximpl = ((Maybe) entry.getValue()).m5871unboximpl();
                    if (objM5871unboximpl == Maybe.MissingValue.INSTANCE) {
                        objM5871unboximpl = null;
                    }
                    Events events = (Events) objM5871unboximpl;
                    linkedHashMap.put(key, (events == null || (init = EventsKt.getInit(events)) == null) ? null : (EventsImpl) init.connect(evalScope));
                }
                return new MapHolderK(MapHolderK.m5858constructorimpl(linkedHashMap));
            default:
                EvalScope evalScope2 = (EvalScope) obj;
                Map map2 = (Map) obj2;
                ((Number) obj3).intValue();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map2.size()));
                for (Map.Entry entry2 : map2.entrySet()) {
                    Object key2 = entry2.getKey();
                    Object objM5871unboximpl2 = ((Maybe) entry2.getValue()).m5871unboximpl();
                    if (objM5871unboximpl2 == Maybe.MissingValue.INSTANCE) {
                        objM5871unboximpl2 = null;
                    }
                    Events events2 = (Events) objM5871unboximpl2;
                    linkedHashMap2.put(key2, (events2 == null || (init2 = EventsKt.getInit(events2)) == null) ? null : (EventsImpl) init2.connect(evalScope2));
                }
                return new MapHolderK(MapHolderK.m5858constructorimpl(linkedHashMap2));
        }
    }
}
