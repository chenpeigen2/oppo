package com.android.systemui.user.ui.dialog;

import android.content.DialogInterface;
import com.android.systemui.user.ui.dialog.ExitGuestDialogDelegate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ExitGuestDialogDelegate$onClickListener$1 implements DialogInterface.OnClickListener {
    public /* synthetic */ ExitGuestDialogDelegate this$0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        if (this.this$0.falsingManager.isFalseTap(i == -2 ? 0 : 2)) {
            return;
        }
        ExitGuestDialogDelegate exitGuestDialogDelegate = this.this$0;
        if (exitGuestDialogDelegate.isGuestEphemeral) {
            if (i == -2) {
                dialogInterface.cancel();
                return;
            } else {
                if (i != -1) {
                    return;
                }
                exitGuestDialogDelegate.dialogTransitionAnimator.dismissStack(dialogInterface);
                ExitGuestDialogDelegate.OnExitGuestUserListener onExitGuestUserListener = this.this$0.onExitGuestUserListener;
                ExitGuestDialogDelegate exitGuestDialogDelegate2 = this.this$0;
                ((UserSwitcherDialogCoordinator$sam$com_android_systemui_user_ui_dialog_ExitGuestDialogDelegate_OnExitGuestUserListener$0) onExitGuestUserListener).function.invoke(Integer.valueOf(exitGuestDialogDelegate2.guestUserId), Integer.valueOf(exitGuestDialogDelegate2.targetUserId), Boolean.FALSE);
                return;
            }
        }
        if (i == -3) {
            dialogInterface.cancel();
            return;
        }
        if (i == -2) {
            exitGuestDialogDelegate.dialogTransitionAnimator.dismissStack(dialogInterface);
            ExitGuestDialogDelegate.OnExitGuestUserListener onExitGuestUserListener2 = this.this$0.onExitGuestUserListener;
            ExitGuestDialogDelegate exitGuestDialogDelegate3 = this.this$0;
            ((UserSwitcherDialogCoordinator$sam$com_android_systemui_user_ui_dialog_ExitGuestDialogDelegate_OnExitGuestUserListener$0) onExitGuestUserListener2).function.invoke(Integer.valueOf(exitGuestDialogDelegate3.guestUserId), Integer.valueOf(exitGuestDialogDelegate3.targetUserId), Boolean.TRUE);
            return;
        }
        if (i != -1) {
            return;
        }
        exitGuestDialogDelegate.dialogTransitionAnimator.dismissStack(dialogInterface);
        ExitGuestDialogDelegate.OnExitGuestUserListener onExitGuestUserListener3 = this.this$0.onExitGuestUserListener;
        ExitGuestDialogDelegate exitGuestDialogDelegate4 = this.this$0;
        ((UserSwitcherDialogCoordinator$sam$com_android_systemui_user_ui_dialog_ExitGuestDialogDelegate_OnExitGuestUserListener$0) onExitGuestUserListener3).function.invoke(Integer.valueOf(exitGuestDialogDelegate4.guestUserId), Integer.valueOf(exitGuestDialogDelegate4.targetUserId), Boolean.FALSE);
    }
}
