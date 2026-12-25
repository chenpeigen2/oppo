package com.oplus.systemui.shutdown;

import android.animation.ValueAnimator;
import com.android.internal.graphics.ColorUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class ScrimDrawable$$ExternalSyntheticLambda0 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ ScrimDrawable f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ScrimDrawable scrimDrawable = this.f$0;
        scrimDrawable.mMainColor = ColorUtils.blendARGB(this.f$1, this.f$2, ((Float) valueAnimator.getAnimatedValue()).floatValue());
        scrimDrawable.invalidateSelf();
    }
}
