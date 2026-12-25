package com.android.systemui.shade.domain.interactor;

import com.android.systemui.keyguard.shared.model.StatusBarState;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function6;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class ShadeInteractorLegacyImpl$shadeExpansion$1 extends SuspendLambda implements Function6 {
    /* synthetic */ float F$0;
    /* synthetic */ float F$1;
    /* synthetic */ float F$2;
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    int label;

    public ShadeInteractorLegacyImpl$shadeExpansion$1(Continuation continuation) {
        super(6, continuation);
    }

    @Override // kotlin.jvm.functions.Function6
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        float fFloatValue = ((Number) obj).floatValue();
        float fFloatValue2 = ((Number) obj3).floatValue();
        float fFloatValue3 = ((Number) obj4).floatValue();
        boolean zBooleanValue = ((Boolean) obj5).booleanValue();
        ShadeInteractorLegacyImpl$shadeExpansion$1 shadeInteractorLegacyImpl$shadeExpansion$1 = new ShadeInteractorLegacyImpl$shadeExpansion$1((Continuation) obj6);
        shadeInteractorLegacyImpl$shadeExpansion$1.F$0 = fFloatValue;
        shadeInteractorLegacyImpl$shadeExpansion$1.L$0 = (StatusBarState) obj2;
        shadeInteractorLegacyImpl$shadeExpansion$1.F$1 = fFloatValue2;
        shadeInteractorLegacyImpl$shadeExpansion$1.F$2 = fFloatValue3;
        shadeInteractorLegacyImpl$shadeExpansion$1.Z$0 = zBooleanValue;
        return shadeInteractorLegacyImpl$shadeExpansion$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        float f = this.F$0;
        StatusBarState statusBarState = (StatusBarState) this.L$0;
        float f2 = this.F$1;
        float f3 = this.F$2;
        boolean z = this.Z$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        int iOrdinal = statusBarState.ordinal();
        if (iOrdinal == 0) {
            f = (z || f3 <= 0.0f) ? f2 : 1.0f - f3;
        } else if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            f = 1.0f;
        }
        return Boxing.boxFloat(f);
    }
}
