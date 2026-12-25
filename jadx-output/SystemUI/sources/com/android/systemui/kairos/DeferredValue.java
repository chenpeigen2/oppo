package com.android.systemui.kairos;

import kotlin.Lazy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DeferredValue {
    private final Lazy unwrapped;

    public DeferredValue(Lazy lazy) {
        this.unwrapped = lazy;
    }

    public final Lazy getUnwrapped$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos() {
        return this.unwrapped;
    }

    public final Object getValue() {
        return this.unwrapped.getValue();
    }
}
