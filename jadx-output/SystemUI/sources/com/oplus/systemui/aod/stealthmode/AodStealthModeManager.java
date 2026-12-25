package com.oplus.systemui.aod.stealthmode;

import android.content.Context;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.oplus.systemui.aod.aodclock.util.AodThreadUtil;
import com.oplusos.systemui.common.settingsvalue.AbsSettingsValueProxy;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class AodStealthModeManager {
    public static final AodStealthModeManager INSTANCE = new AodStealthModeManager();
    public static final String KEY_STEALTH_SECURITY_MODE = "stealth_security_mode";
    public static final String TAG = "AodStealthModeManager";
    public static int stealthSecurityMode;

    public static boolean isStealthSecurityModeEnable() {
        return stealthSecurityMode == 1;
    }

    public final void loadStealthSecurityMode(Context context) {
        int globalIntValue = context != null ? AbsSettingsValueProxy.Companion.getGlobalIntValue(context, "stealth_security_mode", 0) : 0;
        stealthSecurityMode = globalIntValue;
        LogUtil.i$default(LogUtil.TAG_AOD, TAG, ListPopupWindow$$ExternalSyntheticOutline0.m(globalIntValue, "loadStealthSecurityMode: "), null, 8);
        if (context != null) {
            AodStealthModeManager$loadStealthSecurityMode$1$1 aodStealthModeManager$loadStealthSecurityMode$1$1 = new AodStealthModeManager$loadStealthSecurityMode$1$1();
            aodStealthModeManager$loadStealthSecurityMode$1$1.$it = context;
            VarHandle.storeStoreFence();
            AodThreadUtil.runOnWorkThread(aodStealthModeManager$loadStealthSecurityMode$1$1);
        }
    }
}
