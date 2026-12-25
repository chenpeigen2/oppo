package com.android.systemui.util.wakelock;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class WakeLock$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ Runnable f$0;
    public /* synthetic */ WakeLock f$1;

    @Override // java.lang.Runnable
    public final void run() {
        Runnable runnable = this.f$0;
        WakeLock wakeLock = this.f$1;
        try {
            runnable.run();
        } finally {
            wakeLock.release("wrap");
        }
    }
}
