package com.coui.appcompat.animation.touchanimation;

import android.view.VelocityTracker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class COUIVelocityTrackerHelper {
    public int mActivePointerId;
    public float mMaxVelocity;
    public VelocityTracker mVelocityTracker;
    public int mVelocityUnits;
    public float mVelocityX;
    public float mVelocityY;

    public final void computeCurrentVelocity() {
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker == null || this.mActivePointerId == -1) {
            return;
        }
        velocityTracker.computeCurrentVelocity(this.mVelocityUnits, this.mMaxVelocity);
        float f = TouchMotionDebugFlags.velocityTrackerScale;
        if (f <= 0.0f) {
            f = 0.3f;
        }
        this.mVelocityX = this.mVelocityTracker.getXVelocity(this.mActivePointerId) * f;
        this.mVelocityY = this.mVelocityTracker.getYVelocity(this.mActivePointerId) * f;
    }

    public int getActivePointerId() {
        return this.mActivePointerId;
    }

    public float getMaxVelocity() {
        return this.mMaxVelocity;
    }

    public int getVelocityUnits() {
        return this.mVelocityUnits;
    }

    public float getVelocityX() {
        return this.mVelocityX;
    }

    public float getVelocityY() {
        return this.mVelocityY;
    }

    public final void recycle() {
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.mVelocityTracker = null;
        }
        this.mVelocityX = 0.0f;
        this.mVelocityY = 0.0f;
        this.mActivePointerId = -1;
    }

    public void setActivePointerId(int i) {
        this.mActivePointerId = i;
    }

    public void setMaxVelocity(float f) {
        this.mMaxVelocity = f;
    }

    public void setVelocityUnits(int i) {
        this.mVelocityUnits = i;
    }
}
