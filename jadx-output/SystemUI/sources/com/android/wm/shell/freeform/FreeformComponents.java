package com.android.wm.shell.freeform;

import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.transition.Transitions;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class FreeformComponents {
    public final ShellTaskOrganizer.TaskListener mTaskListener;
    public final Optional<Transitions.TransitionHandler> mTransitionHandler;
    public final Optional<Transitions.TransitionObserver> mTransitionObserver;
    public final Optional<FreeformTaskTransitionStarterInitializer> mTransitionStarterInitializer;

    public FreeformComponents(ShellTaskOrganizer.TaskListener taskListener, Optional<Transitions.TransitionHandler> optional, Optional<Transitions.TransitionObserver> optional2, Optional<FreeformTaskTransitionStarterInitializer> optional3) {
        this.mTaskListener = taskListener;
        this.mTransitionHandler = optional;
        this.mTransitionObserver = optional2;
        this.mTransitionStarterInitializer = optional3;
    }

    public static boolean requiresFreeformComponents(DesktopState desktopState) {
        return desktopState.isFreeformEnabled() || desktopState.overridesShowAppHandle();
    }
}
