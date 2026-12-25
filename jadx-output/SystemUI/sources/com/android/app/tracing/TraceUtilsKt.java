package com.android.app.tracing;

import android.annotation.SuppressLint;
import android.os.Trace;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class TraceUtilsKt {
    @SuppressLint({"UnclosedTrace"})
    public static final void beginSlice(long j, String str) {
        Trace.traceBegin(j, str);
    }

    public static final <T> T traceBlocking(String str, Function0 function0) {
        Trace.traceBegin(4096L, str);
        try {
            return (T) function0.invoke();
        } finally {
            Trace.traceEnd(4096L);
        }
    }

    public static final <T> T traceSection(Function0 function0, Function0 function02) {
        String str = Trace.isTagEnabled(4096L) ? (String) function0.invoke() : null;
        boolean z = str != null;
        if (z) {
            beginSlice(4096L, str);
        }
        try {
            return (T) function02.invoke();
        } finally {
            if (z) {
                Trace.traceEnd(4096L);
            }
        }
    }

    public static final <T> T traceSection(String str, Function0 function0) {
        if (!Trace.isTagEnabled(4096L)) {
            str = null;
        }
        boolean z = str != null;
        if (z) {
            beginSlice(4096L, str);
        }
        try {
            return (T) function0.invoke();
        } finally {
            if (z) {
                Trace.traceEnd(4096L);
            }
        }
    }

    public static final <T> T traceSection(long j, String str, Function0 function0) {
        if (!Trace.isTagEnabled(j)) {
            str = null;
        }
        boolean z = str != null;
        if (z) {
            beginSlice(j, str);
        }
        try {
            return (T) function0.invoke();
        } finally {
            if (z) {
                Trace.traceEnd(j);
            }
        }
    }

    public static final <T> T traceSection(long j, Function0 function0, Function0 function02) {
        String str = Trace.isTagEnabled(j) ? (String) function0.invoke() : null;
        boolean z = str != null;
        if (z) {
            beginSlice(j, str);
        }
        try {
            return (T) function02.invoke();
        } finally {
            if (z) {
                Trace.traceEnd(j);
            }
        }
    }
}
