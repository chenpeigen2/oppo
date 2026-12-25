package com.android.systemui.util.wakelock;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.ToIntFunction;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class ClientTrackingWakeLock$activeClients$1 implements ToIntFunction {
    public static final ClientTrackingWakeLock$activeClients$1 INSTANCE = new ClientTrackingWakeLock$activeClients$1();

    @Override // java.util.function.ToIntFunction
    public final int applyAsInt(Object obj) {
        return ((AtomicInteger) obj).get();
    }
}
