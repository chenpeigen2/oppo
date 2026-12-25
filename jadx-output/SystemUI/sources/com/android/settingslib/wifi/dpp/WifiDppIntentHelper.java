package com.android.settingslib.wifi.dpp;

import android.text.TextUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class WifiDppIntentHelper {
    public static String removeFirstAndLastDoubleQuotes(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        int length = str.length();
        int i = length - 1;
        int i2 = str.charAt(0) == '\"' ? 1 : 0;
        if (str.charAt(i) == '\"') {
            i = length - 2;
        }
        return str.substring(i2, i + 1);
    }
}
