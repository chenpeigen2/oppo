package com.android.systemui.qs.tiles.impl.fontscaling.domain.interactor;

import android.app.Dialog;
import com.android.systemui.accessibility.fontscaling.FontScalingDialogDelegate;
import com.android.systemui.animation.DialogCuj;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.Expandable;
import com.android.systemui.animation.TransitionAnimator;
import com.android.systemui.qs.tiles.base.domain.model.QSTileInput;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction;
import com.android.systemui.statusbar.phone.SystemUIDialog;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class FontScalingTileUserActionInteractor$handleInput$2$runnable$1 implements Runnable {
    public /* synthetic */ boolean $animateFromExpandable;
    public /* synthetic */ QSTileInput $this_with;
    public /* synthetic */ FontScalingTileUserActionInteractor this$0;

    @Override // java.lang.Runnable
    public final void run() {
        DialogTransitionAnimator.Controller controllerDialogTransitionController;
        SystemUIDialog systemUIDialogCreateDialog = ((FontScalingDialogDelegate) this.this$0.fontScalingDialogDelegateProvider.get()).createDialog();
        if (!this.$animateFromExpandable) {
            systemUIDialogCreateDialog.show();
            return;
        }
        Expandable expandable = ((QSTileUserAction.Click) this.$this_with.getAction()).getExpandable();
        if (expandable == null || (controllerDialogTransitionController = expandable.dialogTransitionController(new DialogCuj(58, "font_scaling"))) == null) {
            systemUIDialogCreateDialog.show();
            return;
        }
        FontScalingTileUserActionInteractor fontScalingTileUserActionInteractor = this.this$0;
        TransitionAnimator.Companion.getClass();
        DialogTransitionAnimator dialogTransitionAnimator = fontScalingTileUserActionInteractor.dialogTransitionAnimator;
        DialogTransitionAnimator.Companion companion = DialogTransitionAnimator.Companion;
        dialogTransitionAnimator.show((Dialog) systemUIDialogCreateDialog, controllerDialogTransitionController, false);
    }
}
