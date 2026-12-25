package com.oplus.systemui.qs.helper;

import android.app.AppGlobals;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.UserInfo;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.RemoteException;
import android.os.UserManager;
import android.view.Window;
import androidx.appcompat.app.AlertDialog;
import com.android.internal.util.UserIcons;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.navigationbar.TaskbarDelegate$1$$ExternalSyntheticOutline0;
import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractor;
import com.android.systemui.qs.user.UserSwitcherControllerHelperEx;
import com.android.systemui.shade.ShadeController;
import com.android.systemui.statusbar.policy.BatteryController;
import com.android.systemui.statusbar.policy.BatteryControllerImpl;
import com.android.systemui.user.data.source.UserRecord;
import com.android.systemui.user.domain.interactor.UserSwitcherInteractor;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplus.systemui.common.receiver.SystemDialogReceiver;
import com.oplus.systemui.qs.base.util.QsFastClickUtil;
import com.oplus.systemui.qs.pipeline.data.repository.SuperPowerSaveRepositoryImpl;
import com.oplus.systemui.separate.OplusSeparateNotificationAndQSState;
import com.oplus.systemui.utils.OplusThemeApplyUtil;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.QsBgThread;
import com.oplusos.systemui.qs.util.QsStatisticUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class UserSwitcherControllerHelper extends UserSwitcherControllerHelperEx {
    public AlertDialog mAddUserDialog;
    public final Handler mBgHandler;
    public AlertDialog mConfirmSwitchToGuestDialog;
    public AlertDialog mConfirmSwitchToNewUserDialog;
    public final Context mContext;
    public Runnable mEndClosingListener;
    public AlertDialog mExitGuestDialog;
    public final Handler mMainHandler;
    public AlertDialog mNewSessionDialog;
    public final PanelInteractor mPanelInteractor;
    public AlertDialog mSetUpUserDialog;
    public final Lazy mShadeController;
    public final UserSwitcherControllerHelper$$ExternalSyntheticLambda6 mSystemDialogListener;
    public AlertDialog mUserCreatingDialog;
    public final UserSwitcherInteractor mUserInteractor;
    public final UserManager mUserManager;
    public AlertDialog mUserOperationExceptionDialog;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.helper.UserSwitcherControllerHelper$1, reason: invalid class name */
    public final class AnonymousClass1 implements WakefulnessLifecycle.Observer {
        public /* synthetic */ UserSwitcherControllerHelper this$0;

        @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
        public final void onStartedGoingToSleep() {
            this.this$0.dismissAllDialog();
        }
    }

    public UserSwitcherControllerHelper(Context context, WakefulnessLifecycle wakefulnessLifecycle, Handler handler, UserSwitcherInteractor userSwitcherInteractor, PanelInteractor panelInteractor, Lazy lazy, OplusSeparateNotificationAndQSState oplusSeparateNotificationAndQSState) {
        UserSwitcherControllerHelper$$ExternalSyntheticLambda6 userSwitcherControllerHelper$$ExternalSyntheticLambda6 = new UserSwitcherControllerHelper$$ExternalSyntheticLambda6();
        userSwitcherControllerHelper$$ExternalSyntheticLambda6.f$0 = this;
        VarHandle.storeStoreFence();
        this.mSystemDialogListener = userSwitcherControllerHelper$$ExternalSyntheticLambda6;
        this.mUserManager = UserManager.get(context);
        this.mBgHandler = new Handler(QsBgThread.INSTANCE.getThreadLooper());
        this.mMainHandler = handler;
        this.mUserInteractor = userSwitcherInteractor;
        this.mPanelInteractor = panelInteractor;
        this.mContext = context;
        this.mShadeController = lazy;
        SystemDialogReceiver.getInstance().addListener(userSwitcherControllerHelper$$ExternalSyntheticLambda6);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        wakefulnessLifecycle.mObservers.add(anonymousClass1);
    }

    public static Drawable getDrawable(Context context, UserRecord userRecord) {
        UserInfo userInfo;
        boolean z = userRecord.isGuest;
        if (userRecord.isAddUser) {
            return context.getDrawable(R.drawable.status_bar_qs_user_switcher_add);
        }
        Drawable defaultUserIcon = UserIcons.getDefaultUserIcon(context.getResources(), (z || (userInfo = userRecord.info) == null) ? -10000 : userInfo.id, false);
        if (z) {
            return userRecord.isCurrent ? context.getDrawable(R.drawable.status_bar_qs_user_remove_guest) : context.getDrawable(R.drawable.status_bar_qs_user_guest);
        }
        ColorFilter colorFilter = defaultUserIcon.getColorFilter();
        if (colorFilter instanceof PorterDuffColorFilter) {
            defaultUserIcon.setColorFilter(((PorterDuffColorFilter) colorFilter).getColor(), PorterDuff.Mode.DST_IN);
            return defaultUserIcon;
        }
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_STATUSBAR, "UserSwitcherControllerHelper", "use default userIcon with default color");
        }
        return defaultUserIcon;
    }

    public static void setDimAmount(Window window) {
        SuperPowerSaveRepositoryImpl.Companion.getClass();
        boolean zIsSuperPowerSaveModel = SuperPowerSaveRepositoryImpl.Companion.isSuperPowerSaveModel();
        BatteryController batteryController = (BatteryController) DependencyEx.sDependency.getDependency(BatteryController.class);
        if (zIsSuperPowerSaveModel || ((BatteryControllerImpl) batteryController).mPowerSave) {
            window.setDimAmount(0.7f);
        } else {
            window.setDimAmount(0.0f);
        }
    }

    private static void setWindowOnTop(Dialog dialog) {
        dialog.getWindow().setType(FlexibleUtils.FLEXIBLE_TASK_EXIT_ALL_FOR_THERMAL_EVENT);
    }

    public final void addPostCollapseAction() {
        ShadeController shadeController = (ShadeController) this.mShadeController.get();
        UserSwitcherControllerHelper$$ExternalSyntheticLambda22 userSwitcherControllerHelper$$ExternalSyntheticLambda22 = new UserSwitcherControllerHelper$$ExternalSyntheticLambda22(0);
        userSwitcherControllerHelper$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        shadeController.addPostCollapseAction(userSwitcherControllerHelper$$ExternalSyntheticLambda22);
    }

    @Override // com.android.systemui.qs.user.UserSwitcherControllerHelperEx
    public final boolean addUserDialog(Context context, Function0 function0) {
        if (QsFastClickUtil.isFastClick(QsFastClickUtil.TYPE_QS_SHOW_DIALOG)) {
            LogUtil.i(LogUtil.TAG_QS, "UserSwitcherControllerHelper", "addUserDialog:fast click filter,ignore");
            return true;
        }
        COUIAlertDialogBuilder message = new COUIAlertDialogBuilder(OplusThemeApplyUtil.toAppContextTheme(this.mContext), R.style.COUIAlertDialog_Bottom_extend).setTitle(R.string.quick_settings_user_switcher_title).setMessage(R.string.oplus_user_create_user_message);
        UserSwitcherControllerHelper$$ExternalSyntheticLambda7 userSwitcherControllerHelper$$ExternalSyntheticLambda7 = new UserSwitcherControllerHelper$$ExternalSyntheticLambda7();
        userSwitcherControllerHelper$$ExternalSyntheticLambda7.f$0 = this;
        userSwitcherControllerHelper$$ExternalSyntheticLambda7.f$1 = context;
        userSwitcherControllerHelper$$ExternalSyntheticLambda7.f$2 = function0;
        VarHandle.storeStoreFence();
        message.m8901setPositiveButton(R.string.user_create_user_add, (DialogInterface.OnClickListener) userSwitcherControllerHelper$$ExternalSyntheticLambda7);
        UserSwitcherControllerHelper$$ExternalSyntheticLambda1 userSwitcherControllerHelper$$ExternalSyntheticLambda1 = new UserSwitcherControllerHelper$$ExternalSyntheticLambda1(7);
        userSwitcherControllerHelper$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        message.m8897setNegativeButton(android.R.string.cancel, (DialogInterface.OnClickListener) userSwitcherControllerHelper$$ExternalSyntheticLambda1);
        COUIAlertDialogBuilder blurBackgroundDrawable = message.setBlurBackgroundDrawable(true);
        AlertDialog alertDialogCreate = blurBackgroundDrawable.create();
        this.mAddUserDialog = alertDialogCreate;
        setWindowOnTop(alertDialogCreate);
        setDimAmount(this.mAddUserDialog.getWindow());
        this.mAddUserDialog.show();
        blurBackgroundDrawable.updateViewAfterShown();
        return true;
    }

    @Override // com.android.systemui.qs.user.UserSwitcherControllerHelperEx
    public final boolean confirmSwitchToGuest(UserRecord userRecord, int i, Function0 function0) {
        if (QsFastClickUtil.isFastClick(QsFastClickUtil.TYPE_QS_SHOW_DIALOG)) {
            LogUtil.i(LogUtil.TAG_QS, "UserSwitcherControllerHelper", "confirmSwitchToGuest:fast click filter,ignore");
            return true;
        }
        COUIAlertDialogBuilder message = new COUIAlertDialogBuilder(OplusThemeApplyUtil.toAppContextTheme(this.mContext), R.style.COUIAlertDialog_Bottom_extend).setTitle(R.string.quick_settings_user_switcher_title).setMessage(R.string.user_confirm_switch_guest_info);
        UserSwitcherControllerHelper$$ExternalSyntheticLambda3 userSwitcherControllerHelper$$ExternalSyntheticLambda3 = new UserSwitcherControllerHelper$$ExternalSyntheticLambda3();
        userSwitcherControllerHelper$$ExternalSyntheticLambda3.f$0 = this;
        userSwitcherControllerHelper$$ExternalSyntheticLambda3.f$1 = userRecord;
        userSwitcherControllerHelper$$ExternalSyntheticLambda3.f$2 = i;
        userSwitcherControllerHelper$$ExternalSyntheticLambda3.f$3 = function0;
        VarHandle.storeStoreFence();
        message.m8901setPositiveButton(R.string.oplus_user_confirm_switch, (DialogInterface.OnClickListener) userSwitcherControllerHelper$$ExternalSyntheticLambda3);
        UserSwitcherControllerHelper$$ExternalSyntheticLambda1 userSwitcherControllerHelper$$ExternalSyntheticLambda1 = new UserSwitcherControllerHelper$$ExternalSyntheticLambda1(6);
        userSwitcherControllerHelper$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        message.m8897setNegativeButton(android.R.string.cancel, (DialogInterface.OnClickListener) userSwitcherControllerHelper$$ExternalSyntheticLambda1);
        COUIAlertDialogBuilder blurBackgroundDrawable = message.setBlurBackgroundDrawable(true);
        UserSwitcherControllerHelper$$ExternalSyntheticLambda2 userSwitcherControllerHelper$$ExternalSyntheticLambda2 = new UserSwitcherControllerHelper$$ExternalSyntheticLambda2(2);
        userSwitcherControllerHelper$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        AlertDialog alertDialogCreate = blurBackgroundDrawable.setOnDismissListener(userSwitcherControllerHelper$$ExternalSyntheticLambda2).create();
        this.mConfirmSwitchToGuestDialog = alertDialogCreate;
        alertDialogCreate.getWindow().setType(FlexibleUtils.FLEXIBLE_TASK_EXIT_ALL_FOR_THERMAL_EVENT);
        setDimAmount(this.mConfirmSwitchToGuestDialog.getWindow());
        this.mConfirmSwitchToGuestDialog.show();
        blurBackgroundDrawable.updateViewAfterShown();
        return true;
    }

    @Override // com.android.systemui.qs.user.UserSwitcherControllerHelperEx
    public final boolean confirmSwitchToNewUser(UserRecord userRecord, int i, Function0 function0) {
        if (userRecord == null || (userRecord.isGuest && userRecord.info != null)) {
            confirmSwitchToGuest(userRecord, i, function0);
            return true;
        }
        if (QsFastClickUtil.isFastClick(QsFastClickUtil.TYPE_QS_SHOW_DIALOG)) {
            LogUtil.i(LogUtil.TAG_QS, "UserSwitcherControllerHelper", "confirmSwitchToNewUser:fast click filter,ignore");
            return true;
        }
        COUIAlertDialogBuilder title = new COUIAlertDialogBuilder(OplusThemeApplyUtil.toAppContextTheme(this.mContext), R.style.COUIAlertDialog_Bottom_extend).setTitle(R.string.quick_settings_user_switcher_title);
        Context context = this.mContext;
        UserInfo userInfo = userRecord.info;
        COUIAlertDialogBuilder message = title.setMessage((CharSequence) context.getString(R.string.user_confirm_switch_info, userInfo != null ? userInfo.name : ""));
        int i2 = 0;
        UserSwitcherControllerHelper$$ExternalSyntheticLambda0 userSwitcherControllerHelper$$ExternalSyntheticLambda0 = new UserSwitcherControllerHelper$$ExternalSyntheticLambda0(i2);
        userSwitcherControllerHelper$$ExternalSyntheticLambda0.f$0 = this;
        userSwitcherControllerHelper$$ExternalSyntheticLambda0.f$1 = i;
        userSwitcherControllerHelper$$ExternalSyntheticLambda0.f$2 = function0;
        VarHandle.storeStoreFence();
        message.m8901setPositiveButton(R.string.oplus_user_confirm_switch, (DialogInterface.OnClickListener) userSwitcherControllerHelper$$ExternalSyntheticLambda0);
        UserSwitcherControllerHelper$$ExternalSyntheticLambda1 userSwitcherControllerHelper$$ExternalSyntheticLambda1 = new UserSwitcherControllerHelper$$ExternalSyntheticLambda1(0);
        userSwitcherControllerHelper$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        message.m8897setNegativeButton(android.R.string.cancel, (DialogInterface.OnClickListener) userSwitcherControllerHelper$$ExternalSyntheticLambda1);
        COUIAlertDialogBuilder blurBackgroundDrawable = message.setBlurBackgroundDrawable(true);
        UserSwitcherControllerHelper$$ExternalSyntheticLambda2 userSwitcherControllerHelper$$ExternalSyntheticLambda2 = new UserSwitcherControllerHelper$$ExternalSyntheticLambda2(i2);
        userSwitcherControllerHelper$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        AlertDialog alertDialogCreate = blurBackgroundDrawable.setOnDismissListener(userSwitcherControllerHelper$$ExternalSyntheticLambda2).create();
        this.mConfirmSwitchToNewUserDialog = alertDialogCreate;
        alertDialogCreate.getWindow().setType(FlexibleUtils.FLEXIBLE_TASK_EXIT_ALL_FOR_THERMAL_EVENT);
        setDimAmount(this.mConfirmSwitchToNewUserDialog.getWindow());
        this.mConfirmSwitchToNewUserDialog.show();
        blurBackgroundDrawable.updateViewAfterShown();
        QsStatisticUtil.collectSwitchUserTypeEvent(this.mContext, i == 0 ? "1" : "2", "-1");
        return true;
    }

    public final void dismissAllDialog() {
        AlertDialog alertDialog = this.mNewSessionDialog;
        if (alertDialog != null && alertDialog.isShowing()) {
            this.mNewSessionDialog.dismiss();
        }
        AlertDialog alertDialog2 = this.mAddUserDialog;
        if (alertDialog2 != null && alertDialog2.isShowing()) {
            this.mAddUserDialog.dismiss();
        }
        AlertDialog alertDialog3 = this.mExitGuestDialog;
        if (alertDialog3 != null && alertDialog3.isShowing()) {
            this.mExitGuestDialog.dismiss();
        }
        AlertDialog alertDialog4 = this.mConfirmSwitchToGuestDialog;
        if (alertDialog4 != null && alertDialog4.isShowing()) {
            this.mConfirmSwitchToGuestDialog.dismiss();
        }
        AlertDialog alertDialog5 = this.mConfirmSwitchToNewUserDialog;
        if (alertDialog5 != null && alertDialog5.isShowing()) {
            this.mConfirmSwitchToNewUserDialog.dismiss();
        }
        AlertDialog alertDialog6 = this.mUserOperationExceptionDialog;
        if (alertDialog6 != null && alertDialog6.isShowing()) {
            this.mUserOperationExceptionDialog.dismiss();
        }
        AlertDialog alertDialog7 = this.mSetUpUserDialog;
        if (alertDialog7 == null || !alertDialog7.isShowing()) {
            return;
        }
        this.mSetUpUserDialog.dismiss();
    }

    public final void dismissUserCreatingDialog() {
        UserSwitcherControllerHelper$$ExternalSyntheticLambda22 userSwitcherControllerHelper$$ExternalSyntheticLambda22 = new UserSwitcherControllerHelper$$ExternalSyntheticLambda22(1);
        userSwitcherControllerHelper$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        this.mMainHandler.post(userSwitcherControllerHelper$$ExternalSyntheticLambda22);
    }

    public final Dialog exitGuestDialog(Context context, int i, Function0 function0, int i2) {
        COUIAlertDialogBuilder message = new COUIAlertDialogBuilder(OplusThemeApplyUtil.toAppContextTheme(this.mContext), R.style.COUIAlertDialog_Center_extend).setTitle(R.string.oplus_guest_exit_guest_dialog_title).setMessage(R.string.oplus_guest_exit_guest_dialog_message);
        UserSwitcherControllerHelper$$ExternalSyntheticLambda10 userSwitcherControllerHelper$$ExternalSyntheticLambda10 = new UserSwitcherControllerHelper$$ExternalSyntheticLambda10();
        userSwitcherControllerHelper$$ExternalSyntheticLambda10.f$0 = this;
        userSwitcherControllerHelper$$ExternalSyntheticLambda10.f$1 = i;
        userSwitcherControllerHelper$$ExternalSyntheticLambda10.f$2 = i2;
        userSwitcherControllerHelper$$ExternalSyntheticLambda10.f$3 = context;
        userSwitcherControllerHelper$$ExternalSyntheticLambda10.f$4 = function0;
        VarHandle.storeStoreFence();
        message.m8899setNeutralButton(R.string.guest_exit_guest_dialog_remove, (DialogInterface.OnClickListener) userSwitcherControllerHelper$$ExternalSyntheticLambda10);
        UserSwitcherControllerHelper$$ExternalSyntheticLambda1 userSwitcherControllerHelper$$ExternalSyntheticLambda1 = new UserSwitcherControllerHelper$$ExternalSyntheticLambda1(1);
        userSwitcherControllerHelper$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        message.m8897setNegativeButton(android.R.string.cancel, (DialogInterface.OnClickListener) userSwitcherControllerHelper$$ExternalSyntheticLambda1);
        COUIAlertDialogBuilder blurBackgroundDrawable = message.setBlurBackgroundDrawable(true);
        UserSwitcherControllerHelper$$ExternalSyntheticLambda2 userSwitcherControllerHelper$$ExternalSyntheticLambda2 = new UserSwitcherControllerHelper$$ExternalSyntheticLambda2(1);
        userSwitcherControllerHelper$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        AlertDialog alertDialogCreate = blurBackgroundDrawable.setOnDismissListener(userSwitcherControllerHelper$$ExternalSyntheticLambda2).create();
        this.mExitGuestDialog = alertDialogCreate;
        setWindowOnTop(alertDialogCreate);
        setDimAmount(this.mExitGuestDialog.getWindow());
        this.mExitGuestDialog.show();
        blurBackgroundDrawable.updateViewAfterShown();
        return this.mExitGuestDialog;
    }

    @Override // com.android.systemui.qs.user.UserSwitcherControllerHelperEx
    public AlertDialog getSwitchDialog() {
        return this.mNewSessionDialog;
    }

    public final boolean isStorageLowAndToast(Context context) {
        boolean zIsStorageLow;
        try {
            zIsStorageLow = AppGlobals.getPackageManager().isStorageLow();
        } catch (RemoteException e) {
            LogUtil.w(LogUtil.TAG_STATUSBAR, "UserSwitcherControllerHelper", "iPM.isStorageLow e " + e);
            zIsStorageLow = false;
        }
        if (zIsStorageLow) {
            UserSwitcherControllerHelper$$ExternalSyntheticLambda20 userSwitcherControllerHelper$$ExternalSyntheticLambda20 = new UserSwitcherControllerHelper$$ExternalSyntheticLambda20(1);
            userSwitcherControllerHelper$$ExternalSyntheticLambda20.f$0 = context;
            VarHandle.storeStoreFence();
            this.mMainHandler.post(userSwitcherControllerHelper$$ExternalSyntheticLambda20);
        }
        TaskbarDelegate$1$$ExternalSyntheticOutline0.m("isStorageLow ", LogUtil.TAG_QS, "UserSwitcherControllerHelper", zIsStorageLow);
        return zIsStorageLow;
    }

    public final void showErrorMessage(Context context) {
        UserSwitcherControllerHelper$$ExternalSyntheticLambda20 userSwitcherControllerHelper$$ExternalSyntheticLambda20 = new UserSwitcherControllerHelper$$ExternalSyntheticLambda20(0);
        userSwitcherControllerHelper$$ExternalSyntheticLambda20.f$0 = context;
        VarHandle.storeStoreFence();
        this.mMainHandler.post(userSwitcherControllerHelper$$ExternalSyntheticLambda20);
    }

    public final void showUserCreatingDialog(Context context) {
        UserSwitcherControllerHelper$$ExternalSyntheticLambda9 userSwitcherControllerHelper$$ExternalSyntheticLambda9 = new UserSwitcherControllerHelper$$ExternalSyntheticLambda9(3);
        userSwitcherControllerHelper$$ExternalSyntheticLambda9.f$0 = this;
        userSwitcherControllerHelper$$ExternalSyntheticLambda9.f$1 = context;
        VarHandle.storeStoreFence();
        this.mMainHandler.post(userSwitcherControllerHelper$$ExternalSyntheticLambda9);
    }
}
