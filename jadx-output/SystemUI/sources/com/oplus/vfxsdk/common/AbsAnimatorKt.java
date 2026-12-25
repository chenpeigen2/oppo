package com.oplus.vfxsdk.common;

import defpackage.COUISpringAnimation;
import defpackage.COUISpringForce;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class AbsAnimatorKt {
    public static final COUISpringAnimation createSpringAnimation(float f, float f2, float f3) {
        COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(null);
        COUISpringForce cOUISpringForce = new COUISpringForce(100.0f);
        cOUISpringForce.setBounce(f);
        cOUISpringForce.setResponse(f2);
        cOUISpringAnimation.setStartVelocity(f3);
        cOUISpringAnimation.setStartValue(0.0f);
        cOUISpringAnimation.setSpring(cOUISpringForce);
        cOUISpringAnimation.start();
        return cOUISpringAnimation;
    }
}
