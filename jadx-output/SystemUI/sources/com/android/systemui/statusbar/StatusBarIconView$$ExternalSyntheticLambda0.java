package com.android.systemui.statusbar;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class StatusBarIconView$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ StatusBarIconView f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ Runnable f$2;

    @Override // java.lang.Runnable
    public final void run() {
        StatusBarIconView statusBarIconView = this.f$0;
        int i = this.f$1;
        Runnable runnable = this.f$2;
        statusBarIconView.mDeferredAlphaOnlyHideRunnable = null;
        float f = 0.0f;
        statusBarIconView.setIconAppearAmount(i == 0 ? 1.0f : 0.0f);
        if (i == 1) {
            f = 1.0f;
        } else if (i == 0) {
            f = 2.0f;
        }
        statusBarIconView.setDotAppearAmount(f);
        if (runnable != null) {
            runnable.run();
        }
    }
}
