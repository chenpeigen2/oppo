package androidx.compose.runtime.saveable;

import androidx.collection.MutableScatterMap;
import androidx.collection.ScatterMapKt;
import androidx.compose.runtime.saveable.SaveableStateRegistry;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.text.CharsKt__CharJVMKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class SaveableStateRegistryImpl implements SaveableStateRegistry {
    private final Function1 canBeSaved;
    private final MutableScatterMap restored;
    private MutableScatterMap valueProviders;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.runtime.saveable.SaveableStateRegistryImpl$registerProvider$3, reason: invalid class name */
    public final class AnonymousClass3 implements SaveableStateRegistry.Entry {
        public /* synthetic */ String $key;
        public /* synthetic */ Function0 $valueProvider;
        public /* synthetic */ MutableScatterMap $valueProviders;

        public final void unregister() {
            MutableScatterMap mutableScatterMap = this.$valueProviders;
            String str = this.$key;
            List list = (List) mutableScatterMap.remove(str);
            if (list != null) {
                list.remove(this.$valueProvider);
            }
            List list2 = list;
            if (list2 == null || list2.isEmpty()) {
                return;
            }
            mutableScatterMap.set(str, list);
        }
    }

    public SaveableStateRegistryImpl(Map<String, ? extends List<? extends Object>> map, Function1 function1) {
        MutableScatterMap mutableScatterMap;
        this.canBeSaved = function1;
        if (map == null || map.isEmpty()) {
            mutableScatterMap = null;
        } else {
            int i = SaveableStateRegistryKt.$r8$clinit;
            mutableScatterMap = new MutableScatterMap(map.size());
            mutableScatterMap.putAll(map);
        }
        this.restored = mutableScatterMap;
    }

    @Override // androidx.compose.runtime.saveable.SaveableStateRegistry
    public boolean canBeSaved(Object obj) {
        return ((Boolean) this.canBeSaved.invoke(obj)).booleanValue();
    }

    @Override // androidx.compose.runtime.saveable.SaveableStateRegistry
    public Object consumeRestored(String str) {
        MutableScatterMap mutableScatterMap;
        MutableScatterMap mutableScatterMap2 = this.restored;
        List list = mutableScatterMap2 != null ? (List) mutableScatterMap2.remove(str) : null;
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return null;
        }
        if (list.size() > 1 && (mutableScatterMap = this.restored) != null) {
        }
        return list.get(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0096  */
    @Override // androidx.compose.runtime.saveable.SaveableStateRegistry
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.Map<java.lang.String, java.util.List<java.lang.Object>> performSave() {
        /*
            Method dump skipped, instructions count: 353
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.saveable.SaveableStateRegistryImpl.performSave():java.util.Map");
    }

    @Override // androidx.compose.runtime.saveable.SaveableStateRegistry
    public SaveableStateRegistry.Entry registerProvider(String str, Function0 function0) {
        int i = SaveableStateRegistryKt.$r8$clinit;
        int length = str.length();
        boolean z = false;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                z = true;
                break;
            }
            if (!CharsKt__CharJVMKt.isWhitespace(str.charAt(i2))) {
                break;
            }
            i2++;
        }
        if (z) {
            Path$$ExternalSyntheticBUOutline0.m("Registered key is empty or blank");
            return null;
        }
        MutableScatterMap mutableScatterMapMutableScatterMapOf = this.valueProviders;
        if (mutableScatterMapMutableScatterMapOf == null) {
            mutableScatterMapMutableScatterMapOf = ScatterMapKt.mutableScatterMapOf();
            this.valueProviders = mutableScatterMapMutableScatterMapOf;
        }
        Object arrayList = mutableScatterMapMutableScatterMapOf.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList();
            mutableScatterMapMutableScatterMapOf.set(str, arrayList);
        }
        ((List) arrayList).add(function0);
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.$valueProviders = mutableScatterMapMutableScatterMapOf;
        anonymousClass3.$key = str;
        anonymousClass3.$valueProvider = function0;
        VarHandle.storeStoreFence();
        return anonymousClass3;
    }
}
