package com.android.app.displaylib;

import android.util.Log;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt___SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class DisplayRepositoryImpl$pendingDisplayIds$1 extends SuspendLambda implements Function4 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$2;
    int label;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        DisplayRepositoryImpl$pendingDisplayIds$1 displayRepositoryImpl$pendingDisplayIds$1 = new DisplayRepositoryImpl$pendingDisplayIds$1(4, (Continuation) obj4);
        displayRepositoryImpl$pendingDisplayIds$1.L$0 = (Set) obj;
        displayRepositoryImpl$pendingDisplayIds$1.L$1 = (Set) obj2;
        displayRepositoryImpl$pendingDisplayIds$1.L$2 = (Set) obj3;
        return displayRepositoryImpl$pendingDisplayIds$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Set set = (Set) this.L$0;
        Set set2 = (Set) this.L$1;
        Set set3 = (Set) this.L$2;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (DisplayRepositoryImpl.Companion.getDEBUG()) {
            Log.d("DisplayRepository", "combining enabled=" + set + ", connectedExternalDisplayIds=" + set2 + ", ignored=" + set3);
        }
        return SetsKt___SetsKt.minus(SetsKt___SetsKt.minus(set2, (Iterable) set), (Iterable) set3);
    }
}
