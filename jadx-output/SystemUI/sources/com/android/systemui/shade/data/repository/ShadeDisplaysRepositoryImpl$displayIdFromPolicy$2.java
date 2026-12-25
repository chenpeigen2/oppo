package com.android.systemui.shade.data.repository;

import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class ShadeDisplaysRepositoryImpl$displayIdFromPolicy$2 extends SuspendLambda implements Function4 {
    /* synthetic */ int I$0;
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    int label;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int iIntValue = ((Number) obj).intValue();
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        ShadeDisplaysRepositoryImpl$displayIdFromPolicy$2 shadeDisplaysRepositoryImpl$displayIdFromPolicy$2 = new ShadeDisplaysRepositoryImpl$displayIdFromPolicy$2(4, (Continuation) obj4);
        shadeDisplaysRepositoryImpl$displayIdFromPolicy$2.I$0 = iIntValue;
        shadeDisplaysRepositoryImpl$displayIdFromPolicy$2.L$0 = (Set) obj2;
        shadeDisplaysRepositoryImpl$displayIdFromPolicy$2.Z$0 = zBooleanValue;
        return shadeDisplaysRepositoryImpl$displayIdFromPolicy$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = this.I$0;
        Set set = (Set) this.L$0;
        boolean z = this.Z$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (z || !set.contains(Boxing.boxInt(i))) {
            i = 0;
        }
        return Boxing.boxInt(i);
    }
}
