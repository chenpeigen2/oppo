package com.oplus.systemui.notification.lockscreen.capsule.stroke;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ThickStrokeAnimation implements IStrokeAnimator {
    public static final Companion Companion = new Companion();
    public float progress;
    public float startAngle = 0.25f;
    private final StrokeShader strokeShader;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public ThickStrokeAnimation(StrokeShader strokeShader) {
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

    /* JADX WARN: Removed duplicated region for block: B:18:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0076  */
    @Override // com.oplus.systemui.notification.lockscreen.capsule.stroke.IStrokeAnimator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setProgress(float r12) {
        /*
            r11 = this;
            r11.progress = r12
            com.oplus.systemui.notification.lockscreen.capsule.stroke.StrokeShader r0 = r11.strokeShader
            r1 = 1062551421(0x3f553f7d, float:0.833)
            int r2 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            r3 = 1065353216(0x3f800000, float:1.0)
            if (r2 >= 0) goto L26
            float r1 = r12 / r1
            com.oplus.systemui.notification.lockscreen.capsule.stroke.IStrokeAnimator$Companion r4 = com.oplus.systemui.notification.lockscreen.capsule.stroke.IStrokeAnimator.Companion
            android.view.animation.Interpolator r4 = r4.getBEZIER_INTERPOLATOR()
            float r1 = r4.getInterpolation(r1)
            float r4 = r11.getStartAngle()
            float r5 = r11.getStartAngle()
            float r5 = r3 - r5
            float r5 = r5 * r1
            float r5 = r5 + r4
            goto L27
        L26:
            r5 = r3
        L27:
            r0.setAngle(r5)
            com.oplus.systemui.notification.lockscreen.capsule.stroke.StrokeShader r0 = r11.strokeShader
            r1 = 1040187392(0x3e000000, float:0.125)
            int r4 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            r5 = 0
            r6 = 1051361018(0x3eaa7efa, float:0.333)
            r7 = 1056964608(0x3f000000, float:0.5)
            r8 = 1053609165(0x3ecccccd, float:0.4)
            if (r4 >= 0) goto L49
            float r9 = r12 / r1
            com.oplus.systemui.notification.lockscreen.capsule.stroke.IStrokeAnimator$Companion r10 = com.oplus.systemui.notification.lockscreen.capsule.stroke.IStrokeAnimator.Companion
            android.view.animation.Interpolator r10 = r10.getBEZIER_INTERPOLATOR()
            float r9 = r10.getInterpolation(r9)
        L47:
            float r8 = r8 * r9
            goto L61
        L49:
            int r9 = (r12 > r7 ? 1 : (r12 == r7 ? 0 : -1))
            if (r9 >= 0) goto L4e
            goto L61
        L4e:
            if (r2 >= 0) goto L60
            float r9 = r12 - r7
            float r9 = r9 / r6
            com.oplus.systemui.notification.lockscreen.capsule.stroke.IStrokeAnimator$Companion r10 = com.oplus.systemui.notification.lockscreen.capsule.stroke.IStrokeAnimator.Companion
            android.view.animation.Interpolator r10 = r10.getBEZIER_INTERPOLATOR()
            float r9 = r10.getInterpolation(r9)
            float r9 = r3 - r9
            goto L47
        L60:
            r8 = r5
        L61:
            r0.setNearAlpha(r8)
            com.oplus.systemui.notification.lockscreen.capsule.stroke.StrokeShader r11 = r11.strokeShader
            if (r4 >= 0) goto L76
            float r12 = r12 / r1
            com.oplus.systemui.notification.lockscreen.capsule.stroke.IStrokeAnimator$Companion r0 = com.oplus.systemui.notification.lockscreen.capsule.stroke.IStrokeAnimator.Companion
            android.view.animation.Interpolator r0 = r0.getBEZIER_INTERPOLATOR()
            float r12 = r0.getInterpolation(r12)
            float r5 = r12 * r7
            goto L8d
        L76:
            int r0 = (r12 > r7 ? 1 : (r12 == r7 ? 0 : -1))
            if (r0 >= 0) goto L7c
            r5 = r7
            goto L8d
        L7c:
            if (r2 >= 0) goto L8d
            float r12 = r12 - r7
            float r12 = r12 / r6
            com.oplus.systemui.notification.lockscreen.capsule.stroke.IStrokeAnimator$Companion r0 = com.oplus.systemui.notification.lockscreen.capsule.stroke.IStrokeAnimator.Companion
            android.view.animation.Interpolator r0 = r0.getBEZIER_INTERPOLATOR()
            float r12 = r0.getInterpolation(r12)
            float r3 = r3 - r12
            float r5 = r3 * r7
        L8d:
            r11.setFarAlpha(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.lockscreen.capsule.stroke.ThickStrokeAnimation.setProgress(float):void");
    }

    @Override // com.oplus.systemui.notification.lockscreen.capsule.stroke.IStrokeAnimator
    public void setStartAngle(float f) {
        this.startAngle = f;
    }
}
