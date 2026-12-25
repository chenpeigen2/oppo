package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.util;

import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model.FpQLMoldelWriter;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model.ItemInfo;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.FpQLSetting;
import com.oplus.systemui.common.recovery.AbsRecoveryProxy;
import com.oplusos.keyguard.utils.KgdLogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class QLRecoveryProxy extends AbsRecoveryProxy {
    @Override // com.oplus.systemui.common.recovery.AbsRecoveryProxy
    public final void doRecoveryOperation(Context context) {
        ContentResolver contentResolver;
        KgdLogUtil.i(QLRecoveryProxy.class.getName(), "doRecoveryOperation to 0");
        FpQLMoldelWriter fpQLMoldelWriter = new FpQLMoldelWriter(context);
        for (int i = 0; i < 5; i++) {
            fpQLMoldelWriter.setItemJsonString(i, new ItemInfo(0, i).toString());
        }
        fpQLMoldelWriter.setIsFirstEnter(true);
        FpQLSetting.getInstance(context).getClass();
        FpQLSetting.setFpQuickLaunchEnable(context, false);
        FpQLSetting fpQLSetting = FpQLSetting.getInstance(context);
        fpQLSetting.getClass();
        if (context == null || (contentResolver = context.getContentResolver()) == null) {
            return;
        }
        fpQLSetting.handleFpQuickLaunchEnableChange();
        Settings.Secure.putIntForUser(contentResolver, "quick_launch_switch_when_fingerprint_is_turned_off", fpQLSetting.mIsFpQuickLaunchEnable ? 1 : 0, -2);
    }
}
