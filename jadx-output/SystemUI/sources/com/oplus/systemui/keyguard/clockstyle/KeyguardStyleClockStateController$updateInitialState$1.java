package com.oplus.systemui.keyguard.clockstyle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class KeyguardStyleClockStateController$updateInitialState$1 implements Runnable {
    public /* synthetic */ KeyguardStyleClockStateClient $client;

    @Override // java.lang.Runnable
    public final void run() {
        this.$client.updateSystemClockTime();
    }
}
