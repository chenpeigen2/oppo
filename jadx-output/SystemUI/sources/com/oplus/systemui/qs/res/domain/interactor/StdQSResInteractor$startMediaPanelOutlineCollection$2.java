package com.oplus.systemui.qs.res.domain.interactor;

import android.content.res.Resources;
import com.oplus.systemui.qs.base.res.util.QSConstant;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class StdQSResInteractor$startMediaPanelOutlineCollection$2 extends SuspendLambda implements Function3 {
    /* synthetic */ int I$0;
    int label;
    final /* synthetic */ StdQSResInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StdQSResInteractor$startMediaPanelOutlineCollection$2(StdQSResInteractor stdQSResInteractor, Continuation continuation) {
        super(3, continuation);
        this.this$0 = stdQSResInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj2).intValue();
        StdQSResInteractor$startMediaPanelOutlineCollection$2 stdQSResInteractor$startMediaPanelOutlineCollection$2 = new StdQSResInteractor$startMediaPanelOutlineCollection$2(this.this$0, (Continuation) obj3);
        stdQSResInteractor$startMediaPanelOutlineCollection$2.I$0 = iIntValue;
        return stdQSResInteractor$startMediaPanelOutlineCollection$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        int i = this.I$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        return QSConstant.getSmoothRoundRectOutlineProvider(this.this$0.context, this.this$0.context.getResources().getDimension(i));
    }
}
