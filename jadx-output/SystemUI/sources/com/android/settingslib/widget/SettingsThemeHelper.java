package com.android.settingslib.widget;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.flagging.AconfigPackage;
import android.util.Log;
import com.android.settingslib.widget.theme.flags.FeatureFlagsImpl;
import java.util.Arrays;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SettingsThemeHelper {
    public static final SettingsThemeHelper INSTANCE = new SettingsThemeHelper();
    private static final String IS_EXPRESSIVE_DESIGN_ENABLED = "is_expressive_design_enabled";
    private static final String RO_BUILD_CHARACTERISTICS = "ro.build.characteristics";

    public static final boolean isExpressiveTheme(Context context) throws ClassNotFoundException {
        boolean zBooleanValue;
        INSTANCE.getClass();
        try {
            Class<?> clsLoadClass = context.getClassLoader().loadClass("android.os.SystemProperties");
            zBooleanValue = ((Boolean) clsLoadClass.getMethod("getBoolean", (Class[]) Arrays.copyOf(new Class[]{String.class, Boolean.TYPE}, 2)).invoke(clsLoadClass, Arrays.copyOf(new Object[]{IS_EXPRESSIVE_DESIGN_ENABLED, Boolean.FALSE}, 2))).booleanValue();
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Exception unused) {
            zBooleanValue = false;
        }
        if (zBooleanValue) {
            return true;
        }
        INSTANCE.getClass();
        while (!(context instanceof Activity) && (context instanceof ContextWrapper)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (!FeatureFlagsImpl.isCached) {
            try {
                FeatureFlagsImpl.isExpressiveDesignEnabled = AconfigPackage.load("com.android.settingslib.widget.theme.flags").getBooleanFlagValue(IS_EXPRESSIVE_DESIGN_ENABLED, false);
            } catch (Exception e2) {
                Log.e("FeatureFlagsImplExport", e2.toString());
            } catch (LinkageError e3) {
                Log.w("FeatureFlagsImplExport", e3.toString());
            }
            FeatureFlagsImpl.isCached = true;
        }
        return FeatureFlagsImpl.isExpressiveDesignEnabled;
    }

    public static final boolean isTablet(Context context) throws ClassNotFoundException {
        String str = "";
        INSTANCE.getClass();
        try {
            Class<?> clsLoadClass = context.getClassLoader().loadClass("android.os.SystemProperties");
            str = (String) clsLoadClass.getMethod("get", (Class[]) Arrays.copyOf(new Class[]{String.class, String.class}, 2)).invoke(clsLoadClass, RO_BUILD_CHARACTERISTICS, "");
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Exception unused) {
        }
        return StringsKt__StringsKt.split(str, new char[]{','}, false, (6 & 4) != 0 ? 0 : 2).contains("tablet");
    }
}
