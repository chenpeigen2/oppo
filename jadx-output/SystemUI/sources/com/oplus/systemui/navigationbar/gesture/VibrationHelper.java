package com.oplus.systemui.navigationbar.gesture;

import android.content.Context;
import android.os.AsyncTask;
import android.os.Debug;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.provider.Settings;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.mediaprojection.permission.MediaProjectionPermissionActivity$$ExternalSyntheticOutline0;
import com.android.wm.shell.bubbles.animation.ExpandedAnimationController;
import com.oplus.os.LinearmotorVibrator;
import com.oplus.os.WaveformEffect;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.settingsvalue.CommonSettingsValueProxy;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class VibrationHelper {
    public static final long[] PATTERN_KEYBOARD_TOUCH = {0, 65};
    public static VibrationHelper sInstance = null;
    public Context mContext;
    public Vibrator mVibrator;

    public static synchronized VibrationHelper getInstance(Context context) {
        try {
            if (sInstance == null) {
                VibrationHelper vibrationHelper = new VibrationHelper();
                vibrationHelper.mVibrator = (Vibrator) context.getSystemService("vibrator");
                vibrationHelper.mContext = context.getApplicationContext();
                sInstance = vibrationHelper;
            }
        } catch (Throwable th) {
            throw th;
        }
        return sInstance;
    }

    public final void doVibrateCustomized(Context context, int i, boolean z) {
        if (LogUtil.getNormalDebug()) {
            MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m(i, "doVibrateCustomized type=", LogUtil.TAG_NAVBAR, "VibrationHelper");
        }
        if (Settings.System.getIntForUser(this.mContext.getContentResolver(), CommonSettingsValueProxy.KEY_HAPTIC_FEEDBACK, 0, -2) == 0 && !z) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_NAVBAR, "VibrationHelper", "vibrateCustomized hapticsDisabled!");
                return;
            }
            return;
        }
        if (!this.mVibrator.hasVibrator()) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_NAVBAR, "VibrationHelper", "vibrateForGesture no vibrator!");
                return;
            }
            return;
        }
        if (context == null) {
            LogUtil.e(LogUtil.TAG_NAVBAR, "VibrationHelper", "vibrateByLinearmotorVibrator: context is null");
        } else {
            try {
                LinearmotorVibrator linearmotorVibrator = (LinearmotorVibrator) context.getSystemService("linearmotor");
                if (linearmotorVibrator != null) {
                    linearmotorVibrator.vibrate(new WaveformEffect.Builder().setEffectType(i).build());
                    return;
                }
            } catch (Exception e) {
                LogUtil.e(LogUtil.TAG_NAVBAR, "VibrationHelper", "vibrateByLinearmotorVibrator e:" + e.getMessage());
            }
        }
        FeatureOption.INSTANCE.getClass();
        if (!FeatureOption.isLinearVibratorSupport() || VibrationEffect.createOneShot(50L, ExpandedAnimationController.EXPAND_COLLAPSE_TARGET_ANIM_DURATION) == null) {
            this.mVibrator.vibrate(350L);
        }
    }

    public final void onPerformHapticFeedback() {
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isLinearVibratorSupport()) {
            vibrateCustomized(this.mContext, 1, false);
        } else {
            performKeyboardTouchFeedback();
        }
    }

    public final void performKeyboardTouchFeedback() {
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_NAVBAR, "VibrationHelper", "performKeyboardTouchFeedback: ");
        }
        if (this.mVibrator.hasVibrator() && Settings.System.getIntForUser(this.mContext.getContentResolver(), CommonSettingsValueProxy.KEY_HAPTIC_FEEDBACK, 0, -2) != 0) {
            FeatureOption featureOption = FeatureOption.INSTANCE;
            featureOption.getClass();
            if (!FeatureOption.isLinearVibratorSupport()) {
                this.mVibrator.vibrate(PATTERN_KEYBOARD_TOUCH, -1);
                return;
            }
            featureOption.getClass();
            if (FeatureOption.isLinearVibratorSupport()) {
                VibrationEffect.createOneShot(50L, ExpandedAnimationController.EXPAND_COLLAPSE_TARGET_ANIM_DURATION);
            }
        }
    }

    public final void vibrateCustomized(Context context, int i, boolean z) {
        String callers = LogUtil.panicEnabled ? Debug.getCallers(3) : "***";
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_NAVBAR, "VibrationHelper", KeyguardLogger$$ExternalSyntheticOutline0.m("vibrateCustomized type=", i, ",callers=", callers));
        }
        VibrationHelper$$ExternalSyntheticLambda0 vibrationHelper$$ExternalSyntheticLambda0 = new VibrationHelper$$ExternalSyntheticLambda0();
        vibrationHelper$$ExternalSyntheticLambda0.f$0 = this;
        vibrationHelper$$ExternalSyntheticLambda0.f$1 = context;
        vibrationHelper$$ExternalSyntheticLambda0.f$2 = i;
        vibrationHelper$$ExternalSyntheticLambda0.f$3 = z;
        VarHandle.storeStoreFence();
        AsyncTask.execute(vibrationHelper$$ExternalSyntheticLambda0);
    }
}
