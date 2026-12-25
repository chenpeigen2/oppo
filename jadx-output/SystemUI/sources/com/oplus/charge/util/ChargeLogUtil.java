package com.oplus.charge.util;

import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.SystemProperties;
import android.provider.Settings;
import android.util.Log;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class ChargeLogUtil extends ContentObserver {
    public static boolean PANIC_VERSION;
    public static Context sContext;
    public static int sDebugState;
    public static boolean sNormal;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class ChargeLogObserver extends ContentObserver {
        public static final Uri sUriDebug = Settings.Global.getUriFor("systemui_debug");
        public static final Uri sLogSwitchUri = Settings.System.getUriFor("log_switch_type");

        @Override // android.database.ContentObserver
        public final void onChange(boolean z, Uri uri) throws Settings.SettingNotFoundException {
            super.onChange(z, uri);
            Uri uri2 = sUriDebug;
            if (uri2 != null) {
                if (uri2.equals(uri) || sLogSwitchUri.equals(uri)) {
                    ChargeLogUtil.updateLevel();
                }
            }
        }
    }

    public static void d(String str, String str2) {
        Log.d("OplusCharge--", str + LogUtil.SEPARATOR + str2);
    }

    public static void i(String str, String str2) {
        Log.i("OplusCharge--", str + LogUtil.SEPARATOR + str2);
    }

    public static void normal(String str) {
        if (sNormal) {
            Log.d("OplusCharge--", "ChargeUtil-->".concat(str));
        }
    }

    public static void updateLevel() throws Settings.SettingNotFoundException {
        int i;
        boolean z = SystemProperties.getBoolean("persist.sys.assert.panic", true);
        PANIC_VERSION = z;
        sNormal = z;
        try {
            i = Settings.Global.getInt(sContext.getContentResolver(), "systemui_debug");
        } catch (Settings.SettingNotFoundException e) {
            Log.d("OplusCharge--", "getDebugState, e = " + e.toString());
            i = 0;
        }
        sDebugState = i;
        if (PANIC_VERSION) {
            int i2 = i & 256;
        }
        StringBuilder sb = new StringBuilder("updateLevel(), debugState = ");
        sb.append(sDebugState);
        sb.append(", sNormal = ");
        ChildHelper$$ExternalSyntheticOutline0.m("OplusCharge--", sb, sNormal);
    }

    public static void warning(String str, String str2) {
        Log.d("OplusCharge--", str + LogUtil.SEPARATOR + str2);
    }
}
