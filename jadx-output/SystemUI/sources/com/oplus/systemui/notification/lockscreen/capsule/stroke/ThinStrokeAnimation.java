package com.oplus.systemui.notification.lockscreen.capsule.stroke;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ThinStrokeAnimation implements IStrokeAnimator {
    public static final Companion Companion = new Companion();
    public float progress;
    public float startAngle = 0.25f;
    private final StrokeShader strokeShader;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public ThinStrokeAnimation(StrokeShader strokeShader) {
        this.strokeShader = strokeShader;
    }

    @Override // com.oplus.systemui.notification.lockscreen.capsule.stroke.IStrokeAnimator
    public float getProgress() {
        return this.progress;
    }

    @Override // com.oplus.systemui.notification.lockscreen.capsule.stroke.IStrokeAnimator
    public float getStartAngle() {
        return this.startAngle;
    }

    @Override // com.oplus.systemui.notification.lockscreen.capsule.stroke.IStrokeAnimator
    public void setProgress(float f) {
        float startAngle;
        this.progress = f;
        StrokeShader strokeShader = this.strokeShader;
        float interpolation = 1.0f;
        if (f < 0.833f) {
            startAngle = ((1.0f - getStartAngle()) * IStrokeAnimator.Companion.getBEZIER_INTERPOLATOR().getInterpolation(f / 0.833f)) + getStartAngle();
        } else {
            startAngle = 1.0f;
        }
        strokeShader.setAngle(startAngle);
        if (f < 0.125f) {
            interpolation = IStrokeAnimator.Companion.getBEZIER_INTERPOLATOR().getInterpolation(f / 0.125f);
        } else if (f >= 0.5f) {
            interpolation = 1.0f - IStrokeAnimator.Companion.getBEZIER_INTERPOLATOR().getInterpolation((f - 0.5f) / 0.5f);
        }
        this.strokeShader.setNearAlpha(interpolation);
        this.strokeShader.setFarAlpha(interpolation);
        float interpolation2 = 2.0f;
        if (f < 0.125f) {
            interpolation2 = 2.0f + (IStrokeAnimator.Companion.getBEZIER_INTERPOLATOR().getInterpolation(f / 0.125f) * 10.0f);
        } else if (f < 0.5f) {
            interpolation2 = 12.0f;
        } else if (f < 0.683f) {
            interpolation2 = 12.0f - (IStrokeAnimator.Companion.getBEZIER_INTERPOLATOR().getInterpolation((f - 0.5f) / 0.18300003f) * 10.0f);
        }
        this.strokeShader.setNearStrokeWidth(interpolation2);
        this.strokeShader.setFarStrokeWidth(interpolation2);
    }

    @Override // com.oplus.systemui.notification.lockscreen.capsule.stroke.IStrokeAnimator
    public void setStartAngle(float f) {
        this.startAngle = f;
    }
}
