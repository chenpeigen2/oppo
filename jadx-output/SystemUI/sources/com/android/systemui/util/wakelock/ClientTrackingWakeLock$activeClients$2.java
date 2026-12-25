package com.android.systemui.util.wakelock;

import java.util.function.IntBinaryOperator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class ClientTrackingWakeLock$activeClients$2 implements IntBinaryOperator {
    public static final ClientTrackingWakeLock$activeClients$2 INSTANCE = new ClientTrackingWakeLock$activeClients$2();

    @Override // java.util.function.IntBinaryOperator
    public final int applyAsInt(int i, int i2) {
        return Integer.sum(i, i2);
    }
}
