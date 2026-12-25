package com.android.systemui.user.data.repository;

import android.content.pm.UserInfo;
import android.os.UserHandle;
import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface UserRepository {
    default Flow getHasMultipleFullUsers() {
        Flow userInfos = getUserInfos();
        UserRepository$special$$inlined$map$1 userRepository$special$$inlined$map$1 = new UserRepository$special$$inlined$map$1();
        userRepository$special$$inlined$map$1.$this_unsafeTransform$inlined = userInfos;
        VarHandle.storeStoreFence();
        return FlowKt.distinctUntilChanged(userRepository$special$$inlined$map$1);
    }

    int getLastSelectedNonGuestUserId();

    int getMainUserId();

    Object getMainUserId(Continuation continuation);

    int getSecondaryUserId();

    StateFlow getSelectedUser();

    UserInfo getSelectedUserInfo();

    Object getUserImage(int i, int i2, Continuation continuation);

    Flow getUserInfos();

    Flow getUserSwitcherSettings();

    StateFlow isCurrentUserHeadlessSystemUser();

    AtomicBoolean isGuestUserCreationScheduled();

    StateFlow isPolicyManagerLogoutEnabled();

    StateFlow isUserManagerLogoutEnabled();

    Flow isUserUnlocked(UserHandle userHandle);

    Object logOutWithPolicyManager(Continuation continuation);

    Object logOutWithUserManager(Continuation continuation);

    Flow selectedUserInfo();

    void setGuestUserResetting(boolean z);

    void setRefreshUsersPaused(boolean z);

    void setSecondaryUserId(int i);
}
