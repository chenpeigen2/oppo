package com.android.wm.shell.desktopmode;

import android.os.IBinder;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import com.android.wm.shell.fullscreen.FullscreenDisconnectHandler;
import com.android.wm.shell.pinnedlayer.phone.PinnedLayerController;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import java.util.LinkedHashSet;
import java.util.Optional;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class DisplayDisconnectTransitionHandler implements Transitions.TransitionHandler {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "DisconnectHandler";
    private final Optional<DesktopTasksController> desktopTasksController;
    private final Optional<FullscreenDisconnectHandler> fullscreenDisconnectHandler;
    private final Set<IBinder> pendingTransitions = new LinkedHashSet();
    private final Optional<PinnedLayerController> pinnedLayerController;
    private final Optional<PipDisplayDisconnectHandler> pipDisplayDisconnectHandler;
    private final Optional<SplitScreenController> splitScreenController;
    private final Transitions transitions;

    public DisplayDisconnectTransitionHandler(Transitions transitions, ShellInit shellInit, Optional<SplitScreenController> optional, Optional<DesktopTasksController> optional2, Optional<FullscreenDisconnectHandler> optional3, Optional<PinnedLayerController> optional4, Optional<PipDisplayDisconnectHandler> optional5) {
        this.transitions = transitions;
        this.splitScreenController = optional;
        this.desktopTasksController = optional2;
        this.fullscreenDisconnectHandler = optional3;
        this.pinnedLayerController = optional4;
        this.pipDisplayDisconnectHandler = optional5;
        shellInit.addInitCallback(new Runnable() { // from class: com.android.wm.shell.desktopmode.DisplayDisconnectTransitionHandler.1
            @Override // java.lang.Runnable
            public final void run() {
                DisplayDisconnectTransitionHandler.this.onInit();
            }
        }, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onInit() {
        this.transitions.addHandler(this);
    }

    public final boolean addPendingTransition(IBinder iBinder) {
        return this.pendingTransitions.add(iBinder);
    }

    public final Transitions getTransitions() {
        return this.transitions;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00e8  */
    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.window.WindowContainerTransaction handleRequest(android.os.IBinder r10, android.window.TransitionRequestInfo r11) {
        /*
            r9 = this;
            java.util.List r11 = r11.getDisplayChanges()
            r0 = 0
            if (r11 == 0) goto Le
            java.lang.Object r11 = kotlin.collections.CollectionsKt___CollectionsKt.firstOrNull(r11)
            android.window.TransitionRequestInfo$DisplayChange r11 = (android.window.TransitionRequestInfo.DisplayChange) r11
            goto Lf
        Le:
            r11 = r0
        Lf:
            android.window.DesktopExperienceFlags r1 = android.window.DesktopExperienceFlags.ENABLE_DISPLAY_DISCONNECT_INTERACTION
            boolean r1 = r1.isTrue()
            java.lang.String r2 = "DisconnectHandler"
            if (r1 == 0) goto Led
            if (r11 != 0) goto L1d
            goto Led
        L1d:
            int r1 = r11.getDisconnectReparentDisplay()
            r3 = -1
            r4 = 0
            if (r1 != r3) goto L2f
            com.android.wm.shell.protolog.ShellProtoLogGroup r9 = com.android.wm.shell.protolog.ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE
            java.lang.String r10 = "DisconnectHandler: handleRequest: no reparent display; returning"
            java.lang.Object[] r11 = new java.lang.Object[r4]
            com.android.internal.protolog.ProtoLog.v(r9, r10, r11)
            return r0
        L2f:
            r9.addPendingTransition(r10)
            android.window.WindowContainerTransaction r3 = new android.window.WindowContainerTransaction
            r3.<init>()
            java.util.Optional<com.android.wm.shell.splitscreen.SplitScreenController> r5 = r9.splitScreenController
            boolean r5 = r5.isPresent()
            r6 = 1
            if (r5 == 0) goto L64
            int r5 = r11.getDisplayId()
            java.lang.String r7 = "Handling disconnecting displayId="
            java.lang.String r8 = " with splitScreen active"
            androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0.m(r5, r7, r8, r2)
            java.util.Optional<com.android.wm.shell.splitscreen.SplitScreenController> r2 = r9.splitScreenController
            java.lang.Object r2 = r2.get()
            com.android.wm.shell.splitscreen.SplitScreenController r2 = (com.android.wm.shell.splitscreen.SplitScreenController) r2
            com.android.wm.shell.splitscreen.SplitMultiDisplayProvider r2 = r2.getMultiDisplayProvider()
            int r5 = r11.getDisplayId()
            r2.addMoveSplitPairToDisplayChanges(r5, r1, r3, r4)
            boolean r2 = r3.isEmpty()
            r4 = r2 ^ 1
        L64:
            java.util.Optional<com.android.wm.shell.desktopmode.DesktopTasksController> r2 = r9.desktopTasksController
            boolean r2 = r2.isPresent()
            if (r2 == 0) goto L86
            java.util.Optional<com.android.wm.shell.desktopmode.DesktopTasksController> r2 = r9.desktopTasksController
            java.lang.Object r2 = r2.get()
            com.android.wm.shell.desktopmode.DesktopTasksController r2 = (com.android.wm.shell.desktopmode.DesktopTasksController) r2
            int r5 = r11.getDisplayId()
            android.window.WindowContainerTransaction r2 = r2.onDisplayDisconnect(r5, r1, r10)
            boolean r5 = r2.isEmpty()
            if (r5 != 0) goto L86
            r3.merge(r2, r6)
            r4 = r6
        L86:
            java.util.Optional<com.android.wm.shell.fullscreen.FullscreenDisconnectHandler> r2 = r9.fullscreenDisconnectHandler
            boolean r2 = r2.isPresent()
            if (r2 == 0) goto La8
            java.util.Optional<com.android.wm.shell.fullscreen.FullscreenDisconnectHandler> r2 = r9.fullscreenDisconnectHandler
            java.lang.Object r2 = r2.get()
            com.android.wm.shell.fullscreen.FullscreenDisconnectHandler r2 = (com.android.wm.shell.fullscreen.FullscreenDisconnectHandler) r2
            int r5 = r11.getDisplayId()
            android.window.WindowContainerTransaction r2 = r2.onDisplayDisconnect(r5, r1)
            boolean r5 = r2.isEmpty()
            if (r5 != 0) goto La8
            r3.merge(r2, r6)
            r4 = r6
        La8:
            java.util.Optional<com.android.wm.shell.pinnedlayer.phone.PinnedLayerController> r2 = r9.pinnedLayerController
            boolean r2 = r2.isPresent()
            if (r2 == 0) goto Lc6
            java.util.Optional<com.android.wm.shell.pinnedlayer.phone.PinnedLayerController> r2 = r9.pinnedLayerController
            java.lang.Object r2 = r2.get()
            com.android.wm.shell.pinnedlayer.phone.PinnedLayerController r2 = (com.android.wm.shell.pinnedlayer.phone.PinnedLayerController) r2
            int r5 = r11.getDisplayId()
            android.window.WindowContainerTransaction r10 = r2.getDisplayDisconnectChanges(r10, r5, r1)
            if (r10 == 0) goto Lc6
            r3.merge(r10, r6)
            r4 = r6
        Lc6:
            java.util.Optional<com.android.wm.shell.desktopmode.PipDisplayDisconnectHandler> r10 = r9.pipDisplayDisconnectHandler
            boolean r10 = r10.isPresent()
            if (r10 == 0) goto Le8
            java.util.Optional<com.android.wm.shell.desktopmode.PipDisplayDisconnectHandler> r9 = r9.pipDisplayDisconnectHandler
            java.lang.Object r9 = r9.get()
            com.android.wm.shell.desktopmode.PipDisplayDisconnectHandler r9 = (com.android.wm.shell.desktopmode.PipDisplayDisconnectHandler) r9
            int r10 = r11.getDisplayId()
            android.window.WindowContainerTransaction r9 = r9.onDisplayDisconnect(r10, r1)
            boolean r10 = r9.isEmpty()
            if (r10 != 0) goto Le8
            r3.merge(r9, r6)
            goto Le9
        Le8:
            r6 = r4
        Le9:
            if (r6 == 0) goto Lec
            return r3
        Lec:
            return r0
        Led:
            java.lang.String r9 = "No disconnect change found in the transition, not handling request."
            android.util.Log.w(r2, r9)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.DisplayDisconnectTransitionHandler.handleRequest(android.os.IBinder, android.window.TransitionRequestInfo):android.window.WindowContainerTransaction");
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        if (!this.pendingTransitions.contains(iBinder)) {
            return false;
        }
        transaction.apply();
        transitionFinishCallback.onTransitionFinished(null);
        this.pendingTransitions.remove(iBinder);
        return true;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
