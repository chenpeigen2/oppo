package com.android.systemui.user.ui.dialog;

import android.app.Dialog;
import android.content.DialogInterface;
import com.android.systemui.animation.DialogCuj;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.qs.user.UserSwitchDialogController$DialogShower;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DialogShowerImpl implements DialogInterface, UserSwitchDialogController$DialogShower {
    private final Dialog animateFrom;
    private final DialogTransitionAnimator dialogTransitionAnimator;

    public DialogShowerImpl(Dialog dialog, DialogTransitionAnimator dialogTransitionAnimator) {
        this.animateFrom = dialog;
        this.dialogTransitionAnimator = dialogTransitionAnimator;
    }

    @Override // android.content.DialogInterface
    public final void cancel() {
        this.animateFrom.cancel();
    }

    @Override // android.content.DialogInterface
    public final void dismiss() {
        this.animateFrom.dismiss();
    }

    @Override // com.android.systemui.qs.user.UserSwitchDialogController$DialogShower
    public void showDialog(Dialog dialog, DialogCuj dialogCuj) {
        DialogTransitionAnimator dialogTransitionAnimator = this.dialogTransitionAnimator;
        Dialog dialog2 = this.animateFrom;
        DialogTransitionAnimator.Companion companion = DialogTransitionAnimator.Companion;
        dialogTransitionAnimator.showFromDialog(dialog, dialog2, dialogCuj, false);
    }
}
