package com.android.systemui.statusbar;

import android.util.MathUtils;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.LightRevealEffect;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LinearSideLightRevealEffect implements LightRevealEffect {
    private static final Companion Companion = new Companion();
    public final boolean isVertical;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public LinearSideLightRevealEffect(boolean z) {
        this.isVertical = z;
    }

    public final LinearSideLightRevealEffect copy(boolean z) {
        return new LinearSideLightRevealEffect(z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LinearSideLightRevealEffect) && this.isVertical == ((LinearSideLightRevealEffect) obj).isVertical;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isVertical);
    }

    @Override // com.android.systemui.statusbar.LightRevealEffect
    public void setRevealAmountOnScrim(float f, LightRevealScrim lightRevealScrim) {
        lightRevealScrim.setInterpolatedRevealAmount(f);
        LightRevealEffect.Companion.getClass();
        lightRevealScrim.setStartColorAlpha(LightRevealEffect.Companion.getPercentPastThreshold(1.0f - f, 0.0f));
        lightRevealScrim.setRevealGradientEndColorAlpha(1.0f - LightRevealEffect.Companion.getPercentPastThreshold(f, 0.95f));
        float fLerp = MathUtils.lerp(0.95f, 1.0f, f);
        if (!this.isVertical) {
            lightRevealScrim.setRevealGradientBounds((-lightRevealScrim.getViewWidth$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core()) * fLerp, (-lightRevealScrim.getViewHeight$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core()) * fLerp, (lightRevealScrim.getViewWidth$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() * fLerp) + lightRevealScrim.getViewWidth$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(), lightRevealScrim.getViewHeight$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() * fLerp);
            return;
        }
        lightRevealScrim.setRevealGradientBounds((-lightRevealScrim.getViewWidth$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core()) * fLerp, (-lightRevealScrim.getViewHeight$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core()) * fLerp, lightRevealScrim.getViewWidth$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() * fLerp, (lightRevealScrim.getViewHeight$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() * fLerp) + lightRevealScrim.getViewHeight$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core());
    }

    public String toString() {
        return OplusLockIconView$$ExternalSyntheticOutline0.m("LinearSideLightRevealEffect(isVertical=", ")", this.isVertical);
    }
}
