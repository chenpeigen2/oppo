package com.android.systemui.statusbar;

import android.annotation.Nullable;
import android.media.AudioAttributes;
import android.os.VibrationAttributes;
import android.os.VibrationEffect;
import android.os.Vibrator;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class VibratorHelper {
    public static final VibrationEffect BIOMETRIC_ERROR_VIBRATION_EFFECT;
    public static final VibrationEffect BIOMETRIC_SUCCESS_VIBRATION_EFFECT;
    public static final VibrationAttributes COMMUNICATION_REQUEST_VIBRATION_ATTRIBUTES;
    public final Executor mExecutor;
    public final Vibrator mVibrator;

    static {
        VibrationAttributes.createForUsage(18);
        BIOMETRIC_SUCCESS_VIBRATION_EFFECT = VibrationEffect.get(0);
        BIOMETRIC_ERROR_VIBRATION_EFFECT = VibrationEffect.get(1);
        VibrationAttributes.createForUsage(50);
        COMMUNICATION_REQUEST_VIBRATION_ATTRIBUTES = VibrationAttributes.createForUsage(65);
    }

    public VibratorHelper(@Nullable Vibrator vibrator) {
        this(vibrator, Executors.newSingleThreadExecutor());
    }

    public final boolean hasVibrator() {
        Vibrator vibrator = this.mVibrator;
        return vibrator != null && vibrator.hasVibrator();
    }

    public final void vibrate(int i, String str, VibrationEffect vibrationEffect, String str2, VibrationAttributes vibrationAttributes) {
        if (hasVibrator()) {
            Executor executor = this.mExecutor;
            VibratorHelper$$ExternalSyntheticLambda2 vibratorHelper$$ExternalSyntheticLambda2 = new VibratorHelper$$ExternalSyntheticLambda2();
            vibratorHelper$$ExternalSyntheticLambda2.f$0 = this;
            vibratorHelper$$ExternalSyntheticLambda2.f$1 = i;
            vibratorHelper$$ExternalSyntheticLambda2.f$2 = str;
            vibratorHelper$$ExternalSyntheticLambda2.f$3 = vibrationEffect;
            vibratorHelper$$ExternalSyntheticLambda2.f$4 = str2;
            vibratorHelper$$ExternalSyntheticLambda2.f$5 = vibrationAttributes;
            VarHandle.storeStoreFence();
            executor.execute(vibratorHelper$$ExternalSyntheticLambda2);
        }
    }

    public VibratorHelper(@Nullable Vibrator vibrator, Executor executor) {
        this.mExecutor = executor;
        this.mVibrator = vibrator;
    }

    public final void vibrate(VibrationEffect vibrationEffect, AudioAttributes audioAttributes) {
        if (hasVibrator()) {
            Executor executor = this.mExecutor;
            VibratorHelper$$ExternalSyntheticLambda1 vibratorHelper$$ExternalSyntheticLambda1 = new VibratorHelper$$ExternalSyntheticLambda1(0);
            vibratorHelper$$ExternalSyntheticLambda1.f$0 = this;
            vibratorHelper$$ExternalSyntheticLambda1.f$1 = vibrationEffect;
            vibratorHelper$$ExternalSyntheticLambda1.f$2 = audioAttributes;
            VarHandle.storeStoreFence();
            executor.execute(vibratorHelper$$ExternalSyntheticLambda1);
        }
    }

    public void vibrate(VibrationEffect vibrationEffect) {
        if (hasVibrator()) {
            Executor executor = this.mExecutor;
            VibratorHelper$$ExternalSyntheticLambda0 vibratorHelper$$ExternalSyntheticLambda0 = new VibratorHelper$$ExternalSyntheticLambda0();
            vibratorHelper$$ExternalSyntheticLambda0.f$0 = this;
            vibratorHelper$$ExternalSyntheticLambda0.f$1 = vibrationEffect;
            VarHandle.storeStoreFence();
            executor.execute(vibratorHelper$$ExternalSyntheticLambda0);
        }
    }
}
