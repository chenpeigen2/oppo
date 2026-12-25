package com.oplus.systemui.plugins.qs.customize.viewmodel;

import android.os.Bundle;
import com.oplus.systemui.plugins.qs.customize.data.exception.ExceptionInfo;
import com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditEffect;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
final class TileEditViewModel$2$1$1 extends SuspendLambda implements Function1 {
    final /* synthetic */ ExceptionInfo $it;
    int label;
    final /* synthetic */ TileEditViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TileEditViewModel$2$1$1(ExceptionInfo exceptionInfo, TileEditViewModel tileEditViewModel, Continuation continuation) {
        super(1, continuation);
        this.$it = exceptionInfo;
        this.this$0 = tileEditViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new TileEditViewModel$2$1$1(this.$it, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((TileEditViewModel$2$1$1) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String string;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        Bundle extra = this.$it.getExtra();
        if (extra == null || (string = extra.getString(ExceptionInfo.KEY_SPEC)) == null) {
            return null;
        }
        return new TileEditEffect.TileAddFailedDueToNoEnoughSpace(this.this$0.allTilesInteractor.getLabelOfSpec(string).toString());
    }
}
