package com.oplus.systemui.notification.dnd;

import android.content.Intent;
import android.os.UserHandle;
import android.provider.Settings;
import androidx.appcompat.app.AlertDialog;
import com.coui.appcompat.dialog.COUISecurityAlertDialogBuilder;
import com.oplusos.systemui.qs.util.QsSettingsValueProxy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class DndAlertActivity$$ExternalSyntheticLambda1 implements COUISecurityAlertDialogBuilder.OnSelectedListener {
    public /* synthetic */ DndAlertActivity f$0;

    @Override // com.coui.appcompat.dialog.COUISecurityAlertDialogBuilder.OnSelectedListener
    public final void onSelected(int i, boolean z) {
        DndAlertActivity dndAlertActivity = this.f$0;
        int i2 = DndAlertActivity.$r8$clinit;
        if (i == -2) {
            AlertDialog alertDialog = dndAlertActivity.mSecurityDialog;
            if (alertDialog != null && alertDialog.isShowing()) {
                dndAlertActivity.mSecurityDialog.dismiss();
            }
            dndAlertActivity.finish();
            dndAlertActivity.overridePendingTransition(0, 0);
            return;
        }
        if (i != -1) {
            return;
        }
        Settings.Secure.putIntForUser(dndAlertActivity.getContentResolver(), QsSettingsValueProxy.KEY_PREFERENCE_DND_FIRST_NOTICE, z ? 1 : 0, -2);
        dndAlertActivity.sendBroadcastAsUser(new Intent("action_agree_dnd"), UserHandle.CURRENT, "oplus.permission.OPLUS_COMPONENT_SAFE");
        AlertDialog alertDialog2 = dndAlertActivity.mSecurityDialog;
        if (alertDialog2 != null && alertDialog2.isShowing()) {
            dndAlertActivity.mSecurityDialog.dismiss();
        }
        dndAlertActivity.finish();
        dndAlertActivity.overridePendingTransition(0, 0);
    }
}
