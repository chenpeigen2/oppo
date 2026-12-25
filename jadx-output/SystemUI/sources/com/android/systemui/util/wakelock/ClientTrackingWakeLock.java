package com.android.systemui.util.wakelock;

import android.os.PowerManager;
import android.util.Log;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ClientTrackingWakeLock implements WakeLock {
    private final ConcurrentHashMap<String, AtomicInteger> activeClients = new ConcurrentHashMap<>();
    private final WakeLockLogger logger;
    public final long maxTimeout;
    private final PowerManager.WakeLock pmWakeLock;

    public ClientTrackingWakeLock(PowerManager.WakeLock wakeLock, WakeLockLogger wakeLockLogger, long j) {
        this.pmWakeLock = wakeLock;
        this.logger = wakeLockLogger;
        this.maxTimeout = j;
    }

    @Override // com.android.systemui.util.wakelock.WakeLock
    public void acquire(String str) {
        int iIncrementAndGet = this.activeClients.computeIfAbsent(str, ClientTrackingWakeLock$acquire$count$1.INSTANCE).incrementAndGet();
        WakeLockLogger wakeLockLogger = this.logger;
        if (wakeLockLogger != null) {
            wakeLockLogger.logAcquire(this.pmWakeLock, str, iIncrementAndGet);
        }
        long j = this.maxTimeout;
        PowerManager.WakeLock wakeLock = this.pmWakeLock;
        if (j == -1) {
            wakeLock.acquire();
        } else {
            wakeLock.acquire(j);
        }
    }

    @Override // com.android.systemui.util.wakelock.WakeLock
    public void release(String str) {
        AtomicInteger atomicInteger = this.activeClients.get(str);
        int iDecrementAndGet = atomicInteger != null ? atomicInteger.decrementAndGet() : -1;
        if (iDecrementAndGet >= 0) {
            WakeLockLogger wakeLockLogger = this.logger;
            if (wakeLockLogger != null) {
                wakeLockLogger.logRelease(this.pmWakeLock, str, iDecrementAndGet);
            }
            this.pmWakeLock.release();
            return;
        }
        Log.wtf("WakeLock", "Releasing WakeLock with invalid reason: " + str);
        AtomicInteger atomicInteger2 = this.activeClients.get(str);
        if (atomicInteger2 != null) {
            atomicInteger2.incrementAndGet();
        }
    }

    public String toString() {
        return ListPopupWindow$$ExternalSyntheticOutline0.m(this.activeClients.reduceValuesToInt(Long.MAX_VALUE, ClientTrackingWakeLock$activeClients$1.INSTANCE, 0, ClientTrackingWakeLock$activeClients$2.INSTANCE), "active clients=");
    }

    @Override // com.android.systemui.util.wakelock.WakeLock
    public Runnable wrap(Runnable runnable) {
        acquire("wrap");
        WakeLock$$ExternalSyntheticLambda0 wakeLock$$ExternalSyntheticLambda0 = new WakeLock$$ExternalSyntheticLambda0();
        wakeLock$$ExternalSyntheticLambda0.f$0 = runnable;
        wakeLock$$ExternalSyntheticLambda0.f$1 = this;
        VarHandle.storeStoreFence();
        return wakeLock$$ExternalSyntheticLambda0;
    }
}
