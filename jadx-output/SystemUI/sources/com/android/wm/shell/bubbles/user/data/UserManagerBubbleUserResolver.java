package com.android.wm.shell.bubbles.user.data;

import android.content.pm.UserInfo;
import android.os.UserManager;
import com.android.users.UserType;
import com.android.wm.shell.bubbles.user.model.BubbleUserInfo;
import com.android.wm.shell.dagger.WMSingleton;
import com.android.wm.shell.shared.bubbles.logging.BubbleLog;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@WMSingleton
/* loaded from: classes7.dex */
public final class UserManagerBubbleUserResolver implements BubbleUserResolver {
    private final UserManager userManager;

    public UserManagerBubbleUserResolver(UserManager userManager) {
        this.userManager = userManager;
    }

    @Override // com.android.wm.shell.bubbles.user.data.BubbleUserResolver
    public BubbleUserInfo resolve(int i) {
        UserType userType;
        UserInfo userInfo = this.userManager.getUserInfo(i);
        if (userInfo == null) {
            BubbleLog.e$default("UserManagerUserResolver could not resolve user with id %d", new Object[]{Integer.valueOf(i)}, null, 4, null);
            userType = UserType.MAIN;
        } else {
            userType = userInfo.isCloneProfile() ? UserType.CLONED : userInfo.isManagedProfile() ? UserType.WORK : userInfo.isPrivateProfile() ? UserType.PRIVATE : UserType.MAIN;
        }
        return new BubbleUserInfo(i, userType);
    }
}
