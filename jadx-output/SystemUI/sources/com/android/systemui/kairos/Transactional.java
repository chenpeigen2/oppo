package com.android.systemui.kairos;

import _COROUTINE.CoroutineDebuggingKt$$ExternalSyntheticOutline0;
import com.android.systemui.kairos.internal.util.HashStringKt;
import kotlin.jvm.internal.Reflection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class Transactional {
    private final State impl;

    public Transactional(State state) {
        this.impl = state;
    }

    public final State getImpl$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos() {
        return this.impl;
    }

    public String toString() {
        return CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(Reflection.getOrCreateKotlinClass(Transactional.class).getSimpleName(), "@", HashStringKt.getHashString(this));
    }
}
