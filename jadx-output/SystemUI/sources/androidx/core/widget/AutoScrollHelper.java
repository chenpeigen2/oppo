package androidx.core.widget;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import androidx.appcompat.widget.DropDownListView;
import androidx.core.view.ViewCompat;
import com.oplus.ocs.icdf.utils.a$$ExternalSyntheticBUOutline0;
import java.util.WeakHashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class AutoScrollHelper implements View.OnTouchListener {
    public static final int DEFAULT_ACTIVATION_DELAY = ViewConfiguration.getTapTimeout();
    public int mActivationDelay;
    public boolean mAlreadyDelayed;
    public boolean mAnimating;
    public Interpolator mEdgeInterpolator;
    public int mEdgeType;
    public boolean mEnabled;
    public boolean mExclusive;
    public float[] mMaximumEdges;
    public float[] mMaximumVelocity;
    public float[] mMinimumVelocity;
    public boolean mNeedsCancel;
    public boolean mNeedsReset;
    public float[] mRelativeEdges;
    public float[] mRelativeVelocity;
    public ScrollAnimationRunnable mRunnable;
    public ClampedScroller mScroller;
    public DropDownListView mTarget;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ClampedScroller {
        public long mDeltaTime;
        public int mDeltaX;
        public int mDeltaY;
        public int mEffectiveRampDown;
        public int mRampDownDuration;
        public int mRampUpDuration;
        public long mStartTime;
        public long mStopTime;
        public float mStopValue;
        public float mTargetVelocityX;
        public float mTargetVelocityY;

        public int getDeltaX() {
            return this.mDeltaX;
        }

        public int getDeltaY() {
            return this.mDeltaY;
        }

        public int getHorizontalDirection() {
            float f = this.mTargetVelocityX;
            return (int) (f / Math.abs(f));
        }

        public final float getValueAt(long j) {
            if (j < this.mStartTime) {
                return 0.0f;
            }
            long j2 = this.mStopTime;
            if (j2 < 0 || j < j2) {
                return AutoScrollHelper.constrain((j - r0) / this.mRampUpDuration, 0.0f, 1.0f) * 0.5f;
            }
            float f = this.mStopValue;
            return (AutoScrollHelper.constrain((j - j2) / this.mEffectiveRampDown, 0.0f, 1.0f) * f) + (1.0f - f);
        }

        public int getVerticalDirection() {
            float f = this.mTargetVelocityY;
            return (int) (f / Math.abs(f));
        }

        public void setRampDownDuration(int i) {
            this.mRampDownDuration = i;
        }

        public void setRampUpDuration(int i) {
            this.mRampUpDuration = i;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ScrollAnimationRunnable implements Runnable {
        public /* synthetic */ AutoScrollHelper this$0;

        @Override // java.lang.Runnable
        public final void run() {
            AutoScrollHelper autoScrollHelper = this.this$0;
            if (autoScrollHelper.mAnimating) {
                if (autoScrollHelper.mNeedsReset) {
                    autoScrollHelper.mNeedsReset = false;
                    ClampedScroller clampedScroller = autoScrollHelper.mScroller;
                    clampedScroller.getClass();
                    long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                    clampedScroller.mStartTime = jCurrentAnimationTimeMillis;
                    clampedScroller.mStopTime = -1L;
                    clampedScroller.mDeltaTime = jCurrentAnimationTimeMillis;
                    clampedScroller.mStopValue = 0.5f;
                    clampedScroller.mDeltaX = 0;
                    clampedScroller.mDeltaY = 0;
                }
                ClampedScroller clampedScroller2 = this.this$0.mScroller;
                if ((clampedScroller2.mStopTime > 0 && AnimationUtils.currentAnimationTimeMillis() > clampedScroller2.mStopTime + clampedScroller2.mEffectiveRampDown) || !this.this$0.shouldAnimate()) {
                    this.this$0.mAnimating = false;
                    return;
                }
                AutoScrollHelper autoScrollHelper2 = this.this$0;
                if (autoScrollHelper2.mNeedsCancel) {
                    autoScrollHelper2.mNeedsCancel = false;
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                    autoScrollHelper2.mTarget.onTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                }
                if (clampedScroller2.mDeltaTime == 0) {
                    a$$ExternalSyntheticBUOutline0.m("Cannot compute scroll delta before calling start()");
                    return;
                }
                long jCurrentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                float valueAt = clampedScroller2.getValueAt(jCurrentAnimationTimeMillis2);
                long j = jCurrentAnimationTimeMillis2 - clampedScroller2.mDeltaTime;
                clampedScroller2.mDeltaTime = jCurrentAnimationTimeMillis2;
                float f = j * ((valueAt * 4.0f) + ((-4.0f) * valueAt * valueAt));
                clampedScroller2.mDeltaX = (int) (clampedScroller2.mTargetVelocityX * f);
                clampedScroller2.mDeltaY = (int) (f * clampedScroller2.mTargetVelocityY);
                clampedScroller2.getDeltaX();
                ((ListViewAutoScrollHelper) this.this$0).mTarget.scrollListBy(clampedScroller2.getDeltaY());
                DropDownListView dropDownListView = this.this$0.mTarget;
                WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                dropDownListView.postOnAnimation(this);
            }
        }
    }

    public static float constrain(float f, float f2, float f3) {
        return f > f3 ? f3 : f < f2 ? f2 : f;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0041 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final float computeTargetVelocity(float r4, float r5, float r6, int r7) {
        /*
            r3 = this;
            float[] r0 = r3.mRelativeEdges
            r0 = r0[r7]
            float[] r1 = r3.mMaximumEdges
            r1 = r1[r7]
            float r0 = r0 * r5
            r2 = 0
            float r0 = constrain(r0, r2, r1)
            float r1 = r3.constrainEdgeValue(r4, r0)
            float r5 = r5 - r4
            float r4 = r3.constrainEdgeValue(r5, r0)
            float r4 = r4 - r1
            int r5 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r5 >= 0) goto L27
            android.view.animation.Interpolator r5 = r3.mEdgeInterpolator
            float r4 = -r4
            android.view.animation.AccelerateInterpolator r5 = (android.view.animation.AccelerateInterpolator) r5
            float r4 = r5.getInterpolation(r4)
            float r4 = -r4
            goto L33
        L27:
            int r5 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r5 <= 0) goto L3c
            android.view.animation.Interpolator r5 = r3.mEdgeInterpolator
            android.view.animation.AccelerateInterpolator r5 = (android.view.animation.AccelerateInterpolator) r5
            float r4 = r5.getInterpolation(r4)
        L33:
            r5 = -1082130432(0xffffffffbf800000, float:-1.0)
            r0 = 1065353216(0x3f800000, float:1.0)
            float r4 = constrain(r4, r5, r0)
            goto L3d
        L3c:
            r4 = r2
        L3d:
            int r5 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r5 != 0) goto L42
            return r2
        L42:
            float[] r0 = r3.mRelativeVelocity
            r0 = r0[r7]
            float[] r1 = r3.mMinimumVelocity
            r1 = r1[r7]
            float[] r3 = r3.mMaximumVelocity
            r3 = r3[r7]
            float r0 = r0 * r6
            if (r5 <= 0) goto L57
            float r4 = r4 * r0
            float r3 = constrain(r4, r1, r3)
            return r3
        L57:
            float r4 = -r4
            float r4 = r4 * r0
            float r3 = constrain(r4, r1, r3)
            float r3 = -r3
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.AutoScrollHelper.computeTargetVelocity(float, float, float, int):float");
    }

    public final float constrainEdgeValue(float f, float f2) {
        if (f2 != 0.0f) {
            int i = this.mEdgeType;
            if (i == 0 || i == 1) {
                if (f < f2) {
                    if (f >= 0.0f) {
                        return 1.0f - (f / f2);
                    }
                    if (this.mAnimating && i == 1) {
                        return 1.0f;
                    }
                }
            } else if (i == 2 && f < 0.0f) {
                return f / (-f2);
            }
        }
        return 0.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0089  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouch(android.view.View r6, android.view.MotionEvent r7) {
        /*
            r5 = this;
            boolean r0 = r5.mEnabled
            r1 = 0
            if (r0 != 0) goto L7
            goto L8e
        L7:
            int r0 = r7.getActionMasked()
            r2 = 1
            if (r0 == 0) goto L1b
            if (r0 == r2) goto L17
            r3 = 2
            if (r0 == r3) goto L1f
            r6 = 3
            if (r0 == r6) goto L17
            goto L85
        L17:
            r5.requestStop()
            goto L85
        L1b:
            r5.mNeedsCancel = r2
            r5.mAlreadyDelayed = r1
        L1f:
            float r0 = r7.getX()
            int r3 = r6.getWidth()
            float r3 = (float) r3
            androidx.appcompat.widget.DropDownListView r4 = r5.mTarget
            int r4 = r4.getWidth()
            float r4 = (float) r4
            float r0 = r5.computeTargetVelocity(r0, r3, r4, r1)
            float r7 = r7.getY()
            int r6 = r6.getHeight()
            float r6 = (float) r6
            androidx.appcompat.widget.DropDownListView r3 = r5.mTarget
            int r3 = r3.getHeight()
            float r3 = (float) r3
            float r6 = r5.computeTargetVelocity(r7, r6, r3, r2)
            androidx.core.widget.AutoScrollHelper$ClampedScroller r7 = r5.mScroller
            r7.mTargetVelocityX = r0
            r7.mTargetVelocityY = r6
            boolean r6 = r5.mAnimating
            if (r6 != 0) goto L85
            boolean r6 = r5.shouldAnimate()
            if (r6 == 0) goto L85
            androidx.core.widget.AutoScrollHelper$ScrollAnimationRunnable r6 = r5.mRunnable
            if (r6 != 0) goto L67
            androidx.core.widget.AutoScrollHelper$ScrollAnimationRunnable r6 = new androidx.core.widget.AutoScrollHelper$ScrollAnimationRunnable
            r6.<init>()
            r6.this$0 = r5
            java.lang.invoke.VarHandle.storeStoreFence()
            r5.mRunnable = r6
        L67:
            r5.mAnimating = r2
            r5.mNeedsReset = r2
            boolean r6 = r5.mAlreadyDelayed
            if (r6 != 0) goto L7e
            int r6 = r5.mActivationDelay
            if (r6 <= 0) goto L7e
            androidx.appcompat.widget.DropDownListView r7 = r5.mTarget
            androidx.core.widget.AutoScrollHelper$ScrollAnimationRunnable r0 = r5.mRunnable
            long r3 = (long) r6
            java.util.WeakHashMap r6 = androidx.core.view.ViewCompat.sViewPropertyAnimatorMap
            r7.postOnAnimationDelayed(r0, r3)
            goto L83
        L7e:
            androidx.core.widget.AutoScrollHelper$ScrollAnimationRunnable r6 = r5.mRunnable
            r6.run()
        L83:
            r5.mAlreadyDelayed = r2
        L85:
            boolean r6 = r5.mExclusive
            if (r6 == 0) goto L8e
            boolean r5 = r5.mAnimating
            if (r5 == 0) goto L8e
            return r2
        L8e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.AutoScrollHelper.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    public final void requestStop() {
        int i = 0;
        if (this.mNeedsReset) {
            this.mAnimating = false;
            return;
        }
        ClampedScroller clampedScroller = this.mScroller;
        clampedScroller.getClass();
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        int i2 = (int) (jCurrentAnimationTimeMillis - clampedScroller.mStartTime);
        int i3 = clampedScroller.mRampDownDuration;
        if (i2 > i3) {
            i = i3;
        } else if (i2 >= 0) {
            i = i2;
        }
        clampedScroller.mEffectiveRampDown = i;
        clampedScroller.mStopValue = clampedScroller.getValueAt(jCurrentAnimationTimeMillis);
        clampedScroller.mStopTime = jCurrentAnimationTimeMillis;
    }

    public AutoScrollHelper setActivationDelay(int i) {
        this.mActivationDelay = i;
        return this;
    }

    public AutoScrollHelper setEdgeType(int i) {
        this.mEdgeType = i;
        return this;
    }

    public AutoScrollHelper setEnabled(boolean z) {
        if (this.mEnabled && !z) {
            requestStop();
        }
        this.mEnabled = z;
        return this;
    }

    public AutoScrollHelper setExclusive(boolean z) {
        this.mExclusive = z;
        return this;
    }

    public AutoScrollHelper setRampDownDuration(int i) {
        this.mScroller.setRampDownDuration(i);
        return this;
    }

    public AutoScrollHelper setRampUpDuration(int i) {
        this.mScroller.setRampUpDuration(i);
        return this;
    }

    public final boolean shouldAnimate() {
        DropDownListView dropDownListView;
        int count;
        ClampedScroller clampedScroller = this.mScroller;
        int verticalDirection = clampedScroller.getVerticalDirection();
        clampedScroller.getHorizontalDirection();
        if (verticalDirection != 0 && (count = (dropDownListView = ((ListViewAutoScrollHelper) this).mTarget).getCount()) != 0) {
            int childCount = dropDownListView.getChildCount();
            int firstVisiblePosition = dropDownListView.getFirstVisiblePosition();
            int i = firstVisiblePosition + childCount;
            if (verticalDirection <= 0 ? !(verticalDirection >= 0 || (firstVisiblePosition <= 0 && dropDownListView.getChildAt(0).getTop() >= 0)) : !(i >= count && dropDownListView.getChildAt(childCount - 1).getBottom() <= dropDownListView.getHeight())) {
                return true;
            }
        }
        return false;
    }
}
