package com.oplus.systemui.palmunlock.utils;

import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class CoroutineScopeProvider {
    public static final CoroutineScopeProvider INSTANCE = new CoroutineScopeProvider();
    private static final CoroutineScope ioScope = CoroutineScopeKt.CoroutineScope(JobKt.Job(null).plus(Dispatchers.getIO()));
    private static final CoroutineScope mainScope = CoroutineScopeKt.CoroutineScope(JobKt.Job(null).plus(Dispatchers.getMain()));
    private static final CoroutineScope defaultScope = CoroutineScopeKt.CoroutineScope(JobKt.Job(null).plus(Dispatchers.getDefault()));

    public final CoroutineScope getDefaultScope() {
        return defaultScope;
    }

    public final CoroutineScope getIoScope() {
        return ioScope;
    }

    public final CoroutineScope getMainScope() {
        return mainScope;
    }
}
