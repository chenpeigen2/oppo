package com.android.systemui.deviceentry.domain.interactor;

import com.android.systemui.deviceentry.data.repository.DeviceEntryBypassRepository;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DeviceEntryBypassInteractor {
    private final StateFlow isBypassEnabled;

    public DeviceEntryBypassInteractor(DeviceEntryBypassRepository deviceEntryBypassRepository) {
        this.isBypassEnabled = deviceEntryBypassRepository.isBypassEnabled();
    }

    public final StateFlow isBypassEnabled() {
        return this.isBypassEnabled;
    }
}
