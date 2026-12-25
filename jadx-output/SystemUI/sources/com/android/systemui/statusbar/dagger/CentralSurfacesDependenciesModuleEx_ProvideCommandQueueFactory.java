package com.android.systemui.statusbar.dagger;

import android.content.Context;
import com.android.systemui.dump.DumpHandler;
import com.android.systemui.settings.DisplayTracker;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.commandline.CommandRegistry;
import dagger.Lazy;
import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class CentralSurfacesDependenciesModuleEx_ProvideCommandQueueFactory implements Factory {
    public static CommandQueue provideCommandQueue(Context context, DisplayTracker displayTracker, CommandRegistry commandRegistry, DumpHandler dumpHandler, Lazy lazy) {
        CommandQueue commandQueueProvideCommandQueue = CentralSurfacesDependenciesModuleEx.provideCommandQueue(context, displayTracker, commandRegistry, dumpHandler, lazy);
        commandQueueProvideCommandQueue.getClass();
        return commandQueueProvideCommandQueue;
    }
}
