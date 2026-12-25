package com.coui.appcompat.animation.blendanimation;

import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.coui.appcompat.animation.dynamicanimation.SpringMotion;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class COUISpringMotion extends SpringMotion {
    public COUISpringMotion(Object obj, COUIProperty cOUIProperty, int i) {
        super(cOUIProperty, obj);
        this.mSpring = null;
        this.mPendingPosition = Float.MAX_VALUE;
        this.mEndRequested = false;
        this.mSpring = new COUISpringForce(0.0f);
        super.setMinimumVisibleChange(cOUIProperty.getMinimumVisibleChange());
    }

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation
    public SpringMotion setMinimumVisibleChange(float f) {
        throw new UnsupportedOperationException("setMinimumVisibleChange is not support for this type of animation.");
    }

    public COUISpringMotion(Object obj, COUIProperty cOUIProperty) {
        super(cOUIProperty, obj);
        this.mSpring = null;
        this.mPendingPosition = Float.MAX_VALUE;
        this.mEndRequested = false;
        super.setMinimumVisibleChange(cOUIProperty.getMinimumVisibleChange());
    }
}
