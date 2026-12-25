package com.android.systemui.kairos.internal.store;

import java.lang.invoke.VarHandle;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MapHolderK implements MapK, Map, KMappedMarker {
    private final Map<Object, Object> storage;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.kairos.internal.store.MapHolderK$forEach$1, reason: invalid class name */
    public final class AnonymousClass1 implements BiConsumer {
        public /* synthetic */ Function2 $yield;

        @Override // java.util.function.BiConsumer
        public final void accept(Object obj, Object obj2) {
            this.$yield.invoke(obj, obj2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: constructor-impl, reason: not valid java name */
    public static <K, V> Map<K, V> m5858constructorimpl(Map<K, ? extends V> map) {
        return map;
    }

    /* renamed from: forEach-impl, reason: not valid java name */
    public static void m5859forEachimpl(Map<Object, Object> map, Function2 function2) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$yield = function2;
        VarHandle.storeStoreFence();
        map.forEach(anonymousClass1);
    }

    /* renamed from: get-impl, reason: not valid java name */
    public static Object m5860getimpl(Map<Object, Object> map, Object obj) {
        return map.get(obj);
    }

    /* renamed from: getEntries-impl, reason: not valid java name */
    public static Set<Map.Entry<Object, Object>> m5861getEntriesimpl(Map<Object, Object> map) {
        return map.entrySet();
    }

    /* renamed from: getKeys-impl, reason: not valid java name */
    public static Set<Object> m5862getKeysimpl(Map<Object, Object> map) {
        return map.keySet();
    }

    /* renamed from: getValues-impl, reason: not valid java name */
    public static Collection<Object> m5863getValuesimpl(Map<Object, Object> map) {
        return map.values();
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object compute(Object obj, BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object computeIfAbsent(Object obj, Function function) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object computeIfPresent(Object obj, BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // com.android.systemui.kairos.internal.store.MapK
    public final boolean containsKey(Object obj) {
        return this.storage.containsKey(obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return this.storage.containsValue(obj);
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return (obj instanceof MapHolderK) && Intrinsics.areEqual(this.storage, ((MapHolderK) obj).storage);
    }

    @Override // com.android.systemui.kairos.internal.store.MapK, com.android.systemui.kairos.internal.store.FastIterable
    public void forEach(Function2 function2) {
        m5859forEachimpl(this.storage, function2);
    }

    @Override // com.android.systemui.kairos.internal.store.MapK
    public Object get(Object obj) {
        return m5860getimpl(this.storage, obj);
    }

    @Override // java.util.Map
    /* renamed from: getEntries, reason: merged with bridge method [inline-methods] */
    public Set<Map.Entry<Object, Object>> entrySet() {
        return m5861getEntriesimpl(this.storage);
    }

    @Override // java.util.Map
    /* renamed from: getKeys, reason: merged with bridge method [inline-methods] */
    public Set<Object> keySet() {
        return m5862getKeysimpl(this.storage);
    }

    @Override // java.util.Map
    /* renamed from: getSize, reason: merged with bridge method [inline-methods] */
    public int size() {
        return this.storage.size();
    }

    public final Map<Object, Object> getStorage() {
        return this.storage;
    }

    @Override // com.android.systemui.kairos.internal.store.MapK
    public final Object getValue(Object obj) {
        return MapsKt__MapsKt.getValue(this.storage, obj);
    }

    @Override // java.util.Map
    /* renamed from: getValues, reason: merged with bridge method [inline-methods] */
    public Collection<Object> values() {
        return m5863getValuesimpl(this.storage);
    }

    @Override // java.util.Map
    public final int hashCode() {
        return this.storage.hashCode();
    }

    @Override // com.android.systemui.kairos.internal.store.MapK
    public final boolean isEmpty() {
        return this.storage.isEmpty();
    }

    @Override // java.util.Map
    public final Object merge(Object obj, Object obj2, BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object putIfAbsent(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object replace(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final void replaceAll(BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final String toString() {
        return "MapHolderK(storage=" + this.storage + ")";
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final boolean replace(Object obj, Object obj2, Object obj3) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
