package com.android.wm.shell.bubbles.util;

import android.os.RemoteException;
import com.android.systemui.broadcast.ActionReceiver$$ExternalSyntheticOutline1;
import com.android.wm.shell.bubbles.BubbleController;
import com.android.wm.shell.sysui.ShellCommandHandler;
import java.io.PrintWriter;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class BubbleShellCommandHandler implements ShellCommandHandler.ShellCommandActionHandler {
    private final BubbleController bubbleController;

    public BubbleShellCommandHandler(BubbleController bubbleController) {
        this.bubbleController = bubbleController;
    }

    private final boolean runRemoveAll(PrintWriter printWriter) {
        try {
            this.bubbleController.getMainExecutor();
            this.bubbleController.removeAllBubbles(7);
            return true;
        } catch (RemoteException e) {
            printWriter.println("Exception while removing all bubbles");
            e.printStackTrace(printWriter);
            return false;
        }
    }

    @Override // com.android.wm.shell.sysui.ShellCommandHandler.ShellCommandActionHandler
    public boolean onShellCommand(String[] strArr, PrintWriter printWriter) {
        if (Intrinsics.areEqual(strArr[0], "removeAll")) {
            return runRemoveAll(printWriter);
        }
        ActionReceiver$$ExternalSyntheticOutline1.m("Invalid command: ", strArr[0], printWriter);
        return false;
    }

    @Override // com.android.wm.shell.sysui.ShellCommandHandler.ShellCommandActionHandler
    public void printShellCommandHelp(PrintWriter printWriter, String str) {
        printWriter.println(str + "removeAll");
        printWriter.println(str + "  Removes all active bubbles");
    }
}
