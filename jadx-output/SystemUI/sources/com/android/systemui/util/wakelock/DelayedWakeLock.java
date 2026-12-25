package com.android.systemui.util.wakelock;

import android.content.Context;
import android.os.Handler;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DelayedWakeLock implements WakeLock {
    public final Handler mHandler;
    public final WakeLock mInner;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        DelayedWakeLock create(String str);
    }

    public DelayedWakeLock(Handler handler, Context context, WakeLockLogger wakeLockLogger, String str) {
        this.mInner = WakeLock.wrap(WakeLock.createWakeLockInner(context, str, 1), wakeLockLogger, 20000L);
        this.mHandler = handler;
    }

    @Override // com.android.systemui.util.wakelock.WakeLock
    public final void acquire(String str) {
        this.mInner.acquire(str);
    }

    @Override // com.android.systemui.util.wakelock.WakeLock
    public final void release(String str) {
        DelayedWakeLock$$ExternalSyntheticLambda0 delayedWakeLock$$ExternalSyntheticLambda0 = new DelayedWakeLock$$ExternalSyntheticLambda0();
        delayedWakeLock$$ExternalSyntheticLambda0.f$0 = this;
        delayedWakeLock$$ExternalSyntheticLambda0.f$1 = str;
        VarHandle.storeStoreFence();
        this.mHandler.postDelayed(delayedWakeLock$$ExternalSyntheticLambda0, 100L);
    }

    public final String toString() {
        return "[DelayedWakeLock] " + this.mInner;
    }

    @Override // com.android.systemui.util.wakelock.WakeLock
    public final Runnable wrap(Runnable runnable) {
        acquire("wrap");
        WakeLock$$ExternalSyntheticLambda0 wakeLock$$ExternalSyntheticLambda0 = new WakeLock$$ExternalSyntheticLambda0();
        wakeLock$$ExternalSyntheticLambda0.f$0 = runnable;
        wakeLock$$ExternalSyntheticLambda0.f$1 = this;
        VarHandle.storeStoreFence();
        return wakeLock$$ExternalSyntheticLambda0;
    }
}
