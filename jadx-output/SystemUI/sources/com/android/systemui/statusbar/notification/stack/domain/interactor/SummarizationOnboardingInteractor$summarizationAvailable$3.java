package com.android.systemui.statusbar.notification.stack.domain.interactor;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class SummarizationOnboardingInteractor$summarizationAvailable$3 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ SummarizationOnboardingInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SummarizationOnboardingInteractor$summarizationAvailable$3(SummarizationOnboardingInteractor summarizationOnboardingInteractor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = summarizationOnboardingInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SummarizationOnboardingInteractor$summarizationAvailable$3(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SummarizationOnboardingInteractor$summarizationAvailable$3) create((Unit) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        SummarizationOnboardingInteractor summarizationOnboardingInteractor = this.this$0;
        this.label = 1;
        Object objWithContext = BuildersKt.withContext(summarizationOnboardingInteractor.bgDispatcher, new SummarizationOnboardingInteractor$isAvailable$2(summarizationOnboardingInteractor, null), this);
        return objWithContext == coroutine_suspended ? coroutine_suspended : objWithContext;
    }
}
