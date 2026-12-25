package com.android.systemui.log;

import android.os.Build;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Reflection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DebugLogger {
    public static final DebugLogger INSTANCE = new DebugLogger();

    public final void logcatMessage(Object obj, Function0 function0) {
        boolean z = Build.IS_DEBUGGABLE;
        Reflection.getOrCreateKotlinClass(obj.getClass()).getSimpleName();
    }

    public final void logcatMessage(Object obj, boolean z, int i, String str, Function0 function0) {
    }

    public final void logcatMessage(Object obj, boolean z, int i, String str, Throwable th, Function0 function0) {
    }

    public final void logcatMessage(Object obj, boolean z, int i, Function0 function0) {
        Reflection.getOrCreateKotlinClass(obj.getClass()).getSimpleName();
    }

    public final void logcatMessage(Object obj, boolean z, Function0 function0) {
        Reflection.getOrCreateKotlinClass(obj.getClass()).getSimpleName();
    }
}
