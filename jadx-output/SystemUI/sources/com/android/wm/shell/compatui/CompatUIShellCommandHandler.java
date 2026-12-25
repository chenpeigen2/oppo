package com.android.wm.shell.compatui;

import com.android.wm.shell.dagger.WMSingleton;
import com.android.wm.shell.sysui.ShellCommandHandler;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Objects;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@WMSingleton
/* loaded from: classes4.dex */
public final class CompatUIShellCommandHandler implements ShellCommandHandler.ShellCommandActionHandler {
    private final CompatUIConfiguration mCompatUIConfiguration;
    private final ShellCommandHandler mShellCommandHandler;

    public CompatUIShellCommandHandler(ShellCommandHandler shellCommandHandler, CompatUIConfiguration compatUIConfiguration) {
        this.mShellCommandHandler = shellCommandHandler;
        this.mCompatUIConfiguration = compatUIConfiguration;
    }

    private static boolean invokeOrError(String str, PrintWriter printWriter, Consumer<Boolean> consumer) {
        Boolean boolStrToBoolean = strToBoolean(str);
        if (boolStrToBoolean == null) {
            printWriter.println("Error: expected true, 1, false, 0.");
            return false;
        }
        consumer.accept(boolStrToBoolean);
        return true;
    }

    private static Boolean strToBoolean(String str) {
        str.hashCode();
        switch (str) {
            case "0":
            case "false":
                return Boolean.FALSE;
            case "1":
            case "true":
                return Boolean.TRUE;
            default:
                return null;
        }
    }

    public void onInit() {
        this.mShellCommandHandler.addCommandCallback("compatui", this, this);
    }

    @Override // com.android.wm.shell.sysui.ShellCommandHandler.ShellCommandActionHandler
    public boolean onShellCommand(String[] strArr, PrintWriter printWriter) {
        if (strArr.length != 2) {
            printWriter.println("Invalid command: " + strArr[0]);
            return false;
        }
        String str = strArr[0];
        str.hashCode();
        if (str.equals("reachabilityEducationEnabled")) {
            String str2 = strArr[1];
            CompatUIConfiguration compatUIConfiguration = this.mCompatUIConfiguration;
            Objects.requireNonNull(compatUIConfiguration);
            CompatUIShellCommandHandler$$ExternalSyntheticLambda0 compatUIShellCommandHandler$$ExternalSyntheticLambda0 = new CompatUIShellCommandHandler$$ExternalSyntheticLambda0(1);
            compatUIShellCommandHandler$$ExternalSyntheticLambda0.f$0 = compatUIConfiguration;
            VarHandle.storeStoreFence();
            return invokeOrError(str2, printWriter, compatUIShellCommandHandler$$ExternalSyntheticLambda0);
        }
        if (!str.equals("restartDialogEnabled")) {
            printWriter.println("Invalid command: " + strArr[0]);
            return false;
        }
        String str3 = strArr[1];
        CompatUIConfiguration compatUIConfiguration2 = this.mCompatUIConfiguration;
        Objects.requireNonNull(compatUIConfiguration2);
        CompatUIShellCommandHandler$$ExternalSyntheticLambda0 compatUIShellCommandHandler$$ExternalSyntheticLambda02 = new CompatUIShellCommandHandler$$ExternalSyntheticLambda0(0);
        compatUIShellCommandHandler$$ExternalSyntheticLambda02.f$0 = compatUIConfiguration2;
        VarHandle.storeStoreFence();
        return invokeOrError(str3, printWriter, compatUIShellCommandHandler$$ExternalSyntheticLambda02);
    }

    @Override // com.android.wm.shell.sysui.ShellCommandHandler.ShellCommandActionHandler
    public void printShellCommandHelp(PrintWriter printWriter, String str) {
        printWriter.println(str + "restartDialogEnabled [0|false|1|true]");
        printWriter.println(str + "  Enable/Disable the restart education dialog for Size Compat Mode");
        printWriter.println(str + "reachabilityEducationEnabled [0|false|1|true]");
        printWriter.println(str + "  Enable/Disable the restart education dialog for letterbox reachability");
        printWriter.println(str + "  Disable the restart education dialog for letterbox reachability");
    }
}
