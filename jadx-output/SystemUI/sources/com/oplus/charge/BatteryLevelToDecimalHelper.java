package com.oplus.charge;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.os.Handler;
import android.os.OplusBatteryManager;
import android.view.animation.LinearInterpolator;
import com.oplus.charge.util.ChargeLogUtil;
import com.oplus.charge.util.ChargeUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class BatteryLevelToDecimalHelper {
    public static volatile BatteryLevelToDecimalHelper sInstance;
    public final AnonymousClass2 mCalculateBatteryRateRunnable;
    public BatteryLevelToDecimalCallback mCallback;
    public float mEstimatedBatteryRate;
    public final OplusBatteryManager mOplusBatteryManager;
    public float mPowerChangeEndValue;
    public float mPowerChangeStartValue;
    public float mPowerChangeValue;
    public float mSmoothedBatteryRate;
    public ValueAnimator mSmoothedBatteryRateAnimator;
    public boolean mStopCalculate;
    public int mCurrentStatus = 0;
    public int mLastIntegerPart = -1;
    public int mLastDecimalPart = -1;
    public int mEstimateDuration = 1000;
    public final AnonymousClass1 mHandler = new AnonymousClass1();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.charge.BatteryLevelToDecimalHelper$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass1 extends Handler {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.charge.BatteryLevelToDecimalHelper$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass2 implements Runnable {
        public /* synthetic */ BatteryLevelToDecimalHelper this$0;

        @Override // java.lang.Runnable
        public final void run() {
            BatteryLevelToDecimalHelper.m9916$$Nest$mcalculateBatteryRate(this.this$0);
            BatteryLevelToDecimalHelper batteryLevelToDecimalHelper = this.this$0;
            if (batteryLevelToDecimalHelper.mStopCalculate) {
                return;
            }
            batteryLevelToDecimalHelper.mHandler.postDelayed(this, batteryLevelToDecimalHelper.mEstimateDuration);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface BatteryLevelToDecimalCallback {
        void updateBatteryLevelView(int i, int i2, int i3);

        void updatePowerFormat(int i);
    }

    /* renamed from: -$$Nest$mcalculateBatteryRate, reason: not valid java name */
    public static void m9916$$Nest$mcalculateBatteryRate(BatteryLevelToDecimalHelper batteryLevelToDecimalHelper) {
        ValueAnimator valueAnimator = batteryLevelToDecimalHelper.mSmoothedBatteryRateAnimator;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            batteryLevelToDecimalHelper.mSmoothedBatteryRateAnimator.cancel();
        }
        batteryLevelToDecimalHelper.getDecimalData();
        if (ChargeUtil.isFloatEqual(batteryLevelToDecimalHelper.mEstimatedBatteryRate, 0.0f)) {
            batteryLevelToDecimalHelper.mEstimatedBatteryRate = batteryLevelToDecimalHelper.mPowerChangeStartValue;
        }
        float f = batteryLevelToDecimalHelper.mEstimatedBatteryRate;
        if (ChargeUtil.isFloatEqual(batteryLevelToDecimalHelper.mPowerChangeStartValue, batteryLevelToDecimalHelper.mPowerChangeEndValue)) {
            batteryLevelToDecimalHelper.mPowerChangeValue = 0.0f;
        } else {
            float f2 = batteryLevelToDecimalHelper.mPowerChangeEndValue - f;
            batteryLevelToDecimalHelper.mPowerChangeValue = f2;
            if (ChargeUtil.isFloatEqual(f2, 0.0f)) {
                batteryLevelToDecimalHelper.mEstimateDuration = 100;
            } else {
                batteryLevelToDecimalHelper.mEstimateDuration = 1000;
            }
        }
        ChargeLogUtil.i("BatteryLevelToDecimalUtil", "readBatteryInfo, , mPowerChangeStartValue=" + batteryLevelToDecimalHelper.mPowerChangeStartValue + "%, mPowerChangeEndValue=" + batteryLevelToDecimalHelper.mPowerChangeEndValue + "%, mPowerChangeValue=" + batteryLevelToDecimalHelper.mPowerChangeValue);
        if (ChargeUtil.isFloatEqual(batteryLevelToDecimalHelper.mPowerChangeStartValue, 0.0f) || ChargeUtil.isFloatEqual(batteryLevelToDecimalHelper.mPowerChangeEndValue, 0.0f) || ChargeUtil.isFloatEqual(batteryLevelToDecimalHelper.mPowerChangeEndValue, 100.0f)) {
            batteryLevelToDecimalHelper.stopCalculateBatteryRate();
            batteryLevelToDecimalHelper.mCallback.updatePowerFormat(0);
            return;
        }
        batteryLevelToDecimalHelper.setCurrentShowPowerStatus(1);
        batteryLevelToDecimalHelper.mCallback.updatePowerFormat(1);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, batteryLevelToDecimalHelper.mPowerChangeValue);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.setDuration(batteryLevelToDecimalHelper.mEstimateDuration);
        valueAnimatorOfFloat.overrideDurationScale(1.0f);
        BatteryLevelToDecimalHelper$$ExternalSyntheticLambda0 batteryLevelToDecimalHelper$$ExternalSyntheticLambda0 = new BatteryLevelToDecimalHelper$$ExternalSyntheticLambda0();
        batteryLevelToDecimalHelper$$ExternalSyntheticLambda0.f$0 = batteryLevelToDecimalHelper;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(batteryLevelToDecimalHelper$$ExternalSyntheticLambda0);
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.charge.BatteryLevelToDecimalHelper.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                BatteryLevelToDecimalHelper batteryLevelToDecimalHelper2 = BatteryLevelToDecimalHelper.this;
                batteryLevelToDecimalHelper2.mEstimatedBatteryRate += batteryLevelToDecimalHelper2.mSmoothedBatteryRate;
            }
        });
        batteryLevelToDecimalHelper.mSmoothedBatteryRateAnimator = valueAnimatorOfFloat;
        valueAnimatorOfFloat.start();
    }

    public BatteryLevelToDecimalHelper() {
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mCalculateBatteryRateRunnable = anonymousClass2;
        this.mOplusBatteryManager = new OplusBatteryManager();
    }

    private void getDecimalData() {
        String[] strArrSplit;
        try {
            String decimalData = this.mOplusBatteryManager.getDecimalData();
            if (decimalData != null && (strArrSplit = decimalData.split(",")) != null && strArrSplit.length >= 2) {
                this.mPowerChangeStartValue = Float.parseFloat(decimalData.split(",")[0]) / 100.0f;
                this.mPowerChangeEndValue = Float.parseFloat(decimalData.split(",")[1]) / 100.0f;
            }
            ChargeLogUtil.i("BatteryLevelToDecimalUtil", "getDecimalData decimalString=" + decimalData);
        } catch (Exception e) {
            ChargeLogUtil.i("BatteryLevelToDecimalUtil", "getDecimalData, e:" + e.getMessage());
        }
    }

    public static BatteryLevelToDecimalHelper getInstance() {
        if (sInstance == null) {
            synchronized (BatteryLevelToDecimalHelper.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new BatteryLevelToDecimalHelper();
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    private void setCurrentShowPowerStatus(int i) {
        this.mCurrentStatus = i;
    }

    public int getCurrentShowPowerStatus() {
        return this.mCurrentStatus;
    }

    public void setCallback(BatteryLevelToDecimalCallback batteryLevelToDecimalCallback) {
        this.mCallback = batteryLevelToDecimalCallback;
    }

    public void setWirelessCharing(boolean z) {
    }

    public final void stopCalculateBatteryRate() {
        AnonymousClass1 anonymousClass1 = this.mHandler;
        AnonymousClass2 anonymousClass2 = this.mCalculateBatteryRateRunnable;
        if (anonymousClass1.hasCallbacks(anonymousClass2)) {
            anonymousClass1.removeCallbacks(anonymousClass2);
        }
        ValueAnimator valueAnimator = this.mSmoothedBatteryRateAnimator;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.mSmoothedBatteryRateAnimator.cancel();
        }
        setCurrentShowPowerStatus(0);
        this.mPowerChangeEndValue = 0.0f;
        this.mPowerChangeStartValue = 0.0f;
        this.mEstimatedBatteryRate = 0.0f;
        this.mStopCalculate = true;
        this.mSmoothedBatteryRateAnimator = null;
    }
}
