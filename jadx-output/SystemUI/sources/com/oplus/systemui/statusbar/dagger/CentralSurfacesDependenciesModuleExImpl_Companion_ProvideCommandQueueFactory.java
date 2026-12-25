package com.oplus.systemui.statusbar.dagger;

import android.content.Context;
import com.android.systemui.dump.DumpHandler;
import com.android.systemui.navigationbar.NavigationBarGestureEx;
import com.android.systemui.settings.DisplayTracker;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.commandline.CommandRegistry;
import com.oplus.systemui.security.SecurityLockModeManager;
import com.oplus.systemui.statusbar.CommandQueueLogger;
import dagger.Lazy;
import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class CentralSurfacesDependenciesModuleExImpl_Companion_ProvideCommandQueueFactory implements Factory {
    public static CommandQueue provideCommandQueue(Context context, DisplayTracker displayTracker, CommandRegistry commandRegistry, DumpHandler dumpHandler, Lazy lazy, SecurityLockModeManager securityLockModeManager, NavigationBarGestureEx navigationBarGestureEx, CommandQueueLogger commandQueueLogger) {
        CommandQueue commandQueueProvideCommandQueue = CentralSurfacesDependenciesModuleExImpl.Companion.provideCommandQueue(context, displayTracker, commandRegistry, dumpHandler, lazy, securityLockModeManager, navigationBarGestureEx, commandQueueLogger);
        commandQueueProvideCommandQueue.getClass();
        return commandQueueProvideCommandQueue;
    }
}
