package com.oplus.keyguard;

import android.content.Context;
import android.os.VibrationEffect;
import com.android.keyguard.OplusKeyguardVibratorHelperEx;
import com.android.systemui.statusbar.VibratorHelper;
import com.oplus.os.LinearmotorVibrator;
import com.oplus.os.WaveformEffect;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.concurrency.OplusUiOffloadThread;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.settingsvalue.CommonSettingsValueProxy;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusKeyguardVibratorHelper extends OplusKeyguardVibratorHelperEx {
    private static final String TAG = "OplusKeyguardVibratorHelper";
    private final Context context;
    private final Lazy linearVibrator$delegate;
    private final VibratorHelper vibratorHelper;
    public static final Companion Companion = new Companion();
    private static final long[] VIBRATE_PATTERN_WHEN_VERIFY_FAIL = {0, 80, 50, 80};

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
    }

    public static LinearmotorVibrator $r8$lambda$dVWxBKFPJ3_bzWPL4TugRxsHBVA(OplusKeyguardVibratorHelper oplusKeyguardVibratorHelper) {
        FeatureOption.INSTANCE.getClass();
        if (!FeatureOption.isLinearVibratorSupport()) {
            return null;
        }
        Object systemService = oplusKeyguardVibratorHelper.context.getSystemService("linearmotor");
        if (systemService instanceof LinearmotorVibrator) {
            return (LinearmotorVibrator) systemService;
        }
        return null;
    }

    public OplusKeyguardVibratorHelper(Context context, VibratorHelper vibratorHelper) {
        this.context = context;
        this.vibratorHelper = vibratorHelper;
        OplusKeyguardVibratorHelper$$ExternalSyntheticLambda0 oplusKeyguardVibratorHelper$$ExternalSyntheticLambda0 = new OplusKeyguardVibratorHelper$$ExternalSyntheticLambda0();
        oplusKeyguardVibratorHelper$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.linearVibrator$delegate = LazyKt__LazyJVMKt.lazy(oplusKeyguardVibratorHelper$$ExternalSyntheticLambda0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LinearmotorVibrator getLinearVibrator() {
        return (LinearmotorVibrator) this.linearVibrator$delegate.getValue();
    }

    public final void vibrateLongWhenVerify() {
        if (CommonSettingsValueProxy.Companion.isHapticFeedbackOn(this.context)) {
            FeatureOption.INSTANCE.getClass();
            if (FeatureOption.isLinearVibratorSupport()) {
                waveformVibrate(3);
            } else {
                this.vibratorHelper.vibrate(VibrationEffect.createWaveform(new long[]{0, 300}, -1));
            }
        }
    }

    public final void vibrateLongWhenVerifyFail() {
        if (CommonSettingsValueProxy.Companion.isHapticFeedbackOn(this.context)) {
            FeatureOption.INSTANCE.getClass();
            if (FeatureOption.isLinearVibratorSupport()) {
                waveformVibrate(3);
            } else {
                this.vibratorHelper.vibrate(VibrationEffect.createWaveform(VIBRATE_PATTERN_WHEN_VERIFY_FAIL, -1));
            }
        }
    }

    @Override // com.android.keyguard.OplusKeyguardVibratorHelperEx
    public final void vibrateShort(int i) {
        if (CommonSettingsValueProxy.Companion.isHapticFeedbackOn(this.context)) {
            FeatureOption.INSTANCE.getClass();
            if (FeatureOption.isLinearVibratorSupport()) {
                waveformVibrate(i);
            } else {
                this.vibratorHelper.vibrate(VibrationEffect.createWaveform(new long[]{0, 50}, -1));
            }
        }
    }

    public final void vibrateShortWhenVerify() {
        if (CommonSettingsValueProxy.Companion.isHapticFeedbackOn(this.context)) {
            FeatureOption.INSTANCE.getClass();
            if (FeatureOption.isLinearVibratorSupport()) {
                waveformVibrate(49);
            } else {
                this.vibratorHelper.vibrate(VibrationEffect.createWaveform(new long[]{0, 50}, -1));
            }
        }
    }

    public final void waveformVibrate(WaveformEffect waveformEffect) {
        if (waveformEffect != null) {
            try {
                OplusUiOffloadThread companion = OplusUiOffloadThread.Companion.getInstance();
                OplusKeyguardVibratorHelper$waveformVibrate$1$1 oplusKeyguardVibratorHelper$waveformVibrate$1$1 = new OplusKeyguardVibratorHelper$waveformVibrate$1$1();
                oplusKeyguardVibratorHelper$waveformVibrate$1$1.this$0 = this;
                oplusKeyguardVibratorHelper$waveformVibrate$1$1.$effect = waveformEffect;
                VarHandle.storeStoreFence();
                companion.submitOnThreadExecutor(oplusKeyguardVibratorHelper$waveformVibrate$1$1);
            } catch (Exception e) {
                KgdLogUtil.w(TAG, "Exception = " + e.getMessage());
            }
        }
    }

    public final void waveformVibrate(int i) {
        try {
            waveformVibrate(new WaveformEffect.Builder().setEffectType(i).build());
        } catch (Exception e) {
            KgdLogUtil.w(TAG, "Exception = " + e.getMessage());
        }
    }
}
