package com.android.systemui.scrim;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ScrimView$$ExternalSyntheticLambda2 implements Runnable {
    public /* synthetic */ ScrimView f$0;
    public /* synthetic */ float f$1;

    @Override // java.lang.Runnable
    public final void run() {
        ScrimView scrimView = this.f$0;
        float f = this.f$1;
        if (f != scrimView.mViewAlpha) {
            scrimView.mViewAlpha = f;
            scrimView.getExt().setViewAlpha(scrimView.mViewAlpha);
            scrimView.mDrawable.setAlpha((int) (f * 255.0f));
        }
    }
}
