package com.oplus.posteffect.util;

import android.os.Trace;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class TraceUtilsKt {
    public static final String TAG_POST_EFFECT = "PostEffect";

    public static final void addDebugTrace(long j, String str, Function0 function0) {
        if (!Log.DEBUG || str == null || function0 == null) {
            if (function0 != null) {
                function0.invoke();
            }
        } else {
            Trace.traceBegin(j, "[PostEffect]".concat(str));
            function0.invoke();
            Trace.traceEnd(j);
        }
    }
}
