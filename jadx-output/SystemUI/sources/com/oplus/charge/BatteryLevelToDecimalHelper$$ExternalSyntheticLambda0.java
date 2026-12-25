package com.oplus.charge;

import android.animation.ValueAnimator;
import com.oplus.charge.BatteryLevelToDecimalHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BatteryLevelToDecimalHelper$$ExternalSyntheticLambda0 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ BatteryLevelToDecimalHelper f$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        BatteryLevelToDecimalHelper batteryLevelToDecimalHelper = this.f$0;
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        batteryLevelToDecimalHelper.mSmoothedBatteryRate = fFloatValue;
        int i = (int) ((batteryLevelToDecimalHelper.mEstimatedBatteryRate + fFloatValue) * 100.0f);
        int i2 = i / 100;
        int i3 = i % 100;
        if (i2 == batteryLevelToDecimalHelper.mLastIntegerPart && i3 == batteryLevelToDecimalHelper.mLastDecimalPart) {
            return;
        }
        int i4 = i3 / 10;
        int i5 = i3 % 10;
        BatteryLevelToDecimalHelper.BatteryLevelToDecimalCallback batteryLevelToDecimalCallback = batteryLevelToDecimalHelper.mCallback;
        if (batteryLevelToDecimalCallback != null) {
            batteryLevelToDecimalCallback.updateBatteryLevelView(i2, i4, i5);
        }
        batteryLevelToDecimalHelper.mLastIntegerPart = i2;
        batteryLevelToDecimalHelper.mLastDecimalPart = i3;
    }
}
