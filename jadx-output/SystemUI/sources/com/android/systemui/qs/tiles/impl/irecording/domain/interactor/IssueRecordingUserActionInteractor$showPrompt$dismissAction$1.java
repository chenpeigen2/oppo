package com.android.systemui.qs.tiles.impl.irecording.domain.interactor;

import android.app.Dialog;
import com.android.systemui.animation.DialogCuj;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.Expandable;
import com.android.systemui.animation.TransitionAnimator;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class IssueRecordingUserActionInteractor$showPrompt$dismissAction$1 implements ActivityStarter.OnDismissAction {
    public /* synthetic */ SystemUIDialog $dialog;
    public /* synthetic */ Expandable $expandable;
    public /* synthetic */ IssueRecordingUserActionInteractor this$0;

    @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
    public final boolean onDismiss() {
        DialogTransitionAnimator.Controller controllerDialogTransitionController;
        SystemUIDialog systemUIDialog = this.$dialog;
        IssueRecordingUserActionInteractor issueRecordingUserActionInteractor = this.this$0;
        Expandable expandable = this.$expandable;
        if (expandable == null || ((KeyguardStateControllerImpl) issueRecordingUserActionInteractor.keyguardStateController).mShowing || (controllerDialogTransitionController = expandable.dialogTransitionController(new DialogCuj(58, "record_issue"))) == null) {
            systemUIDialog.show();
        } else {
            TransitionAnimator.Companion.getClass();
            DialogTransitionAnimator dialogTransitionAnimator = issueRecordingUserActionInteractor.dialogTransitionAnimator;
            DialogTransitionAnimator.Companion companion = DialogTransitionAnimator.Companion;
            dialogTransitionAnimator.show((Dialog) systemUIDialog, controllerDialogTransitionController, false);
        }
        return false;
    }
}
