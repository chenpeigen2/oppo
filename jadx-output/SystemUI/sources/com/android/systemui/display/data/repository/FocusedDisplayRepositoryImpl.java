package com.android.systemui.display.data.repository;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import com.android.wm.shell.shared.ShellTransitions;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class FocusedDisplayRepositoryImpl implements FocusedDisplayRepository {
    private final Executor backgroundExecutor;
    private final CoroutineScope backgroundScope;
    private final Flow focusTransitionData;
    private final StateFlow focusedDisplayId;
    private final StateFlow globallyFocusedTask;

    public FocusedDisplayRepositoryImpl(CoroutineScope coroutineScope, Executor executor, ShellTransitions shellTransitions, LogBuffer logBuffer) {
        this.backgroundScope = coroutineScope;
        this.backgroundExecutor = executor;
        Flow flowOnEach = FlowKt.onEach(FlowConflatedKt.conflatedCallbackFlow(new FocusedDisplayRepositoryImpl$focusTransitionData$1(shellTransitions, this, null)), new FocusedDisplayRepositoryImpl$focusTransitionData$2(logBuffer, null));
        this.focusTransitionData = flowOnEach;
        FocusedDisplayRepositoryImpl$special$$inlined$map$1 focusedDisplayRepositoryImpl$special$$inlined$map$1 = new FocusedDisplayRepositoryImpl$special$$inlined$map$1(0);
        focusedDisplayRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = flowOnEach;
        VarHandle.storeStoreFence();
        SharingStarted.Companion companion = SharingStarted.Companion;
        this.focusedDisplayId = FlowKt.stateIn(focusedDisplayRepositoryImpl$special$$inlined$map$1, coroutineScope, companion.getEagerly(), 0);
        FocusedDisplayRepositoryImpl$special$$inlined$map$1 focusedDisplayRepositoryImpl$special$$inlined$map$12 = new FocusedDisplayRepositoryImpl$special$$inlined$map$1(1);
        focusedDisplayRepositoryImpl$special$$inlined$map$12.$this_unsafeTransform$inlined = flowOnEach;
        VarHandle.storeStoreFence();
        this.globallyFocusedTask = FlowKt.stateIn(focusedDisplayRepositoryImpl$special$$inlined$map$12, coroutineScope, companion.getEagerly(), null);
    }

    public final CoroutineScope getBackgroundScope() {
        return this.backgroundScope;
    }

    public final Flow getFocusTransitionData() {
        return this.focusTransitionData;
    }

    @Override // com.android.systemui.display.data.repository.FocusedDisplayRepository
    public StateFlow getFocusedDisplayId() {
        return this.focusedDisplayId;
    }

    @Override // com.android.systemui.display.data.repository.FocusedDisplayRepository
    public StateFlow getGloballyFocusedTask() {
        return this.globallyFocusedTask;
    }
}
