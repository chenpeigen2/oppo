package com.android.systemui.qs.tiles.base.shared.model;

import com.android.systemui.coroutines.TracingKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.SupervisorKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class QSTileCoroutineScopeFactory {
    private final CoroutineDispatcher bgDispatcher;

    public QSTileCoroutineScopeFactory(CoroutineDispatcher coroutineDispatcher) {
        this.bgDispatcher = coroutineDispatcher;
    }

    public final CoroutineScope create() {
        return CoroutineScopeKt.CoroutineScope(this.bgDispatcher.plus(SupervisorKt.SupervisorJob(null)).plus(TracingKt.newTracingContext("QSTileScope")));
    }
}
