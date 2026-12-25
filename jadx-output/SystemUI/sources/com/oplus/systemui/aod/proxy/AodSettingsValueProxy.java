package com.oplus.systemui.aod.proxy;

import android.content.Context;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.R;
import com.oplusos.systemui.common.feature.AodFeatureOption;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.settingsvalue.AbsSettingsValueProxy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class AodSettingsValueProxy extends AbsSettingsValueProxy {
    public static int getAodSwitchEnable(Context context) {
        AodFeatureOption aodFeatureOption = AodFeatureOption.INSTANCE;
        aodFeatureOption.getClass();
        int i = 0;
        if (!AodFeatureOption.isSupportAod()) {
            return 0;
        }
        FeatureOption.INSTANCE.getClass();
        if (!FeatureOption.isFactoryMode() && KeyguardUpdateMonitor.getCurrentUser() == 0) {
            aodFeatureOption.getClass();
            if (AodFeatureOption.isAodSwitchDefaultEnabled) {
                i = 1;
            }
        }
        return AbsSettingsValueProxy.getSecureIntValue(context, "Setting_AodSwitchEnable", i);
    }

    public static int getAodType(Context context) {
        return AbsSettingsValueProxy.getSecureIntValue(context, "Setting_AodState", 0);
    }

    public static boolean getIsGlobalThemeClock(Context context) {
        int secureIntValue = AbsSettingsValueProxy.getSecureIntValue(context, "Setting_AodIsGlobalThemeClock", -1);
        return secureIntValue == -1 ? context.getResources().getInteger(R.integer.aod_clock_theme_type) != 0 : secureIntValue != 0;
    }

    public static void setAodType(int i, Context context) {
        AbsSettingsValueProxy.setSecureIntValue(context, "Setting_AodState", i);
    }
}
