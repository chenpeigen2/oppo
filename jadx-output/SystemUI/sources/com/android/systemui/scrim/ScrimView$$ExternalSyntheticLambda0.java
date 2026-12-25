package com.android.systemui.scrim;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ScrimView$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ ScrimView f$0;

    @Override // java.lang.Runnable
    public final void run() {
        ScrimView scrimView = this.f$0;
        boolean z = ScrimView.isDebugLoggable;
        scrimView.updateColorWithTint(false);
    }
}
