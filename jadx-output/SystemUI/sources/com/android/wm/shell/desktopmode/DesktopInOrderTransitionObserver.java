package com.android.wm.shell.desktopmode;

import android.os.IBinder;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.desktopmode.multidesks.DesksTransitionObserver;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.transition.FocusTransitionObserver;
import com.android.wm.shell.transition.Transitions;
import java.util.Optional;
import java.util.function.Consumer;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SpreadBuilder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DesktopInOrderTransitionObserver implements Transitions.TransitionObserver {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "DesktopInOrderTransitionObserver";
    private final Optional<DesksTransitionObserver> desksTransitionObserver;
    private final Optional<DesktopBackNavTransitionObserver> desktopBackNavTransitionObserver;
    private final Optional<DesktopImeHandler> desktopImeHandler;
    private final Optional<DesktopImmersiveController> desktopImmersiveController;
    private final DesktopModeLoggerTransitionObserver desktopModeLoggerTransitionObserver;
    private final FocusTransitionObserver focusTransitionObserver;

    public DesktopInOrderTransitionObserver(Optional<DesktopImmersiveController> optional, FocusTransitionObserver focusTransitionObserver, Optional<DesksTransitionObserver> optional2, Optional<DesktopImeHandler> optional3, Optional<DesktopBackNavTransitionObserver> optional4, DesktopModeLoggerTransitionObserver desktopModeLoggerTransitionObserver) {
        this.desktopImmersiveController = optional;
        this.focusTransitionObserver = focusTransitionObserver;
        this.desksTransitionObserver = optional2;
        this.desktopImeHandler = optional3;
        this.desktopBackNavTransitionObserver = optional4;
        this.desktopModeLoggerTransitionObserver = desktopModeLoggerTransitionObserver;
    }

    private final void logD(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, TAG, objArr);
        ProtoLog.d(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public void onTransitionFinished(final IBinder iBinder, final boolean z) {
        this.desksTransitionObserver.ifPresent(new Consumer() { // from class: com.android.wm.shell.desktopmode.DesktopInOrderTransitionObserver.onTransitionFinished.1
            @Override // java.util.function.Consumer
            public final void accept(DesksTransitionObserver desksTransitionObserver) {
                desksTransitionObserver.onTransitionFinished(iBinder);
            }
        });
        this.desktopImmersiveController.ifPresent(new Consumer() { // from class: com.android.wm.shell.desktopmode.DesktopInOrderTransitionObserver.onTransitionFinished.2
            @Override // java.util.function.Consumer
            public final void accept(DesktopImmersiveController desktopImmersiveController) {
                desktopImmersiveController.onTransitionFinished(iBinder, z);
            }
        });
        this.desktopModeLoggerTransitionObserver.onTransitionFinished(iBinder, z);
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public void onTransitionMerged(final IBinder iBinder, final IBinder iBinder2) {
        this.desksTransitionObserver.ifPresent(new Consumer() { // from class: com.android.wm.shell.desktopmode.DesktopInOrderTransitionObserver.onTransitionMerged.1
            @Override // java.util.function.Consumer
            public final void accept(DesksTransitionObserver desksTransitionObserver) {
                desksTransitionObserver.onTransitionMerged(iBinder, iBinder2);
            }
        });
        this.desktopImmersiveController.ifPresent(new Consumer() { // from class: com.android.wm.shell.desktopmode.DesktopInOrderTransitionObserver.onTransitionMerged.2
            @Override // java.util.function.Consumer
            public final void accept(DesktopImmersiveController desktopImmersiveController) {
                desktopImmersiveController.onTransitionMerged(iBinder, iBinder2);
            }
        });
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public void onTransitionReady(final IBinder iBinder, final TransitionInfo transitionInfo, final SurfaceControl.Transaction transaction, final SurfaceControl.Transaction transaction2) {
        this.desksTransitionObserver.ifPresent(new Consumer() { // from class: com.android.wm.shell.desktopmode.DesktopInOrderTransitionObserver.onTransitionReady.1
            @Override // java.util.function.Consumer
            public final void accept(DesksTransitionObserver desksTransitionObserver) {
                desksTransitionObserver.onTransitionReady(iBinder, transitionInfo);
            }
        });
        this.desktopImmersiveController.ifPresent(new Consumer() { // from class: com.android.wm.shell.desktopmode.DesktopInOrderTransitionObserver.onTransitionReady.2
            @Override // java.util.function.Consumer
            public final void accept(DesktopImmersiveController desktopImmersiveController) {
                desktopImmersiveController.onTransitionReady(iBinder, transitionInfo, transaction, transaction2);
            }
        });
        this.focusTransitionObserver.updateFocusState(transitionInfo);
        this.desktopImeHandler.ifPresent(new Consumer() { // from class: com.android.wm.shell.desktopmode.DesktopInOrderTransitionObserver.onTransitionReady.3
            @Override // java.util.function.Consumer
            public final void accept(DesktopImeHandler desktopImeHandler) {
                desktopImeHandler.onTransitionReady(iBinder, transitionInfo);
            }
        });
        this.desktopBackNavTransitionObserver.ifPresent(new Consumer() { // from class: com.android.wm.shell.desktopmode.DesktopInOrderTransitionObserver.onTransitionReady.4
            @Override // java.util.function.Consumer
            public final void accept(DesktopBackNavTransitionObserver desktopBackNavTransitionObserver) {
                desktopBackNavTransitionObserver.onTransitionReady(iBinder, transitionInfo);
            }
        });
        this.desktopModeLoggerTransitionObserver.onTransitionReady(iBinder, transitionInfo, transaction, transaction2);
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public void onTransitionStarting(final IBinder iBinder) {
        this.desktopImmersiveController.ifPresent(new Consumer() { // from class: com.android.wm.shell.desktopmode.DesktopInOrderTransitionObserver.onTransitionStarting.1
            @Override // java.util.function.Consumer
            public final void accept(DesktopImmersiveController desktopImmersiveController) {
                desktopImmersiveController.onTransitionStarting(iBinder);
            }
        });
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
