package com.android.wm.shell.apptoweb;

import com.android.systemui.broadcast.ActionReceiver$$ExternalSyntheticOutline1;
import com.android.systemui.inputdevice.tutorial.ui.view.KeyboardTouchpadTutorialActivity;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellController;
import java.io.PrintWriter;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class AppToWebShellCommandHandler implements ShellCommandHandler.ShellCommandActionHandler {
    private final AppToWebRepository appToWebRepository;
    private final ShellController shellController;

    public AppToWebShellCommandHandler(AppToWebRepository appToWebRepository, ShellController shellController) {
        this.appToWebRepository = appToWebRepository;
        this.shellController = shellController;
    }

    private final boolean runClearAppToWebFirstRunPromptAcked(String[] strArr, PrintWriter printWriter) {
        if (strArr.length < 2) {
            printWriter.println("Error: package name should be provided as arguments");
            return false;
        }
        String str = strArr[1];
        if (str.length() == 0) {
            printWriter.println("Error: package name cannot be empty");
            return false;
        }
        boolean zAreEqual = Intrinsics.areEqual(str, KeyboardTouchpadTutorialActivity.INTENT_TUTORIAL_SCOPE_ALL);
        AppToWebRepository appToWebRepository = this.appToWebRepository;
        if (zAreEqual) {
            appToWebRepository.clearAllFirstRunPromptAckedPackages(this.shellController.getCurrentUserId());
        } else {
            appToWebRepository.clearFirstRunPromptAckedPackages(this.shellController.getCurrentUserId(), str);
        }
        return true;
    }

    @Override // com.android.wm.shell.sysui.ShellCommandHandler.ShellCommandActionHandler
    public boolean onShellCommand(String[] strArr, PrintWriter printWriter) {
        if (Intrinsics.areEqual(strArr[0], "clearAppToWebFirstRunPromptAcked")) {
            return runClearAppToWebFirstRunPromptAcked(strArr, printWriter);
        }
        ActionReceiver$$ExternalSyntheticOutline1.m("Invalid command: ", strArr[0], printWriter);
        return false;
    }

    @Override // com.android.wm.shell.sysui.ShellCommandHandler.ShellCommandActionHandler
    public void printShellCommandHelp(PrintWriter printWriter, String str) {
        printWriter.println(str + " clearAppToWebFirstRunPromptAcked <packageName|all>");
        printWriter.println(str + "  Clears the remembered first run prompt acked packages for the current user.");
    }
}
