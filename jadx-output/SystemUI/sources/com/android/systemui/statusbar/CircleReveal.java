package com.android.systemui.statusbar;

import androidx.car.app.model.TimerSpan$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.LightRevealEffect;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CircleReveal implements LightRevealEffect {
    public final int centerX;
    public final int centerY;
    public final int endRadius;
    public final int startRadius;

    public CircleReveal(int i, int i2, int i3, int i4) {
        this.centerX = i;
        this.centerY = i2;
        this.startRadius = i3;
        this.endRadius = i4;
    }

    public final CircleReveal copy(int i, int i2, int i3, int i4) {
        return new CircleReveal(i, i2, i3, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CircleReveal)) {
            return false;
        }
        CircleReveal circleReveal = (CircleReveal) obj;
        return this.centerX == circleReveal.centerX && this.centerY == circleReveal.centerY && this.startRadius == circleReveal.startRadius && this.endRadius == circleReveal.endRadius;
    }

    public final int getCenterX() {
        return this.centerX;
    }

    public final int getCenterY() {
        return this.centerY;
    }

    public final int getEndRadius() {
        return this.endRadius;
    }

    public final int getStartRadius() {
        return this.startRadius;
    }

    public final int hashCode() {
        return Integer.hashCode(this.endRadius) + MonoSpline$$ExternalSyntheticOutline0.m(this.startRadius, MonoSpline$$ExternalSyntheticOutline0.m(this.centerY, Integer.hashCode(this.centerX) * 31, 31), 31);
    }

    @Override // com.android.systemui.statusbar.LightRevealEffect
    public void setRevealAmountOnScrim(float f, LightRevealScrim lightRevealScrim) {
        LightRevealEffect.Companion.getClass();
        float percentPastThreshold = LightRevealEffect.Companion.getPercentPastThreshold(f, 0.5f);
        float f2 = ((this.endRadius - r1) * f) + this.startRadius;
        lightRevealScrim.setInterpolatedRevealAmount(f);
        lightRevealScrim.setRevealGradientEndColorAlpha(1.0f - percentPastThreshold);
        float f3 = this.centerX;
        float f4 = this.centerY;
        lightRevealScrim.setRevealGradientBounds(f3 - f2, f4 - f2, f3 + f2, f4 + f2);
    }

    public String toString() {
        return TimerSpan$$ExternalSyntheticOutline0.m(this.startRadius, this.endRadius, ", endRadius=", ")", FloatList$$ExternalSyntheticOutline0.m("CircleReveal(centerX=", this.centerX, this.centerY, ", centerY=", ", startRadius="));
    }
}
