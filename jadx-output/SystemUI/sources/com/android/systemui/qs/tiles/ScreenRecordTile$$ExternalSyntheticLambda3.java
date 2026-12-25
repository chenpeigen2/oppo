package com.android.systemui.qs.tiles;

import android.app.Dialog;
import com.android.systemui.animation.DialogCuj;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.Expandable;
import com.android.systemui.animation.TransitionAnimator;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ScreenRecordTile$$ExternalSyntheticLambda3 implements Runnable {
    public /* synthetic */ ScreenRecordTile f$0;
    public /* synthetic */ Expandable f$1;
    public /* synthetic */ Dialog f$2;

    @Override // java.lang.Runnable
    public final void run() {
        ScreenRecordTile screenRecordTile = this.f$0;
        Expandable expandable = this.f$1;
        Dialog dialog = this.f$2;
        if (expandable == null || ((KeyguardStateControllerImpl) screenRecordTile.mKeyguardStateController).mShowing) {
            dialog.show();
            return;
        }
        DialogTransitionAnimator.Controller controllerDialogTransitionController = expandable.dialogTransitionController(new DialogCuj(58, "screen_record"));
        if (controllerDialogTransitionController == null) {
            dialog.show();
        } else {
            TransitionAnimator.Companion.getClass();
            screenRecordTile.mDialogTransitionAnimator.show(dialog, controllerDialogTransitionController, true);
        }
    }
}
