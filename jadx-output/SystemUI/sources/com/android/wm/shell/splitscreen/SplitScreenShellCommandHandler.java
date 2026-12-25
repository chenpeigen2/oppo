package com.android.wm.shell.splitscreen;

import com.android.wm.shell.sysui.ShellCommandHandler;
import java.io.PrintWriter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class SplitScreenShellCommandHandler implements ShellCommandHandler.ShellCommandActionHandler {
    private final SplitScreenController mController;

    public SplitScreenShellCommandHandler(SplitScreenController splitScreenController) {
        this.mController = splitScreenController;
    }

    private boolean runExitSplitScreen(String[] strArr, PrintWriter printWriter) throws NumberFormatException {
        if (strArr.length < 2) {
            printWriter.println("Error: task id should be provided as arguments");
            return false;
        }
        this.mController.exitSplitScreen(Integer.parseInt(strArr[1]), 0);
        return true;
    }

    private boolean runMoveToSideStage(String[] strArr, PrintWriter printWriter) {
        if (strArr.length < 3) {
            printWriter.println("Error: task id should be provided as arguments");
            return false;
        }
        this.mController.moveToSideStage(new Integer(strArr[1]).intValue(), strArr.length > 2 ? new Integer(strArr[2]).intValue() : 1);
        return true;
    }

    private boolean runSetSideStagePosition(String[] strArr, PrintWriter printWriter) {
        if (strArr.length < 2) {
            printWriter.println("Error: side stage position should be provided as arguments");
            return false;
        }
        this.mController.setSideStagePosition(new Integer(strArr[1]).intValue());
        return true;
    }

    private boolean runSwitchSplitPosition() {
        this.mController.switchSplitPosition("shellCommand");
        return true;
    }

    @Override // com.android.wm.shell.sysui.ShellCommandHandler.ShellCommandActionHandler
    public boolean onShellCommand(String[] strArr, PrintWriter printWriter) {
        String str = strArr[0];
        str.hashCode();
        switch (str) {
            case "switchSplitPosition":
                return runSwitchSplitPosition();
            case "moveToSideStage":
                return runMoveToSideStage(strArr, printWriter);
            case "setSideStagePosition":
                return runSetSideStagePosition(strArr, printWriter);
            case "exitSplitScreen":
                return runExitSplitScreen(strArr, printWriter);
            default:
                printWriter.println("Invalid command: " + strArr[0]);
                return false;
        }
    }

    @Override // com.android.wm.shell.sysui.ShellCommandHandler.ShellCommandActionHandler
    public void printShellCommandHelp(PrintWriter printWriter, String str) {
        printWriter.println(str + "moveToSideStage <taskId> <SideStagePosition>");
        printWriter.println(str + "  Move a task with given id in split-screen mode.");
        printWriter.println(str + "setSideStagePosition <SideStagePosition>");
        printWriter.println(str + "  Sets the position of the side-stage.");
        printWriter.println(str + "switchSplitPosition");
        printWriter.println(str + "  Reverses the split.");
        printWriter.println(str + "exitSplitScreen <taskId>");
        printWriter.println(str + "  Exits split screen and leaves the provided split task on top.");
    }
}
