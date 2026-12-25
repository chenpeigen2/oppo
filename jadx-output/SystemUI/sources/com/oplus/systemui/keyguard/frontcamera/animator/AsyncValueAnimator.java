package com.oplus.systemui.keyguard.frontcamera.animator;

import android.animation.FloatEvaluator;
import android.animation.IntEvaluator;
import android.animation.TimeInterpolator;
import android.animation.TypeEvaluator;
import android.view.animation.LinearInterpolator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AsyncValueAnimator {
    public Number mDefaultValue;
    public long mDuration;
    public TypeEvaluator mEvaluator;
    public TimeInterpolator mInterpolator = new LinearInterpolator();
    public long mStartDelay;
    public Number[] mValues;

    public static AsyncValueAnimator ofFloat(float f, float f2) {
        AsyncValueAnimator asyncValueAnimator = new AsyncValueAnimator();
        asyncValueAnimator.setValues(Float.valueOf(f), Float.valueOf(f2));
        asyncValueAnimator.setEvaluator(new FloatEvaluator());
        asyncValueAnimator.setDefaultValue(Float.valueOf(0.0f));
        return asyncValueAnimator;
    }

    public static AsyncValueAnimator ofInt(int i, int i2) {
        AsyncValueAnimator asyncValueAnimator = new AsyncValueAnimator();
        asyncValueAnimator.setValues(Integer.valueOf(i), Integer.valueOf(i2));
        asyncValueAnimator.setEvaluator(new IntEvaluator());
        asyncValueAnimator.setDefaultValue(0);
        return asyncValueAnimator;
    }

    public Number getDefaultValue() {
        return this.mDefaultValue;
    }

    public long getDuration() {
        return Math.max(0L, this.mDuration);
    }

    public TypeEvaluator getEvaluator() {
        return this.mEvaluator;
    }

    public TimeInterpolator getInterpolator() {
        return this.mInterpolator;
    }

    public long getStartDelay() {
        return Math.max(0L, this.mStartDelay);
    }

    public void setDefaultValue(Number number) {
        this.mDefaultValue = number;
    }

    public AsyncValueAnimator setDuration(long j) {
        this.mDuration = j;
        return this;
    }

    public AsyncValueAnimator setEvaluator(TypeEvaluator typeEvaluator) {
        this.mEvaluator = typeEvaluator;
        return this;
    }

    public AsyncValueAnimator setInterpolator(TimeInterpolator timeInterpolator) {
        this.mInterpolator = timeInterpolator;
        return this;
    }

    public AsyncValueAnimator setStartDelay(long j) {
        this.mStartDelay = j;
        return this;
    }

    public void setValues(Number... numberArr) {
        if (numberArr == null || numberArr.length == 0) {
            return;
        }
        this.mValues = new Number[numberArr.length];
        for (int i = 0; i < numberArr.length; i++) {
            this.mValues[i] = numberArr[i];
        }
    }
}
