package com.oplus.systemui.qs.helper;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.UserInfo;
import android.os.RemoteException;
import android.os.UserManager;
import com.android.systemui.mediaprojection.permission.MediaProjectionPermissionActivity$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.qs.util.QsStatisticUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class UserSwitcherControllerHelper$$ExternalSyntheticLambda13 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ UserSwitcherControllerHelper f$0;
    public /* synthetic */ int f$1;

    public /* synthetic */ UserSwitcherControllerHelper$$ExternalSyntheticLambda13(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                UserSwitcherControllerHelper userSwitcherControllerHelper = this.f$0;
                userSwitcherControllerHelper.mUserInteractor.switchUser(this.f$1);
                break;
            default:
                UserSwitcherControllerHelper userSwitcherControllerHelper2 = this.f$0;
                int i = this.f$1;
                Context context = userSwitcherControllerHelper2.mContext;
                if (!userSwitcherControllerHelper2.isStorageLowAndToast(context)) {
                    userSwitcherControllerHelper2.showUserCreatingDialog(context);
                    UserManager userManager = (UserManager) context.getSystemService("user");
                    if (!userManager.markGuestForDeletion(i)) {
                        if (LogUtil.getNormalDebug()) {
                            MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m(i, "Couldn't mark the guest for deletion for user ", LogUtil.TAG_STATUSBAR, "UserSwitcherControllerHelper");
                        }
                        userSwitcherControllerHelper2.dismissUserCreatingDialog();
                        userSwitcherControllerHelper2.showErrorMessage(context);
                        break;
                    } else {
                        UserInfo userInfoCreateGuest = userManager.createGuest(context);
                        QsStatisticUtil.collectSwitchUserTimesEvent(context, QsStatisticUtil.EVENT_CREATE_GUEST_USER);
                        userSwitcherControllerHelper2.dismissUserCreatingDialog();
                        try {
                            if (userInfoCreateGuest != null) {
                                ActivityManager.getService().switchUser(userInfoCreateGuest.id);
                                userManager.removeUser(i);
                                QsStatisticUtil.collectSwitchUserTypeEvent(context, "3", "0");
                                break;
                            } else {
                                if (LogUtil.getNormalDebug()) {
                                    LogUtil.d(LogUtil.TAG_STATUSBAR, "UserSwitcherControllerHelper", "Could not create new guest, switching back to system user");
                                }
                                if (!userSwitcherControllerHelper2.isStorageLowAndToast(context)) {
                                    userSwitcherControllerHelper2.showErrorMessage(context);
                                    break;
                                }
                            }
                        } catch (RemoteException unused) {
                            if (LogUtil.getNormalDebug()) {
                                LogUtil.d(LogUtil.TAG_STATUSBAR, "UserSwitcherControllerHelper", "Couldn't wipe session because ActivityManager or WindowManager is dead");
                            }
                            userSwitcherControllerHelper2.showErrorMessage(context);
                        }
                    }
                }
                break;
        }
    }
}
