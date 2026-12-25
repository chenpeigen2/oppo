package com.oplus.systemui.statusbar.notification.aftersalemode;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.Window;
import androidx.appcompat.app.AlertDialog;
import com.android.systemui.R;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplus.view.OplusWindowAttributesManager;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class AfterSaleModeActivity extends Activity {
    public static final /* synthetic */ int $r8$clinit = 0;
    public AfterSaleModeActivity mContext;
    public AlertDialog mDialog;
    public boolean mNightMode;

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        boolean z = (configuration.uiMode & 48) == 32;
        if (z != this.mNightMode) {
            this.mNightMode = z;
            AlertDialog alertDialog = this.mDialog;
            if (alertDialog == null || !alertDialog.isShowing()) {
                return;
            }
            this.mDialog.dismiss();
            finish();
            Intent intent = new Intent();
            intent.addFlags(536870912);
            intent.setClass(this.mContext, AfterSaleModeActivity.class);
            this.mContext.startActivity(intent);
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int i = 0;
        int i2 = 1;
        this.mNightMode = (getResources().getConfiguration().uiMode & 48) == 32;
        this.mContext = this;
        COUIAlertDialogBuilder title = new COUIAlertDialogBuilder(this).setTitle(R.string.maintenance_space_exit);
        AfterSaleModeActivity$$ExternalSyntheticLambda0 afterSaleModeActivity$$ExternalSyntheticLambda0 = new AfterSaleModeActivity$$ExternalSyntheticLambda0(i);
        afterSaleModeActivity$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        title.m8897setNegativeButton(R.string.repair_mode_no, (DialogInterface.OnClickListener) afterSaleModeActivity$$ExternalSyntheticLambda0);
        AfterSaleModeActivity$$ExternalSyntheticLambda0 afterSaleModeActivity$$ExternalSyntheticLambda02 = new AfterSaleModeActivity$$ExternalSyntheticLambda0(i2);
        afterSaleModeActivity$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        title.m8901setPositiveButton(R.string.repair_mode_yes, (DialogInterface.OnClickListener) afterSaleModeActivity$$ExternalSyntheticLambda02);
        AlertDialog alertDialogCreate = title.setCancelable(false).create();
        this.mDialog = alertDialogCreate;
        Window window = alertDialogCreate.getWindow();
        window.setType(FlexibleUtils.FLEXIBLE_TASK_CLOSE_EVENT);
        this.mDialog.show();
        OplusWindowAttributesManager.setIgnoreHomeMenuKeyState(window, 1);
    }
}
