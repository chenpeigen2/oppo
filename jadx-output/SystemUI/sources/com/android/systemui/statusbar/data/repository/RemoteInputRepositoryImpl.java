package com.android.systemui.statusbar.data.repository;

import com.android.systemui.statusbar.NotificationRemoteInputManager;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class RemoteInputRepositoryImpl implements RemoteInputRepository {
    private final Flow _isRemoteInputActive;
    private final Flow isRemoteInputActive;
    private final NotificationRemoteInputManager notificationRemoteInputManager;
    private final MutableStateFlow remoteInputRowBottomBound;

    public RemoteInputRepositoryImpl(CoroutineScope coroutineScope, NotificationRemoteInputManager notificationRemoteInputManager) {
        this.notificationRemoteInputManager = notificationRemoteInputManager;
        Flow flowConflatedCallbackFlow = FlowConflatedKt.conflatedCallbackFlow(new RemoteInputRepositoryImpl$_isRemoteInputActive$1(this, null));
        this._isRemoteInputActive = flowConflatedCallbackFlow;
        this.isRemoteInputActive = flowConflatedCallbackFlow;
        this.remoteInputRowBottomBound = StateFlowKt.MutableStateFlow(null);
    }

    public final void closeRemoteInputs() {
        this.notificationRemoteInputManager.closeRemoteInputs();
    }

    @Override // com.android.systemui.statusbar.data.repository.RemoteInputRepository
    public Flow isRemoteInputActive() {
        return this.isRemoteInputActive;
    }

    @Override // com.android.systemui.statusbar.data.repository.RemoteInputRepository
    public void setRemoteInputRowBottomBound(Float f) {
        getRemoteInputRowBottomBound().setValue(f);
    }

    @Override // com.android.systemui.statusbar.data.repository.RemoteInputRepository
    public MutableStateFlow getRemoteInputRowBottomBound() {
        return this.remoteInputRowBottomBound;
    }
}
