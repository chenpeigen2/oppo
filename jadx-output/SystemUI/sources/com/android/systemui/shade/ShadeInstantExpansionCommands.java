package com.android.systemui.shade;

import com.android.systemui.CoreStartable;
import com.android.systemui.statusbar.commandline.CommandRegistry;
import javax.inject.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ShadeInstantExpansionCommands implements CoreStartable {
    private final CommandRegistry commandRegistry;
    private final Provider instantCollapseShadeCommand;
    private final Provider instantExpandNotificationsCommand;
    private final Provider instantExpandQsCommand;

    public ShadeInstantExpansionCommands(CommandRegistry commandRegistry, Provider provider, Provider provider2, Provider provider3) {
        this.commandRegistry = commandRegistry;
        this.instantExpandNotificationsCommand = provider;
        this.instantExpandQsCommand = provider2;
        this.instantCollapseShadeCommand = provider3;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
    }
}
