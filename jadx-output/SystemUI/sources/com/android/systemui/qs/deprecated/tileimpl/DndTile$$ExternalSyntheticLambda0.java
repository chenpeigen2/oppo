package com.android.systemui.qs.deprecated.tileimpl;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Intent;
import com.android.settingslib.notification.modes.EnableDndDialogFactory;
import com.android.systemui.R;
import com.android.systemui.animation.DialogCuj;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.Expandable;
import com.android.systemui.statusbar.phone.SystemUIDialog;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DndTile$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ DndTile f$0;
    public /* synthetic */ Expandable f$1;

    @Override // java.lang.Runnable
    public final void run() {
        DndTile dndTile = this.f$0;
        Expandable expandable = this.f$1;
        Intent intent = DndTile.ZEN_SETTINGS;
        AlertDialog alertDialogCreateDialog = new EnableDndDialogFactory(dndTile.mContext, R.style.Theme_SystemUI_Dialog, true, dndTile.mQSDndDurationDialogLogger).createDialog();
        SystemUIDialog.applyFlags(alertDialogCreateDialog, true);
        SystemUIDialog.setShowForAllUsers(alertDialogCreateDialog, true);
        SystemUIDialog.registerDismissListener(alertDialogCreateDialog, null);
        SystemUIDialog.setDialogSize(alertDialogCreateDialog);
        if (expandable == null) {
            alertDialogCreateDialog.show();
            return;
        }
        DialogTransitionAnimator.Controller controllerDialogTransitionController = expandable.dialogTransitionController(new DialogCuj(58, "start_zen_mode"));
        if (controllerDialogTransitionController != null) {
            dndTile.mDialogTransitionAnimator.show((Dialog) alertDialogCreateDialog, controllerDialogTransitionController, false);
        } else {
            alertDialogCreateDialog.show();
        }
    }
}
