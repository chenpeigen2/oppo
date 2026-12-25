package com.android.systemui.statusbar.notification.row;

import android.util.IndentingPrintWriter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract /* synthetic */ class RowInflaterTask$$ExternalSyntheticOutline0 {
    public static StringBuilder m(StringBuilder sb, boolean z, IndentingPrintWriter indentingPrintWriter, String str) {
        sb.append(z);
        indentingPrintWriter.print(sb.toString());
        return new StringBuilder(str);
    }

    public static String m(String str, Throwable th) {
        return str + th;
    }

    public static String m(String str, Exception exc) {
        return str + exc;
    }
}
