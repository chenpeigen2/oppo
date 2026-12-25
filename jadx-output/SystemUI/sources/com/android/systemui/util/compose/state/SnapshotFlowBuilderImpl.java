package com.android.systemui.util.compose.state;

import androidx.compose.runtime.SnapshotFlowManager;
import androidx.compose.runtime.SnapshotStateKt;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class SnapshotFlowBuilderImpl implements SnapshotFlowBuilder {
    private final CoroutineContext context;
    private final SnapshotFlowManager manager = new SnapshotFlowManager();
    private final AtomicReference<Function0> onDisposeRef;

    public SnapshotFlowBuilderImpl(CoroutineContext coroutineContext, Function0 function0) {
        this.context = coroutineContext;
        this.onDisposeRef = new AtomicReference<>(function0);
    }

    @Override // com.android.systemui.util.compose.state.SnapshotFlowBuilder
    public <R> Flow snapshotFlow(Function0 function0) {
        return FlowKt.flowOn(SnapshotStateKt.snapshotFlow(this.manager, function0), this.context);
    }
}
