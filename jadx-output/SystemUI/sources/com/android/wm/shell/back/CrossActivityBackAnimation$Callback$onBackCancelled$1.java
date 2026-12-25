package com.android.wm.shell.back;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class CrossActivityBackAnimation$Callback$onBackCancelled$1 implements Runnable {
    final /* synthetic */ CrossActivityBackAnimation this$0;

    public CrossActivityBackAnimation$Callback$onBackCancelled$1(CrossActivityBackAnimation crossActivityBackAnimation) {
        this.this$0 = crossActivityBackAnimation;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.finishAnimation();
    }
}
