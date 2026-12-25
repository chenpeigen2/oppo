package com.android.systemui.util.kotlin;

import kotlin.Result;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class SuspendKt$launchWithTimeout$1<R> extends ContinuationImpl {
    long J$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM6898launchWithTimeoutKLykuaI = SuspendKt.m6898launchWithTimeoutKLykuaI(0L, null, this);
        return objM6898launchWithTimeoutKLykuaI == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM6898launchWithTimeoutKLykuaI : new Result(objM6898launchWithTimeoutKLykuaI);
    }
}
