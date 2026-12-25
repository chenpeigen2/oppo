package com.android.wm.shell.shared.bubbles.logging;

import com.coe.expr.Expressions$28$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface DebugLogger {
    static /* synthetic */ void d$default(DebugLogger debugLogger, String str, Object[] objArr, String str2, int i, Object obj) {
        if (obj != null) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: d");
            return;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        debugLogger.d(str, objArr, str2);
    }

    static /* synthetic */ void e$default(DebugLogger debugLogger, String str, Object[] objArr, String str2, int i, Object obj) {
        if (obj != null) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: e");
            return;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        debugLogger.e(str, objArr, str2);
    }

    static /* synthetic */ void i$default(DebugLogger debugLogger, String str, Object[] objArr, String str2, int i, Object obj) {
        if (obj != null) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: i");
            return;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        debugLogger.i(str, objArr, str2);
    }

    static /* synthetic */ void v$default(DebugLogger debugLogger, String str, Object[] objArr, String str2, int i, Object obj) {
        if (obj != null) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: v");
            return;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        debugLogger.v(str, objArr, str2);
    }

    static /* synthetic */ void w$default(DebugLogger debugLogger, String str, Object[] objArr, String str2, int i, Object obj) {
        if (obj != null) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: w");
            return;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        debugLogger.w(str, objArr, str2);
    }

    default void d(String str, Object[] objArr, String str2) {
    }

    default void e(String str, Object[] objArr, String str2) {
    }

    default void i(String str, Object[] objArr, String str2) {
    }

    default void v(String str, Object[] objArr, String str2) {
    }

    default void w(String str, Object[] objArr, String str2) {
    }
}
