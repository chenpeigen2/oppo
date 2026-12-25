package com.android.systemui.qs.tiles;

import android.app.Dialog;
import com.android.systemui.accessibility.fontscaling.FontScalingDialogDelegate;
import com.android.systemui.animation.DialogCuj;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.Expandable;
import com.android.systemui.animation.TransitionAnimator;
import com.android.systemui.statusbar.phone.SystemUIDialog;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class FontScalingTile$handleClick$runnable$1 implements Runnable {
    public /* synthetic */ boolean $animateFromExpandable;
    public /* synthetic */ Expandable $expandable;
    public /* synthetic */ FontScalingTile this$0;

    @Override // java.lang.Runnable
    public final void run() {
        SystemUIDialog systemUIDialogCreateDialog = ((FontScalingDialogDelegate) this.this$0.fontScalingDialogDelegateProvider.get()).createDialog();
        if (!this.$animateFromExpandable) {
            systemUIDialogCreateDialog.show();
            return;
        }
        Expandable expandable = this.$expandable;
        DialogTransitionAnimator.Controller controllerDialogTransitionController = expandable != null ? expandable.dialogTransitionController(new DialogCuj(58, "font_scaling")) : null;
        if (controllerDialogTransitionController == null) {
            systemUIDialogCreateDialog.show();
            return;
        }
        FontScalingTile fontScalingTile = this.this$0;
        TransitionAnimator.Companion.getClass();
        DialogTransitionAnimator dialogTransitionAnimator = fontScalingTile.dialogTransitionAnimator;
        DialogTransitionAnimator.Companion companion = DialogTransitionAnimator.Companion;
        dialogTransitionAnimator.show((Dialog) systemUIDialogCreateDialog, controllerDialogTransitionController, false);
    }
}
