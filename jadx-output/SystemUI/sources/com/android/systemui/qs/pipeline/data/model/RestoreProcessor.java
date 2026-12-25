package com.android.systemui.qs.pipeline.data.model;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface RestoreProcessor {
    default Object postProcessRestore(RestoreData restoreData, Continuation continuation) {
        return Unit.INSTANCE;
    }

    default Object preProcessRestore(RestoreData restoreData, Continuation continuation) {
        return Unit.INSTANCE;
    }
}
