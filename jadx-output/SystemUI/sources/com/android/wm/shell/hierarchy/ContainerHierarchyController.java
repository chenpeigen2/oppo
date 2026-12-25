package com.android.wm.shell.hierarchy;

import android.window.DisplayAreaInfo;
import android.window.WindowContainerTransaction;
import com.android.wm.shell.common.DisplayChangeController;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.hierarchy.updates.HierarchyUpdateRequester;
import com.android.wm.shell.hierarchy.utils.HierarchyDebugUtils;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellInit;
import java.io.PrintWriter;
import java.util.function.BiConsumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ContainerHierarchyController implements DisplayChangeController.OnDisplayChangingListener {
    private final DisplayController displayController;
    private final ContainerHierarchy hierarchy;
    private final ShellCommandHandler shellCommandHandler;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.hierarchy.ContainerHierarchyController$1, reason: invalid class name */
    final /* synthetic */ class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ContainerHierarchyController.this.onInit();
        }
    }

    public ContainerHierarchyController(ShellInit shellInit, ShellCommandHandler shellCommandHandler, DisplayController displayController, ContainerHierarchy containerHierarchy) {
        this.shellCommandHandler = shellCommandHandler;
        this.displayController = displayController;
        this.hierarchy = containerHierarchy;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void dump(PrintWriter printWriter, String str) {
        printWriter.println(str + "ContainerHierarchy");
        printWriter.println(HierarchyDebugUtils.Companion.getHierarchyDump$default(HierarchyDebugUtils.Companion, this.hierarchy, null, 2, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onInit() {
        this.shellCommandHandler.addDumpCallback(new BiConsumer() { // from class: com.android.wm.shell.hierarchy.ContainerHierarchyController.onInit.1
            @Override // java.util.function.BiConsumer
            public final void accept(PrintWriter printWriter, String str) {
                ContainerHierarchyController.this.dump(printWriter, str);
            }
        }, this);
        this.displayController.addDisplayChangingController(this);
    }

    @Override // com.android.wm.shell.common.DisplayChangeController.OnDisplayChangingListener
    public void onDisplayChange(int i, int i2, int i3, DisplayAreaInfo displayAreaInfo, WindowContainerTransaction windowContainerTransaction) {
        HierarchyUpdateRequester update = this.hierarchy.getUpdate();
        windowContainerTransaction.getClass();
        update.updateDisplay(i, windowContainerTransaction);
    }
}
