package com.oplus.systemui.qs.policy;

import android.content.DialogInterface;
import android.view.Window;
import androidx.appcompat.app.AlertDialog;
import com.android.systemui.R;
import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractorImpl;
import com.android.systemui.security.SecurityReposityExKt;
import com.android.systemui.security.data.model.SecurityModel;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusQSSecurityViewInteractor$dismissDialog$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusQSSecurityViewInteractor this$0;

    public /* synthetic */ OplusQSSecurityViewInteractor$dismissDialog$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.this$0.pendingSecurityModel = null;
                this.this$0.mainHandler.removeCallbacks(this.this$0.showDialogRunnable);
                AlertDialog alertDialog = this.this$0.dialog;
                if (alertDialog != null) {
                    alertDialog.setOnDismissListener(null);
                }
                AlertDialog alertDialog2 = this.this$0.dialog;
                if (alertDialog2 != null) {
                    alertDialog2.dismiss();
                }
                this.this$0.dialog = null;
                break;
            case 1:
                SecurityModel securityModel = this.this$0.pendingSecurityModel;
                if (securityModel != null) {
                    this.this$0.pendingSecurityModel = null;
                    AlertDialog alertDialog3 = this.this$0.dialog;
                    if (alertDialog3 != null) {
                        alertDialog3.setOnDismissListener(null);
                    }
                    AlertDialog alertDialog4 = this.this$0.dialog;
                    if (alertDialog4 != null) {
                        alertDialog4.dismiss();
                    }
                    this.this$0.dialog = null;
                    COUIAlertDialogBuilder title = new COUIAlertDialogBuilder(this.this$0.context, R.style.COUIAlertDialog_Center).setTitle((CharSequence) SecurityReposityExKt.contentText(securityModel, this.this$0.context));
                    title.m8901setPositiveButton(R.string.button_confirm, (DialogInterface.OnClickListener) null);
                    title.setView(OplusQSSecurityViewInteractor.access$getDialogMessageView(this.this$0, securityModel));
                    if (!securityModel.isProfileOwnerOfOrganizationOwnedDevice) {
                        int i = SecurityReposityExKt.isShowVpn(securityModel) ? R.string.monitoring_message_vpn_settings : securityModel.isDeviceManaged ? R.string.monitoring_button_view_policies : R.string.cancel;
                        OplusQSSecurityViewInteractor oplusQSSecurityViewInteractor = this.this$0;
                        OplusQSSecurityViewInteractor$showDialogRunnable$1$1 oplusQSSecurityViewInteractor$showDialogRunnable$1$1 = new OplusQSSecurityViewInteractor$showDialogRunnable$1$1();
                        oplusQSSecurityViewInteractor$showDialogRunnable$1$1.this$0 = oplusQSSecurityViewInteractor;
                        oplusQSSecurityViewInteractor$showDialogRunnable$1$1.$s = securityModel;
                        VarHandle.storeStoreFence();
                        title.m8897setNegativeButton(i, (DialogInterface.OnClickListener) oplusQSSecurityViewInteractor$showDialogRunnable$1$1);
                    }
                    AlertDialog alertDialogCreate = title.create();
                    if (alertDialogCreate != null) {
                        OplusQSSecurityViewInteractor oplusQSSecurityViewInteractor2 = this.this$0;
                        oplusQSSecurityViewInteractor2.dialog = alertDialogCreate;
                        OplusQSSecurityViewInteractor$showDialogRunnable$1$2$1 oplusQSSecurityViewInteractor$showDialogRunnable$1$2$1 = new OplusQSSecurityViewInteractor$showDialogRunnable$1$2$1();
                        oplusQSSecurityViewInteractor$showDialogRunnable$1$2$1.this$0 = oplusQSSecurityViewInteractor2;
                        oplusQSSecurityViewInteractor$showDialogRunnable$1$2$1.$newDialog = alertDialogCreate;
                        VarHandle.storeStoreFence();
                        alertDialogCreate.setOnDismissListener(oplusQSSecurityViewInteractor$showDialogRunnable$1$2$1);
                        Window window = alertDialogCreate.getWindow();
                        if (window != null) {
                            window.setType(2008);
                        }
                        alertDialogCreate.show();
                        break;
                    }
                }
                break;
            default:
                AlertDialog alertDialog5 = this.this$0.dialog;
                if (alertDialog5 == null || !alertDialog5.isShowing()) {
                    SecurityModel securityModel2 = (SecurityModel) this.this$0.getSecurityModel().getValue();
                    if (SecurityReposityExKt.isSecurityDisclosureVisible(securityModel2, this.this$0.context, this.this$0.userTracker)) {
                        ((PanelInteractorImpl) this.this$0.panelInteractor).collapsePanels();
                        OplusQSSecurityViewInteractor.access$createFooterDialog(this.this$0, securityModel2);
                        break;
                    }
                }
                break;
        }
    }
}
