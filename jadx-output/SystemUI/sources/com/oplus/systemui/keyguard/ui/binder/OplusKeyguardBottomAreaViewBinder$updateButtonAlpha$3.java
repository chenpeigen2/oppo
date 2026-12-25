package com.oplus.systemui.keyguard.ui.binder;

import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function5;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
final class OplusKeyguardBottomAreaViewBinder$updateButtonAlpha$3 extends SuspendLambda implements Function5 {
    final /* synthetic */ String $viewId;
    /* synthetic */ float F$0;
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusKeyguardBottomAreaViewBinder$updateButtonAlpha$3(String str, Continuation continuation) {
        super(5, continuation);
        this.$viewId = str;
    }

    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        float fFloatValue = ((Number) obj2).floatValue();
        ((Number) obj3).intValue();
        OplusKeyguardBottomAreaViewBinder$updateButtonAlpha$3 oplusKeyguardBottomAreaViewBinder$updateButtonAlpha$3 = new OplusKeyguardBottomAreaViewBinder$updateButtonAlpha$3(this.$viewId, (Continuation) obj5);
        oplusKeyguardBottomAreaViewBinder$updateButtonAlpha$3.Z$0 = zBooleanValue;
        oplusKeyguardBottomAreaViewBinder$updateButtonAlpha$3.F$0 = fFloatValue;
        oplusKeyguardBottomAreaViewBinder$updateButtonAlpha$3.L$0 = (Float) obj4;
        return oplusKeyguardBottomAreaViewBinder$updateButtonAlpha$3.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        float fMin = this.F$0;
        Float f = (Float) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (z) {
            fMin = 0.3f;
        }
        String str = this.$viewId;
        StringBuilder sb = new StringBuilder("updateButtonAlpha: viewId=");
        sb.append(str);
        sb.append(", dragOverrideAlpha=");
        sb.append(f);
        sb.append(", baseAlpha=");
        ChildHelper$$ExternalSyntheticOutline0.m(fMin, "OplusKeyguardBottomAreaViewBinder", sb);
        if (f != null) {
            fMin = Math.min(fMin, f.floatValue());
        }
        return Boxing.boxFloat(fMin);
    }
}
