package com.android.systemui.privacy;

import android.view.ViewGroup;
import android.view.ViewRootImpl;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.systemui.animation.DialogCuj;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.TransitionAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PrivacyDialogControllerV2$getPrivacyDialogController$1 implements DialogTransitionAnimator.Controller {
    public /* synthetic */ DialogTransitionAnimator.Controller $$delegate_0;
    public /* synthetic */ AbstractOngoingPrivacyChip $source;

    @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
    public final TransitionAnimator.Controller createExitController() {
        return this.$$delegate_0.createExitController();
    }

    @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
    public final TransitionAnimator.Controller createTransitionController() {
        return this.$$delegate_0.createTransitionController();
    }

    @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
    public DialogCuj getCuj() {
        return this.$$delegate_0.getCuj();
    }

    @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
    public Object getDialogIdentity() {
        return this.$$delegate_0.getDialogIdentity();
    }

    @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
    public ViewRootImpl getViewRoot() {
        return this.$$delegate_0.getViewRoot();
    }

    @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
    public final InteractionJankMonitor.Configuration.Builder jankConfigurationBuilder() {
        return this.$$delegate_0.jankConfigurationBuilder();
    }

    @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
    public final void onExitAnimationCancelled() {
        this.$$delegate_0.onExitAnimationCancelled();
    }

    @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
    public final boolean shouldAnimateExit() {
        return this.$source.getVisibility() == 0;
    }

    @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
    public final void startDrawingInOverlayOf(ViewGroup viewGroup) {
        this.$$delegate_0.startDrawingInOverlayOf(viewGroup);
    }

    @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
    public final void stopDrawingInOverlay() {
        this.$$delegate_0.stopDrawingInOverlay();
    }
}
