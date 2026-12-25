package com.android.systemui.statusbar.events;

import androidx.core.animation.Animator;
import androidx.core.animation.AnimatorListenerAdapter;
import com.android.systemui.statusbar.events.shared.model.SystemEventAnimationState;
import com.android.systemui.statusbar.window.StatusBarWindowController;
import com.android.systemui.statusbar.window.StatusBarWindowControllerImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class SystemStatusAnimationSchedulerImpl$runChipAppearAnimation$1 extends AnimatorListenerAdapter {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SystemStatusAnimationSchedulerImpl this$0;

    public /* synthetic */ SystemStatusAnimationSchedulerImpl$runChipAppearAnimation$1(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.core.animation.AnimatorListenerAdapter, androidx.core.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.$r8$classId) {
            case 0:
                this.this$0._animationState.setValue(SystemEventAnimationState.RunningChipAnim);
                break;
            default:
                SystemStatusAnimationSchedulerImpl systemStatusAnimationSchedulerImpl = this.this$0;
                systemStatusAnimationSchedulerImpl._animationState.setValue(systemStatusAnimationSchedulerImpl.getHasPersistentDot() ? SystemEventAnimationState.ShowingPersistentDot : systemStatusAnimationSchedulerImpl.scheduledEvent.getValue() != null ? SystemEventAnimationState.AnimationQueued : SystemEventAnimationState.Idle);
                StatusBarWindowController statusBarWindowController = (StatusBarWindowController) systemStatusAnimationSchedulerImpl.statusBarWindowControllerStore.forDisplay(systemStatusAnimationSchedulerImpl.displayId);
                if (statusBarWindowController != null) {
                    ((StatusBarWindowControllerImpl) statusBarWindowController).setForceStatusBarVisible(false, "SystemStatusAnimSchedule#runChipDisappearAnimation");
                    break;
                }
                break;
        }
    }
}
