package com.coui.appcompat.animation;

import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import androidx.compose.foundation.shape.DpCornerSize$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.colorUtil.Cam$$ExternalSyntheticOutline0;
import androidx.dynamicanimation.animation.FloatValueHolder;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class COUISpringDragHelper {
    public final COUISpringAnimation mAnimX;
    public final COUISpringAnimation mAnimY;
    public float mBounceAttach;
    public float mBounceDrag;
    public float mCurX;
    public float mCurY;
    public float mCurveRatio;
    public boolean mDeltaSatisfy;
    public float mDeltaX;
    public float mDeltaY;
    public float mDownX;
    public float mDownY;
    public final FloatValueHolder mFloatValueHolderX;
    public final FloatValueHolder mFloatValueHolderY;
    public final float mMaxOverDistanceX;
    public final float mMaxOverDistanceY;
    public float mResponseAttach;
    public float mResponseDrag;
    public final SpringChangeObserver mSpringChangeObserver;
    public final COUISpringForce mSpringX;
    public final COUISpringForce mSpringY;
    public ArrayList mStableList;
    public float mStartX;
    public float mStartY;
    public int mStatus;
    public float mTransformDistance;
    public float mTransformVelocity;
    public VelocityTracker mVelocityTracker;
    public final Vec2 mCustomMin = new Vec2(100.0f, 100.0f);
    public final Vec2 mCustomMax = new Vec2(800.0f, 800.0f);
    public final Vec2 mMinPosition = new Vec2(100.0f, 100.0f);
    public final Vec2 mMaxPosition = new Vec2(800.0f, 800.0f);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public interface SpringChangeObserver {
        void onSizeChange(float f, float f2);

        void onStateChange(int i);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Vec2 {
        public float mX;
        public float mY;

        public Vec2(float f, float f2) {
            this.mX = f;
            this.mY = f2;
        }

        public float getX() {
            return this.mX;
        }

        public float getY() {
            return this.mY;
        }

        public void set(Vec2 vec2) {
            this.mX = vec2.getX();
            this.mY = vec2.getY();
        }

        public void setX(float f) {
            this.mX = f;
        }

        public void setY(float f) {
            this.mY = f;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("[");
            sb.append(this.mX);
            sb.append(",");
            return DpCornerSize$$ExternalSyntheticOutline0.m(this.mY, "]", sb);
        }
    }

    public COUISpringDragHelper(SpringChangeObserver springChangeObserver, ArrayList arrayList, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        FloatValueHolder floatValueHolder = new FloatValueHolder();
        this.mFloatValueHolderX = floatValueHolder;
        FloatValueHolder floatValueHolder2 = new FloatValueHolder();
        this.mFloatValueHolderY = floatValueHolder2;
        this.mTransformVelocity = 2000.0f;
        this.mTransformDistance = 8.0f;
        this.mDownX = Float.MIN_VALUE;
        this.mDownY = Float.MIN_VALUE;
        this.mStartX = Float.MIN_VALUE;
        this.mStartY = Float.MIN_VALUE;
        this.mDeltaX = Float.MIN_VALUE;
        this.mDeltaY = Float.MIN_VALUE;
        this.mDeltaSatisfy = false;
        this.mStatus = 0;
        this.mResponseDrag = f;
        this.mBounceDrag = f2;
        this.mResponseAttach = f3;
        this.mBounceAttach = f4;
        this.mCurveRatio = 0.55f;
        this.mMaxOverDistanceX = f5;
        this.mMaxOverDistanceY = f6;
        this.mTransformVelocity = Math.abs(f7);
        this.mTransformDistance = f8;
        this.mSpringChangeObserver = springChangeObserver;
        loadStableList(arrayList);
        COUISpringForce bounce = new COUISpringForce(0.0f).setResponse(this.mResponseDrag).setBounce(this.mBounceDrag);
        this.mSpringX = bounce;
        COUISpringForce bounce2 = new COUISpringForce(0.0f).setResponse(this.mResponseDrag).setBounce(this.mBounceDrag);
        this.mSpringY = bounce2;
        COUISpringAnimation spring = new COUISpringAnimation(floatValueHolder).setSpring(bounce);
        this.mAnimX = spring;
        COUISpringAnimation spring2 = new COUISpringAnimation(floatValueHolder2).setSpring(bounce2);
        this.mAnimY = spring2;
        COUISpringDragHelper$$ExternalSyntheticLambda3 cOUISpringDragHelper$$ExternalSyntheticLambda3 = new COUISpringDragHelper$$ExternalSyntheticLambda3(0);
        cOUISpringDragHelper$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        spring.addUpdateListener(cOUISpringDragHelper$$ExternalSyntheticLambda3);
        COUISpringDragHelper$$ExternalSyntheticLambda4 cOUISpringDragHelper$$ExternalSyntheticLambda4 = new COUISpringDragHelper$$ExternalSyntheticLambda4(0);
        cOUISpringDragHelper$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        spring.addEndListener(cOUISpringDragHelper$$ExternalSyntheticLambda4);
        COUISpringDragHelper$$ExternalSyntheticLambda3 cOUISpringDragHelper$$ExternalSyntheticLambda32 = new COUISpringDragHelper$$ExternalSyntheticLambda3(1);
        cOUISpringDragHelper$$ExternalSyntheticLambda32.f$0 = this;
        VarHandle.storeStoreFence();
        spring2.addUpdateListener(cOUISpringDragHelper$$ExternalSyntheticLambda32);
        COUISpringDragHelper$$ExternalSyntheticLambda4 cOUISpringDragHelper$$ExternalSyntheticLambda42 = new COUISpringDragHelper$$ExternalSyntheticLambda4(1);
        cOUISpringDragHelper$$ExternalSyntheticLambda42.f$0 = this;
        VarHandle.storeStoreFence();
        spring2.addEndListener(cOUISpringDragHelper$$ExternalSyntheticLambda42);
    }

    public final void beginDrag(float f, float f2) {
        if (this.mStartX == Float.MIN_VALUE || this.mStartY == Float.MIN_VALUE) {
            this.mStartX = 0.0f;
            this.mStartY = 0.0f;
            Log.d("COUISpringDragHelper", "beginDrag : startValue is Unset");
        }
        this.mDownX = f;
        this.mDownY = f2;
        int i = this.mStatus;
        if ((i & 4) == 0) {
            onStateChange(i | 4);
        }
        this.mDeltaSatisfy = false;
        float f3 = this.mStartX - f;
        this.mDeltaX = f3;
        this.mDeltaY = this.mStartY - f2;
        this.mAnimX.setStartValue(f3 + f);
        this.mAnimY.setStartValue(this.mDeltaY + f2);
        this.mSpringX.setResponse(this.mResponseDrag).setBounce(this.mBounceDrag);
        this.mSpringY.setResponse(this.mResponseDrag).setBounce(this.mBounceDrag);
        Log.d("COUISpringDragHelper", "beginDrag : startSize:" + this.mStartX + "," + this.mStartY + ",startValue:" + (f + this.mDeltaX) + "," + (f2 + this.mDeltaY));
    }

    public final void dragTo(float f, float f2, boolean z) {
        VelocityTracker velocityTracker;
        if (z) {
            this.mSpringX.setResponse(this.mResponseAttach).setBounce(this.mBounceAttach);
            this.mSpringY.setResponse(this.mResponseAttach).setBounce(this.mBounceAttach);
        }
        if (!this.mDeltaSatisfy) {
            this.mDeltaSatisfy = Math.abs(f - this.mDownX) >= this.mTransformDistance || Math.abs(f2 - this.mDownY) >= this.mTransformDistance;
        }
        float springApproximateOffset = f + this.mDeltaX;
        float springApproximateOffset2 = f2 + this.mDeltaY;
        Vec2 vec2 = this.mMinPosition;
        float f3 = vec2.mX;
        float f4 = this.mMaxOverDistanceX;
        Vec2 vec22 = this.mMaxPosition;
        if (springApproximateOffset < f3) {
            springApproximateOffset = vec2.mX - getSpringApproximateOffset(f3 - springApproximateOffset, f4);
        } else {
            float f5 = vec22.mX;
            if (springApproximateOffset > f5) {
                springApproximateOffset = getSpringApproximateOffset(springApproximateOffset - f5, f4) + vec22.mX;
            }
        }
        float f6 = vec2.mY;
        float f7 = this.mMaxOverDistanceY;
        if (springApproximateOffset2 < f6) {
            springApproximateOffset2 = vec2.mY - getSpringApproximateOffset(f6 - springApproximateOffset2, f7);
        } else {
            float f8 = vec22.mY;
            if (springApproximateOffset2 > f8) {
                springApproximateOffset2 = getSpringApproximateOffset(springApproximateOffset2 - f8, f7) + vec22.mY;
            }
        }
        FloatValueHolder floatValueHolder = this.mFloatValueHolderX;
        float fAbs = Math.abs(springApproximateOffset - floatValueHolder.getValue());
        FloatValueHolder floatValueHolder2 = this.mFloatValueHolderY;
        if (fAbs >= 0.01f || Math.abs(springApproximateOffset2 - floatValueHolder2.getValue()) >= 0.01f) {
            COUISpringAnimation cOUISpringAnimation = this.mAnimX;
            boolean z2 = cOUISpringAnimation.mRunning;
            COUISpringAnimation cOUISpringAnimation2 = this.mAnimY;
            if (z2 || cOUISpringAnimation2.mRunning || Math.abs(springApproximateOffset - floatValueHolder.getValue()) >= 1.0f || Math.abs(springApproximateOffset2 - floatValueHolder2.getValue()) >= 1.0f) {
                if (z && (velocityTracker = this.mVelocityTracker) != null) {
                    velocityTracker.computeCurrentVelocity(1000, 12000.0f);
                    cOUISpringAnimation.setStartVelocity(Math.max(-this.mTransformVelocity, Math.min(this.mVelocityTracker.getXVelocity(), this.mTransformVelocity)));
                    cOUISpringAnimation2.setStartVelocity(Math.max(-this.mTransformVelocity, Math.min(this.mVelocityTracker.getYVelocity(), this.mTransformVelocity)));
                }
                cOUISpringAnimation.animateToFinalPosition(springApproximateOffset);
                cOUISpringAnimation2.animateToFinalPosition(springApproximateOffset2);
                int i = this.mStatus;
                if ((i & 1) == 0) {
                    onStateChange(i | 1);
                }
                int i2 = this.mStatus;
                if ((i2 & 2) == 0) {
                    onStateChange(i2 | 2);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:241:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x013c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.coui.appcompat.animation.COUISpringDragHelper.Vec2 getAttachPosition() {
        /*
            Method dump skipped, instructions count: 833
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.animation.COUISpringDragHelper.getAttachPosition():com.coui.appcompat.animation.COUISpringDragHelper$Vec2");
    }

    public final float getSpringApproximateOffset(float f, float f2) {
        if (f == 0.0f || f2 == 0.0f) {
            return 0.0f;
        }
        float fM$1 = Cam$$ExternalSyntheticOutline0.m$1(this.mCurveRatio, f, f2, 1.0f);
        if (fM$1 == 0.0f) {
            return 0.0f;
        }
        return (1.0f - (1.0f / fM$1)) * f2;
    }

    public final void loadStableList(ArrayList arrayList) {
        this.mStableList = arrayList;
        Vec2 vec2 = this.mMaxPosition;
        Vec2 vec22 = this.mMinPosition;
        if (arrayList == null || arrayList.size() < 1) {
            vec22.set(this.mCustomMin);
            vec2.set(this.mCustomMax);
            Log.d("COUISpringDragHelper", "COUISpringDragHelper : stableList is empty");
            return;
        }
        int size = arrayList.size();
        float fMax = Float.MIN_VALUE;
        float fMin = Float.MAX_VALUE;
        int i = 0;
        float fMax2 = Float.MIN_VALUE;
        float fMin2 = Float.MAX_VALUE;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Vec2 vec23 = (Vec2) obj;
            fMin2 = Math.min(fMin2, vec23.mX);
            fMin = Math.min(fMin, vec23.mY);
            fMax = Math.max(fMax, vec23.mX);
            fMax2 = Math.max(fMax2, vec23.mY);
        }
        vec22.mX = fMin2;
        vec22.mY = fMin;
        vec2.mX = fMax;
        vec2.mY = fMax2;
        Log.d("COUISpringDragHelper", "COUISpringDragHelper : stableList:" + arrayList);
    }

    public final void onStateChange(int i) {
        int i2 = this.mStatus;
        if (i == i2) {
            return;
        }
        int i3 = 0;
        int i4 = ((i2 & 1) == 0 && (i2 & 2) == 0 && (i2 & 4) == 0) ? 1 : 0;
        if ((i & 1) == 0 && (i & 2) == 0 && (i & 4) == 0) {
            i3 = 1;
        }
        if (i4 != i3) {
            this.mSpringChangeObserver.onStateChange(i3 ^ 1);
        }
        this.mStatus = i;
    }

    public void setAttachBounce(float f) {
        this.mBounceAttach = f;
    }

    public void setAttachResponse(float f) {
        this.mResponseAttach = f;
    }

    public void setCurveRatio(float f) {
        this.mCurveRatio = f;
    }

    public void setDragBounce(float f) {
        this.mBounceDrag = f;
    }

    public void setDragResponse(float f) {
        this.mResponseDrag = f;
    }

    public void setMax(Vec2 vec2) {
        Vec2 vec22 = this.mCustomMax;
        vec22.set(vec2);
        ArrayList arrayList = this.mStableList;
        if (arrayList == null || arrayList.size() < 1) {
            this.mMinPosition.set(this.mCustomMin);
            this.mMaxPosition.set(vec22);
        }
    }

    public void setMin(Vec2 vec2) {
        Vec2 vec22 = this.mCustomMin;
        vec22.set(vec2);
        ArrayList arrayList = this.mStableList;
        if (arrayList == null || arrayList.size() < 1) {
            this.mMinPosition.set(vec22);
            this.mMaxPosition.set(this.mCustomMax);
        }
    }

    public void setStableList(ArrayList<Vec2> arrayList) {
        loadStableList(arrayList);
    }

    public void setTransformDistance(float f) {
        this.mTransformDistance = f;
    }

    public void setTransformVelocity(float f) {
        this.mTransformVelocity = f;
    }

    public final void springDrag(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        if (actionMasked == 0) {
            VelocityTracker velocityTracker = this.mVelocityTracker;
            if (velocityTracker == null) {
                this.mVelocityTracker = VelocityTracker.obtain();
            } else {
                velocityTracker.clear();
            }
            this.mVelocityTracker.addMovement(motionEvent);
            beginDrag(rawX, rawY);
            return;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                if (this.mVelocityTracker == null) {
                    this.mVelocityTracker = VelocityTracker.obtain();
                }
                this.mVelocityTracker.addMovement(motionEvent);
                if ((this.mStatus & 4) == 0) {
                    beginDrag(rawX, rawY);
                }
                dragTo(rawX, rawY, false);
                return;
            }
            if (actionMasked != 3) {
                return;
            }
        }
        Vec2 attachPosition = getAttachPosition();
        if (attachPosition != null) {
            this.mAnimX.cancelComplete();
            this.mAnimY.cancelComplete();
            dragTo(attachPosition.mX - this.mDeltaX, attachPosition.mY - this.mDeltaY, true);
        } else {
            dragTo(rawX, rawY, false);
        }
        VelocityTracker velocityTracker2 = this.mVelocityTracker;
        if (velocityTracker2 != null) {
            velocityTracker2.recycle();
            this.mVelocityTracker = null;
        }
        int i = this.mStatus;
        if ((i & 4) != 0) {
            onStateChange(i & (-5));
        }
        this.mDeltaSatisfy = false;
        this.mDownX = Float.MIN_VALUE;
        this.mDownY = Float.MIN_VALUE;
        this.mStartX = Float.MIN_VALUE;
        this.mStartY = Float.MIN_VALUE;
        this.mDeltaX = Float.MIN_VALUE;
        this.mDeltaY = Float.MIN_VALUE;
    }
}
