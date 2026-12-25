package com.android.systemui.deviceentry.data.repository;

import com.android.internal.widget.LockPatternUtils;
import com.android.systemui.deviceentry.shared.model.DeviceUnlockStatus;
import com.android.systemui.user.data.repository.UserRepository;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DeviceEntryRepositoryImpl implements DeviceEntryRepository {
    private final CoroutineDispatcher backgroundDispatcher;
    private final MutableStateFlow deviceUnlockStatus = StateFlowKt.MutableStateFlow(new DeviceUnlockStatus(false, null));
    private final LockPatternUtils lockPatternUtils;
    private final UserRepository userRepository;

    public DeviceEntryRepositoryImpl(CoroutineDispatcher coroutineDispatcher, UserRepository userRepository, LockPatternUtils lockPatternUtils) {
        this.backgroundDispatcher = coroutineDispatcher;
        this.userRepository = userRepository;
        this.lockPatternUtils = lockPatternUtils;
    }

    @Override // com.android.systemui.deviceentry.data.repository.DeviceEntryRepository
    public MutableStateFlow getDeviceUnlockStatus() {
        return this.deviceUnlockStatus;
    }
}
