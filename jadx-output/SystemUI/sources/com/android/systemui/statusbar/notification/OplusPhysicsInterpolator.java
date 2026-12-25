package com.android.systemui.statusbar.notification;

import android.view.animation.Interpolator;
import com.coui.appcompat.animation.COUISpringInterpolator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusPhysicsInterpolator implements Interpolator {
    public final double bounce;
    public COUISpringInterpolator couiSpringInterpolator;
    public final double response;
    private Float startVelocity;

    public OplusPhysicsInterpolator(double d, double d2, Float f) {
        this.bounce = d;
        this.response = d2;
        this.startVelocity = f;
    }

    public final double getBounce() {
        return this.bounce;
    }

    public final COUISpringInterpolator getCouiSpringInterpolator() {
        COUISpringInterpolator cOUISpringInterpolator = this.couiSpringInterpolator;
        if (cOUISpringInterpolator != null) {
            return cOUISpringInterpolator;
        }
        return null;
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        if (this.couiSpringInterpolator == null) {
            setCouiSpringInterpolator(new COUISpringInterpolator(this.response, this.bounce));
        }
        return getCouiSpringInterpolator().getInterpolation(f);
    }

    public final double getResponse() {
        return this.response;
    }

    public final Float getStartVelocity() {
        return this.startVelocity;
    }

    public final void setCouiSpringInterpolator(COUISpringInterpolator cOUISpringInterpolator) {
        this.couiSpringInterpolator = cOUISpringInterpolator;
    }

    public final void setStartVelocity(Float f) {
        this.startVelocity = f;
    }
}
