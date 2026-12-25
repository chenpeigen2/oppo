package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch;

import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;
import com.oplus.systemui.biometrics.finger.FingerSwitchHelper;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.FpQLSetting;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusQuickLaunchHelper$mFingerSwitchChangeCallback$1 implements FingerSwitchHelper.FingerSwitchChangeCallback {
    public /* synthetic */ OplusQuickLaunchHelper this$0;

    @Override // com.oplus.systemui.biometrics.finger.FingerSwitchHelper.FingerSwitchChangeCallback
    public final void onFingerprintSwitchChange(boolean z) {
        ContentResolver contentResolver;
        ContentResolver contentResolver2;
        OplusQuickLaunchHelper oplusQuickLaunchHelper = this.this$0;
        if (!z) {
            FpQLSetting fpQLSetting = FpQLSetting.getInstance(oplusQuickLaunchHelper.context);
            Context context = oplusQuickLaunchHelper.context;
            fpQLSetting.getClass();
            if (context != null && (contentResolver2 = context.getContentResolver()) != null) {
                fpQLSetting.handleFpQuickLaunchEnableChange();
                Settings.Secure.putIntForUser(contentResolver2, "quick_launch_switch_when_fingerprint_is_turned_off", fpQLSetting.mIsFpQuickLaunchEnable ? 1 : 0, -2);
            }
            oplusQuickLaunchHelper.setFpQuickLaunchEnable(false);
            return;
        }
        if (FpQLSetting.getInstance(oplusQuickLaunchHelper.context).mIsFpQuickLaunchTmpEnable) {
            FpQLSetting fpQLSetting2 = FpQLSetting.getInstance(oplusQuickLaunchHelper.context);
            Context context2 = oplusQuickLaunchHelper.context;
            fpQLSetting2.getClass();
            if (context2 != null && (contentResolver = context2.getContentResolver()) != null) {
                Settings.Secure.putIntForUser(contentResolver, "quick_launch_switch_when_fingerprint_is_turned_off", 0, -2);
            }
            oplusQuickLaunchHelper.setFpQuickLaunchEnable(true);
        }
    }

    @Override // com.oplus.systemui.biometrics.finger.FingerSwitchHelper.FingerSwitchChangeCallback
    public final void onQuickLaunchSwitchChange(boolean z) {
        QuickLaunchStatistic.collectDataOfSettingSwitch(this.this$0.context, String.valueOf(z));
    }
}
