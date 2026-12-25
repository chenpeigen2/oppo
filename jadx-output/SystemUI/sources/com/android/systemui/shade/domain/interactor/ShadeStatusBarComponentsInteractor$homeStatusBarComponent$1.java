package com.android.systemui.shade.domain.interactor;

import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class ShadeStatusBarComponentsInteractor$homeStatusBarComponent$1 extends SuspendLambda implements Function3 {
    /* synthetic */ int I$0;
    /* synthetic */ Object L$0;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        ShadeStatusBarComponentsInteractor$homeStatusBarComponent$1 shadeStatusBarComponentsInteractor$homeStatusBarComponent$1 = new ShadeStatusBarComponentsInteractor$homeStatusBarComponent$1(3, (Continuation) obj3);
        shadeStatusBarComponentsInteractor$homeStatusBarComponent$1.I$0 = iIntValue;
        shadeStatusBarComponentsInteractor$homeStatusBarComponent$1.L$0 = (Map) obj2;
        return shadeStatusBarComponentsInteractor$homeStatusBarComponent$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = this.I$0;
        Map map = (Map) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return map.get(Boxing.boxInt(i));
        }
        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
