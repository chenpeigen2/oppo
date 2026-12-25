package com.android.systemui.kairos.internal.store;

import androidx.collection.MutableScatterMap;
import androidx.compose.runtime.OpaqueKey$$ExternalSyntheticOutline0;
import com.android.systemui.kairos.internal.store.MutableMapK;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class HashMapK implements MutableMapK {
    private final MutableScatterMap storage;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Factory implements MutableMapK.Factory {
        @Override // com.android.systemui.kairos.internal.store.MutableMapK.Factory
        public final /* synthetic */ MutableMapK create(Integer num) {
            return new HashMapK(m5857createZs_TqIE(num));
        }

        /* renamed from: create-Zs_TqIE, reason: not valid java name */
        public <V> MutableScatterMap m5857createZs_TqIE(Integer num) {
            return HashMapK.m5848constructorimpl(num != null ? new MutableScatterMap(num.intValue()) : new MutableScatterMap());
        }
    }

    public /* synthetic */ HashMapK(MutableScatterMap mutableScatterMap) {
        this.storage = mutableScatterMap;
    }

    /* renamed from: constructor-impl, reason: not valid java name */
    public static <K, V> MutableScatterMap m5848constructorimpl(MutableScatterMap mutableScatterMap) {
        return mutableScatterMap;
    }

    /* renamed from: forEach-impl, reason: not valid java name */
    public static void m5849forEachimpl(MutableScatterMap mutableScatterMap, Function2 function2) {
        Object[] objArr = mutableScatterMap.keys;
        Object[] objArr2 = mutableScatterMap.values;
        long[] jArr = mutableScatterMap.metadata;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        int i4 = (i << 3) + i3;
                        function2.invoke(objArr[i4], objArr2[i4]);
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    /* renamed from: get-impl, reason: not valid java name */
    public static Object m5850getimpl(MutableScatterMap mutableScatterMap, Object obj) {
        return mutableScatterMap.get(obj);
    }

    /* renamed from: getOrPut-impl, reason: not valid java name */
    public static Object m5851getOrPutimpl(MutableScatterMap mutableScatterMap, Object obj, Function0 function0) {
        int iFindInsertIndex = mutableScatterMap.findInsertIndex(obj);
        if (iFindInsertIndex < 0) {
            Object objInvoke = function0.invoke();
            int i = ~iFindInsertIndex;
            mutableScatterMap.keys[i] = obj;
            mutableScatterMap.values[i] = objInvoke;
            return objInvoke;
        }
        Object obj2 = mutableScatterMap.values[iFindInsertIndex];
        if (obj2 != null) {
            return obj2;
        }
        Object objInvoke2 = function0.invoke();
        mutableScatterMap.keys[iFindInsertIndex] = obj;
        mutableScatterMap.values[iFindInsertIndex] = objInvoke2;
        return objInvoke2;
    }

    /* renamed from: getValue-impl, reason: not valid java name */
    public static Object m5852getValueimpl(MutableScatterMap mutableScatterMap, Object obj) {
        if (!mutableScatterMap.containsKey(obj)) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m(OpaqueKey$$ExternalSyntheticOutline0.m(obj, "no value for key="));
            return null;
        }
        Object obj2 = mutableScatterMap.get(obj);
        obj2.getClass();
        return obj2;
    }

    /* renamed from: readOnlyCopy-B5ehQTU, reason: not valid java name */
    public static MutableScatterMap m5853readOnlyCopyB5ehQTU(MutableScatterMap mutableScatterMap) {
        MutableScatterMap mutableScatterMap2 = new MutableScatterMap(mutableScatterMap.getSize());
        mutableScatterMap2.putAll(mutableScatterMap);
        return m5848constructorimpl(mutableScatterMap2);
    }

    /* renamed from: remove-impl, reason: not valid java name */
    public static Object m5854removeimpl(MutableScatterMap mutableScatterMap, Object obj) {
        return mutableScatterMap.remove(obj);
    }

    @Override // com.android.systemui.kairos.internal.store.MutableMapK
    public final void clear() {
        this.storage.clear();
    }

    @Override // com.android.systemui.kairos.internal.store.MapK
    public final boolean containsKey(Object obj) {
        return this.storage.containsKey(obj);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof HashMapK) && Intrinsics.areEqual(this.storage, ((HashMapK) obj).storage);
    }

    @Override // com.android.systemui.kairos.internal.store.MutableMapK, com.android.systemui.kairos.internal.store.MapK, com.android.systemui.kairos.internal.store.FastIterable
    public void forEach(Function2 function2) {
        MutableScatterMap mutableScatterMap = this.storage;
        Object[] objArr = mutableScatterMap.keys;
        Object[] objArr2 = mutableScatterMap.values;
        long[] jArr = mutableScatterMap.metadata;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        int i4 = (i << 3) + i3;
                        function2.invoke(objArr[i4], objArr2[i4]);
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    @Override // com.android.systemui.kairos.internal.store.MutableMapK, com.android.systemui.kairos.internal.store.MapK
    public Object get(Object obj) {
        return m5850getimpl(this.storage, obj);
    }

    @Override // com.android.systemui.kairos.internal.store.MutableMapK
    public Object getOrPut(Object obj, Function0 function0) {
        return m5851getOrPutimpl(this.storage, obj, function0);
    }

    public final MutableScatterMap getStorage() {
        return this.storage;
    }

    @Override // com.android.systemui.kairos.internal.store.MapK
    public final Object getValue(Object obj) {
        return m5852getValueimpl(this.storage, obj);
    }

    public final int hashCode() {
        return this.storage.hashCode();
    }

    @Override // com.android.systemui.kairos.internal.store.MapK
    public final boolean isEmpty() {
        return this.storage.isEmpty();
    }

    @Override // com.android.systemui.kairos.internal.store.MutableMapK
    public final /* synthetic */ MapK readOnlyCopy() {
        return new HashMapK(m5855readOnlyCopyB5ehQTU());
    }

    @Override // com.android.systemui.kairos.internal.store.MutableMapK
    public Object remove(Object obj) {
        return m5854removeimpl(this.storage, obj);
    }

    @Override // com.android.systemui.kairos.internal.store.MutableMapK
    public final void set(Object obj, Object obj2) {
        this.storage.put(obj, obj2);
    }

    public final String toString() {
        return "HashMapK(storage=" + this.storage + ")";
    }

    /* renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ MutableScatterMap m5856unboximpl() {
        return this.storage;
    }

    /* renamed from: readOnlyCopy-B5ehQTU, reason: not valid java name */
    public MutableScatterMap m5855readOnlyCopyB5ehQTU() {
        return m5853readOnlyCopyB5ehQTU(this.storage);
    }
}
