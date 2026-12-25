package com.android.systemui.doze;

import java.text.SimpleDateFormat;
import java.util.Locale;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class DozeLoggerKt {
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("MM-dd HH:mm:ss.S", Locale.US);
    private static final String TAG = "DozeLog";

    public static final SimpleDateFormat getDATE_FORMAT() {
        return DATE_FORMAT;
    }
}
