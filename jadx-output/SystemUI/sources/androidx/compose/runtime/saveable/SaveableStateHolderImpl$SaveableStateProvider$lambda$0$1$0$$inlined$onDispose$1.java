package androidx.compose.runtime.saveable;

import androidx.collection.MutableScatterMap;
import androidx.compose.runtime.DisposableEffectResult;
import java.util.List;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SaveableStateHolderImpl$SaveableStateProvider$lambda$0$1$0$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ Object $key$inlined;
    public /* synthetic */ SaveableStateRegistryWrapper $registry$inlined;
    public /* synthetic */ SaveableStateHolderImpl this$0;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        SaveableStateHolderImpl saveableStateHolderImpl = this.this$0;
        MutableScatterMap mutableScatterMap = saveableStateHolderImpl.registries;
        Object obj = this.$key$inlined;
        Object objRemove = mutableScatterMap.remove(obj);
        SaveableStateRegistryWrapper saveableStateRegistryWrapper = this.$registry$inlined;
        if (objRemove == saveableStateRegistryWrapper) {
            Map map = saveableStateHolderImpl.savedStates;
            Map<String, List<Object>> mapPerformSave = saveableStateRegistryWrapper.performSave();
            if (mapPerformSave.isEmpty()) {
                map.remove(obj);
            } else {
                map.put(obj, mapPerformSave);
            }
        }
    }
}
