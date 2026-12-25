package com.android.keyguard.mediator;

import android.os.Handler;
import android.os.Trace;
import com.android.systemui.shade.display.PendingDisplayChangeController;
import com.android.systemui.unfold.FoldAodAnimationController;
import com.android.systemui.unfold.FullscreenLightRevealAnimation;
import com.android.systemui.unfold.SysUIUnfoldComponent;
import com.android.systemui.util.concurrency.PendingTasksContainer;
import java.lang.invoke.VarHandle;
import java.util.Optional;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ScreenOnCoordinator {
    private final FoldAodAnimationController foldAodAnimationController;
    private final Set<FullscreenLightRevealAnimation> fullScreenLightRevealAnimations;
    private final Handler mainHandler;
    private final PendingDisplayChangeController pendingDisplayChangeController;
    private final PendingTasksContainer pendingTasks = new PendingTasksContainer();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.keyguard.mediator.ScreenOnCoordinator$onScreenTurningOn$2, reason: invalid class name */
    public final class AnonymousClass2 implements Runnable {
        public /* synthetic */ Runnable $onDrawn;

        @Override // java.lang.Runnable
        public final void run() {
            this.$onDrawn.run();
        }
    }

    public ScreenOnCoordinator(Optional<SysUIUnfoldComponent> optional, Handler handler, PendingDisplayChangeController pendingDisplayChangeController) {
        this.mainHandler = handler;
        this.pendingDisplayChangeController = pendingDisplayChangeController;
        this.foldAodAnimationController = (FoldAodAnimationController) optional.map(ScreenOnCoordinator$foldAodAnimationController$1.INSTANCE).orElse(null);
        this.fullScreenLightRevealAnimations = (Set) optional.map(ScreenOnCoordinator$fullScreenLightRevealAnimations$1.INSTANCE).orElse(null);
    }

    public final void onScreenTurnedOff() {
        this.pendingTasks.reset();
    }

    public final void onScreenTurnedOn() {
        FoldAodAnimationController foldAodAnimationController = this.foldAodAnimationController;
        if (foldAodAnimationController != null) {
            foldAodAnimationController.onScreenTurnedOn();
        }
    }

    public final void onScreenTurningOn(int i, Runnable runnable) {
        Trace.beginSection("ScreenOnCoordinator#onScreenTurningOn");
        this.pendingTasks.reset();
        FoldAodAnimationController foldAodAnimationController = this.foldAodAnimationController;
        if (foldAodAnimationController != null) {
            foldAodAnimationController.onScreenTurningOn(this.pendingTasks.registerTask("fold-to-aod"));
        }
        Set<FullscreenLightRevealAnimation> set = this.fullScreenLightRevealAnimations;
        if (set != null) {
            for (FullscreenLightRevealAnimation fullscreenLightRevealAnimation : set) {
                fullscreenLightRevealAnimation.onScreenTurningOn(this.pendingTasks.registerTask(fullscreenLightRevealAnimation.getClass().getSimpleName()));
            }
        }
        PendingTasksContainer pendingTasksContainer = this.pendingTasks;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$onDrawn = runnable;
        VarHandle.storeStoreFence();
        pendingTasksContainer.onTasksComplete(anonymousClass2);
        Trace.endSection();
    }
}
