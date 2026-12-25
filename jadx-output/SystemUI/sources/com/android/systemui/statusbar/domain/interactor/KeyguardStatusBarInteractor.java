package com.android.systemui.statusbar.domain.interactor;

import com.android.systemui.statusbar.data.repository.KeyguardStatusBarRepository;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class KeyguardStatusBarInteractor {
    private final Flow isKeyguardUserSwitcherEnabled;

    public KeyguardStatusBarInteractor(KeyguardStatusBarRepository keyguardStatusBarRepository) {
        this.isKeyguardUserSwitcherEnabled = keyguardStatusBarRepository.isKeyguardUserSwitcherEnabled();
    }

    public final Flow isKeyguardUserSwitcherEnabled() {
        return this.isKeyguardUserSwitcherEnabled;
    }
}
