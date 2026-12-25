package com.android.systemui.kairos.internal.store;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface MutableMapK extends MapK {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        <V> MutableMapK create(Integer num);
    }

    void clear();

    @Override // com.android.systemui.kairos.internal.store.MapK, com.android.systemui.kairos.internal.store.FastIterable
    /* synthetic */ void forEach(Function2 function2);

    @Override // com.android.systemui.kairos.internal.store.MapK
    /* synthetic */ Object get(Object obj);

    Object getOrPut(Object obj, Function0 function0);

    MapK readOnlyCopy();

    Object remove(Object obj);

    void set(Object obj, Object obj2);
}
