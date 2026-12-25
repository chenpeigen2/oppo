package com.oplus.systemui.keyguard.wallpaper.pictorial.util;

import android.content.Context;
import android.provider.Settings;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.oplusos.keyguard.utils.KgdLogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class RmPictorialUtil {
    public static int getSwitchStatusFromSettings(Context context) {
        try {
            return Settings.Secure.getIntForUser(context.getContentResolver(), "launcher_state_type", KeyguardUpdateMonitor.getCurrentUser());
        } catch (Settings.SettingNotFoundException unused) {
            KgdLogUtil.w("RmPictorialUtil", "getPictorialSwitchState switch = launcher_state_type  SettingNotFoundException return = -1");
            return -1;
        }
    }
}
