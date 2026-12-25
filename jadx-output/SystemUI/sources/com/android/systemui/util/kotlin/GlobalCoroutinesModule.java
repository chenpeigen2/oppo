package com.android.systemui.util.kotlin;

import androidx.compose.ui.platform.AndroidUiDispatcher;
import com.android.systemui.coroutines.TracingKt;
import com.android.systemui.util.compose.state.SnapshotFlowBuilder;
import kotlin.Deprecated;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class GlobalCoroutinesModule {
    public final CoroutineContext androidUiDispatcher() {
        return AndroidUiDispatcher.Companion.getMain();
    }

    public final CoroutineScope applicationScope(CoroutineContext coroutineContext) {
        return CoroutineScopeKt.CoroutineScope(coroutineContext.plus(TracingKt.newTracingContext("ApplicationScope")));
    }

    public final CoroutineContext mainCoroutineContext() {
        return Dispatchers.getMain().getImmediate();
    }

    @Deprecated
    public final CoroutineDispatcher mainDispatcher() {
        return Dispatchers.getMain().getImmediate();
    }

    public final CoroutineContext mainImmediateContext() {
        return Dispatchers.getMain().getImmediate();
    }

    public final CoroutineDispatcher mainImmediateDispatcher() {
        return Dispatchers.getMain().getImmediate();
    }

    public final CoroutineScope mainImmediateScope(CoroutineContext coroutineContext) {
        return CoroutineScopeKt.CoroutineScope(coroutineContext.plus(TracingKt.newTracingContext("MainImmediateScope")));
    }

    public final SnapshotFlowBuilder mainSnapshotFlowBuilder() {
        return SnapshotFlowBuilder.Companion.getMain();
    }
}
