package com.oplus.systemui.qs.helper;

import android.app.ActivityManager;
import android.app.AppGlobals;
import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.UserInfo;
import android.os.Handler;
import android.os.RemoteException;
import android.os.UserManager;
import android.view.WindowManager;
import androidx.appcompat.app.AlertDialog;
import com.android.internal.util.UserIcons;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.mediaprojection.permission.MediaProjectionPermissionActivity$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.policy.BatteryController;
import com.android.systemui.statusbar.policy.BatteryControllerImpl;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.dialog.COUIRotatingDialogBuilder;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplus.systemui.qs.pipeline.data.repository.SuperPowerSaveRepositoryImpl;
import com.oplus.systemui.utils.OplusThemeApplyUtil;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.qs.util.QsStatisticUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class UserSwitcherControllerHelper$$ExternalSyntheticLambda9 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ UserSwitcherControllerHelper f$0;
    public /* synthetic */ Context f$1;

    public /* synthetic */ UserSwitcherControllerHelper$$ExternalSyntheticLambda9(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = 4;
        boolean zIsStorageLow = false;
        switch (this.$r8$classId) {
            case 0:
                UserSwitcherControllerHelper userSwitcherControllerHelper = this.f$0;
                Handler handler = userSwitcherControllerHelper.mMainHandler;
                Context context = this.f$1;
                userSwitcherControllerHelper.showUserCreatingDialog(context);
                int i2 = 2;
                try {
                    UserInfo userInfoCreateUser = userSwitcherControllerHelper.mUserManager.createUser(context.getString(R.string.user_new_user_name), UserInfo.getDefaultUserType(0), 0);
                    if (userInfoCreateUser != null) {
                        int i3 = userInfoCreateUser.id;
                        userSwitcherControllerHelper.mUserManager.setUserIcon(i3, UserIcons.convertToBitmap(UserIcons.getDefaultUserIcon(context.getResources(), i3, false)));
                        if (LogUtil.getNormalDebug()) {
                            MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m(i3, "switchToUserId: ", LogUtil.TAG_STATUSBAR, "UserSwitcherControllerHelper");
                        }
                        userSwitcherControllerHelper.dismissUserCreatingDialog();
                        UserSwitcherControllerHelper$$ExternalSyntheticLambda19 userSwitcherControllerHelper$$ExternalSyntheticLambda19 = new UserSwitcherControllerHelper$$ExternalSyntheticLambda19();
                        userSwitcherControllerHelper$$ExternalSyntheticLambda19.f$0 = userSwitcherControllerHelper;
                        userSwitcherControllerHelper$$ExternalSyntheticLambda19.f$1 = i3;
                        userSwitcherControllerHelper$$ExternalSyntheticLambda19.f$2 = context;
                        VarHandle.storeStoreFence();
                        handler.post(userSwitcherControllerHelper$$ExternalSyntheticLambda19);
                        QsStatisticUtil.collectSwitchUserTimesEvent(context, QsStatisticUtil.EVENT_ADD_NEW_USER);
                        break;
                    } else {
                        if (LogUtil.getNormalDebug()) {
                            LogUtil.d(LogUtil.TAG_STATUSBAR, "UserSwitcherControllerHelper", "user is null");
                        }
                        userSwitcherControllerHelper.dismissUserCreatingDialog();
                        try {
                            zIsStorageLow = AppGlobals.getPackageManager().isStorageLow();
                        } catch (RemoteException e) {
                            LogUtil.w(LogUtil.TAG_STATUSBAR, "UserSwitcherControllerHelper", "iPM.isStorageLow e " + e);
                        }
                        if (!zIsStorageLow) {
                            userSwitcherControllerHelper.showErrorMessage(context);
                            break;
                        } else {
                            UserSwitcherControllerHelper$$ExternalSyntheticLambda9 userSwitcherControllerHelper$$ExternalSyntheticLambda9 = new UserSwitcherControllerHelper$$ExternalSyntheticLambda9(i2);
                            userSwitcherControllerHelper$$ExternalSyntheticLambda9.f$0 = userSwitcherControllerHelper;
                            userSwitcherControllerHelper$$ExternalSyntheticLambda9.f$1 = context;
                            VarHandle.storeStoreFence();
                            handler.post(userSwitcherControllerHelper$$ExternalSyntheticLambda9);
                            break;
                        }
                    }
                } catch (UserManager.UserOperationException unused) {
                    if (LogUtil.getNormalDebug()) {
                        LogUtil.d(LogUtil.TAG_STATUSBAR, "UserSwitcherControllerHelper", "UserOperationException");
                    }
                    userSwitcherControllerHelper.dismissUserCreatingDialog();
                    UserSwitcherControllerHelper$$ExternalSyntheticLambda9 userSwitcherControllerHelper$$ExternalSyntheticLambda92 = new UserSwitcherControllerHelper$$ExternalSyntheticLambda9(i2);
                    userSwitcherControllerHelper$$ExternalSyntheticLambda92.f$0 = userSwitcherControllerHelper;
                    userSwitcherControllerHelper$$ExternalSyntheticLambda92.f$1 = context;
                    VarHandle.storeStoreFence();
                    handler.post(userSwitcherControllerHelper$$ExternalSyntheticLambda92);
                    return;
                }
            case 1:
                UserSwitcherControllerHelper userSwitcherControllerHelper2 = this.f$0;
                Context context2 = this.f$1;
                Handler handler2 = userSwitcherControllerHelper2.mBgHandler;
                UserSwitcherControllerHelper$$ExternalSyntheticLambda9 userSwitcherControllerHelper$$ExternalSyntheticLambda93 = new UserSwitcherControllerHelper$$ExternalSyntheticLambda9(i);
                userSwitcherControllerHelper$$ExternalSyntheticLambda93.f$0 = userSwitcherControllerHelper2;
                userSwitcherControllerHelper$$ExternalSyntheticLambda93.f$1 = context2;
                VarHandle.storeStoreFence();
                handler2.post(userSwitcherControllerHelper$$ExternalSyntheticLambda93);
                break;
            case 2:
                UserSwitcherControllerHelper userSwitcherControllerHelper3 = this.f$0;
                COUIAlertDialogBuilder title = new COUIAlertDialogBuilder(OplusThemeApplyUtil.toAppContextTheme(this.f$1), R.style.COUIAlertDialog_Center_extend).setTitle(R.string.user_operation_exception_message);
                UserSwitcherControllerHelper$$ExternalSyntheticLambda1 userSwitcherControllerHelper$$ExternalSyntheticLambda1 = new UserSwitcherControllerHelper$$ExternalSyntheticLambda1(4);
                userSwitcherControllerHelper$$ExternalSyntheticLambda1.f$0 = userSwitcherControllerHelper3;
                VarHandle.storeStoreFence();
                title.m8899setNeutralButton(android.R.string.ok, (DialogInterface.OnClickListener) userSwitcherControllerHelper$$ExternalSyntheticLambda1);
                UserSwitcherControllerHelper$$ExternalSyntheticLambda1 userSwitcherControllerHelper$$ExternalSyntheticLambda12 = new UserSwitcherControllerHelper$$ExternalSyntheticLambda1(5);
                userSwitcherControllerHelper$$ExternalSyntheticLambda12.f$0 = userSwitcherControllerHelper3;
                VarHandle.storeStoreFence();
                title.m8897setNegativeButton(android.R.string.cancel, (DialogInterface.OnClickListener) userSwitcherControllerHelper$$ExternalSyntheticLambda12);
                COUIAlertDialogBuilder blurBackgroundDrawable = title.setBlurBackgroundDrawable(true);
                AlertDialog alertDialogCreate = blurBackgroundDrawable.create();
                userSwitcherControllerHelper3.mUserOperationExceptionDialog = alertDialogCreate;
                alertDialogCreate.getWindow().setType(FlexibleUtils.FLEXIBLE_TASK_EXIT_ALL_FOR_THERMAL_EVENT);
                UserSwitcherControllerHelper.setDimAmount(userSwitcherControllerHelper3.mUserOperationExceptionDialog.getWindow());
                userSwitcherControllerHelper3.mUserOperationExceptionDialog.show();
                blurBackgroundDrawable.updateViewAfterShown();
                break;
            case 3:
                UserSwitcherControllerHelper userSwitcherControllerHelper4 = this.f$0;
                Context context3 = this.f$1;
                AlertDialog alertDialog = userSwitcherControllerHelper4.mUserCreatingDialog;
                if (alertDialog != null && alertDialog.isShowing()) {
                    userSwitcherControllerHelper4.mUserCreatingDialog.cancel();
                    userSwitcherControllerHelper4.mUserCreatingDialog = null;
                }
                COUIRotatingDialogBuilder blurBackgroundWindow = new COUIRotatingDialogBuilder(context3, context3.getResources().getString(R.string.user_creating)).setBlurBackgroundWindow(true);
                AlertDialog alertDialogCreate2 = blurBackgroundWindow.create();
                userSwitcherControllerHelper4.mUserCreatingDialog = alertDialogCreate2;
                alertDialogCreate2.getWindow().setType(FlexibleUtils.FLEXIBLE_TASK_EXIT_ALL_FOR_THERMAL_EVENT);
                WindowManager.LayoutParams attributes = userSwitcherControllerHelper4.mUserCreatingDialog.getWindow().getAttributes();
                attributes.privateFlags = 272;
                userSwitcherControllerHelper4.mUserCreatingDialog.getWindow().setAttributes(attributes);
                SuperPowerSaveRepositoryImpl.Companion.getClass();
                boolean zIsSuperPowerSaveModel = SuperPowerSaveRepositoryImpl.Companion.isSuperPowerSaveModel();
                BatteryController batteryController = (BatteryController) DependencyEx.sDependency.getDependency(BatteryController.class);
                if (zIsSuperPowerSaveModel || ((BatteryControllerImpl) batteryController).mPowerSave) {
                    userSwitcherControllerHelper4.mUserCreatingDialog.getWindow().setDimAmount(0.7f);
                }
                blurBackgroundWindow.show();
                userSwitcherControllerHelper4.mUserCreatingDialog.setCancelable(false);
                break;
            default:
                UserSwitcherControllerHelper userSwitcherControllerHelper5 = this.f$0;
                Context context4 = this.f$1;
                userSwitcherControllerHelper5.showUserCreatingDialog(context4);
                UserInfo userInfoCreateGuest = ((UserManager) context4.getSystemService("user")).createGuest(context4);
                QsStatisticUtil.collectSwitchUserTimesEvent(context4, QsStatisticUtil.EVENT_CREATE_GUEST_USER);
                userSwitcherControllerHelper5.dismissUserCreatingDialog();
                try {
                    if (userInfoCreateGuest != null) {
                        ActivityManager.getService().switchUser(userInfoCreateGuest.id);
                        break;
                    } else {
                        if (LogUtil.getNormalDebug()) {
                            LogUtil.d(LogUtil.TAG_STATUSBAR, "UserSwitcherControllerHelper", "Could not create new guest, switching back to system user");
                        }
                        if (!userSwitcherControllerHelper5.isStorageLowAndToast(context4)) {
                            userSwitcherControllerHelper5.showErrorMessage(context4);
                            break;
                        }
                    }
                } catch (RemoteException unused2) {
                    if (LogUtil.getNormalDebug()) {
                        LogUtil.d(LogUtil.TAG_STATUSBAR, "UserSwitcherControllerHelper", "Couldn't wipe session because ActivityManager or WindowManager is dead");
                    }
                    userSwitcherControllerHelper5.showErrorMessage(context4);
                }
                break;
        }
    }
}
