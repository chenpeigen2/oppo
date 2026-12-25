package com.android.systemui.scrim;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ScrimView$$ExternalSyntheticLambda4 implements Runnable {
    public /* synthetic */ ScrimView f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ boolean f$2;

    @Override // java.lang.Runnable
    public final void run() {
        ScrimView scrimView = this.f$0;
        int i = this.f$1;
        boolean z = this.f$2;
        if (scrimView.mTintColor == i) {
            return;
        }
        scrimView.mTintColor = i;
        scrimView.updateColorWithTint(z);
    }
}
