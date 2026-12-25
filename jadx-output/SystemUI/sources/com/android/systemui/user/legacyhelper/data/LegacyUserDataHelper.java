package com.android.systemui.user.legacyhelper.data;

import android.content.Context;
import com.android.settingslib.RestrictedLockUtils;
import com.android.systemui.R;
import com.android.systemui.user.data.source.UserRecord;
import com.android.systemui.user.shared.model.UserActionModel;
import com.android.systemui.util.policy.UserRestrictionChecker;
import kotlinx.coroutines.JobSupport$$ExternalSyntheticBUOutline0;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class LegacyUserDataHelper {
    public static final LegacyUserDataHelper INSTANCE = new LegacyUserDataHelper();

    public static final UserRecord createRecord(Context context, int i, UserActionModel userActionModel, boolean z, boolean z2, UserRestrictionChecker userRestrictionChecker) {
        boolean z3 = userActionModel == UserActionModel.ENTER_GUEST_MODE;
        boolean z4 = userActionModel == UserActionModel.ADD_USER;
        boolean z5 = userActionModel == UserActionModel.ADD_SUPERVISED_USER;
        INSTANCE.getClass();
        RestrictedLockUtils.EnforcedAdmin enforcedAdminCheckIfRestrictionEnforced = userRestrictionChecker.checkIfRestrictionEnforced(context, "no_add_user", i);
        return new UserRecord(null, null, z3, false, z4, z, z2, z5, (enforcedAdminCheckIfRestrictionEnforced == null || userRestrictionChecker.hasBaseUserRestriction(context, "no_add_user", i)) ? null : enforcedAdminCheckIfRestrictionEnforced, userActionModel == UserActionModel.NAVIGATE_TO_USER_MANAGEMENT, 11);
    }

    public static final int getAvatarSize(Context context) {
        return context.getResources().getDimensionPixelSize(R.dimen.max_avatar_size);
    }

    public final boolean isUser(UserRecord userRecord) {
        return userRecord.info != null;
    }

    public final UserActionModel toUserActionModel(UserRecord userRecord) {
        if (isUser(userRecord)) {
            Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
            return null;
        }
        if (userRecord.isAddUser) {
            return UserActionModel.ADD_USER;
        }
        if (userRecord.isAddSupervisedUser) {
            return UserActionModel.ADD_SUPERVISED_USER;
        }
        if (userRecord.isGuest) {
            return UserActionModel.ENTER_GUEST_MODE;
        }
        if (userRecord.isManageUsers) {
            return UserActionModel.NAVIGATE_TO_USER_MANAGEMENT;
        }
        JobSupport$$ExternalSyntheticBUOutline0.m(userRecord, "Not a known action: ");
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.android.systemui.user.data.source.UserRecord createRecord(android.content.Context r12, android.os.UserManager r13, android.graphics.Bitmap r14, android.content.pm.UserInfo r15, boolean r16, boolean r17) {
        /*
            boolean r3 = r15.isGuest()
            com.android.systemui.user.data.source.UserRecord r0 = new com.android.systemui.user.data.source.UserRecord
            com.android.systemui.user.legacyhelper.data.LegacyUserDataHelper r1 = com.android.systemui.user.legacyhelper.data.LegacyUserDataHelper.INSTANCE
            r1.getClass()
            boolean r1 = r15.isGuest()
            r2 = 1
            r4 = 0
            if (r1 == 0) goto L15
        L13:
            r14 = r4
            goto L29
        L15:
            if (r14 == 0) goto L18
            goto L29
        L18:
            int r14 = r15.id
            android.graphics.Bitmap r13 = r13.getUserIcon(r14)
            if (r13 != 0) goto L21
            goto L13
        L21:
            int r12 = getAvatarSize(r12)
            android.graphics.Bitmap r14 = android.graphics.Bitmap.createScaledBitmap(r13, r12, r12, r2)
        L29:
            if (r17 != 0) goto L31
            if (r16 == 0) goto L30
            if (r3 != 0) goto L30
            goto L31
        L30:
            r2 = 0
        L31:
            r7 = r2
            r10 = 0
            r11 = 944(0x3b0, float:1.323E-42)
            r5 = 0
            r6 = 0
            r8 = 0
            r9 = 0
            r2 = r14
            r1 = r15
            r4 = r16
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.user.legacyhelper.data.LegacyUserDataHelper.createRecord(android.content.Context, android.os.UserManager, android.graphics.Bitmap, android.content.pm.UserInfo, boolean, boolean):com.android.systemui.user.data.source.UserRecord");
    }
}
