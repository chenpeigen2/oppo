package com.oplus.systemui.subdisplay.security;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SubAnimationUtils$motionBlur$1 implements Runnable {
    public /* synthetic */ float $fraction;
    public /* synthetic */ View $targetView;

    @Override // java.lang.Runnable
    public final void run() {
        SubAnimationUtils subAnimationUtils = SubAnimationUtils.INSTANCE;
        subAnimationUtils.getBlurUtils().applyBlur(this.$targetView.getViewRootImpl(), (int) subAnimationUtils.getBlurUtils().blurRadiusOfRatio(this.$fraction), false, 1.0f);
    }
}
