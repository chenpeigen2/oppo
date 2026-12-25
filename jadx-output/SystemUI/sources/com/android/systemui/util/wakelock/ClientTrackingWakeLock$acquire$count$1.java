package com.android.systemui.util.wakelock;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ClientTrackingWakeLock$acquire$count$1 implements Function {
    public static final ClientTrackingWakeLock$acquire$count$1 INSTANCE = new ClientTrackingWakeLock$acquire$count$1();

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return new AtomicInteger(0);
    }
}
