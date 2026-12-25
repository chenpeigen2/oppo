package com.android.systemui.globalactions;

import android.content.res.Resources;
import com.android.systemui.globalactions.GlobalActionsDialogLite;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.user.domain.interactor.UserLogoutInteractor;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class GlobalActionsDialogLite$LogoutAction$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ GlobalActionsDialogLite$LogoutAction$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                ((UserLogoutInteractor) obj).logOut();
                break;
            case 1:
                GlobalActionsDialogLite.ActionsDialogLiteDelegate actionsDialogLiteDelegate = (GlobalActionsDialogLite.ActionsDialogLiteDelegate) obj;
                SystemUIDialog systemUIDialog = actionsDialogLiteDelegate.mCurrentDialog;
                GlobalActionsDialogLite$LogoutAction$$ExternalSyntheticLambda0 globalActionsDialogLite$LogoutAction$$ExternalSyntheticLambda0 = new GlobalActionsDialogLite$LogoutAction$$ExternalSyntheticLambda0(2);
                globalActionsDialogLite$LogoutAction$$ExternalSyntheticLambda0.f$0 = actionsDialogLiteDelegate;
                VarHandle.storeStoreFence();
                actionsDialogLiteDelegate.startAnimation(systemUIDialog, false, globalActionsDialogLite$LogoutAction$$ExternalSyntheticLambda0);
                break;
            default:
                GlobalActionsDialogLite.ActionsDialogLiteDelegate actionsDialogLiteDelegate2 = (GlobalActionsDialogLite.ActionsDialogLiteDelegate) obj;
                SystemUIDialog systemUIDialog2 = actionsDialogLiteDelegate2.mCurrentDialog;
                if (systemUIDialog2 != null) {
                    systemUIDialog2.setDismissOverride(null);
                }
                SystemUIDialog systemUIDialog3 = actionsDialogLiteDelegate2.mCurrentDialog;
                if (systemUIDialog3 != null) {
                    systemUIDialog3.hide();
                }
                actionsDialogLiteDelegate2.dismiss();
                break;
        }
    }
}
