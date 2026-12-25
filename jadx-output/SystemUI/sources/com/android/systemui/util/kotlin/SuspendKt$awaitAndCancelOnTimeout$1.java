package com.android.systemui.util.kotlin;

import kotlin.Result;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class SuspendKt$awaitAndCancelOnTimeout$1<R> extends ContinuationImpl {
    long J$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM6897awaitAndCancelOnTimeout8Mi8wO0 = SuspendKt.m6897awaitAndCancelOnTimeout8Mi8wO0(null, 0L, this);
        return objM6897awaitAndCancelOnTimeout8Mi8wO0 == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM6897awaitAndCancelOnTimeout8Mi8wO0 : new Result(objM6897awaitAndCancelOnTimeout8Mi8wO0);
    }
}
