package com.android.systemui.statusbar.policy;

import com.android.systemui.statusbar.policy.UserSwitcherController;
import com.android.systemui.user.domain.interactor.UserSwitcherInteractor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class UserSwitcherController$addUserSwitchCallback$interactorCallback$1 implements UserSwitcherInteractor.UserCallback {
    public /* synthetic */ UserSwitcherController.UserSwitchCallback $callback;

    @Override // com.android.systemui.user.domain.interactor.UserSwitcherInteractor.UserCallback
    public final void onUserStateChanged() {
        this.$callback.onUserSwitched();
    }
}
