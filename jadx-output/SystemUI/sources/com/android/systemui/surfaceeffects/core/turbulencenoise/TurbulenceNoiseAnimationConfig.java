package com.android.systemui.surfaceeffects.core.turbulencenoise;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import com.android.mechanics.effects.VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0;
import java.util.Random;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class TurbulenceNoiseAnimationConfig {
    public static final Companion Companion = new Companion();
    private static final Random random = new Random();
    public final int color;
    public final float fadeInDuration;
    public final float fadeOutDuration;
    public final float gridCount;
    public final float height;
    public final float lumaMatteBlendFactor;
    public final float lumaMatteOverallBrightness;
    public final float luminosityMultiplier;
    public final float maxDuration;
    public final float noiseMoveSpeedX;
    public final float noiseMoveSpeedY;
    public final float noiseMoveSpeedZ;
    public final float noiseOffsetX;
    public final float noiseOffsetY;
    public final float noiseOffsetZ;
    public final float pixelDensity;
    public final int screenColor;
    public final boolean shouldInverseNoiseLuminosity;
    public final float width;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public TurbulenceNoiseAnimationConfig(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, int i, int i2, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16, boolean z) {
        this.gridCount = f;
        this.luminosityMultiplier = f2;
        this.noiseOffsetX = f3;
        this.noiseOffsetY = f4;
        this.noiseOffsetZ = f5;
        this.noiseMoveSpeedX = f6;
        this.noiseMoveSpeedY = f7;
        this.noiseMoveSpeedZ = f8;
        this.color = i;
        this.screenColor = i2;
        this.width = f9;
        this.height = f10;
        this.maxDuration = f11;
        this.fadeInDuration = f12;
        this.fadeOutDuration = f13;
        this.pixelDensity = f14;
        this.lumaMatteBlendFactor = f15;
        this.lumaMatteOverallBrightness = f16;
        this.shouldInverseNoiseLuminosity = z;
    }

    public final TurbulenceNoiseAnimationConfig copy(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, int i, int i2, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16, boolean z) {
        return new TurbulenceNoiseAnimationConfig(f, f2, f3, f4, f5, f6, f7, f8, i, i2, f9, f10, f11, f12, f13, f14, f15, f16, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TurbulenceNoiseAnimationConfig)) {
            return false;
        }
        TurbulenceNoiseAnimationConfig turbulenceNoiseAnimationConfig = (TurbulenceNoiseAnimationConfig) obj;
        return Float.compare(this.gridCount, turbulenceNoiseAnimationConfig.gridCount) == 0 && Float.compare(this.luminosityMultiplier, turbulenceNoiseAnimationConfig.luminosityMultiplier) == 0 && Float.compare(this.noiseOffsetX, turbulenceNoiseAnimationConfig.noiseOffsetX) == 0 && Float.compare(this.noiseOffsetY, turbulenceNoiseAnimationConfig.noiseOffsetY) == 0 && Float.compare(this.noiseOffsetZ, turbulenceNoiseAnimationConfig.noiseOffsetZ) == 0 && Float.compare(this.noiseMoveSpeedX, turbulenceNoiseAnimationConfig.noiseMoveSpeedX) == 0 && Float.compare(this.noiseMoveSpeedY, turbulenceNoiseAnimationConfig.noiseMoveSpeedY) == 0 && Float.compare(this.noiseMoveSpeedZ, turbulenceNoiseAnimationConfig.noiseMoveSpeedZ) == 0 && this.color == turbulenceNoiseAnimationConfig.color && this.screenColor == turbulenceNoiseAnimationConfig.screenColor && Float.compare(this.width, turbulenceNoiseAnimationConfig.width) == 0 && Float.compare(this.height, turbulenceNoiseAnimationConfig.height) == 0 && Float.compare(this.maxDuration, turbulenceNoiseAnimationConfig.maxDuration) == 0 && Float.compare(this.fadeInDuration, turbulenceNoiseAnimationConfig.fadeInDuration) == 0 && Float.compare(this.fadeOutDuration, turbulenceNoiseAnimationConfig.fadeOutDuration) == 0 && Float.compare(this.pixelDensity, turbulenceNoiseAnimationConfig.pixelDensity) == 0 && Float.compare(this.lumaMatteBlendFactor, turbulenceNoiseAnimationConfig.lumaMatteBlendFactor) == 0 && Float.compare(this.lumaMatteOverallBrightness, turbulenceNoiseAnimationConfig.lumaMatteOverallBrightness) == 0 && this.shouldInverseNoiseLuminosity == turbulenceNoiseAnimationConfig.shouldInverseNoiseLuminosity;
    }

    public final int getColor() {
        return this.color;
    }

    public final float getFadeInDuration() {
        return this.fadeInDuration;
    }

    public final float getFadeOutDuration() {
        return this.fadeOutDuration;
    }

    public final float getGridCount() {
        return this.gridCount;
    }

    public final float getHeight() {
        return this.height;
    }

    public final float getLumaMatteBlendFactor() {
        return this.lumaMatteBlendFactor;
    }

    public final float getLumaMatteOverallBrightness() {
        return this.lumaMatteOverallBrightness;
    }

    public final float getLuminosityMultiplier() {
        return this.luminosityMultiplier;
    }

    public final float getMaxDuration() {
        return this.maxDuration;
    }

    public final float getNoiseMoveSpeedX() {
        return this.noiseMoveSpeedX;
    }

    public final float getNoiseMoveSpeedY() {
        return this.noiseMoveSpeedY;
    }

    public final float getNoiseMoveSpeedZ() {
        return this.noiseMoveSpeedZ;
    }

    public final float getNoiseOffsetX() {
        return this.noiseOffsetX;
    }

    public final float getNoiseOffsetY() {
        return this.noiseOffsetY;
    }

    public final float getNoiseOffsetZ() {
        return this.noiseOffsetZ;
    }

    public final float getPixelDensity() {
        return this.pixelDensity;
    }

    public final int getScreenColor() {
        return this.screenColor;
    }

    public final boolean getShouldInverseNoiseLuminosity() {
        return this.shouldInverseNoiseLuminosity;
    }

    public final float getWidth() {
        return this.width;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.shouldInverseNoiseLuminosity) + ChangeSize$$ExternalSyntheticOutline0.m(this.lumaMatteOverallBrightness, ChangeSize$$ExternalSyntheticOutline0.m(this.lumaMatteBlendFactor, ChangeSize$$ExternalSyntheticOutline0.m(this.pixelDensity, ChangeSize$$ExternalSyntheticOutline0.m(this.fadeOutDuration, ChangeSize$$ExternalSyntheticOutline0.m(this.fadeInDuration, ChangeSize$$ExternalSyntheticOutline0.m(this.maxDuration, ChangeSize$$ExternalSyntheticOutline0.m(this.height, ChangeSize$$ExternalSyntheticOutline0.m(this.width, MonoSpline$$ExternalSyntheticOutline0.m(this.screenColor, MonoSpline$$ExternalSyntheticOutline0.m(this.color, ChangeSize$$ExternalSyntheticOutline0.m(this.noiseMoveSpeedZ, ChangeSize$$ExternalSyntheticOutline0.m(this.noiseMoveSpeedY, ChangeSize$$ExternalSyntheticOutline0.m(this.noiseMoveSpeedX, ChangeSize$$ExternalSyntheticOutline0.m(this.noiseOffsetZ, ChangeSize$$ExternalSyntheticOutline0.m(this.noiseOffsetY, ChangeSize$$ExternalSyntheticOutline0.m(this.noiseOffsetX, ChangeSize$$ExternalSyntheticOutline0.m(this.luminosityMultiplier, Float.hashCode(this.gridCount) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public String toString() {
        StringBuilder sbM = MonoSpline$$ExternalSyntheticOutline0.m("TurbulenceNoiseAnimationConfig(gridCount=", this.gridCount, ", luminosityMultiplier=", this.luminosityMultiplier, ", noiseOffsetX=");
        VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, this.noiseOffsetX, ", noiseOffsetY=", this.noiseOffsetY, ", noiseOffsetZ=");
        VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, this.noiseOffsetZ, ", noiseMoveSpeedX=", this.noiseMoveSpeedX, ", noiseMoveSpeedY=");
        VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, this.noiseMoveSpeedY, ", noiseMoveSpeedZ=", this.noiseMoveSpeedZ, ", color=");
        RectList$$ExternalSyntheticOutline0.m(this.color, this.screenColor, ", screenColor=", ", width=", sbM);
        VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, this.width, ", height=", this.height, ", maxDuration=");
        VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, this.maxDuration, ", fadeInDuration=", this.fadeInDuration, ", fadeOutDuration=");
        VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, this.fadeOutDuration, ", pixelDensity=", this.pixelDensity, ", lumaMatteBlendFactor=");
        VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, this.lumaMatteBlendFactor, ", lumaMatteOverallBrightness=", this.lumaMatteOverallBrightness, ", shouldInverseNoiseLuminosity=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sbM, this.shouldInverseNoiseLuminosity);
    }
}
