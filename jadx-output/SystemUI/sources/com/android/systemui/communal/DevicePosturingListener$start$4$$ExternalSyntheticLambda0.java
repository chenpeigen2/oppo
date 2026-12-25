package com.android.systemui.communal;

import kotlin.jvm.functions.Function1;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class DevicePosturingListener$start$4$$ExternalSyntheticLambda0 implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        long duration;
        if (((Boolean) obj).booleanValue()) {
            Duration.Companion companion = Duration.Companion;
            duration = DurationKt.toDuration(0, DurationUnit.MILLISECONDS);
        } else {
            Duration.Companion companion2 = Duration.Companion;
            duration = DurationKt.toDuration(500, DurationUnit.MILLISECONDS);
        }
        return Duration.m11079boximpl(duration);
    }
}
