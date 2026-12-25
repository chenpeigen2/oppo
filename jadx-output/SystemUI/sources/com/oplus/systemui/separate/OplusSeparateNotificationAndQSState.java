package com.oplus.systemui.separate;

import com.oplus.systemui.separate.data.repository.OplusPanelModeRepository;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusSeparateNotificationAndQSState {
    private final StateFlow enableSeparateNotificationAndQS;

    public OplusSeparateNotificationAndQSState(OplusPanelModeRepository oplusPanelModeRepository) {
        this.enableSeparateNotificationAndQS = oplusPanelModeRepository.getEnableSeparateNotificationAndQS();
    }

    public final StateFlow getEnableSeparateNotificationAndQS() {
        return this.enableSeparateNotificationAndQS;
    }
}
