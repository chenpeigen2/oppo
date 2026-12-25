package com.android.systemui.deviceentry.domain.interactor;

import com.android.systemui.keyguard.domain.interactor.TrustInteractor;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ActiveUnlockInteractor {
    private final Flow activeUnlockAllowed;
    private final CoroutineScope applicationScope;
    private final StateFlow canRunActiveUnlock;
    private final Flow currentUserActiveUnlockEnabled;

    public ActiveUnlockInteractor(CoroutineScope coroutineScope, SelectedUserInteractor selectedUserInteractor, DeviceUnlockedInteractor deviceUnlockedInteractor, DeviceEntryBiometricsAllowedInteractor deviceEntryBiometricsAllowedInteractor, TrustInteractor trustInteractor) {
        this.applicationScope = coroutineScope;
        Flow flowIsCurrentUserActiveUnlockEnabled = trustInteractor.isCurrentUserActiveUnlockEnabled();
        this.currentUserActiveUnlockEnabled = flowIsCurrentUserActiveUnlockEnabled;
        this.activeUnlockAllowed = FlowKt.combine(selectedUserInteractor.isUserSwitching(), deviceUnlockedInteractor.getDeviceUnlockStatus(), deviceEntryBiometricsAllowedInteractor.isFingerprintAuthCurrentlyAllowed(), new ActiveUnlockInteractor$activeUnlockAllowed$1(4, null));
        this.canRunActiveUnlock = FlowKt.stateIn(FlowKt.transformLatest(flowIsCurrentUserActiveUnlockEnabled, new ActiveUnlockInteractor$special$$inlined$flatMapLatest$1(null, this)), coroutineScope, SharingStarted.Companion.getEagerly(), Boolean.FALSE);
    }

    public final StateFlow getCanRunActiveUnlock() {
        return this.canRunActiveUnlock;
    }
}
