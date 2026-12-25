package com.android.wm.shell.freeform;

import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.windowdecor.WindowDecorViewModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class FreeformTaskTransitionStarterInitializer {
    private final FreeformTaskTransitionStarter freeformTaskTransitionStarter;
    private final WindowDecorViewModel windowDecorViewModel;

    public FreeformTaskTransitionStarterInitializer(ShellInit shellInit, WindowDecorViewModel windowDecorViewModel, FreeformTaskTransitionStarter freeformTaskTransitionStarter) {
        this.windowDecorViewModel = windowDecorViewModel;
        this.freeformTaskTransitionStarter = freeformTaskTransitionStarter;
        shellInit.addInitCallback(new Runnable() { // from class: com.android.wm.shell.freeform.FreeformTaskTransitionStarterInitializer.1
            @Override // java.lang.Runnable
            public final void run() {
                FreeformTaskTransitionStarterInitializer.this.onShellInit();
            }
        }, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onShellInit() {
        this.windowDecorViewModel.setFreeformTaskTransitionStarter(this.freeformTaskTransitionStarter);
    }
}
