package com.oplus.uxicon.ui.res;

import android.content.res.Configuration;
import android.content.res.OplusBaseConfiguration;
import android.util.Log;
import com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0;
import oplus.content.res.OplusExtraConfiguration;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class ConfigurationNative {
    public static long getThemeChangedFlags(Configuration configuration) {
        OplusExtraConfiguration oplusExtraConfiguration;
        try {
            if (!OplusBaseConfiguration.class.isInstance(configuration)) {
                configuration = null;
            }
            if (configuration != null && (oplusExtraConfiguration = ((OplusBaseConfiguration) configuration).mOplusExtraConfiguration) != null) {
                return oplusExtraConfiguration.mThemeChangedFlags;
            }
            StringBuilder sb = new StringBuilder("getThemeChangedFlags maybe null:");
            sb.append(configuration == null);
            Log.e("ConfigurationNative", sb.toString());
            return -1L;
        } catch (Exception e) {
            IconProvider$$ExternalSyntheticOutline0.m(e, new StringBuilder("getThemeChangedFlags error:"), "ConfigurationNative");
            return -1L;
        }
    }

    public static long getUxIconConfig(Configuration configuration) {
        OplusExtraConfiguration oplusExtraConfiguration;
        try {
            if (!OplusBaseConfiguration.class.isInstance(configuration)) {
                configuration = null;
            }
            if (configuration != null && (oplusExtraConfiguration = ((OplusBaseConfiguration) configuration).mOplusExtraConfiguration) != null) {
                return oplusExtraConfiguration.mUxIconConfig;
            }
            StringBuilder sb = new StringBuilder("getUxIconConfig maybe null:");
            sb.append(configuration == null);
            Log.e("ConfigurationNative", sb.toString());
            return -1L;
        } catch (Exception e) {
            IconProvider$$ExternalSyntheticOutline0.m(e, new StringBuilder("getUxIconConfig error:"), "ConfigurationNative");
            return -1L;
        }
    }
}
