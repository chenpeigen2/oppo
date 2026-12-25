package com.android.systemui.scrim;

import android.graphics.drawable.Drawable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ScrimView$$ExternalSyntheticLambda5 implements Runnable {
    public /* synthetic */ ScrimView f$0;
    public /* synthetic */ Drawable f$1;

    @Override // java.lang.Runnable
    public final void run() {
        ScrimView scrimView = this.f$0;
        Drawable drawable = this.f$1;
        scrimView.mDrawable = drawable;
        drawable.setCallback(scrimView);
        scrimView.mDrawable.setBounds(scrimView.getLeft(), scrimView.getTop(), scrimView.getRight(), scrimView.getBottom());
        scrimView.mDrawable.setAlpha((int) (scrimView.mViewAlpha * 255.0f));
        if (scrimView.getExt() != null && scrimView.mExt.isOplusLogic()) {
            scrimView.mExt.setDrawable(drawable);
        }
        scrimView.invalidate();
    }
}
