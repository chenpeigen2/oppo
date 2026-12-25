package com.android.systemui.unfold.data.repository;

import android.os.PowerManager;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.util.concurrent.Executor;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ScreenTimeoutPolicyRepository {
    private final Executor executor;
    private final PowerManager powerManager;
    private final CoroutineScope scope;
    private final StateFlow screenTimeoutActive;

    public ScreenTimeoutPolicyRepository(PowerManager powerManager, Executor executor, CoroutineScope coroutineScope) {
        this.powerManager = powerManager;
        this.executor = executor;
        this.scope = coroutineScope;
        this.screenTimeoutActive = FlowKt.stateIn(FlowConflatedKt.conflatedCallbackFlow(new ScreenTimeoutPolicyRepository$screenTimeoutActive$1(this, null)), coroutineScope, SharingStarted.Companion.getEagerly(), Boolean.TRUE);
    }

    public final StateFlow getScreenTimeoutActive() {
        return this.screenTimeoutActive;
    }
}
