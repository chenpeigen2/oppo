package com.oplus.systemui.qs.helper;

import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.UserInfo;
import androidx.appcompat.app.AlertDialog;
import com.android.systemui.R;
import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractor;
import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractorImpl;
import com.android.systemui.shade.ShadeController;
import com.android.systemui.user.data.source.UserRecord;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplus.systemui.utils.OplusThemeApplyUtil;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class UserSwitcherControllerHelper$$ExternalSyntheticLambda3 implements DialogInterface.OnClickListener {
    public /* synthetic */ UserSwitcherControllerHelper f$0;
    public /* synthetic */ UserRecord f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ Function0 f$3;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        Runnable runnable;
        UserInfo userInfo;
        UserSwitcherControllerHelper userSwitcherControllerHelper = this.f$0;
        UserRecord userRecord = this.f$1;
        int i2 = this.f$2;
        Function0 function0 = this.f$3;
        PanelInteractor panelInteractor = userSwitcherControllerHelper.mPanelInteractor;
        userSwitcherControllerHelper.mConfirmSwitchToGuestDialog.dismiss();
        int i3 = 1;
        if (userRecord == null || (userInfo = userRecord.info) == null) {
            Context context = userSwitcherControllerHelper.mContext;
            context.getString(R.string.guest_nickname);
            userSwitcherControllerHelper.addPostCollapseAction();
            ((PanelInteractorImpl) panelInteractor).collapsePanels();
            UserSwitcherControllerHelper$$ExternalSyntheticLambda9 userSwitcherControllerHelper$$ExternalSyntheticLambda9 = new UserSwitcherControllerHelper$$ExternalSyntheticLambda9(i3);
            userSwitcherControllerHelper$$ExternalSyntheticLambda9.f$0 = userSwitcherControllerHelper;
            userSwitcherControllerHelper$$ExternalSyntheticLambda9.f$1 = context;
            VarHandle.storeStoreFence();
            userSwitcherControllerHelper.mEndClosingListener = userSwitcherControllerHelper$$ExternalSyntheticLambda9;
            if (!((ShadeController) userSwitcherControllerHelper.mShadeController.get()).isShadeFullyOpen() && (runnable = userSwitcherControllerHelper.mEndClosingListener) != null) {
                runnable.run();
                userSwitcherControllerHelper.mEndClosingListener = null;
            }
        } else {
            String str = userInfo.name;
            userSwitcherControllerHelper.addPostCollapseAction();
            ((PanelInteractorImpl) panelInteractor).collapsePanels();
            AlertDialog alertDialog = userSwitcherControllerHelper.mNewSessionDialog;
            if (alertDialog != null && alertDialog.isShowing()) {
                userSwitcherControllerHelper.mNewSessionDialog.cancel();
            }
            COUIAlertDialogBuilder message = new COUIAlertDialogBuilder(OplusThemeApplyUtil.toAppContextTheme(userSwitcherControllerHelper.mContext), R.style.COUIAlertDialog_Bottom_extend).setTitle(R.string.quick_settings_user_switcher_title).setMessage(R.string.user_confirm_access_guest_info);
            UserSwitcherControllerHelper$$ExternalSyntheticLambda0 userSwitcherControllerHelper$$ExternalSyntheticLambda0 = new UserSwitcherControllerHelper$$ExternalSyntheticLambda0(i3);
            userSwitcherControllerHelper$$ExternalSyntheticLambda0.f$0 = userSwitcherControllerHelper;
            userSwitcherControllerHelper$$ExternalSyntheticLambda0.f$1 = i2;
            userSwitcherControllerHelper$$ExternalSyntheticLambda0.f$2 = str;
            VarHandle.storeStoreFence();
            message.m8899setNeutralButton(R.string.user_access_guest_new, (DialogInterface.OnClickListener) userSwitcherControllerHelper$$ExternalSyntheticLambda0);
            UserSwitcherControllerHelper$$ExternalSyntheticLambda16 userSwitcherControllerHelper$$ExternalSyntheticLambda16 = new UserSwitcherControllerHelper$$ExternalSyntheticLambda16();
            userSwitcherControllerHelper$$ExternalSyntheticLambda16.f$0 = userSwitcherControllerHelper;
            userSwitcherControllerHelper$$ExternalSyntheticLambda16.f$1 = i2;
            VarHandle.storeStoreFence();
            message.m8901setPositiveButton(R.string.user_access_guest_previous, (DialogInterface.OnClickListener) userSwitcherControllerHelper$$ExternalSyntheticLambda16);
            UserSwitcherControllerHelper$$ExternalSyntheticLambda1 userSwitcherControllerHelper$$ExternalSyntheticLambda1 = new UserSwitcherControllerHelper$$ExternalSyntheticLambda1(2);
            userSwitcherControllerHelper$$ExternalSyntheticLambda1.f$0 = userSwitcherControllerHelper;
            VarHandle.storeStoreFence();
            message.m8897setNegativeButton(R.string.cancel, (DialogInterface.OnClickListener) userSwitcherControllerHelper$$ExternalSyntheticLambda1);
            COUIAlertDialogBuilder blurBackgroundDrawable = message.setBlurBackgroundDrawable(true);
            AlertDialog alertDialogCreate = blurBackgroundDrawable.create();
            userSwitcherControllerHelper.mNewSessionDialog = alertDialogCreate;
            alertDialogCreate.getWindow().setType(FlexibleUtils.FLEXIBLE_TASK_EXIT_ALL_FOR_THERMAL_EVENT);
            UserSwitcherControllerHelper.setDimAmount(userSwitcherControllerHelper.mNewSessionDialog.getWindow());
            userSwitcherControllerHelper.mNewSessionDialog.show();
            blurBackgroundDrawable.updateViewAfterShown();
        }
        function0.invoke();
    }
}
