package com.android.systemui.lowlight.data.repository;

import com.android.systemui.lowlight.shared.model.LowLightActionEntry;
import com.android.systemui.lowlight.shared.model.LowLightDisplayBehavior;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LowLightRepositoryImpl implements LowLightRepository {
    private final Map<LowLightDisplayBehavior, LowLightActionEntry> actionMapping;

    public LowLightRepositoryImpl(Set<LowLightActionEntry> set) {
        Set<LowLightActionEntry> set2 = set;
        int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(set2, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity < 16 ? 16 : iMapCapacity);
        for (Object obj : set2) {
            linkedHashMap.put(((LowLightActionEntry) obj).getBehavior(), obj);
        }
        this.actionMapping = linkedHashMap;
    }

    @Override // com.android.systemui.lowlight.data.repository.LowLightRepository
    public LowLightActionEntry getEntry(LowLightDisplayBehavior lowLightDisplayBehavior) {
        return this.actionMapping.get(lowLightDisplayBehavior);
    }
}
