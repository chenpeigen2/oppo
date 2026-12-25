package com.android.systemui.statusbar.commandline;

import android.util.IndentingPrintWriter;
import java.io.PrintWriter;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class ParseableCommandKt {
    public static final void indented(IndentingPrintWriter indentingPrintWriter, Function0 function0) {
        indentingPrintWriter.increaseIndent();
        function0.invoke();
        indentingPrintWriter.decreaseIndent();
    }

    public static final void printBoxed(PrintWriter printWriter, String str) {
        int length = str.length() + 2;
        printWriter.println("┌" + StringsKt__StringsJVMKt.repeat("─", length) + "┐");
        printWriter.println("│ " + str + " │");
        printWriter.println("└" + StringsKt__StringsJVMKt.repeat("─", length) + "┘");
    }

    public static final void printDoubleBoxed(PrintWriter printWriter, String str) {
        int length = str.length() + 2;
        printWriter.println("╔" + StringsKt__StringsJVMKt.repeat("═", length) + "╗");
        printWriter.println("║ " + str + " ║");
        printWriter.println("╚" + StringsKt__StringsJVMKt.repeat("═", length) + "╝");
    }
}
