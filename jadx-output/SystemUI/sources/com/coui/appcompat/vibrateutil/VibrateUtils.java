package com.coui.appcompat.vibrateutil;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.provider.Settings;
import android.util.Log;
import com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0;
import com.oplus.content.OplusFeatureConfigManager;
import com.oplus.os.LinearmotorVibrator;
import com.oplus.os.WaveformEffect;
import com.oplusos.systemui.common.settingsvalue.CommonSettingsValueProxy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class VibrateUtils {
    public static final AnonymousClass1 mHapticObserver = new AnonymousClass1(null);
    public static Context sContext;
    public static boolean sHapticEnable;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.vibrateutil.VibrateUtils$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 extends ContentObserver {
        @Override // android.database.ContentObserver
        public final void onChange(boolean z) {
            super.onChange(z);
            VibrateUtils.sHapticEnable = Settings.System.getInt(VibrateUtils.sContext.getContentResolver(), CommonSettingsValueProxy.KEY_HAPTIC_FEEDBACK, 0) == 1;
        }
    }

    public static LinearmotorVibrator getLinearMotorVibrator(Context context) {
        try {
            if (OplusFeatureConfigManager.getInstance().hasFeature("oplus.software.vibrator_luxunvibrator")) {
                return (LinearmotorVibrator) context.getSystemService("linearmotor");
            }
            return null;
        } catch (Exception e) {
            IconProvider$$ExternalSyntheticOutline0.m(e, new StringBuilder("get linear motor vibrator failed. error = "), "VibrateUtils");
            return null;
        }
    }

    public static boolean isLinearMotorVersion() {
        try {
            return OplusFeatureConfigManager.getInstance().hasFeature("oplus.software.vibrator_lmvibrator");
        } catch (Throwable th) {
            Log.e("VibrateUtils", "get isLinearMotorVersion failed. error = " + th.getMessage());
            return false;
        }
    }

    public static void registerHapticObserver(Context context) {
        if (sContext != null || context == null) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        sContext = applicationContext;
        ContentResolver contentResolver = applicationContext.getContentResolver();
        sHapticEnable = Settings.System.getInt(contentResolver, CommonSettingsValueProxy.KEY_HAPTIC_FEEDBACK, 0) == 1;
        contentResolver.registerContentObserver(Settings.System.getUriFor(CommonSettingsValueProxy.KEY_HAPTIC_FEEDBACK), false, mHapticObserver);
    }

    public static void setLinearMotorVibratorStrength(LinearmotorVibrator linearmotorVibrator, int i, int i2, int i3, int i4, int i5) {
        if (linearmotorVibrator == null || !sHapticEnable) {
            return;
        }
        int i6 = (int) ((((i2 * 1.0d) / i3) * (i5 - i4)) + i4);
        int iMax = i4 < i5 ? Math.max(i4, Math.min(i6, i5)) : Math.max(i5, Math.min(i6, i4));
        if (i == 0) {
            iMax += 400;
        }
        linearmotorVibrator.vibrate(new WaveformEffect.Builder().setStrengthSettingEnabled(false).setEffectStrength(iMax).setEffectType(i).setAsynchronous(true).build());
    }
}
