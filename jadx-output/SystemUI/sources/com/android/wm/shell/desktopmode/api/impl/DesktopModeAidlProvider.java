package com.android.wm.shell.desktopmode.api.impl;

import com.android.wm.shell.common.ExternalInterfaceBinder;
import com.android.wm.shell.dagger.WMSingleton;
import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.desktopmode.api.IDesktopMode;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import java.util.Optional;
import java.util.function.Supplier;
import kotlin.jvm.optionals.OptionalsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@WMSingleton
/* loaded from: classes4.dex */
public final class DesktopModeAidlProvider {
    private final Optional<DesktopTasksController> desktopTasksController;
    private final ShellController shellController;
    private final ShellInit shellInit;

    public DesktopModeAidlProvider(ShellInit shellInit, ShellController shellController, Optional<DesktopTasksController> optional) {
        this.shellInit = shellInit;
        this.shellController = shellController;
        this.desktopTasksController = optional;
        if (optional.isPresent()) {
            shellInit.addInitCallback(new Runnable() { // from class: com.android.wm.shell.desktopmode.api.impl.DesktopModeAidlProvider.1
                @Override // java.lang.Runnable
                public final void run() {
                    DesktopModeAidlProvider.this.onInit();
                }
            }, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onInit() {
        this.shellController.addExternalInterface(IDesktopMode.DESCRIPTOR, new Supplier() { // from class: com.android.wm.shell.desktopmode.api.impl.DesktopModeAidlProvider.onInit.1
            @Override // java.util.function.Supplier
            public final ExternalInterfaceBinder get() {
                DesktopTasksController desktopTasksController = (DesktopTasksController) OptionalsKt.getOrNull(DesktopModeAidlProvider.this.desktopTasksController);
                if (desktopTasksController != null) {
                    return desktopTasksController.createExternalInterface();
                }
                return null;
            }
        }, this);
    }
}
