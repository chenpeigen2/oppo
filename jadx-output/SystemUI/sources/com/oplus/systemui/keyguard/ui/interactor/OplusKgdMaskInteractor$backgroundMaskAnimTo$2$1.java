package com.oplus.systemui.keyguard.ui.interactor;

import android.animation.ValueAnimator;
import kotlinx.coroutines.flow.StateFlowImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusKgdMaskInteractor$backgroundMaskAnimTo$2$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ boolean $animHideWallpaper;
    public /* synthetic */ OplusKgdMaskInteractor this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        Float f = (Float) valueAnimator.getAnimatedValue();
        float fFloatValue = f.floatValue();
        ((StateFlowImpl) this.this$0.getBackgroundAlpha()).setValue(f);
        if (this.$animHideWallpaper) {
            this.this$0.updateLockscreenShownWallpaperAlpha(1.0f - fFloatValue);
        }
    }
}
