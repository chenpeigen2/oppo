package com.oplus.systemui.qs.base.util;

import android.content.Context;
import android.content.SharedPreferences;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class PrefUtil {
    public static final PrefUtil INSTANCE = new PrefUtil();

    public static final SharedPreferences get(Context context) {
        return context.getSharedPreferences(context.getPackageName(), 0);
    }

    public static final int getInt(Context context, String str, int i) {
        return get(context).getInt(str, i);
    }

    public static final void putInt(Context context, String str, int i) {
        get(context).edit().putInt(str, i).apply();
    }
}
