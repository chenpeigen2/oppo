package com.android.systemui.kairos;

import kotlin.LazyKt__LazyKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class DeferredValueKt {
    public static final <A> DeferredValue deferredOf(A a) {
        return new DeferredValue(LazyKt__LazyKt.lazyOf(a));
    }
}
