package com.oplus.systemui.qs.helper;

import android.content.Context;
import android.content.DialogInterface;
import androidx.appcompat.app.AlertDialog;
import com.android.systemui.R;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplus.systemui.utils.OplusThemeApplyUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class UserSwitcherControllerHelper$$ExternalSyntheticLambda19 implements Runnable {
    public /* synthetic */ UserSwitcherControllerHelper f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ Context f$2;

    @Override // java.lang.Runnable
    public final void run() {
        UserSwitcherControllerHelper userSwitcherControllerHelper = this.f$0;
        int i = this.f$1;
        Context context = this.f$2;
        COUIAlertDialogBuilder message = new COUIAlertDialogBuilder(OplusThemeApplyUtil.toAppContextTheme(userSwitcherControllerHelper.mContext), R.style.COUIAlertDialog_Bottom_extend).setTitle(R.string.user_setup_dialog_title).setMessage(R.string.user_setup_dialog_message);
        UserSwitcherControllerHelper$$ExternalSyntheticLambda0 userSwitcherControllerHelper$$ExternalSyntheticLambda0 = new UserSwitcherControllerHelper$$ExternalSyntheticLambda0(2);
        userSwitcherControllerHelper$$ExternalSyntheticLambda0.f$0 = userSwitcherControllerHelper;
        userSwitcherControllerHelper$$ExternalSyntheticLambda0.f$1 = i;
        userSwitcherControllerHelper$$ExternalSyntheticLambda0.f$2 = context;
        VarHandle.storeStoreFence();
        message.m8899setNeutralButton(R.string.user_setup_button_setup_now, (DialogInterface.OnClickListener) userSwitcherControllerHelper$$ExternalSyntheticLambda0);
        UserSwitcherControllerHelper$$ExternalSyntheticLambda1 userSwitcherControllerHelper$$ExternalSyntheticLambda1 = new UserSwitcherControllerHelper$$ExternalSyntheticLambda1(3);
        userSwitcherControllerHelper$$ExternalSyntheticLambda1.f$0 = userSwitcherControllerHelper;
        VarHandle.storeStoreFence();
        message.m8897setNegativeButton(R.string.user_setup_button_setup_later, (DialogInterface.OnClickListener) userSwitcherControllerHelper$$ExternalSyntheticLambda1);
        COUIAlertDialogBuilder blurBackgroundDrawable = message.setBlurBackgroundDrawable(true);
        AlertDialog alertDialogCreate = blurBackgroundDrawable.create();
        userSwitcherControllerHelper.mSetUpUserDialog = alertDialogCreate;
        alertDialogCreate.getWindow().setType(FlexibleUtils.FLEXIBLE_TASK_EXIT_ALL_FOR_THERMAL_EVENT);
        UserSwitcherControllerHelper.setDimAmount(userSwitcherControllerHelper.mSetUpUserDialog.getWindow());
        userSwitcherControllerHelper.mSetUpUserDialog.show();
        blurBackgroundDrawable.updateViewAfterShown();
    }
}
