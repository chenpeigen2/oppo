package com.oplus.systemui.navigationbar.ocrscreen;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusOcrScreenService$ocrScreenConnection$1$onServiceDisconnected$2 implements Runnable {
    public /* synthetic */ OplusOcrScreenService this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.unbindService();
    }
}
