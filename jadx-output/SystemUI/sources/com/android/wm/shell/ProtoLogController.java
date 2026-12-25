package com.android.wm.shell;

import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.internal.protolog.common.IProtoLog;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellInit;
import com.oplus.channel.client.data.Action;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class ProtoLogController implements ShellCommandHandler.ShellCommandActionHandler {
    private final ShellCommandHandler mShellCommandHandler;
    private final IProtoLog mShellProtoLog;

    public ProtoLogController(ShellInit shellInit, ShellCommandHandler shellCommandHandler) {
        ProtoLogController$$ExternalSyntheticLambda1 protoLogController$$ExternalSyntheticLambda1 = new ProtoLogController$$ExternalSyntheticLambda1();
        protoLogController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(protoLogController$$ExternalSyntheticLambda1, this);
        this.mShellCommandHandler = shellCommandHandler;
        this.mShellProtoLog = ProtoLogImpl_938057023.getSingleInstance();
    }

    public void onInit() {
        this.mShellCommandHandler.addCommandCallback("protolog", this, this);
    }

    @Override // com.android.wm.shell.sysui.ShellCommandHandler.ShellCommandActionHandler
    public boolean onShellCommand(String[] strArr, PrintWriter printWriter) {
        ProtoLogController$$ExternalSyntheticLambda0 protoLogController$$ExternalSyntheticLambda0;
        Objects.requireNonNull(printWriter);
        protoLogController$$ExternalSyntheticLambda0 = new ProtoLogController$$ExternalSyntheticLambda0();
        protoLogController$$ExternalSyntheticLambda0.f$0 = printWriter;
        VarHandle.storeStoreFence();
        String str = strArr[0];
        str.hashCode();
        switch (str) {
            case "enable-text":
                String[] strArr2 = (String[]) Arrays.copyOfRange(strArr, 1, strArr.length);
                if (this.mShellProtoLog.startLoggingToLogcat(strArr2, protoLogController$$ExternalSyntheticLambda0) != 0) {
                    return false;
                }
                printWriter.println("Starting logging on groups: " + Arrays.toString(strArr2));
                return true;
            case "enable":
                return this.mShellProtoLog.startLoggingToLogcat((String[]) Arrays.copyOfRange(strArr, 1, strArr.length), protoLogController$$ExternalSyntheticLambda0) == 0;
            case "disable-text":
                String[] strArr3 = (String[]) Arrays.copyOfRange(strArr, 1, strArr.length);
                if (this.mShellProtoLog.stopLoggingToLogcat(strArr3, protoLogController$$ExternalSyntheticLambda0) != 0) {
                    return false;
                }
                printWriter.println("Stopping logging on groups: " + Arrays.toString(strArr3));
                return true;
            case "status":
                printWriter.println("(Deprecated) legacy command. Use Perfetto commands instead.");
                return false;
            case "save-for-bugreport":
                printWriter.println("(Deprecated) legacy command");
                return false;
            case "stop":
                printWriter.println("(Deprecated) legacy command. Use Perfetto commands instead.");
                return false;
            case "start":
                printWriter.println("(Deprecated) legacy command. Use Perfetto commands instead.");
                return false;
            case "disable":
                return this.mShellProtoLog.stopLoggingToLogcat((String[]) Arrays.copyOfRange(strArr, 1, strArr.length), protoLogController$$ExternalSyntheticLambda0) == 0;
            default:
                printWriter.println("Invalid command: " + strArr[0]);
                printShellCommandHelp(printWriter, "");
                return false;
        }
    }

    @Override // com.android.wm.shell.sysui.ShellCommandHandler.ShellCommandActionHandler
    public void printShellCommandHelp(PrintWriter printWriter, String str) {
        printWriter.println(str + "status");
        printWriter.println(str + "  Get current ProtoLog status.");
        printWriter.println(str + Action.LIFE_CIRCLE_VALUE_START);
        printWriter.println(str + "  Start proto logging.");
        printWriter.println(str + Action.LIFE_CIRCLE_VALUE_STOP);
        printWriter.println(str + "  Stop proto logging and flush to file.");
        printWriter.println(str + "enable [group...]");
        printWriter.println(str + "  Enable proto logging for given groups.");
        printWriter.println(str + "disable [group...]");
        printWriter.println(str + "  Disable proto logging for given groups.");
        printWriter.println(str + "enable-text [group...]");
        printWriter.println(str + "  Enable logcat logging for given groups.");
        printWriter.println(str + "disable-text [group...]");
        printWriter.println(str + "  Disable logcat logging for given groups.");
        printWriter.println(str + "save-for-bugreport");
        printWriter.println(str + "  Flush proto logging to file, only if it's enabled.");
    }
}
