package com.android.app.tracing;

import _COROUTINE.CoroutineDebuggingKt$$ExternalSyntheticOutline0;
import android.os.Trace;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ListenersTracing {
    public static final ListenersTracing INSTANCE = new ListenersTracing();

    public final <T> void forEachTraced(Iterable<? extends T> iterable, String str, Function1 function1) {
        for (T t : iterable) {
            String strM = Trace.isTagEnabled(4096L) ? CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(str, "#", ((Class) new ListenersTracing$forEachTraced$1$1$1(t, JvmClassMappingKt.class, "javaClass", "getJavaClass(Ljava/lang/Object;)Ljava/lang/Class;", 1).get()).getName()) : null;
            boolean z = strM != null;
            if (z) {
                TraceUtilsKt.beginSlice(4096L, strM);
            }
            try {
                function1.invoke(t);
                if (z) {
                    Trace.traceEnd(4096L);
                }
            } finally {
            }
        }
    }
}
