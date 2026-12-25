package com.android.wm.shell.hierarchy;

import com.android.systemui.broadcast.ActionReceiver$$ExternalSyntheticOutline1;
import com.android.wm.shell.hierarchy.modes.FormFactorModes;
import com.android.wm.shell.hierarchy.modes.Mode;
import com.android.wm.shell.hierarchy.utils.HierarchyDebugUtils;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellInit;
import java.io.PrintWriter;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ContainerHierarchyCommandHandler implements ShellCommandHandler.ShellCommandActionHandler {
    private final FormFactorModes formFactorModes;
    private final ContainerHierarchy hierarchy;
    private final ShellCommandHandler shellCommandHandler;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.hierarchy.ContainerHierarchyCommandHandler$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    final /* synthetic */ class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ContainerHierarchyCommandHandler.this.onInit();
        }
    }

    public ContainerHierarchyCommandHandler(ContainerHierarchy containerHierarchy, FormFactorModes formFactorModes, ShellInit shellInit, ShellCommandHandler shellCommandHandler) {
        this.hierarchy = containerHierarchy;
        this.formFactorModes = formFactorModes;
        this.shellCommandHandler = shellCommandHandler;
    }

    private final boolean callMode(List<String> list, PrintWriter printWriter) {
        Object next;
        if (list.size() < 2) {
            printWriter.println("Not enough args, need <mode id> and <action>");
            return false;
        }
        String str = (String) CollectionsKt__MutableCollectionsKt.removeFirst(list);
        int globallyFocusedDisplayId = this.hierarchy.getRoot().rootProps().getFocusState().getGloballyFocusedDisplayId();
        Iterator<T> it = this.formFactorModes.getAvailableModesForDisplay(globallyFocusedDisplayId).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((Mode) next).getId(), str)) {
                break;
            }
        }
        Mode mode = (Mode) next;
        if (mode != null) {
            mode.onShellCommand(globallyFocusedDisplayId, list, printWriter);
            return true;
        }
        printWriter.println("No available mode on disp=" + globallyFocusedDisplayId + " with id=" + str);
        return false;
    }

    private final boolean dumpContainerHierarchy(PrintWriter printWriter) {
        printWriter.println(HierarchyDebugUtils.Companion.getHierarchyDump$default(HierarchyDebugUtils.Companion, this.hierarchy, null, 2, null));
        return true;
    }

    private final boolean listModes(PrintWriter printWriter) {
        List<Mode> availableModesForDisplay = this.formFactorModes.getAvailableModesForDisplay(this.hierarchy.getRoot().rootProps().getFocusState().getGloballyFocusedDisplayId());
        printWriter.println("Modes:");
        Iterator<Mode> it = availableModesForDisplay.iterator();
        while (it.hasNext()) {
            ActionReceiver$$ExternalSyntheticOutline1.m("  ", it.next().getId(), printWriter);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onInit() {
        this.shellCommandHandler.addCommandCallback("hierarchy", this, this);
    }

    @Override // com.android.wm.shell.sysui.ShellCommandHandler.ShellCommandActionHandler
    public boolean onShellCommand(String[] strArr, PrintWriter printWriter) {
        strArr.getClass();
        if (strArr.length == 0) {
            return false;
        }
        List listFilterNotNull = ArraysKt___ArraysKt.filterNotNull(strArr);
        String str = (String) listFilterNotNull.get(0);
        int iHashCode = str.hashCode();
        if (iHashCode != 3095028) {
            if (iHashCode != 3357091) {
                if (iHashCode == 104069936 && str.equals("modes")) {
                    printWriter.getClass();
                    return listModes(printWriter);
                }
            } else if (str.equals("mode")) {
                List<String> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt___CollectionsKt.drop(listFilterNotNull, 1));
                printWriter.getClass();
                return callMode(mutableList, printWriter);
            }
        } else if (str.equals("dump")) {
            printWriter.getClass();
            return dumpContainerHierarchy(printWriter);
        }
        return false;
    }

    @Override // com.android.wm.shell.sysui.ShellCommandHandler.ShellCommandActionHandler
    public void printShellCommandHelp(PrintWriter printWriter, String str) {
        printWriter.getClass();
        printWriter.println(str + "modes");
        printWriter.println(str + "   Lists all available modes for the focused display");
        printWriter.println(str + "mode <mode id> <action> <args>...");
        printWriter.println(str + "   Calls the given mode on the focused display with the given arguments");
        printWriter.println(str + "dump");
        printWriter.println(str + "   Dumps the container hierarchy");
    }
}
