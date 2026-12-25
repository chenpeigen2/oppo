package com.android.keyguard;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class KeyguardPatternView$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ KeyguardPatternView f$0;
    public /* synthetic */ Runnable f$1;

    @Override // java.lang.Runnable
    public final void run() {
        KeyguardPatternView keyguardPatternView = this.f$0;
        Runnable runnable = this.f$1;
        int i = KeyguardPatternView.$r8$clinit;
        keyguardPatternView.enableClipping(true);
        if (runnable != null) {
            runnable.run();
        }
    }
}
