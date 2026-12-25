package com.android.systemui.kairos;

import _COROUTINE.CoroutineDebuggingKt$$ExternalSyntheticOutline0;
import com.android.systemui.kairos.internal.Init;
import com.android.systemui.kairos.internal.util.HashStringKt;
import kotlin.jvm.internal.Reflection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class EventsInit extends Events {
    private final Init init;

    public EventsInit(Init init) {
        this.init = init;
    }

    public final Init getInit() {
        return this.init;
    }

    public String toString() {
        return CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(Reflection.getOrCreateKotlinClass(EventsInit.class).getSimpleName(), "@", HashStringKt.getHashString(this));
    }
}
