package com.android.wm.shell.common;

import java.util.function.BiConsumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class HandlerExecutor$$ExternalSyntheticLambda0 implements BiConsumer {
    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) throws SecurityException, IllegalArgumentException {
        HandlerExecutor.setThreadPriorityInternal((Integer) obj, (Integer) obj2);
    }
}
