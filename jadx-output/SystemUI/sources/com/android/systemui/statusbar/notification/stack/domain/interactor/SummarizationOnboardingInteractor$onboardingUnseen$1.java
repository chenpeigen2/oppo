package com.android.systemui.statusbar.notification.stack.domain.interactor;

import android.content.SharedPreferences;
import com.android.systemui.util.kotlin.SharedPreferencesExt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class SummarizationOnboardingInteractor$onboardingUnseen$1 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        SummarizationOnboardingInteractor$onboardingUnseen$1 summarizationOnboardingInteractor$onboardingUnseen$1 = new SummarizationOnboardingInteractor$onboardingUnseen$1(2, continuation);
        summarizationOnboardingInteractor$onboardingUnseen$1.L$0 = obj;
        return summarizationOnboardingInteractor$onboardingUnseen$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SummarizationOnboardingInteractor$onboardingUnseen$1) create((SharedPreferences) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow flowObserveBoolean;
        SharedPreferences sharedPreferences = (SharedPreferences) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return (sharedPreferences == null || (flowObserveBoolean = SharedPreferencesExt.INSTANCE.observeBoolean(sharedPreferences, "show_summarization_onboarding", true)) == null) ? FlowKt.flowOf(Boxing.boxBoolean(false)) : flowObserveBoolean;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
