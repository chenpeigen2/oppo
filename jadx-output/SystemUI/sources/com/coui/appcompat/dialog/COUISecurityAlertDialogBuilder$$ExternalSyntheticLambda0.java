package com.coui.appcompat.dialog;

import android.window.OnBackInvokedCallback;
import androidx.appcompat.app.AlertDialog;
import com.coui.appcompat.dialog.COUISecurityAlertDialogBuilder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class COUISecurityAlertDialogBuilder$$ExternalSyntheticLambda0 implements OnBackInvokedCallback {
    public /* synthetic */ COUISecurityAlertDialogBuilder f$0;

    @Override // android.window.OnBackInvokedCallback
    public final void onBackInvoked() {
        COUISecurityAlertDialogBuilder.OnSelectedListener onSelectedListener;
        COUISecurityAlertDialogBuilder cOUISecurityAlertDialogBuilder = this.f$0;
        AlertDialog alertDialog = cOUISecurityAlertDialogBuilder.mDialog;
        if (alertDialog == null || !alertDialog.isShowing() || (onSelectedListener = cOUISecurityAlertDialogBuilder.mOnSelectedListener) == null) {
            return;
        }
        onSelectedListener.onSelected(-2, cOUISecurityAlertDialogBuilder.mIsChecked);
    }
}
