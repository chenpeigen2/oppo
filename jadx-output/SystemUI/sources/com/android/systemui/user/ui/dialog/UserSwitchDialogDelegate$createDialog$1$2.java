package com.android.systemui.user.ui.dialog;

import android.content.DialogInterface;
import android.widget.Button;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.qs.QSUserSwitcherEvent;
import com.android.systemui.statusbar.phone.SystemUIDialog;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class UserSwitchDialogDelegate$createDialog$1$2 implements DialogInterface.OnClickListener {
    public /* synthetic */ SystemUIDialog $this_with;
    public /* synthetic */ UserSwitchDialogDelegate this$0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        if (this.this$0.falsingManager.isFalseTap(1)) {
            return;
        }
        this.this$0.uiEventLogger.log(QSUserSwitcherEvent.QS_USER_MORE_SETTINGS);
        DialogTransitionAnimator dialogTransitionAnimator = this.this$0.dialogTransitionAnimator;
        Button button = this.$this_with.getButton(-3);
        DialogTransitionAnimator.Companion companion = DialogTransitionAnimator.Companion;
        ActivityTransitionAnimator.Controller controllerCreateActivityTransitionController = dialogTransitionAnimator.createActivityTransitionController(button, (Integer) null);
        if (controllerCreateActivityTransitionController == null) {
            this.$this_with.dismiss();
        }
        this.this$0.activityStarter.postStartActivityDismissingKeyguard(UserSwitchDialogDelegate.USER_SETTINGS_INTENT, 0, controllerCreateActivityTransitionController);
    }
}
