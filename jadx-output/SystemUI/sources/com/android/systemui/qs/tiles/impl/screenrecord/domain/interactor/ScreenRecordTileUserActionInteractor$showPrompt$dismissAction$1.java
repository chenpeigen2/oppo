package com.android.systemui.qs.tiles.impl.screenrecord.domain.interactor;

import android.app.Dialog;
import com.android.systemui.animation.DialogCuj;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.Expandable;
import com.android.systemui.animation.TransitionAnimator;
import com.android.systemui.plugins.ActivityStarter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenRecordTileUserActionInteractor$showPrompt$dismissAction$1 implements ActivityStarter.OnDismissAction {
    public /* synthetic */ Dialog $dialog;
    public /* synthetic */ Expandable $expandable;
    public /* synthetic */ boolean $shouldAnimateFromExpandable;
    public /* synthetic */ int $userId;
    public /* synthetic */ ScreenRecordTileUserActionInteractor this$0;

    @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
    public final boolean onDismiss() {
        ScreenRecordTileUserActionInteractor screenRecordTileUserActionInteractor = this.this$0;
        if (this.$shouldAnimateFromExpandable) {
            Expandable expandable = this.$expandable;
            DialogTransitionAnimator.Controller controllerDialogTransitionController = expandable != null ? expandable.dialogTransitionController(new DialogCuj(58, "screen_record")) : null;
            Dialog dialog = this.$dialog;
            if (controllerDialogTransitionController != null) {
                TransitionAnimator.Companion.getClass();
                screenRecordTileUserActionInteractor.dialogTransitionAnimator.show(dialog, controllerDialogTransitionController, true);
            } else {
                dialog.show();
            }
        } else {
            this.$dialog.show();
        }
        screenRecordTileUserActionInteractor.mediaProjectionMetricsLogger.notifyPermissionRequestDisplayed(this.$userId);
        return false;
    }
}
