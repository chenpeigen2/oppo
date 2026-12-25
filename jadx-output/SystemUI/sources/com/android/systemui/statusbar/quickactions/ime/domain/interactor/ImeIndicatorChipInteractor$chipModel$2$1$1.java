package com.android.systemui.statusbar.quickactions.ime.domain.interactor;

import com.android.systemui.inputmethod.data.model.InputMethodModel;
import com.android.systemui.statusbar.quickactions.ime.shared.model.ImeIndicatorChipModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class ImeIndicatorChipInteractor$chipModel$2$1$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ImeIndicatorChipInteractor$chipModel$2$1$1 imeIndicatorChipInteractor$chipModel$2$1$1 = new ImeIndicatorChipInteractor$chipModel$2$1$1(3, (Continuation) obj3);
        imeIndicatorChipInteractor$chipModel$2$1$1.Z$0 = zBooleanValue;
        imeIndicatorChipInteractor$chipModel$2$1$1.L$0 = (InputMethodModel.Subtype) obj2;
        return imeIndicatorChipInteractor$chipModel$2$1$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        InputMethodModel.Subtype subtype = (InputMethodModel.Subtype) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return new ImeIndicatorChipModel(z, subtype);
        }
        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
