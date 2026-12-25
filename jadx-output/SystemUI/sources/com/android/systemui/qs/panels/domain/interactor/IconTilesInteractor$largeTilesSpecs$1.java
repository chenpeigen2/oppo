package com.android.systemui.qs.panels.domain.interactor;

import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class IconTilesInteractor$largeTilesSpecs$1 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ IconTilesInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IconTilesInteractor$largeTilesSpecs$1(IconTilesInteractor iconTilesInteractor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = iconTilesInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        IconTilesInteractor$largeTilesSpecs$1 iconTilesInteractor$largeTilesSpecs$1 = new IconTilesInteractor$largeTilesSpecs$1(this.this$0, continuation);
        iconTilesInteractor$largeTilesSpecs$1.L$0 = obj;
        return iconTilesInteractor$largeTilesSpecs$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((IconTilesInteractor$largeTilesSpecs$1) create((Set) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Set set = (Set) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        IconTilesInteractor.access$logChange(this.this$0, set);
        return Unit.INSTANCE;
    }
}
