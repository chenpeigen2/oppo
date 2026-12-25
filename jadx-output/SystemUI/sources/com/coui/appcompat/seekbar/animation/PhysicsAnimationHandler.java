package com.coui.appcompat.seekbar.animation;

import android.content.Context;
import android.graphics.RectF;
import android.view.VelocityTracker;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.seekbar.core.COUISeekBarAdvanced;
import com.oplus.physicsengine.common.Compat;
import com.oplus.physicsengine.common.Vector;
import com.oplus.physicsengine.engine.AnimationListener;
import com.oplus.physicsengine.engine.AnimationUpdateListener;
import com.oplus.physicsengine.engine.BaseBehavior;
import com.oplus.physicsengine.engine.FlingBehavior;
import com.oplus.physicsengine.engine.FloatValueHolder;
import com.oplus.physicsengine.engine.PhysicalAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PhysicsAnimationHandler implements AnimationListener, AnimationUpdateListener {
    public static final Companion Companion = new Companion();
    private static final String TAG = "PhysicsAnimationHandler";
    public float flingVelocity;
    private FlingBehavior mFlingBehavior;
    public float mFlingDampingRatio;
    private OnFlingEndListener mFlingEndListener;
    public float mFlingFrequency;
    public float mFlingLinearDamping;
    private OnFlingUpdateListener mFlingUpdateListener;
    private FloatValueHolder mFlingValueHolder;
    private PhysicalAnimator mPhysicalAnimator;
    public int seekBarWidth;
    private VelocityTracker velocityTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface OnFlingEndListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface OnFlingUpdateListener {
    }

    public final float getFlingVelocity() {
        return this.flingVelocity;
    }

    public final float getFlingVelocityInternal(boolean z) {
        VelocityTracker velocityTracker = this.velocityTracker;
        if (velocityTracker != null) {
            velocityTracker.computeCurrentVelocity(1000, 8000.0f);
            float yVelocity = z ? velocityTracker.getYVelocity() : velocityTracker.getXVelocity();
            if (Math.abs(yVelocity) >= 100.0f) {
                return yVelocity;
            }
        }
        return 0.0f;
    }

    public final int getSeekBarWidth() {
        return this.seekBarWidth;
    }

    public final VelocityTracker getVelocityTracker() {
        return this.velocityTracker;
    }

    public final void initOrResetVelocityTracker$1() {
        VelocityTracker velocityTracker = this.velocityTracker;
        if (velocityTracker == null) {
            this.velocityTracker = VelocityTracker.obtain();
        } else if (velocityTracker != null) {
            velocityTracker.clear();
        }
    }

    public final void initPhysicsAnimator(Context context) {
        if (this.mPhysicalAnimator != null) {
            return;
        }
        this.mPhysicalAnimator = PhysicalAnimator.create(context);
        this.mFlingValueHolder = new FloatValueHolder();
        COUILog.i(TAG, "initPhysicsAnimator: setActiveFrame=" + this.seekBarWidth);
        FlingBehavior flingBehavior = new FlingBehavior((float) this.seekBarWidth, 4);
        flingBehavior.withProperty(this.mFlingValueHolder);
        flingBehavior.setSpringProperty(this.mFlingFrequency, this.mFlingDampingRatio);
        flingBehavior.mTarget = null;
        flingBehavior.verifyBodyProperty();
        this.mFlingBehavior = flingBehavior;
        flingBehavior.setLinearDamping(this.mFlingLinearDamping);
        PhysicalAnimator physicalAnimator = this.mPhysicalAnimator;
        if (physicalAnimator != null) {
            physicalAnimator.addBehavior(this.mFlingBehavior);
        }
        PhysicalAnimator physicalAnimator2 = this.mPhysicalAnimator;
        if (physicalAnimator2 != null) {
            physicalAnimator2.addAnimationListener(this.mFlingBehavior, this);
        }
        PhysicalAnimator physicalAnimator3 = this.mPhysicalAnimator;
        if (physicalAnimator3 != null) {
            physicalAnimator3.addAnimationUpdateListener(this.mFlingBehavior, this);
        }
    }

    @Override // com.oplus.physicsengine.engine.AnimationListener
    public void onAnimationCancel(BaseBehavior baseBehavior) {
        COUILog.i(TAG, "onAnimationCancel");
    }

    @Override // com.oplus.physicsengine.engine.AnimationListener
    public void onAnimationEnd(BaseBehavior baseBehavior) {
        COUILog.i(TAG, "onAnimationEnd");
        OnFlingEndListener onFlingEndListener = this.mFlingEndListener;
        if (onFlingEndListener != null) {
            ((COUISeekBarAdvanced.AnonymousClass1) onFlingEndListener).this$0.onPhysicsFlingEnd();
        }
    }

    @Override // com.oplus.physicsengine.engine.AnimationListener
    public void onAnimationStart(BaseBehavior baseBehavior) {
        COUILog.i(TAG, "onAnimationStart");
    }

    @Override // com.oplus.physicsengine.engine.AnimationUpdateListener
    public void onAnimationUpdate(BaseBehavior baseBehavior) {
        Object animatedValue = baseBehavior.getAnimatedValue();
        if (animatedValue == null) {
            return;
        }
        float fFloatValue = ((Float) animatedValue).floatValue();
        Vector propertyBodyVelocity = baseBehavior.getPropertyBodyVelocity();
        float f = propertyBodyVelocity != null ? propertyBodyVelocity.mX * Compat.sPhysicalSizeToPixelsRatio : 0.0f;
        OnFlingUpdateListener onFlingUpdateListener = this.mFlingUpdateListener;
        if (onFlingUpdateListener != null) {
            ((COUISeekBarAdvanced.AnonymousClass1) onFlingUpdateListener).this$0.onPhysicsFlingUpdate(fFloatValue, f);
        }
    }

    public final void recycleVelocityTracker$1() {
        VelocityTracker velocityTracker = this.velocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        this.velocityTracker = null;
    }

    public final void setFlingDampingRatio(float f) {
        FlingBehavior flingBehavior;
        this.mFlingDampingRatio = f;
        if (this.mPhysicalAnimator == null || (flingBehavior = this.mFlingBehavior) == null) {
            return;
        }
        flingBehavior.setSpringProperty(this.mFlingFrequency, f);
    }

    public final void setFlingFrequency(float f) {
        FlingBehavior flingBehavior;
        this.mFlingFrequency = f;
        if (this.mPhysicalAnimator == null || (flingBehavior = this.mFlingBehavior) == null) {
            return;
        }
        flingBehavior.setSpringProperty(f, this.mFlingDampingRatio);
    }

    public final void setFlingLinearDamping(float f) {
        FlingBehavior flingBehavior;
        this.mFlingLinearDamping = f;
        if (this.mPhysicalAnimator == null || (flingBehavior = this.mFlingBehavior) == null || flingBehavior == null) {
            return;
        }
        flingBehavior.setLinearDamping(f);
    }

    public final void setOnFlingEndListener(OnFlingEndListener onFlingEndListener) {
        this.mFlingEndListener = onFlingEndListener;
    }

    public final void setOnFlingUpdateListener(OnFlingUpdateListener onFlingUpdateListener) {
        this.mFlingUpdateListener = onFlingUpdateListener;
    }

    public final void setSeekBarWidth(int i) {
        this.seekBarWidth = i;
        FlingBehavior flingBehavior = this.mFlingBehavior;
        if (flingBehavior == null || i <= 0) {
            return;
        }
        float f = i;
        flingBehavior.setActiveFrame(new RectF(0.0f, 0.0f, f, f));
        COUILog.i(TAG, "updateBehavior: setActiveFrame=" + this.seekBarWidth);
    }

    public final void startFling(float f, float f2) {
        PhysicalAnimator physicalAnimator = this.mPhysicalAnimator;
        FlingBehavior flingBehavior = this.mFlingBehavior;
        FloatValueHolder floatValueHolder = this.mFlingValueHolder;
        if (physicalAnimator == null || flingBehavior == null || floatValueHolder == null) {
            COUILog.i(TAG, "startFling: animator not initialized");
            return;
        }
        this.flingVelocity = f2;
        floatValueHolder.setStartValue(f);
        flingBehavior.start(f2);
        COUILog.i(TAG, "startFling: startValue=" + f + ", velocity=" + f2);
    }

    public final void stopPhysicsMove() {
        PhysicalAnimator physicalAnimator = this.mPhysicalAnimator;
        FlingBehavior flingBehavior = this.mFlingBehavior;
        if (physicalAnimator == null || flingBehavior == null) {
            return;
        }
        flingBehavior.stopBehavior();
        COUILog.i(TAG, "stopPhysicsMove: stopped");
    }

    public final void startFling(float f) {
        PhysicalAnimator physicalAnimator = this.mPhysicalAnimator;
        FlingBehavior flingBehavior = this.mFlingBehavior;
        FloatValueHolder floatValueHolder = this.mFlingValueHolder;
        if (physicalAnimator == null || flingBehavior == null || floatValueHolder == null) {
            COUILog.i(TAG, "startFling: animator not initialized");
            return;
        }
        this.flingVelocity = 0.0f;
        floatValueHolder.setStartValue(f);
        flingBehavior.start();
        COUILog.i(TAG, "startFling: startValue=" + f + ", velocity=0");
    }
}
