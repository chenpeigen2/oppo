package com.coui.appcompat.scroll;

import android.content.Context;
import android.os.SystemClock;
import android.util.Log;
import android.view.Choreographer;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import com.android.mechanics.effects.VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0;
import com.android.systemui.biometrics.ui.PromptIconState$$ExternalSyntheticOutline0;
import com.android.systemui.people.PeopleBackupFollowUpJob$$ExternalSyntheticOutline0;
import com.coui.appcompat.animation.COUISpringInterpolator;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.uiutil.UIUtil;
import defpackage.COUISpringForce$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;
import java.lang.reflect.Method;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class SpringOverScroller extends OverScroller implements COUIIOverScroller {
    public static boolean DEBUG = false;
    public static float mRefreshTime = 0.0f;
    public static float mSpringBackFriction = 12.19f;
    public final AnonymousClass1 mCallback;
    public boolean mCancelCallback;
    public int mContinuousFlingCount;
    public boolean mEnableFlingSpeedIncrease;
    public final COUlFrameRateScrollSceneHelper mFrameRateHelper;
    public Interpolator mInterpolator;
    public float mLastFlingSpeedIncreaseRate;
    public long mLastFlingTime;
    public int mMode;
    public final ReboundOverScroller mScrollerX;
    public final ReboundOverScroller mScrollerY;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.scroll.SpringOverScroller$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements Choreographer.FrameCallback {
        public /* synthetic */ SpringOverScroller this$0;

        @Override // android.view.Choreographer.FrameCallback
        public final void doFrame(long j) {
            SpringOverScroller springOverScroller = this.this$0;
            ReboundOverScroller reboundOverScroller = springOverScroller.mScrollerX;
            if (reboundOverScroller != null) {
                reboundOverScroller.mLastComputeTimeFromCallback = reboundOverScroller.mCurrentComputeTimeFromCallback;
                reboundOverScroller.mCurrentComputeTimeFromCallback = j;
                reboundOverScroller.mComputeTimeFromCallbackUpdated = true;
            }
            ReboundOverScroller reboundOverScroller2 = springOverScroller.mScrollerY;
            if (reboundOverScroller2 != null) {
                reboundOverScroller2.mLastComputeTimeFromCallback = reboundOverScroller2.mCurrentComputeTimeFromCallback;
                reboundOverScroller2.mCurrentComputeTimeFromCallback = j;
                reboundOverScroller2.mComputeTimeFromCallbackUpdated = true;
            }
            if (springOverScroller.mCancelCallback) {
                return;
            }
            Choreographer.getInstance().postFrameCallback(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class COUIViscousFluidInterpolator implements Interpolator {
        public static final float VISCOUS_FLUID_NORMALIZE;
        public static final float VISCOUS_FLUID_OFFSET;

        static {
            float fViscousFluid = 1.0f / viscousFluid(1.0f);
            VISCOUS_FLUID_NORMALIZE = fViscousFluid;
            VISCOUS_FLUID_OFFSET = 1.0f - (viscousFluid(1.0f) * fViscousFluid);
        }

        public static float viscousFluid(float f) {
            float f2 = f * 8.0f;
            return f2 < 1.0f ? f2 - (1.0f - ((float) Math.exp(-f2))) : DrawerArrowDrawable$$ExternalSyntheticOutline0.m(1.0f, (float) Math.exp(1.0f - f2), 0.63212055f, 0.36787945f);
        }

        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f) {
            float fViscousFluid = viscousFluid(f) * VISCOUS_FLUID_NORMALIZE;
            return fViscousFluid > 0.0f ? fViscousFluid + VISCOUS_FLUID_OFFSET : fViscousFluid;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class ReboundOverScroller {
        public static float sCouiFlingFrictionNormal = 0.2f;
        public static double sMidFlingBaseFriction = 2.5d;
        public static double sSlowFlingBaseFriction = 2.5d;
        public int mCOUICount;
        public boolean mCancelCallback;
        public Choreographer mChoreographer;
        public boolean mComputeTimeFromCallbackUpdated;
        public ReboundConfig mConfig;
        public long mCurrentComputeTime;
        public long mCurrentComputeTimeFromCallback;
        public int mDuration;
        public double mEndValue;
        public boolean mFinished;
        public final ReboundConfig mFlingConfig;
        public float mFlingFriction;
        public Method mGetFrameIntervalNanos;
        public boolean mIsScrollView;
        public boolean mIsSpringBack;
        public long mLastComputeTime;
        public long mLastComputeTimeFromCallback;
        public long mLastFlingUpdateTime;
        public final Rk4Data mRk4Result;
        public int mScrollFinal;
        public int mScrollStart;
        public long mScrollStartTime;
        public int mSimulateDuration;
        public int mSimulateSplineDistance;
        public int mSimulateSplineDuration;
        public int mSplineDistance;
        public int mSplineDuration;
        public double mSplineMinDelta;
        public final ReboundConfig mSpringBackConfig;
        public float mSpringBackTensionMultiple;
        public COUISpringInterpolator mSpringInterpolator;
        public long mStartTime;
        public double mStartValue;
        public boolean mTensionAdjusted;
        public boolean mWithSpring;
        public final PhysicsState mCurrentState = new PhysicsState();
        public final PhysicsState mPreviousState = new PhysicsState();
        public final PhysicsState mTempState = new PhysicsState();

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes4.dex */
        public final class PhysicsState {
            public double mPosition;
            public double mVelocity;
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class ReboundConfig {
            public double mFriction;
            public double mTension;

            public ReboundConfig(double d, double d2) {
                this.mFriction = ((float) d) == 0.0f ? 0.0f : DrawerArrowDrawable$$ExternalSyntheticOutline0.m(r4, 8.0f, 3.0f, 25.0f);
                this.mTension = ((float) d2) == 0.0f ? 0.0d : DrawerArrowDrawable$$ExternalSyntheticOutline0.m(r4, 30.0f, 3.62f, 194.0f);
            }

            public void setFriction(double d) {
                this.mFriction = ((float) d) != 0.0f ? DrawerArrowDrawable$$ExternalSyntheticOutline0.m(r3, 8.0f, 3.0f, 25.0f) : 0.0f;
            }

            public void setTension(double d) {
                this.mTension = ((float) d) == 0.0f ? 0.0d : DrawerArrowDrawable$$ExternalSyntheticOutline0.m(r3, 30.0f, 3.62f, 194.0f);
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes4.dex */
        public final class Rk4Data {
            public double mCurrentPosition;
            public double mCurrentVelocity;
            public double mTempPosition;
            public double mTempVelocity;
        }

        public ReboundOverScroller() {
            Rk4Data rk4Data = new Rk4Data();
            rk4Data.mCurrentPosition = 0.0d;
            rk4Data.mCurrentVelocity = 0.0d;
            rk4Data.mTempPosition = 0.0d;
            rk4Data.mTempVelocity = 0.0d;
            this.mRk4Result = rk4Data;
            float f = sCouiFlingFrictionNormal;
            this.mFlingFriction = f;
            this.mCOUICount = 1;
            this.mIsScrollView = false;
            this.mSpringBackTensionMultiple = 0.83f;
            ReboundConfig reboundConfig = new ReboundConfig(f, 0.0d);
            this.mFlingConfig = reboundConfig;
            this.mSpringBackConfig = new ReboundConfig(12.1899995803833d, 16.0d);
            setConfig(reboundConfig);
            this.mFinished = true;
            int animLevel = UIUtil.getAnimLevel();
            if (animLevel == 2) {
                sMidFlingBaseFriction = 3.799999952316284d;
                sSlowFlingBaseFriction = 3.4000000953674316d;
            } else if (animLevel >= 3) {
                sMidFlingBaseFriction = 4.5d;
                sSlowFlingBaseFriction = 4.0d;
                sCouiFlingFrictionNormal = 0.24f;
            }
        }

        public static void calculateWithRk4(Rk4Data rk4Data, ReboundConfig reboundConfig, double d, float f) {
            double d2 = rk4Data.mCurrentPosition;
            double d3 = rk4Data.mCurrentVelocity;
            double d4 = rk4Data.mTempPosition;
            double d5 = reboundConfig.mTension;
            double d6 = reboundConfig.mFriction;
            double d7 = (d - d4) * d5;
            double d8 = f;
            double d9 = ((d7 * d8) / 2.0d) + d3;
            double d10 = ((d - (((d3 * d8) / 2.0d) + d2)) * d5) - (d6 * d9);
            double d11 = ((d10 * d8) / 2.0d) + d3;
            double d12 = ((d - (((d9 * d8) / 2.0d) + d2)) * d5) - (d6 * d11);
            double d13 = (d11 * d8) + d2;
            double d14 = (d12 * d8) + d3;
            double d15 = ((d10 + d12) * 2.0d) + d7;
            double d16 = ((((d9 + d11) * 2.0d) + d3 + d14) * 0.16699999570846558d * d8) + d2;
            double d17 = ((d15 + (((d - d13) * d5) - (d6 * d14))) * 0.16699999570846558d * d8) + d3;
            rk4Data.mCurrentPosition = d16;
            rk4Data.mCurrentVelocity = d17;
            rk4Data.mTempPosition = d13;
            rk4Data.mTempVelocity = d14;
            if (SpringOverScroller.DEBUG) {
                Log.d("SpringOverScroller", " calculateOnceWithRebound, position : " + d16 + ", mVelocity: " + d17 + ",tempPosition:" + d13 + ",tempVelocity:" + d14 + ",tension:" + d5 + ",friction:" + d6 + ",refreshTime:" + f);
            }
        }

        private long getFrameIntervalNanos() throws NoSuchMethodException, SecurityException {
            try {
                if (this.mChoreographer == null) {
                    this.mChoreographer = Choreographer.getInstance();
                }
                if (this.mGetFrameIntervalNanos == null) {
                    Class[] clsArr = new Class[0];
                    Method declaredMethod = Class.forName("android.view.Choreographer").getDeclaredMethod("getFrameIntervalNanos", null);
                    this.mGetFrameIntervalNanos = declaredMethod;
                    declaredMethod.setAccessible(true);
                }
                return ((Long) this.mGetFrameIntervalNanos.invoke(this.mChoreographer, null)).longValue();
            } catch (Exception e) {
                if (!SpringOverScroller.DEBUG) {
                    return 0L;
                }
                PeopleBackupFollowUpJob$$ExternalSyntheticOutline0.m("getFrameIntervalNanos error", "SpringOverScroller", e);
                return 0L;
            }
        }

        private float getSplineMinVelocity() {
            return 5.0f;
        }

        public final void calculateCurStateWithInterpolator(float f) {
            double dAbs;
            float interpolation = this.mSpringInterpolator.getInterpolation(f);
            double d = (this.mSimulateSplineDistance * interpolation) + this.mStartValue;
            PhysicsState physicsState = this.mCurrentState;
            physicsState.mPosition = d;
            COUISpringInterpolator cOUISpringInterpolator = this.mSpringInterpolator;
            cOUISpringInterpolator.getClass();
            double d2 = f >= 0.0f ? f : 0.0f;
            double dExp = Math.exp((-cOUISpringInterpolator.mCutRatio) * cOUISpringInterpolator.mDampingRatio * cOUISpringInterpolator.mUnDampedAngularFreq * d2);
            double d3 = cOUISpringInterpolator.mDampingRatio;
            if (d3 < 1.0d) {
                float f2 = cOUISpringInterpolator.mCutRatio;
                double d4 = cOUISpringInterpolator.mImpulse;
                double d5 = cOUISpringInterpolator.mUnDampedAngularFreq;
                double d6 = d4 * d3 * d5;
                double d7 = cOUISpringInterpolator.mAngularFreq;
                double d8 = f2;
                dAbs = Math.abs(((Math.cos(cOUISpringInterpolator.mCutRatio * cOUISpringInterpolator.mAngularFreq * d2) * ((d4 * d7) - (d3 * d5)) * d8) + (Math.sin(d8 * d7 * d2) * (d6 + d7) * (-f2))) * dExp);
            } else if (Double.compare(1.0d, d3) == 0) {
                double d9 = cOUISpringInterpolator.mCutRatio;
                double d10 = cOUISpringInterpolator.mImpulse;
                double d11 = cOUISpringInterpolator.mUnDampedAngularFreq;
                dAbs = Math.abs(COUISpringForce$$ExternalSyntheticOutline0.m((-r4) * d11, d2, ((d10 - d11) - (((d10 * d9) * d11) * d2)) * d9));
            } else {
                double d12 = cOUISpringInterpolator.mUnDampedAngularFreq;
                double d13 = cOUISpringInterpolator.mDampingRatio;
                double dSqrt = Math.sqrt((d13 * d13) - 1.0d) * d12;
                double d14 = cOUISpringInterpolator.mCutRatio;
                double d15 = cOUISpringInterpolator.mInitialVel;
                double d16 = cOUISpringInterpolator.mDampingRatio;
                double d17 = d15 * d16;
                double d18 = cOUISpringInterpolator.mUnDampedAngularFreq;
                double d19 = (((d17 * d18) + (dSqrt * dSqrt)) - (((d16 * d16) * d18) * d18)) * d14;
                if (cOUISpringInterpolator.mIsFling) {
                    double d20 = d14 * d16;
                    dAbs = Math.abs(((Math.cosh(cOUISpringInterpolator.mCutRatio * cOUISpringInterpolator.mDampingRatio * d2) * (((d16 * d18) - d15) - (d18 * dSqrt)) * d20) + (Math.sinh(d20 * d2) * d19)) * (dExp / dSqrt));
                } else {
                    double d21 = (-r4) * d15 * dSqrt;
                    double d22 = f;
                    dAbs = Math.abs(((Math.cosh(cOUISpringInterpolator.mCutRatio * dSqrt * d22) * d21) + (Math.sinh(d14 * dSqrt * d22) * d19)) * (dExp / dSqrt));
                }
            }
            physicsState.mVelocity = ((((float) dAbs) * this.mSimulateSplineDistance) / this.mSimulateSplineDuration) * 1000.0f;
            if (SpringOverScroller.DEBUG) {
                StringBuilder sbM = MonoSpline$$ExternalSyntheticOutline0.m(" calculateCurStateWithInterpolator fraction:", f, ", ratio: ", interpolation, ", position : ");
                sbM.append(physicsState.mPosition);
                sbM.append(", mVelocity: ");
                sbM.append(physicsState.mVelocity);
                Log.d("SpringOverScroller", sbM.toString());
            }
            this.mCOUICount++;
        }

        /* JADX WARN: Removed duplicated region for block: B:45:0x0120  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final int[] calculateFinalPosition(double r25, boolean r27) {
            /*
                Method dump skipped, instructions count: 329
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.scroll.SpringOverScroller.ReboundOverScroller.calculateFinalPosition(double, boolean):int[]");
        }

        public final void calculateOnceWithRebound() {
            boolean z = this.mIsSpringBack;
            PhysicsState physicsState = this.mCurrentState;
            if (!z && this.mCOUICount == 1) {
                if (Math.abs(physicsState.mVelocity) > 4000.0d && Math.abs(physicsState.mVelocity) < 10000.0d) {
                    this.mConfig.mFriction = sMidFlingBaseFriction;
                } else if (Math.abs(physicsState.mVelocity) <= 4000.0d) {
                    this.mConfig.mFriction = sSlowFlingBaseFriction;
                }
            }
            double d = physicsState.mPosition;
            Rk4Data rk4Data = this.mRk4Result;
            rk4Data.mCurrentPosition = d;
            rk4Data.mCurrentVelocity = physicsState.mVelocity;
            PhysicsState physicsState2 = this.mTempState;
            rk4Data.mTempPosition = physicsState2.mPosition;
            calculateWithRk4(rk4Data, this.mConfig, this.mEndValue, SpringOverScroller.mRefreshTime);
            this.mCOUICount++;
            physicsState.mPosition = rk4Data.mCurrentPosition;
            physicsState.mVelocity = rk4Data.mCurrentVelocity;
            physicsState2.mPosition = rk4Data.mTempPosition;
            physicsState2.mVelocity = rk4Data.mTempVelocity;
        }

        public final void calculateRefreshTime() {
            this.mCurrentComputeTime = SystemClock.elapsedRealtime();
            if (this.mComputeTimeFromCallbackUpdated) {
                this.mComputeTimeFromCallbackUpdated = false;
                if (SpringOverScroller.DEBUG) {
                    Log.d("SpringOverScroller", "update if: " + ((this.mCurrentComputeTimeFromCallback - this.mLastComputeTimeFromCallback) / 1.0E9f));
                }
                SpringOverScroller.mRefreshTime = Math.max(0.008f, (this.mCurrentComputeTimeFromCallback - this.mLastComputeTimeFromCallback) / 1.0E9f);
            } else {
                if (SpringOverScroller.DEBUG) {
                    Log.d("SpringOverScroller", "update else: " + ((this.mCurrentComputeTime - this.mLastComputeTime) / 1000.0f));
                }
                SpringOverScroller.mRefreshTime = Math.max(0.008f, (this.mCurrentComputeTime - this.mLastComputeTime) / 1000.0f);
            }
            if (SpringOverScroller.mRefreshTime > 0.025f) {
                if (SpringOverScroller.DEBUG) {
                    ChildHelper$$ExternalSyntheticOutline0.m(SpringOverScroller.mRefreshTime, "SpringOverScroller", new StringBuilder("update: error mRefreshTime = "));
                }
                SpringOverScroller.mRefreshTime = 0.008f;
            }
            if (SpringOverScroller.DEBUG) {
                Log.d("SpringOverScroller", "update: mRefreshTime = " + SpringOverScroller.mRefreshTime + " mLastComputeTime = " + this.mLastComputeTime);
            }
            this.mLastComputeTime = this.mCurrentComputeTime;
        }

        public void fling(int i, int i2) {
            int i3;
            if (SpringOverScroller.DEBUG) {
                StringBuilder sb = new StringBuilder();
                sb.append(this);
                sb.append(" fling start ");
                sb.append(i);
                sb.append(" min -2147483648 max 2147483647 velocity ");
                sb.append(i2);
                ExifInterface$$ExternalSyntheticOutline1.m(sb, " over 0", "SpringOverScroller");
            }
            this.mSplineMinDelta = dAbs <= 5000.0d ? 0.2d : dAbs <= 8000.0d ? 0.3d : 0.35d;
            this.mFinished = false;
            initFling(i, i2);
            this.mSplineDuration = 0;
            this.mDuration = 0;
            this.mSimulateSplineDuration = 0;
            this.mSimulateDuration = 0;
            COUISpringInterpolator cOUISpringInterpolator = new COUISpringInterpolator(40.0d, 1.15d, i2, 1.0f, 15000.0f);
            cOUISpringInterpolator.mIsFling = true;
            this.mSpringInterpolator = cOUISpringInterpolator;
            initFling(i, i2);
            float fAbs = Math.abs(i2);
            float f = 0.8f;
            float f2 = fAbs > 2000.0f ? fAbs <= 6000.0f ? 1.3f - (((fAbs - 2000.0f) / 4000.0f) * 0.49999994f) : fAbs <= 10000.0f ? 0.8f : fAbs <= 20000.0f ? 0.8f - (((fAbs - 10000.0f) / 10000.0f) * 0.3f) : 0.5f : 1.3f;
            float fAbs2 = Math.abs(i2);
            if (fAbs2 <= 2000.0f) {
                f = 1.0f;
            } else if (fAbs2 <= 6000.0f) {
                f = 1.0f - (((fAbs2 - 2000.0f) / 4000.0f) * 0.19999999f);
            } else if (fAbs2 > 10000.0f) {
                f = fAbs2 <= 20000.0f ? 0.8f - (((fAbs2 - 10000.0f) / 10000.0f) * 0.4f) : 0.4f;
            }
            double d = i2 >= 0 ? 2.147483647E9d : -2.147483648E9d;
            int[] iArrCalculateFinalPosition = calculateFinalPosition(d, false);
            int i4 = iArrCalculateFinalPosition[0] - i;
            int i5 = iArrCalculateFinalPosition[1];
            int i6 = this.mSimulateDuration;
            if (i6 == 0) {
                i6 = i5;
            }
            this.mSimulateDuration = i6;
            this.mSimulateSplineDistance = (int) (i4 * f);
            this.mSimulateSplineDuration = (int) (i5 * f2);
            int[] iArrCalculateFinalPosition2 = calculateFinalPosition(d, true);
            int i7 = iArrCalculateFinalPosition2[0];
            this.mSplineDistance = i7 - i;
            int i8 = iArrCalculateFinalPosition2[1];
            this.mSplineDuration = i8;
            int i9 = this.mDuration;
            if (i9 == 0) {
                i9 = i8;
            }
            this.mDuration = i9;
            this.mWithSpring = i8 == i9;
            if (SpringOverScroller.DEBUG) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(this);
                sb2.append(" fling mStartTime ");
                i3 = i7;
                sb2.append(this.mStartTime);
                sb2.append(" mStart ");
                sb2.append(this.mStartValue);
                sb2.append(" edge ");
                sb2.append(d);
                sb2.append(" distanceScale ");
                VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sb2, f, " durationScale ", f2, " mWithSpring ");
                PromptIconState$$ExternalSyntheticOutline0.m(i4, " [ Distance_old ", " Distance_new ", sb2, this.mWithSpring);
                RectList$$ExternalSyntheticOutline0.m(this.mSplineDistance, i5, " ] [ SplineDuration_old ", " Duration_old ", sb2);
                sb2.append(this.mSimulateDuration);
                sb2.append(" SplineDuration_new ");
                sb2.append(this.mSplineDuration);
                sb2.append(" mSimulateSplineDistance ");
                sb2.append(this.mSimulateSplineDistance);
                sb2.append(" Duration_new ");
                sb2.append(this.mDuration);
                sb2.append(" ]");
                Log.d("SpringOverScroller", sb2.toString());
            } else {
                i3 = i7;
            }
            if (this.mWithSpring) {
                this.mEndValue = Math.max(Math.min(i3, Integer.MAX_VALUE), Integer.MIN_VALUE);
                return;
            }
            this.mSplineDistance = i4;
            this.mSplineDuration = i5;
            this.mDuration = this.mSimulateDuration;
            this.mEndValue = Math.max(Math.min(r5, Integer.MAX_VALUE), Integer.MIN_VALUE);
        }

        public double getCurrentValue() {
            return this.mCurrentState.mPosition;
        }

        public double getDisplacementFromRestThreshold() {
            return 0.05d;
        }

        public double getEndValue() {
            return this.mEndValue;
        }

        public double getRestSpeedThreshold() {
            return 20.0d;
        }

        public int getSimulateSplineDistance() {
            return this.mSimulateSplineDistance;
        }

        public double getVelocity() {
            return this.mCurrentState.mVelocity;
        }

        public final void initFling(int i, int i2) {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.mStartTime = jCurrentAnimationTimeMillis;
            this.mLastFlingUpdateTime = jCurrentAnimationTimeMillis;
            this.mCOUICount = 1;
            double d = this.mFlingFriction;
            ReboundConfig reboundConfig = this.mFlingConfig;
            reboundConfig.setFriction(d);
            reboundConfig.setTension(0.0d);
            setConfig(reboundConfig);
            double d2 = i;
            this.mStartValue = d2;
            if (!this.mIsScrollView) {
                this.mPreviousState.mPosition = 0.0d;
                this.mTempState.mPosition = 0.0d;
            }
            this.mCurrentState.mPosition = d2;
            setAtRest();
            setVelocity(i2);
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.mLastComputeTime = jElapsedRealtime;
            this.mCurrentComputeTime = jElapsedRealtime;
        }

        public final boolean isAtRest() {
            PhysicsState physicsState = this.mCurrentState;
            if (Math.abs(physicsState.mVelocity) <= getRestSpeedThreshold()) {
                return Math.abs(this.mEndValue - physicsState.mPosition) <= getDisplacementFromRestThreshold() || this.mConfig.mTension == 0.0d;
            }
            return false;
        }

        public final boolean lostVelocity() {
            if (Math.abs(this.mCurrentState.mVelocity) >= getSplineMinVelocity()) {
                return false;
            }
            if (!SpringOverScroller.DEBUG) {
                return true;
            }
            Log.d("SpringOverScroller", this + " lostVelocity");
            return true;
        }

        public final void setAtRest() {
            PhysicsState physicsState = this.mCurrentState;
            double d = physicsState.mPosition;
            this.mEndValue = d;
            this.mTempState.mPosition = d;
            physicsState.mVelocity = 0.0d;
            this.mIsSpringBack = false;
            this.mCancelCallback = true;
        }

        public void setConfig(ReboundConfig reboundConfig) {
            if (reboundConfig != null) {
                this.mConfig = reboundConfig;
            } else {
                Path$$ExternalSyntheticBUOutline0.m("springConfig is required");
            }
        }

        public void setEndValue(double d) {
            if (this.mEndValue == d) {
                return;
            }
            this.mStartValue = getCurrentValue();
            this.mEndValue = d;
            this.mFinished = false;
        }

        public void setVelocity(double d) {
            PhysicsState physicsState = this.mCurrentState;
            if (Math.abs(d - physicsState.mVelocity) < 1.0000000116860974E-7d) {
                return;
            }
            physicsState.mVelocity = d;
        }

        public final boolean springBack(int i, int i2, int i3, boolean z) {
            double d = i;
            this.mStartValue = d;
            if (!this.mIsScrollView) {
                this.mPreviousState.mPosition = 0.0d;
                this.mTempState.mPosition = 0.0d;
            }
            this.mCurrentState.mPosition = d;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.mLastComputeTime = jElapsedRealtime;
            this.mCurrentComputeTime = jElapsedRealtime;
            if (i <= i3 && i >= i2 && !z) {
                setConfig(new ReboundConfig(this.mFlingFriction, 0.0d));
                return false;
            }
            if (i > i3) {
                setEndValue(i3);
            } else if (i < i2) {
                setEndValue(i2);
            } else if (z) {
                setEndValue(d);
            }
            this.mIsSpringBack = true;
            double d2 = SpringOverScroller.mSpringBackFriction;
            ReboundConfig reboundConfig = this.mSpringBackConfig;
            reboundConfig.setFriction(d2);
            reboundConfig.setTension(this.mSpringBackTensionMultiple * 16.0f);
            setConfig(reboundConfig);
            return true;
        }

        /* JADX WARN: Removed duplicated region for block: B:75:0x0192  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean update() {
            /*
                Method dump skipped, instructions count: 510
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.scroll.SpringOverScroller.ReboundOverScroller.update():boolean");
        }

        public final void updateScroll(float f) {
            int i = this.mScrollStart;
            this.mCurrentState.mPosition = Math.round(f * (this.mScrollFinal - i)) + i;
        }
    }

    static {
        DEBUG = COUILog.LOG_DEBUG || Log.isLoggable("SpringOverScroller", 3);
    }

    public SpringOverScroller(Context context) {
        super(context, null);
        this.mMode = 2;
        this.mEnableFlingSpeedIncrease = true;
        this.mLastFlingSpeedIncreaseRate = 1.0f;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mCallback = anonymousClass1;
        this.mScrollerX = new ReboundOverScroller();
        this.mScrollerY = new ReboundOverScroller();
        this.mInterpolator = new COUIViscousFluidInterpolator();
        setRefreshRateUnConvert(0.016f);
        this.mFrameRateHelper = new COUlFrameRateScrollSceneHelper(false);
    }

    private void setRefreshRateUnConvert(float f) {
        mRefreshTime = f;
    }

    private static synchronized void setStaticSpringBackFriction(float f) {
        mSpringBackFriction = f;
    }

    @Override // android.widget.OverScroller, com.coui.appcompat.scroll.COUIIOverScroller
    public final void abortAnimation() {
        if (DEBUG) {
            Log.d("SpringOverScroller", "abortAnimation", new Throwable());
        }
        this.mMode = 2;
        this.mScrollerX.setAtRest();
        this.mScrollerY.setAtRest();
        this.mCancelCallback = true;
        this.mFrameRateHelper.setFrameRate(false);
    }

    @Override // android.widget.OverScroller, com.coui.appcompat.scroll.COUIIOverScroller
    public final boolean computeScrollOffset() {
        if (isCOUIFinished()) {
            this.mCancelCallback = this.mScrollerX.mCancelCallback && this.mScrollerY.mCancelCallback;
            return false;
        }
        int i = this.mMode;
        if (i != 0) {
            if (i == 1 && !this.mScrollerX.update() && !this.mScrollerY.update()) {
                abortAnimation();
            }
            return true;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        ReboundOverScroller reboundOverScroller = this.mScrollerX;
        long j = jCurrentAnimationTimeMillis - reboundOverScroller.mScrollStartTime;
        int i2 = reboundOverScroller.mDuration;
        if (j < i2) {
            float interpolation = this.mInterpolator.getInterpolation(j / i2);
            this.mScrollerX.updateScroll(interpolation);
            this.mScrollerY.updateScroll(interpolation);
            return true;
        }
        reboundOverScroller.updateScroll(1.0f);
        this.mScrollerY.updateScroll(1.0f);
        abortAnimation();
        return true;
    }

    public final void fling(int i, int i2, int i3, int i4) {
        if (DEBUG) {
            Log.d("SpringOverScroller", Fragment$5$$ExternalSyntheticOutline0.m(FloatList$$ExternalSyntheticOutline0.m("fling startX = ", i, i2, " startY = ", " velocityX = "), i3, i4, " velocityY = "), new Throwable());
        }
        this.mMode = 1;
        this.mScrollerX.fling(i, increaseVelocityIfNeed(i3));
        this.mScrollerY.fling(i2, increaseVelocityIfNeed(i4));
        this.mFrameRateHelper.setFrameRate(true);
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public final int getCOUICurrX() {
        return (int) Math.round(this.mScrollerX.getCurrentValue());
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public final int getCOUICurrY() {
        return (int) Math.round(this.mScrollerY.getCurrentValue());
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public final int getCOUIFinalX() {
        return (int) this.mScrollerX.getEndValue();
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public final int getCOUIFinalY() {
        return (int) this.mScrollerY.getEndValue();
    }

    @Override // android.widget.OverScroller, com.coui.appcompat.scroll.COUIIOverScroller
    public float getCurrVelocity() {
        double velocity = this.mScrollerX.getVelocity();
        double velocity2 = this.mScrollerY.getVelocity();
        return (int) Math.sqrt((velocity2 * velocity2) + (velocity * velocity));
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public float getCurrVelocityX() {
        return (float) this.mScrollerX.getVelocity();
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public float getCurrVelocityY() {
        return (float) this.mScrollerY.getVelocity();
    }

    public final int increaseVelocityIfNeed(int i) {
        if (this.mEnableFlingSpeedIncrease) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            int i2 = this.mContinuousFlingCount;
            if (i2 > 0) {
                if (jCurrentTimeMillis - this.mLastFlingTime > 500 || i < 8000) {
                    this.mLastFlingTime = 0L;
                    this.mContinuousFlingCount = 0;
                    this.mLastFlingSpeedIncreaseRate = 1.0f;
                    return i;
                }
                this.mLastFlingTime = jCurrentTimeMillis;
                int i3 = i2 + 1;
                this.mContinuousFlingCount = i3;
                if (i3 > 4) {
                    float f = this.mLastFlingSpeedIncreaseRate * 1.4f;
                    this.mLastFlingSpeedIncreaseRate = f;
                    return Math.max(-70000, Math.min((int) (i * f), 70000));
                }
            } else if (i2 == 0) {
                this.mContinuousFlingCount = i2 + 1;
                this.mLastFlingTime = jCurrentTimeMillis;
            }
        }
        return i;
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public final boolean isCOUIFinished() {
        boolean zIsAtRest = this.mScrollerX.isAtRest();
        boolean zIsAtRest2 = this.mScrollerY.isAtRest();
        if (DEBUG) {
            StringBuilder sb = new StringBuilder("scrollX is rest: ");
            sb.append(this.mScrollerX.isAtRest());
            sb.append("  scrollY is rest: ");
            sb.append(this.mScrollerY.isAtRest());
            sb.append("  mMode = ");
            Fragment$5$$ExternalSyntheticOutline0.m(this.mMode, "SpringOverScroller", sb);
        }
        return zIsAtRest && zIsAtRest2 && this.mMode != 0;
    }

    public final boolean isScrollingInDirection(float f, float f2) {
        ReboundOverScroller reboundOverScroller = this.mScrollerX;
        int i = (int) (reboundOverScroller.mEndValue - reboundOverScroller.mStartValue);
        ReboundOverScroller reboundOverScroller2 = this.mScrollerY;
        return !isFinished() && Math.signum(f) == Math.signum((float) i) && Math.signum(f2) == Math.signum((float) ((int) (reboundOverScroller2.mEndValue - reboundOverScroller2.mStartValue)));
    }

    @Override // android.widget.OverScroller, com.coui.appcompat.scroll.COUIIOverScroller
    public final void notifyHorizontalEdgeReached(int i, int i2, int i3) {
        ReboundOverScroller reboundOverScroller = this.mScrollerX;
        ReboundOverScroller.PhysicsState physicsState = reboundOverScroller.mCurrentState;
        physicsState.mPosition = i;
        ReboundOverScroller.PhysicsState physicsState2 = reboundOverScroller.mPreviousState;
        physicsState2.mPosition = 0.0d;
        physicsState2.mVelocity = 0.0d;
        ReboundOverScroller.PhysicsState physicsState3 = reboundOverScroller.mTempState;
        physicsState3.mPosition = i2;
        physicsState3.mVelocity = physicsState.mVelocity;
        springBack(i, 0, 0, i2, 0, 0);
    }

    @Override // android.widget.OverScroller, com.coui.appcompat.scroll.COUIIOverScroller
    public final void notifyVerticalEdgeReached(int i, int i2, int i3) {
        ReboundOverScroller reboundOverScroller = this.mScrollerY;
        ReboundOverScroller.PhysicsState physicsState = reboundOverScroller.mCurrentState;
        physicsState.mPosition = i;
        ReboundOverScroller.PhysicsState physicsState2 = reboundOverScroller.mPreviousState;
        physicsState2.mPosition = 0.0d;
        physicsState2.mVelocity = 0.0d;
        ReboundOverScroller.PhysicsState physicsState3 = reboundOverScroller.mTempState;
        physicsState3.mPosition = i2;
        physicsState3.mVelocity = physicsState.mVelocity;
        springBack(0, i, 0, 0, 0, i2);
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public void setCOUIFriction(float f) {
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public void setCurrVelocityX(float f) {
        this.mScrollerX.mCurrentState.mVelocity = f;
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public void setCurrVelocityY(float f) {
        this.mScrollerY.mCurrentState.mVelocity = f;
    }

    public void setDebug(boolean z) {
        DEBUG = z;
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public void setDurationRatio(float f) {
    }

    public void setEnableFlingSpeedIncrease(boolean z) {
        if (this.mEnableFlingSpeedIncrease == z) {
            return;
        }
        this.mEnableFlingSpeedIncrease = z;
        this.mLastFlingTime = 0L;
        this.mContinuousFlingCount = 0;
        this.mLastFlingSpeedIncreaseRate = 1.0f;
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public void setFinalX(int i) {
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public void setFinalY(int i) {
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public void setFlingFriction(float f) {
        this.mScrollerX.mFlingFriction = f;
        this.mScrollerY.mFlingFriction = f;
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public void setInterpolator(Interpolator interpolator) {
        if (interpolator == null) {
            this.mInterpolator = new COUIViscousFluidInterpolator();
        } else {
            this.mInterpolator = interpolator;
        }
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public void setIsScrollView(boolean z) {
        this.mScrollerX.mIsScrollView = z;
        this.mScrollerY.mIsScrollView = z;
    }

    public void setRefreshRate(float f) {
        mRefreshTime = Math.round(10000.0f / f) / 10000.0f;
    }

    public void setSpringBackFriction(float f) {
        setStaticSpringBackFriction(f);
    }

    public void setSpringBackTensionMultiple(float f) {
        this.mScrollerX.mSpringBackTensionMultiple = f;
        this.mScrollerY.mSpringBackTensionMultiple = f;
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public void setVelocityXRatio(float f) {
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public void setVelocityYRatio(float f) {
    }

    @Override // android.widget.OverScroller
    public final boolean springBack(int i, int i2, int i3, int i4, int i5, int i6) {
        if (DEBUG) {
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("springBack startX = ", i, i2, " startY = ", " minX = ");
            RectList$$ExternalSyntheticOutline0.m(i3, i5, " minY = ", " maxY = ", sbM);
            sbM.append(i6);
            Log.d("SpringOverScroller", sbM.toString(), new Throwable());
        }
        boolean zSpringBack = this.mScrollerX.springBack(i, i3, i4, false);
        boolean zSpringBack2 = this.mScrollerY.springBack(i2, i5, i6, false);
        if (zSpringBack || zSpringBack2) {
            this.mMode = 1;
        }
        return zSpringBack || zSpringBack2;
    }

    @Override // android.widget.OverScroller, com.coui.appcompat.scroll.COUIIOverScroller
    public final void startScroll(int i, int i2, int i3, int i4, int i5) {
        if (DEBUG) {
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("startScroll startX = ", i, i2, " startY = ", " dx = ");
            RectList$$ExternalSyntheticOutline0.m(i3, i4, " dy = ", " duration = ", sbM);
            sbM.append(i5);
            Log.d("SpringOverScroller", sbM.toString(), new Throwable());
        }
        this.mMode = 0;
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        ReboundOverScroller reboundOverScroller = this.mScrollerX;
        reboundOverScroller.mScrollStart = i;
        int i6 = i + i3;
        reboundOverScroller.mScrollFinal = i6;
        reboundOverScroller.mEndValue = i6;
        reboundOverScroller.mDuration = i5;
        reboundOverScroller.mScrollStartTime = jCurrentAnimationTimeMillis;
        reboundOverScroller.setConfig(reboundOverScroller.mFlingConfig);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        reboundOverScroller.mLastComputeTime = jElapsedRealtime;
        reboundOverScroller.mCurrentComputeTime = jElapsedRealtime;
        ReboundOverScroller reboundOverScroller2 = this.mScrollerY;
        reboundOverScroller2.mScrollStart = i2;
        int i7 = i2 + i4;
        reboundOverScroller2.mScrollFinal = i7;
        reboundOverScroller2.mEndValue = i7;
        reboundOverScroller2.mDuration = i5;
        reboundOverScroller2.mScrollStartTime = jCurrentAnimationTimeMillis;
        reboundOverScroller2.setConfig(reboundOverScroller2.mFlingConfig);
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        reboundOverScroller2.mLastComputeTime = jElapsedRealtime2;
        reboundOverScroller2.mCurrentComputeTime = jElapsedRealtime2;
        this.mFrameRateHelper.setFrameRate(true);
    }

    public final void triggerCallback() {
        if (DEBUG) {
            Log.d("SpringOverScroller", "removeChoreographerCallback: remove Callback");
        }
        Choreographer.getInstance().removeFrameCallback(this.mCallback);
        if (DEBUG) {
            Log.d("SpringOverScroller", "postChoreographerCallback: post Callback");
        }
        Choreographer.getInstance().postFrameCallback(this.mCallback);
        this.mCancelCallback = false;
        this.mScrollerX.mCancelCallback = false;
        this.mScrollerY.mCancelCallback = false;
    }

    @Override // android.widget.OverScroller
    public final void fling(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        fling(i, i2, i3, i4);
    }

    @Override // android.widget.OverScroller, com.coui.appcompat.scroll.COUIIOverScroller
    public final void fling(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        fling(i, i2, i3, i4);
    }

    @Override // android.widget.OverScroller
    public final void startScroll(int i, int i2, int i3, int i4) {
        startScroll(i, i2, i3, i4, 250);
    }
}
