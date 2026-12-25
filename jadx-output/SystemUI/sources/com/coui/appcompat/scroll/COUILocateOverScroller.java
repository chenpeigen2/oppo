package com.coui.appcompat.scroll;

import android.content.Context;
import android.util.Log;
import android.view.ViewConfiguration;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.colorUtil.Cam$$ExternalSyntheticOutline0;
import com.airbnb.lottie.animation.content.BaseStrokeContent$$ExternalSyntheticOutline0;
import defpackage.COUISpringForce$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class COUILocateOverScroller extends OverScroller implements COUIIOverScroller {
    public static final AnonymousClass1 SCROLL = new AnonymousClass1();
    public final COUlFrameRateScrollSceneHelper mFrameRateHelper;
    public Interpolator mInterpolator;
    public int mMode;
    public final COUISplineOverScroller mScrollerX;
    public final COUISplineOverScroller mScrollerY;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.scroll.COUILocateOverScroller$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class COUISplineOverScroller {
        public static final float DECELERATION_RATE = (float) (Math.log(0.78d) / Math.log(0.9d));
        public static final float[] SPLINE_POSITION = new float[101];
        public static final float[] SPLINE_TIME = new float[101];
        public float mCurrVelocity;
        public int mCurrentPosition;
        public float mDeceleration;
        public int mDuration;
        public int mFinal;
        public int mOver;
        public final float mPhysicalCoeff;
        public int mSplineDistance;
        public int mSplineDuration;
        public int mStart;
        public long mStartTime;
        public int mVelocity;
        public float mDurationRatio = 1.0f;
        public float mVelocityRatio = 1.0f;
        public float mFlingFriction = ViewConfiguration.getScrollFriction() * 2.5f;
        public int mState = 0;
        public boolean mFinished = true;

        static {
            float fM;
            float f;
            float f2;
            float f3;
            float f4;
            float f5;
            float fM2;
            float f6;
            float f7;
            float f8;
            float f9 = 0.0f;
            int i = 0;
            float f10 = 0.0f;
            while (true) {
                float f11 = 1.0f;
                if (i >= 100) {
                    SPLINE_POSITION[100] = 1.0f;
                    SPLINE_TIME[100] = 1.0f;
                    return;
                }
                float f12 = i / 100.0f;
                float f13 = 1.0f;
                while (true) {
                    fM = ChangeSize$$ExternalSyntheticOutline0.m(f13, f9, 2.0f, f9);
                    f = f11 - fM;
                    f2 = fM * 3.0f * f;
                    f3 = fM * fM * fM;
                    float f14 = (((fM * 0.35000002f) + (f * 0.175f)) * f2) + f3;
                    f4 = f11;
                    f5 = f12;
                    if (Math.abs(f14 - f12) < 1.0E-5d) {
                        break;
                    }
                    if (f14 > f5) {
                        f13 = fM;
                    } else {
                        f9 = fM;
                    }
                    f11 = f4;
                    f12 = f5;
                }
                SPLINE_POSITION[i] = (((f * 0.5f) + fM) * f2) + f3;
                float f15 = f4;
                while (true) {
                    fM2 = ChangeSize$$ExternalSyntheticOutline0.m(f15, f10, 2.0f, f10);
                    f6 = f4 - fM2;
                    f7 = fM2 * 3.0f * f6;
                    f8 = fM2 * fM2 * fM2;
                    float f16 = (((f6 * 0.5f) + fM2) * f7) + f8;
                    if (Math.abs(f16 - f5) < 1.0E-5d) {
                        break;
                    } else if (f16 > f5) {
                        f15 = fM2;
                    } else {
                        f10 = fM2;
                    }
                }
                SPLINE_TIME[i] = (((fM2 * 0.35000002f) + (f6 * 0.175f)) * f7) + f8;
                i++;
            }
        }

        public COUISplineOverScroller(Context context) {
            this.mPhysicalCoeff = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        }

        public final void adjustDuration(int i, int i2, int i3) {
            float fAbs = Math.abs((i3 - i) / (i2 - i));
            int i4 = (int) (fAbs * 100.0f);
            if (i4 >= 100 || i4 < 0) {
                return;
            }
            float f = i4 / 100.0f;
            int i5 = i4 + 1;
            float[] fArr = SPLINE_TIME;
            float f2 = fArr[i4];
            this.mDuration = (int) (this.mDuration * DrawerArrowDrawable$$ExternalSyntheticOutline0.m(fArr[i5], f2, (fAbs - f) / ((i5 / 100.0f) - f), f2));
        }

        public final boolean continueWhenFinished() {
            int i = this.mState;
            if (i == 0) {
                int i2 = this.mDuration;
                if (i2 >= this.mSplineDuration) {
                    return false;
                }
                int i3 = this.mFinal;
                this.mCurrentPosition = i3;
                this.mStart = i3;
                int i4 = (int) this.mCurrVelocity;
                this.mVelocity = i4;
                this.mDeceleration = i4 > 0 ? -2000.0f : 2000.0f;
                this.mStartTime += i2;
                onEdgeReached();
            } else {
                if (i == 1) {
                    return false;
                }
                if (i == 2) {
                    this.mStartTime += this.mDuration;
                    startSpringback(this.mFinal, this.mStart);
                }
            }
            update();
            return true;
        }

        public final void fling(int i, int i2, int i3, int i4, int i5) {
            double dM;
            this.mOver = i5;
            this.mFinished = false;
            float f = i2;
            this.mCurrVelocity = f;
            this.mVelocity = i2;
            this.mDuration = 0;
            this.mSplineDuration = 0;
            this.mStartTime = AnimationUtils.currentAnimationTimeMillis();
            this.mCurrentPosition = i;
            this.mStart = i;
            if (i > i4 || i < i3) {
                startAfterEdge(i, i3, i4, i2);
                return;
            }
            float f2 = this.mVelocityRatio;
            if (f2 != 1.0f) {
                i2 = (int) (f * f2);
                float f3 = i2;
                this.mCurrVelocity = f3;
                this.mVelocity = Math.round(f3 * f2);
            }
            this.mState = 0;
            if (i2 != 0) {
                float fAbs = Math.abs(i2) * 0.35f;
                float f4 = this.mFlingFriction;
                float f5 = this.mPhysicalCoeff;
                double dLog = Math.log(fAbs / (f4 * f5));
                float f6 = DECELERATION_RATE;
                int iRound = Math.round(((int) (Math.exp(dLog / (f6 - 1.0f)) * 1000.0d)) * this.mDurationRatio);
                this.mDuration = iRound;
                this.mSplineDuration = iRound;
                double d = f6;
                dM = COUISpringForce$$ExternalSyntheticOutline0.m(d / (d - 1.0d), Math.log((Math.abs(i2) * 0.35f) / (this.mFlingFriction * f5)), this.mFlingFriction * f5);
            } else {
                dM = 0.0d;
            }
            int iSignum = (int) (dM * Math.signum(i2));
            this.mSplineDistance = iSignum;
            int i6 = i + iSignum;
            this.mFinal = i6;
            if (i6 < i3) {
                adjustDuration(this.mStart, i6, i3);
                this.mFinal = i3;
            }
            int i7 = this.mFinal;
            if (i7 > i4) {
                adjustDuration(this.mStart, i7, i4);
                this.mFinal = i4;
            }
        }

        public final void onEdgeReached() {
            int i = this.mVelocity;
            float f = i * i;
            float fAbs = f / (Math.abs(this.mDeceleration) * 2.0f);
            float fSignum = Math.signum(this.mVelocity);
            int i2 = this.mOver;
            if (fAbs > i2) {
                this.mDeceleration = ((-fSignum) * f) / (i2 * 2.0f);
                fAbs = i2;
            }
            this.mOver = (int) fAbs;
            this.mState = 2;
            int i3 = this.mStart;
            int i4 = this.mVelocity;
            if (i4 <= 0) {
                fAbs = -fAbs;
            }
            this.mFinal = i3 + ((int) fAbs);
            this.mDuration = -((int) ((i4 * 1000.0f) / this.mDeceleration));
        }

        public void setFinalPosition(int i) {
            this.mFinal = i;
            this.mSplineDistance = i - this.mStart;
            this.mFinished = false;
        }

        public void setFriction(float f) {
            this.mFlingFriction = f;
        }

        public final boolean springback(int i, int i2, int i3) {
            this.mFinished = true;
            this.mCurrentPosition = i;
            this.mStart = i;
            this.mFinal = i;
            this.mVelocity = 0;
            this.mStartTime = AnimationUtils.currentAnimationTimeMillis();
            this.mDuration = 0;
            if (i < i2) {
                startSpringback(i, i2);
            } else if (i > i3) {
                startSpringback(i, i3);
            }
            return !this.mFinished;
        }

        public final void startAfterEdge(int i, int i2, int i3, int i4) {
            if (i > i2 && i < i3) {
                Log.e("COUILocateOverScroller", "startAfterEdge called from a valid position");
                this.mFinished = true;
                return;
            }
            boolean z = i > i3;
            int i5 = z ? i3 : i2;
            int i6 = i - i5;
            if (i6 * i4 < 0) {
                float fAbs = Math.abs(i4) * 0.35f;
                float f = this.mFlingFriction;
                float f2 = this.mPhysicalCoeff;
                double dLog = Math.log(fAbs / (f * f2));
                double d = DECELERATION_RATE;
                if (COUISpringForce$$ExternalSyntheticOutline0.m(d / (d - 1.0d), dLog, this.mFlingFriction * f2) > Math.abs(i6)) {
                    fling(i, i4, z ? i2 : i, z ? i : i3, this.mOver);
                    return;
                } else {
                    startSpringback(i, i5);
                    return;
                }
            }
            if (i4 != 0) {
                i6 = i4;
            }
            this.mDeceleration = i6 > 0 ? -2000.0f : 2000.0f;
            float f3 = i4;
            float fSqrt = (float) Math.sqrt((((((f3 * f3) / 2.0f) / Math.abs(r2)) + Math.abs(i5 - i)) * 2.0d) / Math.abs(this.mDeceleration));
            this.mStartTime -= (int) ((fSqrt - ((-i4) / r2)) * 1000.0f);
            this.mCurrentPosition = i5;
            this.mStart = i5;
            this.mVelocity = (int) ((-this.mDeceleration) * fSqrt);
            onEdgeReached();
        }

        public final void startSpringback(int i, int i2) {
            this.mFinished = false;
            this.mState = 1;
            this.mCurrentPosition = i;
            this.mStart = i;
            this.mFinal = i2;
            int i3 = i - i2;
            this.mDeceleration = i3 > 0 ? -2000.0f : 2000.0f;
            this.mVelocity = -i3;
            this.mOver = Math.abs(i3);
            this.mDuration = (int) (Math.sqrt((i3 * (-2.0f)) / this.mDeceleration) * 1000.0d);
        }

        public final boolean update() {
            float fM;
            float f;
            double dM$1;
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis() - this.mStartTime;
            int i = this.mDuration;
            if (jCurrentAnimationTimeMillis == 0) {
                return i > 0;
            }
            if (jCurrentAnimationTimeMillis > i) {
                return false;
            }
            int i2 = this.mState;
            if (i2 == 0) {
                float f2 = this.mSplineDuration;
                float f3 = jCurrentAnimationTimeMillis / f2;
                int i3 = (int) (f3 * 100.0f);
                if (i3 >= 100 || i3 < 0) {
                    fM = 1.0f;
                    f = 0.0f;
                } else {
                    float f4 = i3 / 100.0f;
                    int i4 = i3 + 1;
                    float[] fArr = SPLINE_POSITION;
                    float f5 = fArr[i3];
                    f = (fArr[i4] - f5) / ((i4 / 100.0f) - f4);
                    fM = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(f3, f4, f, f5);
                }
                float f6 = this.mSplineDistance;
                this.mCurrVelocity = BaseStrokeContent$$ExternalSyntheticOutline0.m(f, f6, f2, 1000.0f);
                dM$1 = fM * f6;
            } else if (i2 == 1) {
                float f7 = jCurrentAnimationTimeMillis / i;
                float f8 = f7 * f7;
                float fSignum = Math.signum(this.mVelocity) * this.mOver;
                this.mCurrVelocity = ((-f7) + f8) * fSignum * 6.0f;
                dM$1 = ((3.0f * f8) - ((2.0f * f7) * f8)) * fSignum;
            } else if (i2 != 2) {
                dM$1 = 0.0d;
            } else {
                float f9 = jCurrentAnimationTimeMillis / 1000.0f;
                float f10 = this.mVelocity;
                float f11 = this.mDeceleration * f9;
                this.mCurrVelocity = f11 + f10;
                dM$1 = Cam$$ExternalSyntheticOutline0.m$1(f11, f9, 2.0f, f10 * f9);
            }
            this.mCurrentPosition = this.mStart + ((int) Math.round(dM$1));
            return true;
        }
    }

    public COUILocateOverScroller(Context context) {
        super(context, null);
        this.mScrollerX = new COUISplineOverScroller(context);
        this.mScrollerY = new COUISplineOverScroller(context);
        this.mInterpolator = SCROLL;
        this.mFrameRateHelper = new COUlFrameRateScrollSceneHelper(false);
    }

    @Override // android.widget.OverScroller, com.coui.appcompat.scroll.COUIIOverScroller
    public final void abortAnimation() {
        COUISplineOverScroller cOUISplineOverScroller = this.mScrollerX;
        cOUISplineOverScroller.mCurrentPosition = cOUISplineOverScroller.mFinal;
        cOUISplineOverScroller.mFinished = true;
        COUISplineOverScroller cOUISplineOverScroller2 = this.mScrollerY;
        cOUISplineOverScroller2.mCurrentPosition = cOUISplineOverScroller2.mFinal;
        cOUISplineOverScroller2.mFinished = true;
        this.mFrameRateHelper.setFrameRate(false);
    }

    @Override // android.widget.OverScroller, com.coui.appcompat.scroll.COUIIOverScroller
    public final boolean computeScrollOffset() {
        if (isCOUIFinished()) {
            return false;
        }
        int i = this.mMode;
        if (i == 0) {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            COUISplineOverScroller cOUISplineOverScroller = this.mScrollerX;
            long j = jCurrentAnimationTimeMillis - cOUISplineOverScroller.mStartTime;
            int i2 = cOUISplineOverScroller.mDuration;
            if (j >= i2) {
                abortAnimation();
                return true;
            }
            float interpolation = this.mInterpolator.getInterpolation(j / i2);
            COUISplineOverScroller cOUISplineOverScroller2 = this.mScrollerX;
            cOUISplineOverScroller2.mCurrentPosition = Math.round((cOUISplineOverScroller2.mFinal - r3) * interpolation) + cOUISplineOverScroller2.mStart;
            COUISplineOverScroller cOUISplineOverScroller3 = this.mScrollerY;
            cOUISplineOverScroller3.mCurrentPosition = Math.round(interpolation * (cOUISplineOverScroller3.mFinal - r2)) + cOUISplineOverScroller3.mStart;
            return true;
        }
        if (i == 1) {
            COUISplineOverScroller cOUISplineOverScroller4 = this.mScrollerX;
            if (!cOUISplineOverScroller4.mFinished && !cOUISplineOverScroller4.update() && !this.mScrollerX.continueWhenFinished()) {
                COUISplineOverScroller cOUISplineOverScroller5 = this.mScrollerX;
                cOUISplineOverScroller5.mCurrentPosition = cOUISplineOverScroller5.mFinal;
                cOUISplineOverScroller5.mFinished = true;
            }
            COUISplineOverScroller cOUISplineOverScroller6 = this.mScrollerY;
            if (!cOUISplineOverScroller6.mFinished && !cOUISplineOverScroller6.update() && !this.mScrollerY.continueWhenFinished()) {
                COUISplineOverScroller cOUISplineOverScroller7 = this.mScrollerY;
                cOUISplineOverScroller7.mCurrentPosition = cOUISplineOverScroller7.mFinal;
                cOUISplineOverScroller7.mFinished = true;
            }
        }
        return true;
    }

    @Override // android.widget.OverScroller
    public final void fling(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        if (i2 > i8 || i2 < i7) {
            springBack(i, i2, i5, i6, i7, i8);
            return;
        }
        this.mMode = 1;
        this.mScrollerX.fling(i, i3, Integer.MIN_VALUE, Integer.MAX_VALUE, 0);
        this.mScrollerY.fling(i2, i4, Integer.MIN_VALUE, Integer.MAX_VALUE, 0);
        this.mFrameRateHelper.setFrameRate(true);
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public int getCOUICurrX() {
        return this.mScrollerX.mCurrentPosition;
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public int getCOUICurrY() {
        return this.mScrollerY.mCurrentPosition;
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public int getCOUIFinalX() {
        return this.mScrollerX.mFinal;
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public int getCOUIFinalY() {
        return this.mScrollerY.mFinal;
    }

    @Override // android.widget.OverScroller, com.coui.appcompat.scroll.COUIIOverScroller
    public float getCurrVelocity() {
        return (float) Math.hypot(this.mScrollerX.mCurrVelocity, this.mScrollerY.mCurrVelocity);
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public float getCurrVelocityX() {
        return this.mScrollerX.mCurrVelocity;
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public float getCurrVelocityY() {
        return this.mScrollerY.mCurrVelocity;
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public final boolean isCOUIFinished() {
        return this.mScrollerX.mFinished && this.mScrollerY.mFinished;
    }

    public final boolean isScrollingInDirection(float f, float f2) {
        COUISplineOverScroller cOUISplineOverScroller = this.mScrollerX;
        int i = cOUISplineOverScroller.mFinal - cOUISplineOverScroller.mStart;
        COUISplineOverScroller cOUISplineOverScroller2 = this.mScrollerY;
        return !isFinished() && Math.signum(f) == Math.signum((float) i) && Math.signum(f2) == Math.signum((float) (cOUISplineOverScroller2.mFinal - cOUISplineOverScroller2.mStart));
    }

    @Override // android.widget.OverScroller, com.coui.appcompat.scroll.COUIIOverScroller
    public final void notifyHorizontalEdgeReached(int i, int i2, int i3) {
        COUISplineOverScroller cOUISplineOverScroller = this.mScrollerX;
        if (cOUISplineOverScroller.mState == 0) {
            cOUISplineOverScroller.mOver = i3;
            cOUISplineOverScroller.mStartTime = AnimationUtils.currentAnimationTimeMillis();
            cOUISplineOverScroller.startAfterEdge(i, i2, i2, (int) cOUISplineOverScroller.mCurrVelocity);
        }
        springBack(i, 0, 0, 0, 0, 0);
    }

    @Override // android.widget.OverScroller, com.coui.appcompat.scroll.COUIIOverScroller
    public final void notifyVerticalEdgeReached(int i, int i2, int i3) {
        COUISplineOverScroller cOUISplineOverScroller = this.mScrollerY;
        if (cOUISplineOverScroller.mState == 0) {
            cOUISplineOverScroller.mOver = i3;
            cOUISplineOverScroller.mStartTime = AnimationUtils.currentAnimationTimeMillis();
            cOUISplineOverScroller.startAfterEdge(i, i2, i2, (int) cOUISplineOverScroller.mCurrVelocity);
        }
        springBack(0, i, 0, 0, 0, 0);
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public void setCOUIFriction(float f) {
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public void setCurrVelocityX(float f) {
        this.mScrollerX.mCurrVelocity = f;
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public void setCurrVelocityY(float f) {
        this.mScrollerY.mCurrVelocity = f;
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public void setDurationRatio(float f) {
        this.mScrollerX.mDurationRatio = f;
        this.mScrollerY.mDurationRatio = f;
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public void setFinalX(int i) {
        if (i == -1) {
            return;
        }
        this.mScrollerX.setFinalPosition(i);
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public void setFinalY(int i) {
        if (i == -1) {
            return;
        }
        this.mScrollerY.setFinalPosition(i);
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public void setFlingFriction(float f) {
        this.mScrollerX.setFriction(f);
        this.mScrollerY.setFriction(f);
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public void setInterpolator(Interpolator interpolator) {
        if (interpolator == null) {
            this.mInterpolator = SCROLL;
        } else {
            this.mInterpolator = interpolator;
        }
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public void setIsScrollView(boolean z) {
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public void setVelocityXRatio(float f) {
        this.mScrollerX.mVelocityRatio = f;
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public void setVelocityYRatio(float f) {
        this.mScrollerY.mVelocityRatio = f;
    }

    @Override // android.widget.OverScroller
    public final boolean springBack(int i, int i2, int i3, int i4, int i5, int i6) {
        boolean zSpringback = this.mScrollerX.springback(i, i3, i4);
        boolean zSpringback2 = this.mScrollerY.springback(i2, i5, i6);
        if (zSpringback || zSpringback2) {
            this.mMode = 1;
        }
        return zSpringback || zSpringback2;
    }

    @Override // android.widget.OverScroller, com.coui.appcompat.scroll.COUIIOverScroller
    public final void startScroll(int i, int i2, int i3, int i4, int i5) {
        this.mMode = 0;
        COUISplineOverScroller cOUISplineOverScroller = this.mScrollerX;
        cOUISplineOverScroller.mFinished = false;
        cOUISplineOverScroller.mCurrentPosition = i;
        cOUISplineOverScroller.mStart = i;
        cOUISplineOverScroller.mFinal = i + i3;
        cOUISplineOverScroller.mStartTime = AnimationUtils.currentAnimationTimeMillis();
        cOUISplineOverScroller.mDuration = i5;
        cOUISplineOverScroller.mDeceleration = 0.0f;
        cOUISplineOverScroller.mVelocity = 0;
        COUISplineOverScroller cOUISplineOverScroller2 = this.mScrollerY;
        cOUISplineOverScroller2.mFinished = false;
        cOUISplineOverScroller2.mCurrentPosition = i2;
        cOUISplineOverScroller2.mStart = i2;
        cOUISplineOverScroller2.mFinal = i2 + i4;
        cOUISplineOverScroller2.mStartTime = AnimationUtils.currentAnimationTimeMillis();
        cOUISplineOverScroller2.mDuration = i5;
        cOUISplineOverScroller2.mDeceleration = 0.0f;
        cOUISplineOverScroller2.mVelocity = 0;
        this.mFrameRateHelper.setFrameRate(true);
    }

    @Override // android.widget.OverScroller, com.coui.appcompat.scroll.COUIIOverScroller
    public final void fling(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        fling(i, i2, i3, i4, i5, i6, i7, i8, 0, 0);
    }

    @Override // android.widget.OverScroller
    public final void startScroll(int i, int i2, int i3, int i4) {
        startScroll(i, i2, i3, i4, 250);
    }
}
