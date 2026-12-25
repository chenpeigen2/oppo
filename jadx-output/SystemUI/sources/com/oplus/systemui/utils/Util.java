package com.oplus.systemui.utils;

import android.annotation.SuppressLint;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.SystemProperties;
import android.provider.Settings;
import android.util.Log;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import java.util.Arrays;
import java.util.Locale;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class Util {
    public static final String ALEXA_ACTION = "amazon.intent.action.ALEXA_LISTEN_PUSHBUTTON";
    public static final String ALEXA_PKG = "com.amazon.dee.app";
    private static final String DISPLAY_BRIGHTNESS_RM_UX = "oplus_display_brightness_pms_ux";
    public static final Util INSTANCE = new Util();
    private static final String OPLUS_VENDOR_BRAND_NAME = "ro.product.vendor.brand";
    private static final String TAG = "Util";
    private static final String TARGET_BRAND_STRING_REPLACE_STOPWORD = "brandstringreplacestopword";
    private static String installedCameraPkgName;

    public static final String formatDuration(long j) {
        long j2 = j / 3600000;
        long j3 = (j / 60000) % 60;
        long j4 = (j / 1000) % 60;
        return j2 > 0 ? String.format(Locale.US, "%02d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j2), Long.valueOf(j3), Long.valueOf(j4)}, 3)) : String.format(Locale.US, "%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j3), Long.valueOf(j4)}, 2));
    }

    public static final String getInstalledCameraPkgIntentUri(Context context) {
        String stringReplaceStopWord = getStringReplaceStopWord(context.getResources().getString(R.string.kgd_camera_pkg_new));
        String string = context.getResources().getString(R.string.kgd_camera_pkg);
        String stringReplaceStopWord2 = getStringReplaceStopWord(context.getResources().getString(R.string.kgd_camera_intent_uri_new));
        String string2 = context.getResources().getString(R.string.kgd_camera_intent_uri);
        if (isPkgInstalled(context, stringReplaceStopWord)) {
            return stringReplaceStopWord2;
        }
        if (isPkgInstalled(context, string)) {
            return string2;
        }
        Log.i(TAG, "camera is not installed");
        return string2;
    }

    public static final String getInstalledCameraPkgName(Context context) {
        String str = installedCameraPkgName;
        if (str != null) {
            return str;
        }
        String stringReplaceStopWord = getStringReplaceStopWord(context.getResources().getString(R.string.kgd_camera_pkg_new));
        String string = context.getResources().getString(R.string.kgd_camera_pkg);
        if (isPkgInstalled(context, stringReplaceStopWord)) {
            installedCameraPkgName = stringReplaceStopWord;
        } else if (isPkgInstalled(context, string)) {
            installedCameraPkgName = string;
        } else {
            Log.i(TAG, "camera is not installed");
            installedCameraPkgName = null;
        }
        return installedCameraPkgName;
    }

    public static final String getStringReplaceStopWord(String str) {
        return StringsKt__StringsKt.contains((CharSequence) str, (CharSequence) TARGET_BRAND_STRING_REPLACE_STOPWORD, false) ? StringsKt__StringsJVMKt.replace(str, TARGET_BRAND_STRING_REPLACE_STOPWORD, SystemProperties.get(OPLUS_VENDOR_BRAND_NAME, "").toLowerCase(Locale.getDefault()), false) : str;
    }

    @SuppressLint({"MissingPermission"})
    public static final boolean isPackageInstalledAsUser(Context context, String str, int i, int i2) {
        PackageInfo packageInfoAsUser;
        try {
            packageInfoAsUser = context.getPackageManager().getPackageInfoAsUser(str, 0, i2);
        } catch (PackageManager.NameNotFoundException e) {
            Log.d(TAG, str + " is not installed." + e);
            packageInfoAsUser = null;
        }
        return packageInfoAsUser != null;
    }

    public static final boolean isPkgInstalled(Context context, String str) {
        boolean z = false;
        if (str != null) {
            try {
                if (context.getPackageManager().getApplicationInfo(str, 0) != null) {
                    z = true;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
            BluetoothUtils$$ExternalSyntheticOutline0.m("isPkgInstalled_isPkgInstalled = ", TAG, z);
        }
        return z;
    }

    public static final void setBrightnessUx(ContentResolver contentResolver, boolean z) {
        Settings.System.putIntForUser(contentResolver, DISPLAY_BRIGHTNESS_RM_UX, z ? 1 : 0, -2);
    }
}
