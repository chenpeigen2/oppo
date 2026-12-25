package com.facebook.rebound;

import android.os.SystemClock;
import android.view.Choreographer;
import androidx.compose.material3.internal.colorUtil.Cam$$ExternalSyntheticOutline0;
import androidx.core.app.NotificationCompat$Builder$$ExternalSyntheticOutline0;
import com.facebook.rebound.Spring;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class AndroidSpringLooperFactory$ChoreographerAndroidSpringLooper extends SpringLooper {
    public Choreographer mChoreographer;
    public AnonymousClass1 mFrameCallback;
    public long mLastTime;
    public boolean mStarted;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.facebook.rebound.AndroidSpringLooperFactory$ChoreographerAndroidSpringLooper$1, reason: invalid class name */
    public final class AnonymousClass1 implements Choreographer.FrameCallback {
        public /* synthetic */ AndroidSpringLooperFactory$ChoreographerAndroidSpringLooper this$0;

        @Override // android.view.Choreographer.FrameCallback
        public final void doFrame(long j) {
            long j2;
            Iterator it;
            BaseSpringSystem baseSpringSystem;
            double d;
            BaseSpringSystem baseSpringSystem2;
            double d2;
            boolean z;
            boolean z2;
            AndroidSpringLooperFactory$ChoreographerAndroidSpringLooper androidSpringLooperFactory$ChoreographerAndroidSpringLooper = this.this$0;
            if (!androidSpringLooperFactory$ChoreographerAndroidSpringLooper.mStarted || androidSpringLooperFactory$ChoreographerAndroidSpringLooper.mSpringSystem == null) {
                return;
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            AndroidSpringLooperFactory$ChoreographerAndroidSpringLooper androidSpringLooperFactory$ChoreographerAndroidSpringLooper2 = this.this$0;
            BaseSpringSystem baseSpringSystem3 = androidSpringLooperFactory$ChoreographerAndroidSpringLooper2.mSpringSystem;
            double d3 = jUptimeMillis - androidSpringLooperFactory$ChoreographerAndroidSpringLooper2.mLastTime;
            Iterator it2 = baseSpringSystem3.mListeners.iterator();
            if (it2.hasNext()) {
                throw NotificationCompat$Builder$$ExternalSyntheticOutline0.m(it2);
            }
            Iterator it3 = ((CopyOnWriteArraySet) baseSpringSystem3.mActiveSprings).iterator();
            while (it3.hasNext()) {
                Spring spring = (Spring) it3.next();
                if (spring.systemShouldAdvance()) {
                    double d4 = d3 / 1000.0d;
                    Spring.PhysicsState physicsState = spring.mPreviousState;
                    Spring.PhysicsState physicsState2 = spring.mTempState;
                    Spring.PhysicsState physicsState3 = spring.mCurrentState;
                    boolean zIsAtRest = spring.isAtRest();
                    if (zIsAtRest && spring.mWasAtRest) {
                        j2 = jUptimeMillis;
                        it = it3;
                        baseSpringSystem2 = baseSpringSystem3;
                        d = d3;
                    } else {
                        spring.mTimeAccumulator += d4 <= 0.064d ? d4 : 0.064d;
                        SpringConfig springConfig = spring.mSpringConfig;
                        double d5 = springConfig.tension;
                        d = d3;
                        double d6 = springConfig.friction;
                        double d7 = physicsState3.position;
                        double d8 = physicsState3.velocity;
                        double d9 = physicsState2.position;
                        double d10 = d7;
                        j2 = jUptimeMillis;
                        it = it3;
                        baseSpringSystem2 = baseSpringSystem3;
                        double d11 = physicsState2.velocity;
                        double d12 = d8;
                        double d13 = d9;
                        while (true) {
                            d2 = spring.mTimeAccumulator;
                            if (d2 < 0.001d) {
                                break;
                            }
                            double d14 = d2 - 0.001d;
                            spring.mTimeAccumulator = d14;
                            if (d14 < 0.001d) {
                                physicsState.position = d10;
                                physicsState.velocity = d12;
                            }
                            double d15 = spring.mEndValue;
                            double d16 = ((d15 - d13) * d5) - (d6 * d12);
                            double d17 = d12;
                            double d18 = d10;
                            double dM = Cam$$ExternalSyntheticOutline0.m(d17, 0.001d, 0.5d, d18);
                            double dM2 = Cam$$ExternalSyntheticOutline0.m(d16, 0.001d, 0.5d, d17);
                            double d19 = ((d15 - dM) * d5) - (d6 * dM2);
                            double dM3 = Cam$$ExternalSyntheticOutline0.m(dM2, 0.001d, 0.5d, d18);
                            double dM4 = Cam$$ExternalSyntheticOutline0.m(d19, 0.001d, 0.5d, d17);
                            double d20 = ((d15 - dM3) * d5) - (d6 * dM4);
                            double d21 = (dM4 * 0.001d) + d18;
                            double d22 = (d20 * 0.001d) + d17;
                            d10 = ((((dM2 + dM4) * 2.0d) + d17 + d22) * 0.16666666666666666d * 0.001d) + d18;
                            d12 = ((((d19 + d20) * 2.0d) + d16 + (((d15 - d21) * d5) - (d6 * d22))) * 0.16666666666666666d * 0.001d) + d17;
                            d13 = d21;
                            d11 = d22;
                        }
                        double d23 = d12;
                        double d24 = d10;
                        physicsState2.position = d13;
                        physicsState2.velocity = d11;
                        physicsState3.position = d24;
                        physicsState3.velocity = d23;
                        if (d2 > 0.0d) {
                            double d25 = d2 / 0.001d;
                            double d26 = 1.0d - d25;
                            physicsState3.position = (physicsState.position * d26) + (d24 * d25);
                            physicsState3.velocity = (physicsState.velocity * d26) + (d23 * d25);
                        }
                        if (spring.isAtRest() || (spring.mOvershootClampingEnabled && spring.mSpringConfig.tension > 0.0d && ((spring.mStartValue < spring.mEndValue && spring.getCurrentValue() > spring.mEndValue) || (spring.mStartValue > spring.mEndValue && spring.getCurrentValue() < spring.mEndValue)))) {
                            if (d5 > 0.0d) {
                                double d27 = spring.mEndValue;
                                spring.mStartValue = d27;
                                physicsState3.position = d27;
                            } else {
                                double d28 = physicsState3.position;
                                spring.mEndValue = d28;
                                spring.mStartValue = d28;
                            }
                            spring.setVelocity(0.0d);
                            zIsAtRest = true;
                        }
                        if (spring.mWasAtRest) {
                            spring.mWasAtRest = false;
                            z = true;
                        } else {
                            z = false;
                        }
                        if (zIsAtRest) {
                            spring.mWasAtRest = true;
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        Iterator it4 = spring.mListeners.iterator();
                        while (it4.hasNext()) {
                            SpringListener springListener = (SpringListener) it4.next();
                            if (z) {
                                springListener.onSpringActivate(spring);
                            }
                            springListener.onSpringUpdate(spring);
                            if (z2) {
                                springListener.onSpringAtRest(spring);
                            }
                        }
                    }
                    baseSpringSystem = baseSpringSystem2;
                } else {
                    j2 = jUptimeMillis;
                    it = it3;
                    baseSpringSystem = baseSpringSystem3;
                    d = d3;
                    baseSpringSystem.mActiveSprings.remove(spring);
                }
                baseSpringSystem3 = baseSpringSystem;
                d3 = d;
                jUptimeMillis = j2;
                it3 = it;
            }
            long j3 = jUptimeMillis;
            BaseSpringSystem baseSpringSystem4 = baseSpringSystem3;
            if (baseSpringSystem4.mActiveSprings.isEmpty()) {
                baseSpringSystem4.mIdle = true;
            }
            Iterator it5 = baseSpringSystem4.mListeners.iterator();
            if (it5.hasNext()) {
                throw NotificationCompat$Builder$$ExternalSyntheticOutline0.m(it5);
            }
            if (baseSpringSystem4.mIdle) {
                AndroidSpringLooperFactory$ChoreographerAndroidSpringLooper androidSpringLooperFactory$ChoreographerAndroidSpringLooper3 = baseSpringSystem4.mSpringLooper;
                androidSpringLooperFactory$ChoreographerAndroidSpringLooper3.mStarted = false;
                androidSpringLooperFactory$ChoreographerAndroidSpringLooper3.mChoreographer.removeFrameCallback(androidSpringLooperFactory$ChoreographerAndroidSpringLooper3.mFrameCallback);
            }
            AndroidSpringLooperFactory$ChoreographerAndroidSpringLooper androidSpringLooperFactory$ChoreographerAndroidSpringLooper4 = this.this$0;
            androidSpringLooperFactory$ChoreographerAndroidSpringLooper4.mLastTime = j3;
            androidSpringLooperFactory$ChoreographerAndroidSpringLooper4.mChoreographer.postFrameCallback(androidSpringLooperFactory$ChoreographerAndroidSpringLooper4.mFrameCallback);
        }
    }
}
