package com.android.systemui.kairos.internal;

import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class IncrementalImplKt$calmUpdates$calm$1 implements Function1 {
    public final /* synthetic */ EventsImpl $maybeChanges;

    public IncrementalImplKt$calmUpdates$calm$1(EventsImpl eventsImpl) {
        this.$maybeChanges = eventsImpl;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return this.$maybeChanges;
    }
}
