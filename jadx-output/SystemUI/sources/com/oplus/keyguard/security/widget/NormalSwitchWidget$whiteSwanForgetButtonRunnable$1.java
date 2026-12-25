package com.oplus.keyguard.security.widget;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class NormalSwitchWidget$whiteSwanForgetButtonRunnable$1 implements Runnable {
    public /* synthetic */ NormalSwitchWidget this$0;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.this$0.isAttachedToWindow()) {
            this.this$0.updateWhiteSwanForgetPasswordButtonBottomMargin();
        }
    }
}
