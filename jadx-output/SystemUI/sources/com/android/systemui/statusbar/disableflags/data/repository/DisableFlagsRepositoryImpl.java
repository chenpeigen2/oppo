package com.android.systemui.statusbar.disableflags.data.repository;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.disableflags.DisableFlagsLogger;
import com.android.systemui.statusbar.policy.RemoteInputQuickSettingsDisabler;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class DisableFlagsRepositoryImpl implements DisableFlagsRepository {
    private final StateFlow disableFlags;
    private final DisableFlagsLogger disableFlagsLogger;
    private final LogBuffer logBuffer;
    public final int thisDisplayId;

    public DisableFlagsRepositoryImpl(CommandQueue commandQueue, int i, CoroutineScope coroutineScope, RemoteInputQuickSettingsDisabler remoteInputQuickSettingsDisabler, LogBuffer logBuffer, DisableFlagsLogger disableFlagsLogger) {
        this.thisDisplayId = i;
        this.logBuffer = logBuffer;
        this.disableFlagsLogger = disableFlagsLogger;
        this.disableFlags = FlowKt.stateIn(FlowKt.onEach(FlowKt.distinctUntilChanged(FlowConflatedKt.conflatedCallbackFlow(new DisableFlagsRepositoryImpl$disableFlags$1(commandQueue, this, remoteInputQuickSettingsDisabler, null))), new DisableFlagsRepositoryImpl$disableFlags$2(this, null)), coroutineScope, SharingStarted.Companion.getEagerly(), DisableFlagsRepository.Companion.getDISABLE_FLAGS_DEFAULT());
    }

    @Override // com.android.systemui.statusbar.disableflags.data.repository.DisableFlagsRepository
    public StateFlow getDisableFlags() {
        return this.disableFlags;
    }
}
