package com.oplus.systemui.statusbar.dagger;

import android.content.Context;
import com.android.systemui.R;
import com.android.systemui.dump.DumpHandler;
import com.android.systemui.navigationbar.NavigationBarGestureEx;
import com.android.systemui.settings.DisplayTracker;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.commandline.CommandRegistry;
import com.android.systemui.statusbar.phone.ui.StatusBarIconList;
import com.oplus.systemui.security.SecurityLockModeManager;
import com.oplus.systemui.statusbar.CommandQueueLogger;
import com.oplus.systemui.statusbar.OplusCommandQueue;
import dagger.Lazy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface CentralSurfacesDependenciesModuleExImpl {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final CommandQueue provideCommandQueue(Context context, DisplayTracker displayTracker, CommandRegistry commandRegistry, DumpHandler dumpHandler, Lazy lazy, SecurityLockModeManager securityLockModeManager, NavigationBarGestureEx navigationBarGestureEx, CommandQueueLogger commandQueueLogger) {
            OplusCommandQueue oplusCommandQueue = new OplusCommandQueue(context, displayTracker, commandRegistry, dumpHandler, lazy, securityLockModeManager, navigationBarGestureEx);
            oplusCommandQueue.addCallback((CommandQueue.Callbacks) commandQueueLogger);
            return oplusCommandQueue;
        }

        public final StatusBarIconList provideStatusBarIconList(Context context) {
            return new StatusBarIconList(context.getResources().getStringArray(R.array.config_statusBarIcons));
        }
    }
}
