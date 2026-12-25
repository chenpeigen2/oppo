package com.oplus.systemui.statusbar.notification.power;

import android.provider.Settings;
import androidx.appcompat.app.AlertDialog;
import com.coui.appcompat.dialog.COUISecurityAlertDialogBuilder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusPowerUI$$ExternalSyntheticLambda1 implements COUISecurityAlertDialogBuilder.OnLinkTextClickListener, COUISecurityAlertDialogBuilder.OnSelectedListener {
    public /* synthetic */ OplusPowerUI f$0;

    @Override // com.coui.appcompat.dialog.COUISecurityAlertDialogBuilder.OnSelectedListener
    public void onSelected(int i, boolean z) {
        OplusPowerUI oplusPowerUI = this.f$0;
        if (i == -1) {
            if (z) {
                Settings.Global.putInt(oplusPowerUI.mContext.getContentResolver(), "is_non_original_battery_dialog_never_remind", 1);
            }
            AlertDialog alertDialog = oplusPowerUI.mNonOriginalDialog;
            if (alertDialog != null) {
                alertDialog.dismiss();
                oplusPowerUI.mNonOriginalDialog = null;
            }
        }
    }
}
