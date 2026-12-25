package com.android.settingslib.oplus;

import android.content.Intent;
import android.os.Parcelable;
import android.util.Log;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class IntentUtils {
    public static boolean getBooleanExtra(String str, Intent intent, boolean z) {
        try {
            return intent.getBooleanExtra(str, z);
        } catch (Exception e) {
            Log.d("IntentUtils", "getBooleanExtra: " + e.getMessage());
            return z;
        }
    }

    public static int getIntExtra(int i, String str, Intent intent) {
        try {
            return intent.getIntExtra(str, i);
        } catch (Exception e) {
            Log.d("IntentUtils", "getIntExtra: " + e.getMessage());
            return i;
        }
    }

    public static Parcelable getParcelableExtra(Intent intent, String str) {
        try {
            return intent.getParcelableExtra(str);
        } catch (Exception e) {
            Log.d("IntentUtils", "getParcelableExtra: " + e.getMessage());
            return null;
        }
    }

    public static String getStringExtra(Intent intent, String str) {
        try {
            return intent.getStringExtra(str);
        } catch (Exception e) {
            Log.d("IntentUtils", "getStringExtra: " + e.getMessage());
            return null;
        }
    }
}
