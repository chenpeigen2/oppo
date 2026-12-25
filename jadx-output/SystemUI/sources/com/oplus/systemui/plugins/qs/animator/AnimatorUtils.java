package com.oplus.systemui.plugins.qs.animator;

import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class AnimatorUtils {
    public static final AnimatorUtils INSTANCE = new AnimatorUtils();
    public static float extraFakeTranslationY;

    public static final float responseToStiffness(float f) {
        return (float) Math.pow(6.283185307179586d / (f == 0.0f ? 1.0d : f), 2.0d);
    }

    public static final void tryUpdateStiffness(COUISpringAnimation cOUISpringAnimation, float f) {
        COUISpringForce spring = cOUISpringAnimation.getSpring();
        if (spring == null || spring.getStiffness() == f) {
            return;
        }
        spring.setStiffness(f);
    }

    public final float getExtraFakeTranslationY() {
        return extraFakeTranslationY;
    }

    public final void setExtraFakeTranslationY(float f) {
        extraFakeTranslationY = f;
    }
}
