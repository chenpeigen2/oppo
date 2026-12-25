package com.android.systemui.statusbar.policy.domain.interactor;

import com.android.systemui.statusbar.policy.data.repository.UserSetupRepository;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class UserSetupInteractor {
    private final Flow isUserSetUp;

    public UserSetupInteractor(UserSetupRepository userSetupRepository) {
        this.isUserSetUp = userSetupRepository.isUserSetUp();
    }

    public final Flow isUserSetUp() {
        return this.isUserSetUp;
    }
}
