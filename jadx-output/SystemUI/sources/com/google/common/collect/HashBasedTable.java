package com.google.common.collect;

import com.google.common.base.Supplier;
import com.google.common.collect.StandardTable;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class HashBasedTable<R, C, V> extends StandardTable<R, C, V> {
    private static final long serialVersionUID = 0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    class Factory<C, V> implements Supplier, Serializable {
        private static final long serialVersionUID = 0;
        final int expectedSize = 0;

        @Override // com.google.common.base.Supplier
        public Map<C, V> get() {
            return new LinkedHashMap(Maps.capacity(this.expectedSize));
        }
    }

    public static HashBasedTable create() {
        return new HashBasedTable(new LinkedHashMap(), new Factory());
    }

    public final boolean containsRow(Object obj) {
        boolean zContainsKey;
        if (obj != null) {
            Map<R, Map<C, V>> map = this.backingMap;
            map.getClass();
            try {
                zContainsKey = map.containsKey(obj);
            } catch (ClassCastException | NullPointerException unused) {
                zContainsKey = false;
            }
            if (zContainsKey) {
                return true;
            }
        }
        return false;
    }

    public final Object put(Object obj, Object obj2, Object obj3) {
        obj.getClass();
        obj2.getClass();
        obj3.getClass();
        Map<C, V> map = this.backingMap.get(obj);
        if (map == null) {
            map = (Map) this.factory.get();
            this.backingMap.put(obj, map);
        }
        return map.put(obj2, obj3);
    }

    public final StandardTable.RowMap rowMap() {
        StandardTable.RowMap rowMap = this.rowMap;
        if (rowMap != null) {
            return rowMap;
        }
        StandardTable.RowMap rowMap2 = new StandardTable.RowMap(this);
        this.rowMap = rowMap2;
        return rowMap2;
    }
}
