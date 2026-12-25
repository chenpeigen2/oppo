package com.android.systemui.controls.settings;

import com.android.systemui.user.data.repository.UserRepository;
import com.android.systemui.util.settings.SecureSettings;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ControlsSettingsRepositoryImpl implements ControlsSettingsRepository {
    private final CoroutineDispatcher backgroundDispatcher;
    private final CoroutineScope scope;
    private final SecureSettings secureSettings;
    private final UserRepository userRepository;
    private final StateFlow canShowControlsInLockscreen = makeFlowForSetting("lockscreen_show_controls");
    private final StateFlow allowActionOnTrivialControlsInLockscreen = makeFlowForSetting("lockscreen_allow_trivial_controls");

    public ControlsSettingsRepositoryImpl(CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, UserRepository userRepository, SecureSettings secureSettings) {
        this.scope = coroutineScope;
        this.backgroundDispatcher = coroutineDispatcher;
        this.userRepository = userRepository;
        this.secureSettings = secureSettings;
    }

    @Override // com.android.systemui.controls.settings.ControlsSettingsRepository
    public StateFlow getAllowActionOnTrivialControlsInLockscreen() {
        return this.allowActionOnTrivialControlsInLockscreen;
    }

    @Override // com.android.systemui.controls.settings.ControlsSettingsRepository
    public StateFlow getCanShowControlsInLockscreen() {
        return this.canShowControlsInLockscreen;
    }

    public final StateFlow makeFlowForSetting(String str) {
        return FlowKt.stateIn(FlowKt.transformLatest(FlowKt.distinctUntilChanged(this.userRepository.selectedUserInfo()), new ControlsSettingsRepositoryImpl$makeFlowForSetting$$inlined$flatMapLatest$1(null, this, str)), this.scope, SharingStarted.Companion.getEagerly(), Boolean.FALSE);
    }
}
