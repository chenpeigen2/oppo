package com.oplus.systemui.monitor;

import java.util.Arrays;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class AppLaunchMonitor$$ExternalSyntheticLambda0 implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Byte b = (Byte) obj;
        b.byteValue();
        return String.format("%02X", Arrays.copyOf(new Object[]{b}, 1));
    }
}
