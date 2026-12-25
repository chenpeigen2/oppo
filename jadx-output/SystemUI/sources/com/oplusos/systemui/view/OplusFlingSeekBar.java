package com.oplusos.systemui.view;

import android.R;
import android.content.Context;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.VelocityTracker;
import android.widget.SeekBar;
import com.oplus.physicsengine.engine.AnimationListener;
import com.oplus.physicsengine.engine.BaseBehavior;
import com.oplus.physicsengine.engine.FlingBehavior;
import com.oplus.physicsengine.engine.FloatValueHolder;
import com.oplus.physicsengine.engine.PhysicalAnimator;
import com.oplus.systemui.volume.VolumeSeekBar;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class OplusFlingSeekBar extends SeekBar implements AnimationListener, com.oplus.physicsengine.engine.AnimationUpdateListener {
    public AnimationUpdateListener mAnimationUpdateListener;
    public final FlingBehavior mFlingBehavior;
    public float mFlingLinearDamping;
    public final FloatValueHolder mFlingValueHolder;
    public float mFlingVelocity;
    public boolean mIsModifyFromOut;
    public boolean mIsPhysicsEnable;
    public final PhysicalAnimator mPhysicalAnimator;
    public VelocityTracker mVelocityTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface AnimationUpdateListener {
    }

    public OplusFlingSeekBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mIsPhysicsEnable = true;
        this.mIsModifyFromOut = true;
        this.mFlingVelocity = 0.0f;
        this.mFlingLinearDamping = 15.0f;
        PhysicalAnimator physicalAnimatorCreate = PhysicalAnimator.create(((SeekBar) this).mContext);
        this.mPhysicalAnimator = physicalAnimatorCreate;
        physicalAnimatorCreate.setDebugMode(Boolean.TRUE);
        this.mFlingValueHolder = new FloatValueHolder();
        FlingBehavior flingBehavior = new FlingBehavior(getSeekBarWidth(), 3);
        flingBehavior.withProperty(this.mFlingValueHolder);
        flingBehavior.setSpringProperty(5.5f, 1.1f);
        flingBehavior.mTarget = null;
        flingBehavior.verifyBodyProperty();
        this.mFlingBehavior = flingBehavior;
        flingBehavior.setLinearDamping(this.mFlingLinearDamping);
        this.mPhysicalAnimator.addBehavior(this.mFlingBehavior);
        this.mPhysicalAnimator.addAnimationListener(this.mFlingBehavior, this);
        this.mPhysicalAnimator.addAnimationUpdateListener(this.mFlingBehavior, this);
    }

    public int getSeekBarWidth() {
        return (getWidth() - ((SeekBar) this).mPaddingLeft) - ((SeekBar) this).mPaddingRight;
    }

    public void onAnimationCancel(BaseBehavior baseBehavior) {
        ((VolumeSeekBar) this.mAnimationUpdateListener).onAnimationCancel(baseBehavior);
    }

    public void onAnimationEnd(BaseBehavior baseBehavior) {
        ((VolumeSeekBar) this.mAnimationUpdateListener).onAnimationEnd(baseBehavior);
    }

    @Override // com.oplus.physicsengine.engine.AnimationListener
    public final void onAnimationStart(BaseBehavior baseBehavior) {
    }

    public void onAnimationUpdate(BaseBehavior baseBehavior) {
        ((VolumeSeekBar) this.mAnimationUpdateListener).onAnimationUpdate(baseBehavior);
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onDetachedFromWindow() {
        FlingBehavior flingBehavior;
        super.onDetachedFromWindow();
        if (!this.mIsPhysicsEnable || this.mPhysicalAnimator == null || (flingBehavior = this.mFlingBehavior) == null) {
            return;
        }
        flingBehavior.stopBehavior();
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        FlingBehavior flingBehavior;
        FlingBehavior flingBehavior2;
        super.onSizeChanged(i, i2, i3, i4);
        if (this.mIsPhysicsEnable && this.mPhysicalAnimator != null && (flingBehavior2 = this.mFlingBehavior) != null) {
            flingBehavior2.stopBehavior();
        }
        if (!this.mIsPhysicsEnable || this.mPhysicalAnimator == null || (flingBehavior = this.mFlingBehavior) == null) {
            return;
        }
        float seekBarWidth = getSeekBarWidth();
        flingBehavior.setActiveFrame(new RectF(0.0f, 0.0f, seekBarWidth, seekBarWidth));
    }

    public void setAnimationUpdateListener(AnimationUpdateListener animationUpdateListener) {
        this.mAnimationUpdateListener = animationUpdateListener;
    }

    public void setFlingLinearDamping(float f) {
        FlingBehavior flingBehavior;
        if (this.mIsPhysicsEnable) {
            this.mFlingLinearDamping = f;
            if (this.mPhysicalAnimator == null || (flingBehavior = this.mFlingBehavior) == null) {
                return;
            }
            flingBehavior.setLinearDamping(f);
        }
    }

    public void setModifyResourceFromOut(boolean z) {
        this.mIsModifyFromOut = z;
    }

    public void setPhysicsEnable(boolean z) {
        this.mIsPhysicsEnable = z;
    }

    public OplusFlingSeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.seekBarStyle);
    }

    public OplusFlingSeekBar(Context context) {
        this(context, null);
    }
}
