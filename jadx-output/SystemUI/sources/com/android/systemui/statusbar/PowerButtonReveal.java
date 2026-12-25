package com.android.systemui.statusbar;

import android.view.animation.PathInterpolator;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.colorUtil.Cam$$ExternalSyntheticOutline0;
import com.android.app.animation.Interpolators;
import com.android.systemui.statusbar.LightRevealEffect;
import com.android.systemui.util.leak.RotationUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class PowerButtonReveal implements LightRevealEffect {
    public final float powerButtonY;

    public PowerButtonReveal(float f) {
        this.powerButtonY = f;
    }

    public final PowerButtonReveal copy(float f) {
        return new PowerButtonReveal(f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PowerButtonReveal) && Float.compare(this.powerButtonY, ((PowerButtonReveal) obj).powerButtonY) == 0;
    }

    public final float getPowerButtonY() {
        return this.powerButtonY;
    }

    public final int hashCode() {
        return Float.hashCode(this.powerButtonY);
    }

    @Override // com.android.systemui.statusbar.LightRevealEffect
    public void setRevealAmountOnScrim(float f, LightRevealScrim lightRevealScrim) {
        float interpolation = ((PathInterpolator) Interpolators.FAST_OUT_SLOW_IN_REVERSE).getInterpolation(f);
        LightRevealEffect.Companion.getClass();
        lightRevealScrim.setRevealGradientEndColorAlpha(1.0f - LightRevealEffect.Companion.getPercentPastThreshold(interpolation, 0.5f));
        lightRevealScrim.setInterpolatedRevealAmount(interpolation);
        int rotation = RotationUtils.getRotation(lightRevealScrim.getContext());
        float f2 = this.powerButtonY;
        if (rotation == 0) {
            lightRevealScrim.setRevealGradientBounds((lightRevealScrim.getWidth() * 1.05f) - ((lightRevealScrim.getWidth() * 1.25f) * interpolation), f2 - (lightRevealScrim.getHeight() * interpolation), Cam$$ExternalSyntheticOutline0.m(lightRevealScrim.getWidth(), 1.25f, interpolation, lightRevealScrim.getWidth() * 1.05f), (lightRevealScrim.getHeight() * interpolation) + f2);
            return;
        }
        if (rotation == 1) {
            lightRevealScrim.setRevealGradientBounds(f2 - (lightRevealScrim.getWidth() * interpolation), ((-lightRevealScrim.getHeight()) * 0.05f) - ((lightRevealScrim.getHeight() * 1.25f) * interpolation), (lightRevealScrim.getWidth() * interpolation) + f2, Cam$$ExternalSyntheticOutline0.m(lightRevealScrim.getHeight(), 1.25f, interpolation, (-lightRevealScrim.getHeight()) * 0.05f));
            return;
        }
        lightRevealScrim.setRevealGradientBounds((lightRevealScrim.getWidth() - f2) - (lightRevealScrim.getWidth() * interpolation), (lightRevealScrim.getHeight() * 1.05f) - ((lightRevealScrim.getHeight() * 1.25f) * interpolation), (lightRevealScrim.getWidth() * interpolation) + (lightRevealScrim.getWidth() - f2), Cam$$ExternalSyntheticOutline0.m(lightRevealScrim.getHeight(), 1.25f, interpolation, lightRevealScrim.getHeight() * 1.05f));
    }

    public String toString() {
        return ListPopupWindow$$ExternalSyntheticOutline0.m(this.powerButtonY, "PowerButtonReveal(powerButtonY=", ")");
    }
}
