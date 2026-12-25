package com.android.systemui.user.data.repository;

import com.android.systemui.statusbar.policy.UserInfoControllerImpl;
import com.android.systemui.statusbar.policy.UserSwitcherController;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class UserSwitcherRepositoryImpl$currentUserInfo$1$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ UserSwitcherRepositoryImpl f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ UserSwitcherRepositoryImpl$currentUserInfo$1$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                UserSwitcherRepositoryImpl userSwitcherRepositoryImpl = this.f$0;
                ((UserInfoControllerImpl) userSwitcherRepositoryImpl.userInfoController).removeCallback((UserSwitcherRepositoryImpl$currentUserInfo$1$listener$1) this.f$1);
                break;
            default:
                UserSwitcherRepositoryImpl userSwitcherRepositoryImpl2 = this.f$0;
                userSwitcherRepositoryImpl2.userSwitcherController.removeUserSwitchCallback((UserSwitcherController.UserSwitchCallback) this.f$1);
                break;
        }
        return Unit.INSTANCE;
    }
}
