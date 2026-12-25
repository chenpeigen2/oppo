package com.android.systemui.user.legacyhelper.ui;

import android.content.Context;
import android.content.pm.UserInfo;
import android.util.Log;
import com.android.systemui.R;
import com.android.systemui.user.data.source.UserRecord;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class LegacyUserUiHelper {
    public static final LegacyUserUiHelper INSTANCE = new LegacyUserUiHelper();
    private static final String TAG = "LegacyUserUiHelper";

    public static final String getUserRecordName(Context context, UserRecord userRecord, boolean z, boolean z2, boolean z3) {
        Integer guestUserRecordNameResourceId = INSTANCE.getGuestUserRecordNameResourceId(userRecord);
        if (guestUserRecordNameResourceId != null) {
            return context.getString(guestUserRecordNameResourceId.intValue());
        }
        UserInfo userInfo = userRecord.info;
        if (userInfo == null) {
            return context.getString(getUserSwitcherActionTextResourceId(userRecord.isGuest, z, z2, userRecord.isAddUser, userRecord.isAddSupervisedUser, z3, userRecord.isManageUsers));
        }
        String str = userInfo.name;
        if (str != null) {
            return str;
        }
        Log.i(TAG, "Expected display name for: " + userInfo);
        return "";
    }

    public static final int getUserSwitcherActionTextResourceId(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        if (!z && !z4 && !z5 && !z7) {
            Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
            return 0;
        }
        if (z && z2 && z3) {
            return R.string.guest_resetting;
        }
        if (z && z6) {
            return R.string.guest_new_guest;
        }
        if ((z && z2) || z) {
            return android.R.string.kg_login_password_hint;
        }
        if (z4) {
            return R.string.user_add_user;
        }
        if (z5) {
            return R.string.add_user_supervised;
        }
        if (z7) {
            return R.string.manage_users;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("This should never happen!");
        return 0;
    }

    public final Integer getGuestUserRecordNameResourceId(UserRecord userRecord) {
        boolean z = userRecord.isGuest;
        if (z && userRecord.isCurrent) {
            return Integer.valueOf(R.string.guest_exit_quick_settings_button);
        }
        if (!z || userRecord.info == null) {
            return null;
        }
        return Integer.valueOf(android.R.string.kg_login_password_hint);
    }
}
