package com.coui.appcompat.toolbar;

import android.util.Log;
import com.coui.appcompat.log.COUILog;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class AppBarBlurHelperKt {
    private static final void logD(String str, Function0 function0) {
        if (COUILog.LOG_DEBUG || Log.isLoggable(str, 3)) {
            Log.d(str, (String) function0.invoke());
        }
    }
}
