package com.android.systemui.statusbar;

import android.util.MathUtils;
import android.view.animation.PathInterpolator;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.LightRevealEffect;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LinearLightRevealEffect implements LightRevealEffect {
    private static final Companion Companion = new Companion();
    private final PathInterpolator interpolator = new PathInterpolator(0.4f, 0.0f, 0.2f, 1.0f);
    public final boolean isVertical;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public LinearLightRevealEffect(boolean z) {
        this.isVertical = z;
    }

    public final LinearLightRevealEffect copy(boolean z) {
        return new LinearLightRevealEffect(z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LinearLightRevealEffect) && this.isVertical == ((LinearLightRevealEffect) obj).isVertical;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isVertical);
    }

    @Override // com.android.systemui.statusbar.LightRevealEffect
    public void setRevealAmountOnScrim(float f, LightRevealScrim lightRevealScrim) {
        float interpolation = this.interpolator.getInterpolation(f);
        lightRevealScrim.setInterpolatedRevealAmount(interpolation);
        LightRevealEffect.Companion.getClass();
        lightRevealScrim.setStartColorAlpha(LightRevealEffect.Companion.getPercentPastThreshold(1.0f - interpolation, 0.7f));
        lightRevealScrim.setRevealGradientEndColorAlpha(1.0f - LightRevealEffect.Companion.getPercentPastThreshold(interpolation, 0.6f));
        float fLerp = MathUtils.lerp(0.3f, 1.0f, interpolation);
        if (this.isVertical) {
            lightRevealScrim.setRevealGradientBounds((lightRevealScrim.getViewWidth$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() / 2) - ((lightRevealScrim.getViewWidth$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() / 2) * fLerp), 0.0f, ((lightRevealScrim.getViewWidth$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() / 2) * fLerp) + (lightRevealScrim.getViewWidth$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() / 2), lightRevealScrim.getViewHeight$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core());
        } else {
            lightRevealScrim.setRevealGradientBounds(0.0f, (lightRevealScrim.getViewHeight$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() / 2) - ((lightRevealScrim.getViewHeight$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() / 2) * fLerp), lightRevealScrim.getViewWidth$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(), ((lightRevealScrim.getViewHeight$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() / 2) * fLerp) + (lightRevealScrim.getViewHeight$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() / 2));
        }
    }

    public String toString() {
        return OplusLockIconView$$ExternalSyntheticOutline0.m("LinearLightRevealEffect(isVertical=", ")", this.isVertical);
    }
}
