package com.heytap.mcs.extend.hangviews.util;

import android.content.Context;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class HangViewsCopy {
    public static String text(Context context, int i, String... strArr) {
        return context == null ? "" : strArr.length == 0 ? context.getString(i) : context.getString(i, strArr);
    }
}
