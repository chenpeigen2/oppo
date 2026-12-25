package com.android.systemui.user.domain.interactor;

import android.content.pm.UserInfo;
import android.os.UserHandle;
import android.os.UserManager;
import com.android.systemui.user.data.repository.UserRepository;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class UserActionsUtil {
    public static final UserActionsUtil INSTANCE = new UserActionsUtil();

    public static boolean canAddMoreUsers(UserManager userManager, UserRepository userRepository, boolean z, boolean z2, String str) {
        if (!z || !z2) {
            return false;
        }
        UserInfo selectedUserInfo = userRepository.getSelectedUserInfo();
        return (selectedUserInfo.isAdmin() || selectedUserInfo.id == 0) && !userManager.hasUserRestrictionForUser("no_add_user", UserHandle.of(selectedUserInfo.id)) && !userManager.hasUserRestrictionForUser("no_add_user", UserHandle.SYSTEM) && userManager.canAddMoreUsers(str);
    }

    public final boolean canCreateGuest(UserManager userManager, UserRepository userRepository, boolean z, boolean z2) {
        return canAddMoreUsers(userManager, userRepository, z, z2, "android.os.usertype.full.GUEST");
    }

    public final boolean canCreateSupervisedUser(UserManager userManager, UserRepository userRepository, boolean z, boolean z2, String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return canCreateUser(userManager, userRepository, z, z2);
    }

    public final boolean canCreateUser(UserManager userManager, UserRepository userRepository, boolean z, boolean z2) {
        return canAddMoreUsers(userManager, userRepository, z, z2, "android.os.usertype.full.SECONDARY");
    }

    public final boolean canManageUsers(UserRepository userRepository, boolean z) {
        return z && userRepository.getSelectedUserInfo().isAdmin();
    }
}
