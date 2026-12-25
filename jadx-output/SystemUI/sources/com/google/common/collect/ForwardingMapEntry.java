package com.google.common.collect;

import com.google.common.collect.StandardTable;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class ForwardingMapEntry extends ForwardingObject implements Map.Entry {
    @Override // java.util.Map.Entry
    public Object getKey() {
        return ((StandardTable.Row.AnonymousClass2) this).val$entry.getKey();
    }

    @Override // java.util.Map.Entry
    public Object getValue() {
        return ((StandardTable.Row.AnonymousClass2) this).val$entry.getValue();
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return ((StandardTable.Row.AnonymousClass2) this).val$entry.hashCode();
    }

    @Override // java.util.Map.Entry
    public Object setValue(Object obj) {
        return ((StandardTable.Row.AnonymousClass2) this).val$entry.setValue(obj);
    }
}
