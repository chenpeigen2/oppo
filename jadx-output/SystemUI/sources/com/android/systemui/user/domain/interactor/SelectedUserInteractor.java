package com.android.systemui.user.domain.interactor;

import com.android.systemui.user.data.repository.UserRepository;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class SelectedUserInteractor {
    private final StateFlow isCurrentUserHeadlessSystemUser;
    private final Flow isUserSwitching;
    private final UserRepository repository;
    private final Flow selectedUser;
    private final Flow selectedUserInfo;

    public SelectedUserInteractor(UserRepository userRepository) {
        this.repository = userRepository;
        Flow flowSelectedUserInfo = userRepository.selectedUserInfo();
        SelectedUserInteractor$special$$inlined$map$1 selectedUserInteractor$special$$inlined$map$1 = new SelectedUserInteractor$special$$inlined$map$1(0);
        selectedUserInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = flowSelectedUserInfo;
        VarHandle.storeStoreFence();
        this.selectedUser = FlowKt.distinctUntilChanged(selectedUserInteractor$special$$inlined$map$1);
        this.selectedUserInfo = userRepository.selectedUserInfo();
        this.isCurrentUserHeadlessSystemUser = userRepository.isCurrentUserHeadlessSystemUser();
        StateFlow selectedUser = userRepository.getSelectedUser();
        SelectedUserInteractor$special$$inlined$map$1 selectedUserInteractor$special$$inlined$map$12 = new SelectedUserInteractor$special$$inlined$map$1(1);
        selectedUserInteractor$special$$inlined$map$12.$this_unsafeTransform$inlined = selectedUser;
        VarHandle.storeStoreFence();
        this.isUserSwitching = FlowKt.distinctUntilChanged(selectedUserInteractor$special$$inlined$map$12);
    }

    public final Integer getMainUserId() {
        return Integer.valueOf(this.repository.getMainUserId());
    }

    public final Flow getSelectedUser() {
        return this.selectedUser;
    }

    public final int getSelectedUserId() {
        return this.repository.getSelectedUserInfo().id;
    }

    public final Flow getSelectedUserInfo() {
        return this.selectedUserInfo;
    }

    public final StateFlow isCurrentUserHeadlessSystemUser() {
        return this.isCurrentUserHeadlessSystemUser;
    }

    public final Flow isUserSwitching() {
        return this.isUserSwitching;
    }
}
