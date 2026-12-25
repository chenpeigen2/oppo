package com.android.systemui.accessibility;

import android.R;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.annotation.NonNull;
import android.content.Context;
import android.os.RemoteException;
import android.util.Log;
import android.view.accessibility.IRemoteMagnificationAnimationCallback;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.android.internal.annotations.VisibleForTesting;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class WindowMagnificationAnimationController implements ValueAnimator.AnimatorUpdateListener, Animator.AnimatorListener {
    public static final boolean DEBUG = Log.isLoggable("WindowMagnificationAnimationController", 3);

    @VisibleForTesting
    static final int STATE_DISABLED = 0;

    @VisibleForTesting
    static final int STATE_ENABLED = 1;
    public IRemoteMagnificationAnimationCallback mAnimationCallback;
    public final Context mContext;
    public WindowMagnificationController mController;
    public Runnable mOnAnimationEndRunnable;
    public final ValueAnimator mValueAnimator;
    public final AnimationSpec mStartSpec = new AnimationSpec();
    public final AnimationSpec mEndSpec = new AnimationSpec();
    public float mMagnificationFrameOffsetRatioX = 0.0f;
    public float mMagnificationFrameOffsetRatioY = 0.0f;
    public boolean mEndAnimationCanceled = false;
    public int mState = 0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AnimationSpec {
        public float mScale = Float.NaN;
        public float mCenterX = Float.NaN;
        public float mCenterY = Float.NaN;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && AnimationSpec.class == obj.getClass()) {
                AnimationSpec animationSpec = (AnimationSpec) obj;
                if (this.mScale == animationSpec.mScale && this.mCenterX == animationSpec.mCenterX && this.mCenterY == animationSpec.mCenterY) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            float f = this.mScale;
            int iFloatToIntBits = (f != 0.0f ? Float.floatToIntBits(f) : 0) * 31;
            float f2 = this.mCenterX;
            int iFloatToIntBits2 = (iFloatToIntBits + (f2 != 0.0f ? Float.floatToIntBits(f2) : 0)) * 31;
            float f3 = this.mCenterY;
            return iFloatToIntBits2 + (f3 != 0.0f ? Float.floatToIntBits(f3) : 0);
        }

        public final void set(float f, float f2, float f3) {
            this.mScale = f;
            this.mCenterX = f2;
            this.mCenterY = f3;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("AnimationSpec{mScale=");
            sb.append(this.mScale);
            sb.append(", mCenterX=");
            sb.append(this.mCenterX);
            sb.append(", mCenterY=");
            return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.mCenterY, '}');
        }
    }

    @VisibleForTesting
    public WindowMagnificationAnimationController(Context context, ValueAnimator valueAnimator) {
        this.mContext = context;
        this.mValueAnimator = valueAnimator;
        valueAnimator.addUpdateListener(this);
        valueAnimator.addListener(this);
    }

    private void setState(int i) {
        if (DEBUG) {
            Log.d("WindowMagnificationAnimationController", "setState from " + this.mState + " to " + i);
        }
        this.mState = i;
    }

    public final void deleteWindowMagnification(IRemoteMagnificationAnimationCallback iRemoteMagnificationAnimationCallback) {
        if (this.mController == null) {
            return;
        }
        sendAnimationCallback(false);
        if (iRemoteMagnificationAnimationCallback == null) {
            int i = this.mState;
            if (i == 3 || i == 2) {
                this.mValueAnimator.cancel();
            }
            this.mController.deleteWindowMagnification$1();
            updateState();
            return;
        }
        this.mAnimationCallback = iRemoteMagnificationAnimationCallback;
        int i2 = this.mState;
        if (i2 == 0 || i2 == 2) {
            if (i2 == 0) {
                sendAnimationCallback(true);
            }
        } else {
            this.mStartSpec.set(1.0f, Float.NaN, Float.NaN);
            this.mEndSpec.set(this.mController.getScale(), Float.NaN, Float.NaN);
            this.mValueAnimator.reverse();
            setState(2);
        }
    }

    public final void enableWindowMagnification(float f, float f2, float f3, float f4, float f5, IRemoteMagnificationAnimationCallback iRemoteMagnificationAnimationCallback) {
        if (this.mController == null) {
            return;
        }
        sendAnimationCallback(false);
        this.mMagnificationFrameOffsetRatioX = f4;
        this.mMagnificationFrameOffsetRatioY = f5;
        if (iRemoteMagnificationAnimationCallback == null) {
            int i = this.mState;
            if (i == 3 || i == 2) {
                this.mValueAnimator.cancel();
            }
            this.mController.updateWindowMagnificationInternal(f, f2, f3, this.mMagnificationFrameOffsetRatioX, this.mMagnificationFrameOffsetRatioY);
            updateState();
            return;
        }
        this.mAnimationCallback = iRemoteMagnificationAnimationCallback;
        setupEnableAnimationSpecs(f, f2, f3);
        boolean zEquals = this.mEndSpec.equals(this.mStartSpec);
        int i2 = this.mState;
        if (!zEquals) {
            if (i2 == 2) {
                this.mValueAnimator.reverse();
            } else {
                if (i2 == 3) {
                    this.mValueAnimator.cancel();
                }
                this.mValueAnimator.start();
            }
            setState(3);
            return;
        }
        if (i2 == 0) {
            this.mController.updateWindowMagnificationInternal(f, f2, f3, this.mMagnificationFrameOffsetRatioX, this.mMagnificationFrameOffsetRatioY);
        } else if (i2 == 3 || i2 == 2) {
            this.mValueAnimator.cancel();
        }
        sendAnimationCallback(true);
        updateState();
    }

    @VisibleForTesting
    public int getState() {
        return this.mState;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.mEndAnimationCanceled = true;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z) {
        if (this.mEndAnimationCanceled || this.mController == null) {
            return;
        }
        this.mOnAnimationEndRunnable.run();
        if (this.mState == 2) {
            this.mController.deleteWindowMagnification$1();
        }
        updateState();
        sendAnimationCallback(true);
        this.mValueAnimator.setDuration(this.mContext.getResources().getInteger(R.integer.config_longAnimTime));
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.mEndAnimationCanceled = false;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        if (this.mController == null) {
            return;
        }
        float animatedFraction = valueAnimator.getAnimatedFraction();
        AnimationSpec animationSpec = this.mStartSpec;
        float f = animationSpec.mScale;
        AnimationSpec animationSpec2 = this.mEndSpec;
        float fM = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(animationSpec2.mScale, f, animatedFraction, f);
        float f2 = animationSpec.mCenterX;
        float fM2 = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(animationSpec2.mCenterX, f2, animatedFraction, f2);
        float f3 = animationSpec.mCenterY;
        this.mController.updateWindowMagnificationInternal(fM, fM2, DrawerArrowDrawable$$ExternalSyntheticOutline0.m(animationSpec2.mCenterY, f3, animatedFraction, f3), this.mMagnificationFrameOffsetRatioX, this.mMagnificationFrameOffsetRatioY);
    }

    public final void sendAnimationCallback(boolean z) {
        IRemoteMagnificationAnimationCallback iRemoteMagnificationAnimationCallback = this.mAnimationCallback;
        if (iRemoteMagnificationAnimationCallback != null) {
            try {
                iRemoteMagnificationAnimationCallback.onResult(z);
                if (DEBUG) {
                    Log.d("WindowMagnificationAnimationController", "sendAnimationCallback success = " + z);
                }
            } catch (RemoteException e) {
                Log.w("WindowMagnificationAnimationController", "sendAnimationCallback failed : " + e);
            }
            this.mAnimationCallback = null;
        }
    }

    public void setOnAnimationEndRunnable(Runnable runnable) {
        this.mOnAnimationEndRunnable = runnable;
    }

    public void setWindowMagnificationController(@NonNull WindowMagnificationController windowMagnificationController) {
        this.mController = windowMagnificationController;
    }

    public final void setupEnableAnimationSpecs(float f, float f2, float f3) {
        WindowMagnificationController windowMagnificationController = this.mController;
        if (windowMagnificationController == null) {
            return;
        }
        float scale = windowMagnificationController.getScale();
        float magnificationFrameCenterX = this.mController.getMagnificationFrameCenterX();
        float magnificationFrameCenterY = this.mController.getMagnificationFrameCenterY();
        int i = this.mState;
        AnimationSpec animationSpec = this.mStartSpec;
        if (i == 0) {
            animationSpec.set(1.0f, f2, f3);
            AnimationSpec animationSpec2 = this.mEndSpec;
            if (Float.isNaN(f)) {
                f = this.mContext.getResources().getInteger(com.android.systemui.R.integer.magnification_default_scale);
            }
            animationSpec2.set(f, f2, f3);
        } else {
            animationSpec.set(scale, magnificationFrameCenterX, magnificationFrameCenterY);
            int i2 = this.mState;
            if (i2 == 3) {
                scale = this.mEndSpec.mScale;
            }
            if (i2 == 3) {
                magnificationFrameCenterX = this.mEndSpec.mCenterX;
            }
            if (i2 == 3) {
                magnificationFrameCenterY = this.mEndSpec.mCenterY;
            }
            AnimationSpec animationSpec3 = this.mEndSpec;
            if (Float.isNaN(f)) {
                f = scale;
            }
            if (Float.isNaN(f2)) {
                f2 = magnificationFrameCenterX;
            }
            if (Float.isNaN(f3)) {
                f3 = magnificationFrameCenterY;
            }
            animationSpec3.set(f, f2, f3);
        }
        if (DEBUG) {
            Log.d("WindowMagnificationAnimationController", "SetupEnableAnimationSpecs : mStartSpec = " + this.mStartSpec + ", endSpec = " + this.mEndSpec);
        }
    }

    public final void updateState() {
        if (Float.isNaN(this.mController.getScale())) {
            setState(0);
        } else {
            setState(1);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
    }
}
