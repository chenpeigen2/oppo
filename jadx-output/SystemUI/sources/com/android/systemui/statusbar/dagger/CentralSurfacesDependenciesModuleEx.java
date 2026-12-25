package com.android.systemui.statusbar.dagger;

import android.content.Context;
import com.android.systemui.R;
import com.android.systemui.dump.DumpHandler;
import com.android.systemui.settings.DisplayTracker;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.commandline.CommandRegistry;
import com.android.systemui.statusbar.phone.ui.StatusBarIconList;
import dagger.Lazy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface CentralSurfacesDependenciesModuleEx {
    static CommandQueue provideCommandQueue(Context context, DisplayTracker displayTracker, CommandRegistry commandRegistry, DumpHandler dumpHandler, Lazy lazy) {
        return new CommandQueue(context, displayTracker, commandRegistry, dumpHandler, lazy);
    }

    static StatusBarIconList provideStatusBarIconList(Context context) {
        return new StatusBarIconList(context.getResources().getStringArray(R.array.config_statusBarIcons));
    }
}
