package com.oplus.systemui.qs.detail.viewmodel;

import android.content.res.Resources;
import android.view.ViewGroup;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final class QSDetailContainerViewModel$marginLayoutParams$2 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ QSDetailContainerViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QSDetailContainerViewModel$marginLayoutParams$2(QSDetailContainerViewModel qSDetailContainerViewModel, Continuation continuation) {
        super(2, continuation);
        this.this$0 = qSDetailContainerViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        QSDetailContainerViewModel$marginLayoutParams$2 qSDetailContainerViewModel$marginLayoutParams$2 = new QSDetailContainerViewModel$marginLayoutParams$2(this.this$0, continuation);
        qSDetailContainerViewModel$marginLayoutParams$2.L$0 = obj;
        return qSDetailContainerViewModel$marginLayoutParams$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((QSDetailContainerViewModel$marginLayoutParams$2) create((ViewGroup.MarginLayoutParams) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        QSDetailContainerViewModel.access$updateMarginLayoutParams(this.this$0, marginLayoutParams);
        return Unit.INSTANCE;
    }
}
