package com.android.systemui.kairos.internal.store;

import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface MapK extends FastIterable {
    boolean containsKey(Object obj);

    @Override // com.android.systemui.kairos.internal.store.FastIterable
    /* synthetic */ void forEach(Function2 function2);

    Object get(Object obj);

    Object getValue(Object obj);

    boolean isEmpty();
}
