package com.oplus.systemui.keyguard.wallpaper.pictorial.factory;

import android.content.Context;
import android.provider.Settings;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.oplus.systemui.keyguard.oneshot.OneShotObserver;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.OplusTrackProxyUtil;
import java.util.HashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class RmPictorialBuriedUtils {
    public static int getSwitchStatusFromSettings(Context context, String str) {
        try {
            return Settings.System.getIntForUser(context.getContentResolver(), str, KeyguardUpdateMonitor.getCurrentUser());
        } catch (Settings.SettingNotFoundException unused) {
            KgdLogUtil.w("RmPictorialBuriedUtils", "getPictorialSwitchState switch = " + str + "  SettingNotFoundException return = -1");
            return -1;
        }
    }

    public static void uploadRmPictorialEvent(Context context) {
        HashMap map = new HashMap();
        map.put("other_pictorial_support", String.valueOf(getSwitchStatusFromSettings(context, "other_pictorial_support")));
        map.put("main_switch", String.valueOf(getSwitchStatusFromSettings(context, "oplus_customize_pictorial_apply")));
        map.put("enable_play", String.valueOf(getSwitchStatusFromSettings(context, "oplus_customize_pictorial_enable_play")));
        map.put("auto_play", String.valueOf(getSwitchStatusFromSettings(context, OneShotObserver.KEY_PICTORIAL_AUTO_PLAY)));
        map.put("mobile_data", String.valueOf(getSwitchStatusFromSettings(context, "mobile_data_pictorial_support")));
        OplusTrackProxyUtil.onCommon(context, "20082", "realme_pictorial", map);
    }
}
