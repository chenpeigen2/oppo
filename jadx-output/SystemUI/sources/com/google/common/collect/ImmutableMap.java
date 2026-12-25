package com.google.common.collect;

import androidx.compose.material.ripple.Ripple_androidKt$$ExternalSyntheticOutline0;
import androidx.compose.runtime.OpaqueKey$$ExternalSyntheticOutline0;
import androidx.core.view.ViewKt$$ExternalSyntheticBUOutline0;
import com.android.settingslib.notification.modes.ZenIcon;
import com.google.common.collect.ImmutableList;
import com.oplus.utrace.lib.HLogConst;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class ImmutableMap<K, V> implements Map<K, V>, Serializable {
    private static final long serialVersionUID = 912559;
    public transient ImmutableSet entrySet;
    public transient ImmutableSet keySet;
    public transient ImmutableCollection values;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class Builder {
        public Object[] alternatingKeysAndValues;
        public DuplicateKey duplicateKey;
        public int size = 0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class DuplicateKey {
            public final Object key;
            public final Object value1;
            public final Object value2;

            public DuplicateKey(Object obj, Object obj2, Object obj3) {
                this.key = obj;
                this.value1 = obj2;
                this.value2 = obj3;
            }

            public final IllegalArgumentException exception() {
                StringBuilder sb = new StringBuilder("Multiple entries with same key: ");
                Object obj = this.key;
                sb.append(obj);
                sb.append("=");
                sb.append(this.value1);
                sb.append(" and ");
                sb.append(obj);
                sb.append("=");
                sb.append(this.value2);
                return new IllegalArgumentException(sb.toString());
            }
        }

        public Builder(int i) {
            this.alternatingKeysAndValues = new Object[i * 2];
        }

        public ImmutableMap buildOrThrow() {
            DuplicateKey duplicateKey = this.duplicateKey;
            if (duplicateKey != null) {
                throw duplicateKey.exception();
            }
            RegularImmutableMap regularImmutableMapCreate = RegularImmutableMap.create(this.size, this.alternatingKeysAndValues, this);
            DuplicateKey duplicateKey2 = this.duplicateKey;
            if (duplicateKey2 == null) {
                return regularImmutableMapCreate;
            }
            throw duplicateKey2.exception();
        }

        public Builder put(Object obj, Object obj2) {
            int i = (this.size + 1) * 2;
            Object[] objArr = this.alternatingKeysAndValues;
            if (i > objArr.length) {
                this.alternatingKeysAndValues = Arrays.copyOf(objArr, ImmutableList.Builder.expandedCapacity(objArr.length, i));
            }
            if (obj == null) {
                ViewKt$$ExternalSyntheticBUOutline0.m(OpaqueKey$$ExternalSyntheticOutline0.m(obj2, "null key in entry: null="));
            } else if (obj2 == null) {
                ViewKt$$ExternalSyntheticBUOutline0.m(Ripple_androidKt$$ExternalSyntheticOutline0.m(obj, "null value in entry: ", "=null"));
            }
            Object[] objArr2 = this.alternatingKeysAndValues;
            int i2 = this.size;
            int i3 = i2 * 2;
            objArr2[i3] = obj;
            objArr2[i3 + 1] = obj2;
            this.size = i2 + 1;
            return this;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class SerializedForm<K, V> implements Serializable {
        private static final long serialVersionUID = 0;
        private final Object keys;
        private final Object values;

        public SerializedForm(ImmutableMap immutableMap) {
            Object[] objArr = new Object[immutableMap.size()];
            Object[] objArr2 = new Object[immutableMap.size()];
            ImmutableSet immutableSetCreateEntrySet = immutableMap.entrySet;
            if (immutableSetCreateEntrySet == null) {
                immutableSetCreateEntrySet = immutableMap.createEntrySet();
                immutableMap.entrySet = immutableSetCreateEntrySet;
            }
            UnmodifiableIterator it = immutableSetCreateEntrySet.iterator();
            int i = 0;
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                objArr[i] = entry.getKey();
                objArr2[i] = entry.getValue();
                i++;
            }
            this.keys = objArr;
            this.values = objArr2;
        }

        public Builder makeBuilder(int i) {
            return new Builder(i);
        }

        public final Object readResolve() {
            Object obj = this.keys;
            if (obj instanceof ImmutableSet) {
                ImmutableSet immutableSet = (ImmutableSet) obj;
                ImmutableCollection immutableCollection = (ImmutableCollection) this.values;
                Builder builderMakeBuilder = makeBuilder(immutableSet.size());
                UnmodifiableIterator it = immutableSet.iterator();
                UnmodifiableIterator it2 = immutableCollection.iterator();
                while (it.hasNext()) {
                    builderMakeBuilder.put(it.next(), it2.next());
                }
                return builderMakeBuilder.buildOrThrow();
            }
            Object[] objArr = (Object[]) obj;
            Object[] objArr2 = (Object[]) this.values;
            Builder builderMakeBuilder2 = makeBuilder(objArr.length);
            for (int i = 0; i < objArr.length; i++) {
                builderMakeBuilder2.put(objArr[i], objArr2[i]);
            }
            return builderMakeBuilder2.buildOrThrow();
        }
    }

    static {
        Map.Entry[] entryArr = new Map.Entry[0];
    }

    public static ImmutableMap copyOf(Map map) {
        if ((map instanceof ImmutableMap) && !(map instanceof SortedMap)) {
            return (ImmutableMap) map;
        }
        Set<Map.Entry<K, V>> setEntrySet = map.entrySet();
        boolean z = setEntrySet instanceof Collection;
        Builder builder = new Builder(z ? setEntrySet.size() : 4);
        if (z) {
            int size = setEntrySet.size() * 2;
            Object[] objArr = builder.alternatingKeysAndValues;
            if (size > objArr.length) {
                builder.alternatingKeysAndValues = Arrays.copyOf(objArr, ImmutableList.Builder.expandedCapacity(objArr.length, size));
            }
        }
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            builder.put(entry.getKey(), entry.getValue());
        }
        return builder.buildOrThrow();
    }

    public static ImmutableMap of(ZenIcon.Key key, ZenIcon.Key key2, ZenIcon.Key key3, ZenIcon.Key key4, ZenIcon.Key key5, ZenIcon.Key key6, ZenIcon.Key key7, ZenIcon.Key key8, ZenIcon.Key key9) {
        return RegularImmutableMap.create(9, new Object[]{-1, key, 0, key2, 1, key3, 2, key4, 3, key5, 4, key6, 5, key7, 6, key8, 7, key9}, null);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    public abstract ImmutableSet createEntrySet();

    public abstract ImmutableSet createKeySet();

    public abstract ImmutableCollection createValues();

    @Override // java.util.Map
    public final Set entrySet() {
        ImmutableSet immutableSet = this.entrySet;
        if (immutableSet != null) {
            return immutableSet;
        }
        ImmutableSet immutableSetCreateEntrySet = createEntrySet();
        this.entrySet = immutableSetCreateEntrySet;
        return immutableSetCreateEntrySet;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    @Override // java.util.Map
    public abstract Object get(Object obj);

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    public final int hashCode() {
        ImmutableSet immutableSetCreateEntrySet = this.entrySet;
        if (immutableSetCreateEntrySet == null) {
            immutableSetCreateEntrySet = createEntrySet();
            this.entrySet = immutableSetCreateEntrySet;
        }
        Iterator<E> it = immutableSetCreateEntrySet.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i = ~(~(i + (next != null ? next.hashCode() : 0)));
        }
        return i;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public final Set keySet() {
        ImmutableSet immutableSet = this.keySet;
        if (immutableSet != null) {
            return immutableSet;
        }
        ImmutableSet immutableSetCreateKeySet = createKeySet();
        this.keySet = immutableSetCreateKeySet;
        return immutableSetCreateKeySet;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final String toString() {
        int size = size();
        CollectPreconditions.checkNonnegative(size, HLogConst.KEY_SIZE);
        StringBuilder sb = new StringBuilder((int) Math.min(size * 8, 1073741824L));
        sb.append('{');
        boolean z = true;
        for (Map.Entry<K, V> entry : entrySet()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append(entry.getKey());
            sb.append('=');
            sb.append(entry.getValue());
            z = false;
        }
        sb.append('}');
        return sb.toString();
    }

    @Override // java.util.Map
    public ImmutableCollection values() {
        ImmutableCollection immutableCollection = this.values;
        if (immutableCollection != null) {
            return immutableCollection;
        }
        ImmutableCollection immutableCollectionCreateValues = createValues();
        this.values = immutableCollectionCreateValues;
        return immutableCollectionCreateValues;
    }

    public Object writeReplace() {
        return new SerializedForm(this);
    }

    public static ImmutableMap of() {
        return RegularImmutableMap.EMPTY;
    }
}
