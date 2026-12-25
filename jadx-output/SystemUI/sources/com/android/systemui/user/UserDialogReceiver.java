package com.android.systemui.user;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.android.systemui.user.domain.interactor.UserSwitcherInteractor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class UserDialogReceiver extends BroadcastReceiver {
    public static final Companion Companion = new Companion();
    public static final String LAUNCH_USER_SWITCHER_DIALOG = "com.android.systemui.action.LAUNCH_USER_SWITCHER_DIALOG";
    private static final String TAG = "UserDialogReceiver";
    private final UserSwitcherInteractor userSwitcherInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class Companion {
    }

    public UserDialogReceiver(UserSwitcherInteractor userSwitcherInteractor) {
        this.userSwitcherInteractor = userSwitcherInteractor;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        try {
            String action = intent.getAction();
            if (action != null && action.hashCode() == 764512549 && action.equals(LAUNCH_USER_SWITCHER_DIALOG)) {
                UserSwitcherInteractor.showUserSwitcher$default(this.userSwitcherInteractor, null, context, 4);
                return;
            }
            Log.e(TAG, "Unknown action " + intent.getAction());
        } catch (Exception e) {
            Log.e(TAG, "Exception: ", e);
        }
    }
}
