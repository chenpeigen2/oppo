package com.android.wm.shell.desktopmode;

import com.android.systemui.broadcast.ActionReceiver$$ExternalSyntheticOutline1;
import com.android.wm.shell.desktopmode.DesktopModeEventLogger;
import com.android.wm.shell.desktopmode.homescreenpeeking.DesktopHomeScreenPeekController;
import com.android.wm.shell.shared.desktopmode.DesktopModeTransitionSource;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.FocusTransitionObserver;
import java.io.PrintWriter;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DesktopModeShellCommandHandler implements ShellCommandHandler.ShellCommandActionHandler {
    private final Optional<DesktopTasksController> controller;
    private final DesktopHomeScreenPeekController desktopHomeScreenPeekController;
    private final FocusTransitionObserver focusTransitionObserver;
    private final ShellCommandHandler shellCommandHandler;
    private final ShellController shellController;
    private final DesktopUserRepositories userRepositories;

    public DesktopModeShellCommandHandler(Optional<DesktopTasksController> optional, FocusTransitionObserver focusTransitionObserver, DesktopUserRepositories desktopUserRepositories, ShellController shellController, ShellDesktopState shellDesktopState, ShellCommandHandler shellCommandHandler, ShellInit shellInit, DesktopHomeScreenPeekController desktopHomeScreenPeekController) {
        this.controller = optional;
        this.focusTransitionObserver = focusTransitionObserver;
        this.userRepositories = desktopUserRepositories;
        this.shellController = shellController;
        this.shellCommandHandler = shellCommandHandler;
        this.desktopHomeScreenPeekController = desktopHomeScreenPeekController;
        if (shellDesktopState.canEnterDesktopMode()) {
            shellInit.addInitCallback(new Runnable() { // from class: com.android.wm.shell.desktopmode.DesktopModeShellCommandHandler.1
                @Override // java.lang.Runnable
                public final void run() {
                    DesktopModeShellCommandHandler.this.onInit();
                }
            }, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onInit() {
        this.shellCommandHandler.addCommandCallback("desktopmode", this, this);
    }

    private final boolean printInvalidCommandAndShowHelp(String[] strArr, PrintWriter printWriter) {
        if (strArr.length == 0) {
            printWriter.println("No command provided.");
        } else {
            ActionReceiver$$ExternalSyntheticOutline1.m("Invalid command: ", strArr[0], printWriter);
        }
        printShellCommandHelp(printWriter, "    ");
        return false;
    }

    private final boolean runActivateDesk(String[] strArr, PrintWriter printWriter) throws NumberFormatException {
        if (strArr.length < 2) {
            printWriter.println("Error: desk id should be provided as arguments");
            return false;
        }
        try {
            DesktopTasksController.activateDesk$default(this.controller.get(), Integer.parseInt(strArr[1]), 0, null, null, DesktopModeEventLogger.Companion.EnterReason.ADB_COMMAND, 14, null);
            return true;
        } catch (NumberFormatException unused) {
            printWriter.println("Error: desk id should be an integer");
            return false;
        }
    }

    private final boolean runCanCreateDesk(String[] strArr, PrintWriter printWriter) throws NumberFormatException {
        if (strArr.length < 2) {
            printWriter.println("Error: displayId should be provided as an argument");
            return false;
        }
        try {
            Integer.parseInt(strArr[1]);
            printWriter.println("Not implemented.");
            return false;
        } catch (NumberFormatException unused) {
            printWriter.println("Error: display id should be an integer");
            return false;
        }
    }

    private final boolean runClearAllRememberedBounds(String[] strArr, PrintWriter printWriter) {
        this.userRepositories.getProfile(this.shellController.getCurrentUserId()).clearAllRememberedBoundsRatio();
        return true;
    }

    private final boolean runClearRememberedBounds(String[] strArr, PrintWriter printWriter) {
        if (strArr.length < 2) {
            printWriter.println("Error: package name should be provided as arguments");
            return false;
        }
        String str = strArr[1];
        if (str.length() == 0) {
            printWriter.println("Error: package name cannot be empty");
            return false;
        }
        this.userRepositories.getProfile(this.shellController.getCurrentUserId()).clearRememberedBoundsRatio(str);
        return true;
    }

    private final boolean runCreateDesk(String[] strArr, PrintWriter printWriter) throws NumberFormatException {
        if (strArr.length < 2) {
            printWriter.println("Error: desk id should be provided as arguments");
            return false;
        }
        try {
            DesktopTasksController.createDesk$default(this.controller.get(), Integer.parseInt(strArr[1]), 0, false, false, null, null, 62, null);
            return true;
        } catch (NumberFormatException unused) {
            printWriter.println("Error: display id should be an integer");
            return false;
        }
    }

    private final boolean runGetActiveDeskId(String[] strArr, PrintWriter printWriter) throws NumberFormatException {
        if (strArr.length < 2) {
            printWriter.println("Error: task id should be provided as arguments");
            return false;
        }
        try {
            Integer.parseInt(strArr[1]);
            printWriter.println("Not implemented.");
            return false;
        } catch (NumberFormatException unused) {
            printWriter.println("Error: display id should be an integer");
            return false;
        }
    }

    private final boolean runMoveTaskOutOfDesk(String[] strArr, PrintWriter printWriter) throws NumberFormatException {
        if (strArr.length < 2) {
            printWriter.println("Error: task id should be provided as arguments");
            return false;
        }
        try {
            DesktopTasksController.moveToFullscreen$default(this.controller.get(), Integer.parseInt(strArr[1]), DesktopModeTransitionSource.ADB_COMMAND, null, 4, null);
            return true;
        } catch (NumberFormatException unused) {
            printWriter.println("Error: task id should be an integer");
            return false;
        }
    }

    private final boolean runMoveTaskToDesk(String[] strArr, PrintWriter printWriter) throws NumberFormatException {
        if (strArr.length < 2) {
            printWriter.println("Error: task id should be provided as arguments");
            return false;
        }
        try {
            int globallyFocusedTaskId = Integer.parseInt(strArr[1]);
            if (globallyFocusedTaskId == 0) {
                globallyFocusedTaskId = this.focusTransitionObserver.getGloballyFocusedTaskId();
            }
            int i = globallyFocusedTaskId;
            if (i == -1) {
                printWriter.println("Error: no appropriate task found");
                return false;
            }
            if (strArr.length < 3) {
                printWriter.println("Error: desk id should be provided as arguments");
                return false;
            }
            try {
                DesktopTasksController.moveTaskToDesk$default(this.controller.get(), i, Integer.parseInt(strArr[2]), 0, null, DesktopModeTransitionSource.ADB_COMMAND, null, null, null, 236, null);
                return true;
            } catch (NumberFormatException unused) {
                printWriter.println("Error: desk id should be an integer");
                return false;
            }
        } catch (NumberFormatException unused2) {
            printWriter.println("Error: task id should be an integer");
            return false;
        }
    }

    private final boolean runMoveTaskToFront(String[] strArr, PrintWriter printWriter) throws NumberFormatException {
        if (strArr.length < 2) {
            printWriter.println("Error: task id should be provided as arguments");
            return false;
        }
        try {
            DesktopTasksController.moveTaskToFront$default(this.controller.get(), Integer.parseInt(strArr[1]), 0, null, DesktopModeEventLogger.Companion.UnminimizeReason.UNKNOWN, 2, null);
            return true;
        } catch (NumberFormatException unused) {
            printWriter.println("Error: task id should be an integer");
            return false;
        }
    }

    private final boolean runMoveToNextDisplay(String[] strArr, PrintWriter printWriter) throws NumberFormatException {
        int globallyFocusedTaskId;
        if (strArr.length < 2) {
            globallyFocusedTaskId = this.focusTransitionObserver.getGloballyFocusedTaskId();
        } else {
            try {
                globallyFocusedTaskId = Integer.parseInt(strArr[1]);
            } catch (NumberFormatException unused) {
                printWriter.println("Error: task id should be an integer");
                return false;
            }
        }
        int i = globallyFocusedTaskId;
        if (i == -1) {
            printWriter.println("Error: no appropriate task found");
            return false;
        }
        DesktopTasksController.moveToNextDisplay$default(this.controller.get(), i, DesktopModeEventLogger.Companion.EnterReason.ADB_COMMAND, null, 4, null);
        return true;
    }

    private final boolean runPeekHomeScreen(String[] strArr, PrintWriter printWriter) {
        printWriter.println("Not supported.");
        return false;
    }

    private final boolean runRemoveAllDesks(String[] strArr, PrintWriter printWriter) {
        DesktopTasksController.removeAllDesks$default(this.controller.get(), 0, DesktopModeEventLogger.Companion.ExitReason.ADB_COMMAND_EXIT, true, false, 1, null);
        return false;
    }

    private final boolean runRemoveDesk(String[] strArr, PrintWriter printWriter) throws NumberFormatException {
        if (strArr.length < 2) {
            printWriter.println("Error: desk id should be provided as arguments");
            return false;
        }
        try {
            DesktopTasksController.removeDesk$default(this.controller.get(), Integer.parseInt(strArr[1]), 0, DesktopModeEventLogger.Companion.ExitReason.ADB_COMMAND_EXIT, true, false, false, 34, null);
            return true;
        } catch (NumberFormatException unused) {
            printWriter.println("Error: desk id should be an integer");
            return false;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @Override // com.android.wm.shell.sysui.ShellCommandHandler.ShellCommandActionHandler
    public boolean onShellCommand(String[] strArr, PrintWriter printWriter) {
        if (strArr.length == 0) {
            return printInvalidCommandAndShowHelp(strArr, printWriter);
        }
        String str = strArr[0];
        switch (str.hashCode()) {
            case -1839711158:
                if (str.equals("moveTaskToDesk")) {
                    return runMoveTaskToDesk(strArr, printWriter);
                }
                break;
            case -1730550360:
                if (str.equals("moveTaskOutOfDesk")) {
                    return runMoveTaskOutOfDesk(strArr, printWriter);
                }
                break;
            case -1686444368:
                if (str.equals("getActiveDeskId")) {
                    return runGetActiveDeskId(strArr, printWriter);
                }
                break;
            case -1316098571:
                if (str.equals("clearAllRememberedBounds")) {
                    return runClearAllRememberedBounds(strArr, printWriter);
                }
                break;
            case -1195207124:
                if (str.equals("activateDesk")) {
                    return runActivateDesk(strArr, printWriter);
                }
                break;
            case -1194240360:
                if (str.equals("moveTaskToFront")) {
                    return runMoveTaskToFront(strArr, printWriter);
                }
                break;
            case -430471634:
                if (str.equals("clearRememberedBounds")) {
                    return runClearRememberedBounds(strArr, printWriter);
                }
                break;
            case -374927963:
                if (str.equals("canCreateDesk")) {
                    return runCanCreateDesk(strArr, printWriter);
                }
                break;
            case 3436891:
                if (str.equals("peek")) {
                    return runPeekHomeScreen(strArr, printWriter);
                }
                break;
            case 178446461:
                if (str.equals("removeAllDesks")) {
                    return runRemoveAllDesks(strArr, printWriter);
                }
                break;
            case 1098090813:
                if (str.equals("removeDesk")) {
                    return runRemoveDesk(strArr, printWriter);
                }
                break;
            case 1368733109:
                if (str.equals("createDesk")) {
                    return runCreateDesk(strArr, printWriter);
                }
                break;
            case 1591557251:
                if (str.equals("moveToNextDisplay")) {
                    return runMoveToNextDisplay(strArr, printWriter);
                }
                break;
        }
        return printInvalidCommandAndShowHelp(strArr, printWriter);
    }

    @Override // com.android.wm.shell.sysui.ShellCommandHandler.ShellCommandActionHandler
    public void printShellCommandHelp(PrintWriter printWriter, String str) {
        printWriter.println(str + " moveTaskToDesk <taskId|0> <deskId>");
        printWriter.println(str + "  Move a task with given id to the given desk and activate it. TaskId 0 means focused task on the default display.");
        printWriter.println(str + " moveToNextDisplay <taskId>");
        printWriter.println(str + "  Move a task with given id to next display.");
        printWriter.println(str + " createDesk <displayId>");
        printWriter.println(str + "  Creates a desk on the given display.");
        printWriter.println(str + " activateDesk <deskId>");
        printWriter.println(str + "  Activates the given desk.");
        printWriter.println(str + " removeDesk <deskId> ");
        printWriter.println(str + "  Removes the given desk and all of its windows.");
        printWriter.println(str + " removeAllDesks");
        printWriter.println(str + "  Removes all the desks and their windows across all displays");
        printWriter.println(str + " moveTaskToFront <taskId>");
        printWriter.println(str + "  Moves a task in front of its siblings.");
        printWriter.println(str + " moveTaskOutOfDesk <taskId>");
        printWriter.println(str + "  Moves the given desktop task out of the desk into fullscreen mode.");
        printWriter.println(str + " canCreateDesk <displayId>");
        printWriter.println(str + "  Whether creating a new desk in the given display is allowed.");
        printWriter.println(str + " getActivateDeskId <displayId>");
        printWriter.println(str + "  Print the id of the active desk in the given display.");
        printWriter.println(str + " clearRememberedBounds <packageName>");
        printWriter.println(str + "  Clears the remembered bounds for the given package.");
        printWriter.println(str + " clearAllRememberedBounds");
        printWriter.println(str + "  Clears the remembered bounds for all packages.");
        printWriter.println(str + " peek");
        printWriter.println(str + "  Peeks the home screen by moving desktop tasks to sides of the screen.");
    }
}
