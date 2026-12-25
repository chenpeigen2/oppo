package com.coui.component.responsiveui;

import android.util.Log;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__IndentKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ResponsiveUILog {
    private static final String COUI_LOG_FLAG = "COUI";
    public static final ResponsiveUILog INSTANCE = new ResponsiveUILog();
    public static final boolean LOG_ASSERT;
    public static final boolean LOG_DEBUG;
    public static final boolean LOG_ERROR;
    public static final boolean LOG_INFO;
    public static final boolean LOG_SILENT;
    public static final boolean LOG_WARN;

    static {
        boolean zIsLoggable = Log.isLoggable(COUI_LOG_FLAG, 3);
        LOG_DEBUG = zIsLoggable;
        boolean zIsLoggable2 = Log.isLoggable(COUI_LOG_FLAG, 4);
        LOG_INFO = zIsLoggable2;
        boolean zIsLoggable3 = Log.isLoggable(COUI_LOG_FLAG, 5);
        LOG_WARN = zIsLoggable3;
        boolean zIsLoggable4 = Log.isLoggable(COUI_LOG_FLAG, 6);
        LOG_ERROR = zIsLoggable4;
        boolean zIsLoggable5 = Log.isLoggable(COUI_LOG_FLAG, 7);
        LOG_ASSERT = zIsLoggable5;
        LOG_SILENT = (zIsLoggable || zIsLoggable2 || zIsLoggable3 || zIsLoggable4 || zIsLoggable5) ? false : true;
    }

    public final boolean getLOG_ASSERT() {
        return LOG_ASSERT;
    }

    public final boolean getLOG_DEBUG() {
        return LOG_DEBUG;
    }

    public final boolean getLOG_ERROR() {
        return LOG_ERROR;
    }

    public final boolean getLOG_INFO() {
        return LOG_INFO;
    }

    public final boolean getLOG_SILENT() {
        return LOG_SILENT;
    }

    public final boolean getLOG_VERBOSE() {
        return false;
    }

    public final boolean getLOG_WARN() {
        return LOG_WARN;
    }

    public final boolean isLoggable(String str, int i) {
        return Log.isLoggable(str, i);
    }

    public final void logStatus(String str) {
        Intrinsics.areEqual(str, COUI_LOG_FLAG);
        boolean zIsLoggable = Intrinsics.areEqual(str, COUI_LOG_FLAG) ? LOG_DEBUG : Log.isLoggable(str, 3);
        boolean z = Intrinsics.areEqual(str, COUI_LOG_FLAG) ? LOG_INFO : false;
        boolean z2 = Intrinsics.areEqual(str, COUI_LOG_FLAG) ? LOG_WARN : false;
        boolean z3 = Intrinsics.areEqual(str, COUI_LOG_FLAG) ? LOG_ERROR : false;
        boolean z4 = Intrinsics.areEqual(str, COUI_LOG_FLAG) ? LOG_ASSERT : false;
        boolean z5 = Intrinsics.areEqual(str, COUI_LOG_FLAG) ? LOG_SILENT : (zIsLoggable || z || z2 || z3 || z4) ? false : true;
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("\n            Log status for tag: ", str, "\n            VERBOSE: ", false, "\n            DEBUG: ");
        KeyguardLogger$$ExternalSyntheticOutline0.m("\n            INFO: ", "\n            WARN: ", sbM, zIsLoggable, z);
        KeyguardLogger$$ExternalSyntheticOutline0.m("\n            ERROR: ", "\n            ASSERT: ", sbM, z2, z3);
        sbM.append(z4);
        sbM.append("\n            SILENT: ");
        sbM.append(z5);
        sbM.append("\n            ");
        Log.println(7, COUI_LOG_FLAG, StringsKt__IndentKt.trimIndent(sbM.toString()));
    }

    public final void logStatus() {
        logStatus(COUI_LOG_FLAG);
    }
}
