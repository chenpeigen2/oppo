package com.google.common.collect;

import androidx.media3.common.TrackGroup;
import com.google.common.collect.ImmutableMap;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.lang.invoke.VarHandle;
import java.util.Collection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class ImmutableBiMap<K, V> extends ImmutableMap<K, V> implements BiMap {
    public static final /* synthetic */ int $r8$clinit = 0;
    private static final long serialVersionUID = 912559;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class SerializedForm<K, V> extends ImmutableMap.SerializedForm<K, V> {
        private static final long serialVersionUID = 0;

        @Override // com.google.common.collect.ImmutableMap.SerializedForm
        public final ImmutableMap.Builder makeBuilder(int i) {
            return new Builder(i);
        }
    }

    public static ImmutableBiMap of() {
        return RegularImmutableBiMap.EMPTY;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // com.google.common.collect.ImmutableMap
    public final ImmutableCollection createValues() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.BiMap
    public abstract ImmutableBiMap inverse();

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    public final ImmutableCollection values() {
        RegularImmutableBiMap regularImmutableBiMap = ((RegularImmutableBiMap) this).inverse;
        ImmutableSet immutableSet = regularImmutableBiMap.keySet;
        if (immutableSet != null) {
            return immutableSet;
        }
        ImmutableSet immutableSetCreateKeySet = regularImmutableBiMap.createKeySet();
        regularImmutableBiMap.keySet = immutableSetCreateKeySet;
        return immutableSetCreateKeySet;
    }

    @Override // com.google.common.collect.ImmutableMap
    public Object writeReplace() {
        return new SerializedForm(this);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder extends ImmutableMap.Builder {
        @Override // com.google.common.collect.ImmutableMap.Builder
        public final ImmutableBiMap buildOrThrow() {
            if (this.size == 0) {
                int i = ImmutableBiMap.$r8$clinit;
                return RegularImmutableBiMap.EMPTY;
            }
            Object[] objArr = this.alternatingKeysAndValues;
            int i2 = this.size;
            RegularImmutableBiMap regularImmutableBiMap = new RegularImmutableBiMap();
            regularImmutableBiMap.alternatingKeysAndValues = objArr;
            regularImmutableBiMap.size = i2;
            regularImmutableBiMap.keyOffset = 0;
            int iChooseTableSize = i2 >= 2 ? ImmutableSet.chooseTableSize(i2) : 0;
            Object objCreateHashTable = RegularImmutableMap.createHashTable(objArr, i2, iChooseTableSize, 0);
            if (objCreateHashTable instanceof Object[]) {
                throw ((ImmutableMap.Builder.DuplicateKey) ((Object[]) objCreateHashTable)[2]).exception();
            }
            regularImmutableBiMap.keyHashTable = objCreateHashTable;
            Object objCreateHashTable2 = RegularImmutableMap.createHashTable(objArr, i2, iChooseTableSize, 1);
            if (objCreateHashTable2 instanceof Object[]) {
                throw ((ImmutableMap.Builder.DuplicateKey) ((Object[]) objCreateHashTable2)[2]).exception();
            }
            RegularImmutableBiMap regularImmutableBiMap2 = new RegularImmutableBiMap();
            regularImmutableBiMap2.keyHashTable = objCreateHashTable2;
            regularImmutableBiMap2.alternatingKeysAndValues = objArr;
            regularImmutableBiMap2.keyOffset = 1;
            regularImmutableBiMap2.size = i2;
            regularImmutableBiMap2.inverse = regularImmutableBiMap;
            VarHandle.storeStoreFence();
            regularImmutableBiMap.inverse = regularImmutableBiMap2;
            return regularImmutableBiMap;
        }

        @Override // com.google.common.collect.ImmutableMap.Builder
        public final ImmutableMap.Builder put(Object obj, Object obj2) {
            super.put(obj, obj2);
            return this;
        }

        public final void put(TrackGroup trackGroup, Object obj) {
            super.put((Object) trackGroup, obj);
        }
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    public final Collection values() {
        RegularImmutableBiMap regularImmutableBiMap = ((RegularImmutableBiMap) this).inverse;
        ImmutableSet immutableSet = regularImmutableBiMap.keySet;
        if (immutableSet != null) {
            return immutableSet;
        }
        ImmutableSet immutableSetCreateKeySet = regularImmutableBiMap.createKeySet();
        regularImmutableBiMap.keySet = immutableSetCreateKeySet;
        return immutableSetCreateKeySet;
    }
}
