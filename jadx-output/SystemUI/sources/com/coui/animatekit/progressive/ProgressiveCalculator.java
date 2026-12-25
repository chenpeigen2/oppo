package com.coui.animatekit.progressive;

import kotlin.Pair;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ProgressiveCalculator {
    private HorizontalProgressiveConfig config;

    public ProgressiveCalculator(HorizontalProgressiveConfig horizontalProgressiveConfig) {
        this.config = horizontalProgressiveConfig;
    }

    public static float effectiveStep(float f, float f2, float f3, int i) {
        if (f2 < 0.0f) {
            f2 = 0.0f;
        }
        if (i < 0) {
            i = 0;
        }
        if (i != 0) {
            float f4 = i;
            if ((f4 * f2) + f > f3) {
                float f5 = f3 - f;
                return (f5 >= 0.0f ? f5 : 0.0f) / f4;
            }
        }
        return f2;
    }

    public final long dragBlendDurationMs() {
        long dragBlendDuration = (long) (this.config.getDragBlendDuration() * 1000.0f);
        if (dragBlendDuration < 0) {
            return 0L;
        }
        return dragBlendDuration;
    }

    public final Pair<Float, Float> getDragSpringParams(int i, int i2, int i3) {
        return getDragSpringParamsByDistance(Math.abs(i2 - i), i3);
    }

    public final Pair<Float, Float> getDragSpringParamsByDistance(int i, int i2) {
        if (i < 0) {
            i = 0;
        }
        return new Pair<>(Float.valueOf((i * effectiveStep(this.config.getDragBaseResponse(), this.config.getDragResponseStep(), this.config.getMaxDragResponse(), i2)) + this.config.getDragBaseResponse()), Float.valueOf(this.config.getDragBounce()));
    }

    public final Pair<Float, Float> getReleaseSpringParams(int i, int i2, int i3) {
        return getReleaseSpringParamsByDistance(Math.abs(i2 - i), i3);
    }

    public final Pair<Float, Float> getReleaseSpringParamsByDistance(int i, int i2) {
        if (i < 0) {
            i = 0;
        }
        return new Pair<>(Float.valueOf((i * effectiveStep(this.config.getReleaseResponse(), this.config.getReleaseResponseStep(), this.config.getMaxReleaseResponse(), i2)) + this.config.getReleaseResponse()), Float.valueOf(this.config.getReleaseBounce()));
    }

    public final Pair<Float, Float> getVelocityAdjustedReleaseSpringParams(int i, int i2, float f, int i3) {
        return getVelocityAdjustedReleaseSpringParamsByDistance(Math.abs(i2 - i), f, i3);
    }

    public final Pair<Float, Float> getVelocityAdjustedReleaseSpringParamsByDistance(int i, float f, int i2) {
        float maxReleaseVelocityPxPerSecond = this.config.getMaxReleaseVelocityPxPerSecond();
        if (maxReleaseVelocityPxPerSecond < 1.0f) {
            maxReleaseVelocityPxPerSecond = 1.0f;
        }
        float fAbs = Math.abs(f);
        if (fAbs > maxReleaseVelocityPxPerSecond) {
            fAbs = maxReleaseVelocityPxPerSecond;
        }
        float fCoerceIn = RangesKt___RangesKt.coerceIn(fAbs / maxReleaseVelocityPxPerSecond, 0.0f, 1.0f);
        float releaseResponseVelocityDelta = this.config.getReleaseResponseVelocityDelta();
        if (releaseResponseVelocityDelta < 0.0f) {
            releaseResponseVelocityDelta = 0.0f;
        }
        float releaseBounceVelocityDelta = this.config.getReleaseBounceVelocityDelta();
        float f2 = releaseBounceVelocityDelta >= 0.0f ? releaseBounceVelocityDelta : 0.0f;
        float releaseResponse = this.config.getReleaseResponse() - (releaseResponseVelocityDelta * fCoerceIn);
        if (releaseResponse < 0.01f) {
            releaseResponse = 0.01f;
        }
        float fEffectiveStep = effectiveStep(this.config.getReleaseResponse(), this.config.getReleaseResponseStep(), this.config.getMaxReleaseResponse(), i2);
        if (i < 0) {
            i = 0;
        }
        return new Pair<>(Float.valueOf((i * fEffectiveStep) + releaseResponse), Float.valueOf((f2 * fCoerceIn) + this.config.getReleaseBounce()));
    }

    public final long releaseBlendDurationMs() {
        long releaseBlendDuration = (long) (this.config.getReleaseBlendDuration() * 1000.0f);
        if (releaseBlendDuration < 0) {
            return 0L;
        }
        return releaseBlendDuration;
    }

    public final void updateConfig(HorizontalProgressiveConfig horizontalProgressiveConfig) {
        this.config = horizontalProgressiveConfig;
    }
}
