package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.DeferredValue;
import com.android.systemui.kairos.Events;
import com.android.systemui.kairos.KeyedEvents;
import com.android.systemui.kairos.util.FullNameTag;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.NameTaggingDisabled;
import com.android.systemui.kairos.util.TaggingKt;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class StateScopeImpl$$ExternalSyntheticLambda3 implements Function0 {
    public /* synthetic */ DeferredValue f$0;
    public /* synthetic */ KeyedEvents f$1;
    public /* synthetic */ StateScopeImpl f$2;
    public /* synthetic */ NameData f$3;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        NameData fullNameTag;
        DeferredValue deferredValue = this.f$0;
        KeyedEvents keyedEvents = this.f$1;
        StateScopeImpl stateScopeImpl = this.f$2;
        NameData nameData = this.f$3;
        Map map = (Map) deferredValue.getUnwrapped$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos().getValue();
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            Object key2 = entry.getKey();
            Function1 function1 = (Function1) entry.getValue();
            Events events = keyedEvents.get(key2);
            if (!TaggingKt.TaggingEnabled) {
                fullNameTag = NameTaggingDisabled.INSTANCE;
            } else if (nameData instanceof NameTaggingDisabled) {
                fullNameTag = nameData;
            } else {
                if (!(nameData instanceof FullNameTag)) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
                StateScopeImpl$applyLatestStatefulForKey$lambda$4$lambda$3$$inlined$mapName$1 stateScopeImpl$applyLatestStatefulForKey$lambda$4$lambda$3$$inlined$mapName$1 = new StateScopeImpl$applyLatestStatefulForKey$lambda$4$lambda$3$$inlined$mapName$1(0);
                stateScopeImpl$applyLatestStatefulForKey$lambda$4$lambda$3$$inlined$mapName$1.$this_mapName = nameData;
                stateScopeImpl$applyLatestStatefulForKey$lambda$4$lambda$3$$inlined$mapName$1.$k$inlined = key2;
                stateScopeImpl$applyLatestStatefulForKey$lambda$4$lambda$3$$inlined$mapName$1.this$0 = stateScopeImpl;
                VarHandle.storeStoreFence();
                fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) stateScopeImpl$applyLatestStatefulForKey$lambda$4$lambda$3$$inlined$mapName$1), ((FullNameTag) nameData).getOperatorName());
            }
            linkedHashMap.put(key, function1.invoke(stateScopeImpl.childStateScope(events, fullNameTag)));
        }
        return linkedHashMap;
    }
}
