package com.android.systemui.log;

import android.util.Log;
import com.android.systemui.CoreStartable;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.dump.DumpManagerImpl;
import com.android.systemui.statusbar.commandline.Command;
import com.android.systemui.statusbar.commandline.CommandRegistry;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ClearLogBuffersCommand implements Command, CoreStartable {
    private final CommandRegistry commandRegistry;
    private final DumpManager dumpManager;

    public ClearLogBuffersCommand(DumpManager dumpManager, CommandRegistry commandRegistry) {
        this.dumpManager = dumpManager;
        this.commandRegistry = commandRegistry;
    }

    @Override // com.android.systemui.statusbar.commandline.Command
    public void execute(PrintWriter printWriter, List<String> list) {
        Log.i("ClearLogBuffers", "Clearing all LogBuffers");
        ((DumpManagerImpl) this.dumpManager).clearBuffers();
    }

    @Override // com.android.systemui.statusbar.commandline.Command
    public void help(PrintWriter printWriter) {
        printWriter.print("Clears all LogBuffers in SystemUI");
        printWriter.println();
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        CommandRegistry commandRegistry = this.commandRegistry;
        ClearLogBuffersCommand$$ExternalSyntheticLambda0 clearLogBuffersCommand$$ExternalSyntheticLambda0 = new ClearLogBuffersCommand$$ExternalSyntheticLambda0();
        clearLogBuffersCommand$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        commandRegistry.registerCommand("clear-log-buffers", clearLogBuffersCommand$$ExternalSyntheticLambda0);
    }
}
