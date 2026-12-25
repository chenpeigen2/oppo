package com.android.wm.shell.desktopmode.desktoptaskshandlers;

import android.os.IBinder;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerTransaction;
import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.desktopmode.ShellDesktopState;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import java.util.Optional;
import kotlin.jvm.optionals.OptionalsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DesktopTasksTransitionHandler implements Transitions.TransitionHandler {
    private final ShellDesktopState desktopState;
    private final Optional<DesktopTasksController> desktopTasksController;
    private final ShellInit shellInit;
    private final Transitions transitions;

    public DesktopTasksTransitionHandler(Transitions transitions, ShellInit shellInit, ShellDesktopState shellDesktopState, Optional<DesktopTasksController> optional) {
        this.transitions = transitions;
        this.shellInit = shellInit;
        this.desktopState = shellDesktopState;
        this.desktopTasksController = optional;
        if (shellDesktopState.canEnterDesktopMode()) {
            shellInit.addInitCallback(new Runnable() { // from class: com.android.wm.shell.desktopmode.desktoptaskshandlers.DesktopTasksTransitionHandler.1
                @Override // java.lang.Runnable
                public final void run() {
                    DesktopTasksTransitionHandler.this.transitions.addHandler(DesktopTasksTransitionHandler.this);
                }
            }, this);
        }
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
        DesktopTasksController desktopTasksController = (DesktopTasksController) OptionalsKt.getOrNull(this.desktopTasksController);
        if (desktopTasksController != null) {
            return desktopTasksController.handleRequest(iBinder, transitionRequestInfo);
        }
        return null;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        return false;
    }
}
