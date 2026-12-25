package com.android.systemui.window.ui.viewmodel;

import java.util.Objects;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class WindowRootViewModel$Companion$logIfPossible$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ String $loggingInfo;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WindowRootViewModel$Companion$logIfPossible$1(String str, Continuation continuation) {
        super(2, continuation);
        this.$loggingInfo = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        WindowRootViewModel$Companion$logIfPossible$1 windowRootViewModel$Companion$logIfPossible$1 = new WindowRootViewModel$Companion$logIfPossible$1(this.$loggingInfo, continuation);
        windowRootViewModel$Companion$logIfPossible$1.L$0 = obj;
        return windowRootViewModel$Companion$logIfPossible$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((WindowRootViewModel$Companion$logIfPossible$1) create(obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2 = this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        WindowRootViewModel.Companion.getClass();
        if (WindowRootViewModel.isLoggable) {
            Objects.toString(obj2);
        }
        return Unit.INSTANCE;
    }
}
