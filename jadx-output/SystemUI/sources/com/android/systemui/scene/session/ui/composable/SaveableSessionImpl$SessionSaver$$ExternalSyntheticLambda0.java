package com.android.systemui.scene.session.ui.composable;

import androidx.compose.runtime.saveable.SaverScope;
import com.android.systemui.scene.session.ui.composable.SaveableSessionImpl;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SaveableSessionImpl$SessionSaver$$ExternalSyntheticLambda0 implements Function2 {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Object unrestored;
        SaverScope saverScope = (SaverScope) obj;
        Map<String, SaveableSessionImpl.StorageEntry> saveableStorage = ((SaveableSessionImpl) obj2).getSaveableStorage();
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(saveableStorage.size()));
        Iterator<T> it = saveableStorage.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            SaveableSessionImpl.StorageEntry storageEntry = (SaveableSessionImpl.StorageEntry) entry.getValue();
            if (storageEntry instanceof SaveableSessionImpl.StorageEntry.Unrestored) {
                unrestored = ((SaveableSessionImpl.StorageEntry.Unrestored) storageEntry).getUnrestored();
            } else {
                if (!(storageEntry instanceof SaveableSessionImpl.StorageEntry.Restored)) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                ((SaveableSessionImpl.StorageEntry.Restored) storageEntry).saveEntry(saverScope);
                unrestored = Unit.INSTANCE;
            }
            linkedHashMap.put(key, unrestored);
        }
        return linkedHashMap;
    }
}
