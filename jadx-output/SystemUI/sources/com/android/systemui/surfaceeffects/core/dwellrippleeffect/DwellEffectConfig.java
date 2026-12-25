package com.android.systemui.surfaceeffects.core.dwellrippleeffect;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.foundation.shape.DpCornerSize$$ExternalSyntheticOutline0;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DwellEffectConfig {
    public static final Companion Companion = new Companion();
    public final float centerX;
    public final float centerY;
    public final int color;
    public final float distortionStrength;
    private final AnimationConfig expandingAnimationConfig;
    public final float maxRadius;
    private final AnimationConfig retractingAnimationConfig;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public DwellEffectConfig(float f, float f2, float f3, int i, AnimationConfig animationConfig, AnimationConfig animationConfig2, float f4) {
        this.centerX = f;
        this.centerY = f2;
        this.maxRadius = f3;
        this.color = i;
        this.expandingAnimationConfig = animationConfig;
        this.retractingAnimationConfig = animationConfig2;
        this.distortionStrength = f4;
    }

    public final AnimationConfig component5() {
        return this.expandingAnimationConfig;
    }

    public final AnimationConfig component6() {
        return this.retractingAnimationConfig;
    }

    public final DwellEffectConfig copy(float f, float f2, float f3, int i, AnimationConfig animationConfig, AnimationConfig animationConfig2, float f4) {
        return new DwellEffectConfig(f, f2, f3, i, animationConfig, animationConfig2, f4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DwellEffectConfig)) {
            return false;
        }
        DwellEffectConfig dwellEffectConfig = (DwellEffectConfig) obj;
        return Float.compare(this.centerX, dwellEffectConfig.centerX) == 0 && Float.compare(this.centerY, dwellEffectConfig.centerY) == 0 && Float.compare(this.maxRadius, dwellEffectConfig.maxRadius) == 0 && this.color == dwellEffectConfig.color && Intrinsics.areEqual(this.expandingAnimationConfig, dwellEffectConfig.expandingAnimationConfig) && Intrinsics.areEqual(this.retractingAnimationConfig, dwellEffectConfig.retractingAnimationConfig) && Float.compare(this.distortionStrength, dwellEffectConfig.distortionStrength) == 0;
    }

    public final float getCenterX() {
        return this.centerX;
    }

    public final float getCenterY() {
        return this.centerY;
    }

    public final int getColor() {
        return this.color;
    }

    public final float getDistortionStrength$frameworks__libs__systemui__surfaceeffects__core__android_common__SurfaceEffectsCoreLib() {
        return this.distortionStrength;
    }

    public final AnimationConfig getExpandingAnimationConfig() {
        return this.expandingAnimationConfig;
    }

    public final float getMaxRadius() {
        return this.maxRadius;
    }

    public final AnimationConfig getRetractingAnimationConfig() {
        return this.retractingAnimationConfig;
    }

    public final int hashCode() {
        return Float.hashCode(this.distortionStrength) + ((this.retractingAnimationConfig.hashCode() + ((this.expandingAnimationConfig.hashCode() + MonoSpline$$ExternalSyntheticOutline0.m(this.color, ChangeSize$$ExternalSyntheticOutline0.m(this.maxRadius, ChangeSize$$ExternalSyntheticOutline0.m(this.centerY, Float.hashCode(this.centerX) * 31, 31), 31), 31)) * 31)) * 31);
    }

    public String toString() {
        AnimationConfig animationConfig = this.expandingAnimationConfig;
        AnimationConfig animationConfig2 = this.retractingAnimationConfig;
        StringBuilder sbM = MonoSpline$$ExternalSyntheticOutline0.m("DwellEffectConfig(centerX=", this.centerX, ", centerY=", this.centerY, ", maxRadius=");
        ChildHelper$$ExternalSyntheticOutline0.m(this.maxRadius, this.color, ", color=", ", expandingAnimationConfig=", sbM);
        sbM.append(animationConfig);
        sbM.append(", retractingAnimationConfig=");
        sbM.append(animationConfig2);
        sbM.append(", distortionStrength=");
        return DpCornerSize$$ExternalSyntheticOutline0.m(this.distortionStrength, ")", sbM);
    }
}
