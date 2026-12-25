package com.android.systemui.statusbar.window.data.repository;

import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.window.shared.model.StatusBarWindowState;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class StatusBarWindowStatePerDisplayRepositoryImpl implements StatusBarWindowStatePerDisplayRepository {
    private final CommandQueue commandQueue;
    private final CoroutineScope scope;
    public final int thisDisplayId;
    private final StateFlow windowState;

    public StatusBarWindowStatePerDisplayRepositoryImpl(int i, CommandQueue commandQueue, CoroutineScope coroutineScope) {
        this.thisDisplayId = i;
        this.commandQueue = commandQueue;
        this.scope = coroutineScope;
        this.windowState = FlowKt.stateIn(FlowConflatedKt.conflatedCallbackFlow(new StatusBarWindowStatePerDisplayRepositoryImpl$windowState$1(this, null)), coroutineScope, SharingStarted.Companion.getEagerly(), StatusBarWindowState.Showing);
    }

    @Override // com.android.systemui.statusbar.window.data.repository.StatusBarWindowStatePerDisplayRepository
    public StateFlow getWindowState() {
        return this.windowState;
    }
}
