package com.oplus.systemui.statusbar.notification.customcard;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusCustomRow$performRemoveAnimation$finish$1 implements Runnable {
    public /* synthetic */ Runnable $onFinishedRunnable;

    @Override // java.lang.Runnable
    public final void run() {
        Runnable runnable = this.$onFinishedRunnable;
        if (runnable != null) {
            runnable.run();
        }
    }
}
