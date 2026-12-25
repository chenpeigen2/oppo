package com.android.systemui.fold.ui.composable;

import androidx.compose.runtime.ProduceStateScope;
import androidx.compose.runtime.State;
import androidx.window.layout.WindowLayoutInfo;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class FoldPostureKt$foldPosture$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ State $layoutInfo$delegate;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FoldPostureKt$foldPosture$1$1(State state, Continuation continuation) {
        super(2, continuation);
        this.$layoutInfo$delegate = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        FoldPostureKt$foldPosture$1$1 foldPostureKt$foldPosture$1$1 = new FoldPostureKt$foldPosture$1$1(this.$layoutInfo$delegate, continuation);
        foldPostureKt$foldPosture$1$1.L$0 = obj;
        return foldPostureKt$foldPosture$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FoldPostureKt$foldPosture$1$1) create((ProduceStateScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProduceStateScope produceStateScope = (ProduceStateScope) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        produceStateScope.setValue(com.android.systemui.fold.ui.helper.FoldPostureKt.foldPostureInternal((WindowLayoutInfo) this.$layoutInfo$delegate.getValue()));
        return Unit.INSTANCE;
    }
}
