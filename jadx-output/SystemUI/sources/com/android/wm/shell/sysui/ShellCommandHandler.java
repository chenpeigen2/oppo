package com.android.wm.shell.sysui;

import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.systemui.broadcast.ActionReceiver$$ExternalSyntheticOutline1;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.Iterator;
import java.util.TreeMap;
import java.util.function.BiConsumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ShellCommandHandler {
    private static final String TAG = "ShellCommandHandler";
    private final TreeMap<String, BiConsumer<PrintWriter, String>> mDumpables = new TreeMap<>();
    private final TreeMap<String, ShellCommandActionHandler> mCommands = new TreeMap<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface ShellCommandActionHandler {
        boolean onShellCommand(String[] strArr, PrintWriter printWriter);

        void printShellCommandHelp(PrintWriter printWriter, String str);
    }

    private boolean runHelp(PrintWriter printWriter) {
        printWriter.println("Window Manager Shell commands:");
        for (String str : this.mCommands.keySet()) {
            ActionReceiver$$ExternalSyntheticOutline1.m("  ", str, printWriter);
            this.mCommands.get(str).printShellCommandHelp(printWriter, "    ");
        }
        printWriter.println("  help");
        printWriter.println("      Print this help text.");
        return true;
    }

    public <T> void addCommandCallback(String str, ShellCommandActionHandler shellCommandActionHandler, T t) {
        this.mCommands.put(str, shellCommandActionHandler);
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_INIT_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_INIT, -7021501875761171703L, 0L, String.valueOf(str), t.getClass().getSimpleName());
        }
    }

    public <T> void addDumpCallback(BiConsumer<PrintWriter, String> biConsumer, T t) {
        this.mDumpables.put(t.getClass().getSimpleName(), biConsumer);
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_INIT_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_INIT, 5564691995529851186L, 0L, t.getClass().getSimpleName());
        }
    }

    public void dump(PrintWriter printWriter) {
        Iterator<String> it = this.mDumpables.keySet().iterator();
        while (it.hasNext()) {
            this.mDumpables.get(it.next()).accept(printWriter, "");
            printWriter.println();
        }
    }

    public boolean handleCommand(String[] strArr, PrintWriter printWriter) {
        if (strArr.length < 2) {
            return false;
        }
        String str = strArr[1];
        if (str.toLowerCase().equals("help")) {
            return runHelp(printWriter);
        }
        if (!this.mCommands.containsKey(str)) {
            return false;
        }
        this.mCommands.get(strArr[1]).onShellCommand((String[]) Arrays.copyOfRange(strArr, 2, strArr.length), printWriter);
        return true;
    }
}
