package com.android.systemui.statusbar.phone;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class OplusSysIconVisStateApplier$applyAlphaOnlyAppear$deferred$1 implements Runnable {
    public /* synthetic */ Runnable $invisibleRunnable;
    public /* synthetic */ OplusSysIconVisStateApplier this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.deferredInvisibleRunnable = null;
        this.this$0.icon.setAppearAmount(0.0f);
        this.$invisibleRunnable.run();
    }
}
