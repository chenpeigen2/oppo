package com.android.systemui.cursorposition.data.repository;

import android.util.Log;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class SingleDisplayCursorPositionRepositoryImpl$createInputMonitorCallbackFlow$2 extends SuspendLambda implements Function3 {
    final /* synthetic */ int $displayId;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleDisplayCursorPositionRepositoryImpl$createInputMonitorCallbackFlow$2(int i, Continuation continuation) {
        super(3, continuation);
        this.$displayId = i;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        SingleDisplayCursorPositionRepositoryImpl$createInputMonitorCallbackFlow$2 singleDisplayCursorPositionRepositoryImpl$createInputMonitorCallbackFlow$2 = new SingleDisplayCursorPositionRepositoryImpl$createInputMonitorCallbackFlow$2(this.$displayId, (Continuation) obj3);
        singleDisplayCursorPositionRepositoryImpl$createInputMonitorCallbackFlow$2.L$0 = (Throwable) obj2;
        return singleDisplayCursorPositionRepositoryImpl$createInputMonitorCallbackFlow$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Throwable th = (Throwable) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        Log.e("CursorPositionPerDisplayRepositoryImpl", "Error creating input monitor for display " + this.$displayId, th);
        return Unit.INSTANCE;
    }
}
