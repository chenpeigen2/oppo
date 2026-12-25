package com.oplus.systemui.scrim;

import android.animation.ValueAnimator;
import androidx.core.graphics.ColorUtils;
import com.oplusos.systemui.common.blurability.ViewBlurProxy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ScrimViewExImp$setColor$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ int $colorFrom;
    public /* synthetic */ ViewBlurProxy $it;
    public /* synthetic */ int $maskColor;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.$it.getBlurConfig().setBlurColor(ColorUtils.blendARGB(this.$colorFrom, this.$maskColor, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
        this.$it.applyBlurConfig();
    }
}
