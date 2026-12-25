package com.android.keyguard;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class KeyguardSecurityContainerController$3$$ExternalSyntheticLambda4 implements Runnable {
    @Override // java.lang.Runnable
    public final void run() throws InterruptedException {
        try {
            Thread.sleep(5000L);
        } catch (InterruptedException unused) {
        }
        System.gc();
        System.runFinalization();
        System.gc();
    }
}
