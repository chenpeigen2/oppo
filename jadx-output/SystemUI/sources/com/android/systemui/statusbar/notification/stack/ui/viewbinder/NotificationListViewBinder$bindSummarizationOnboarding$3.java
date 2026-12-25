package com.android.systemui.statusbar.notification.stack.ui.viewbinder;

import com.android.systemui.statusbar.notification.stack.OnboardingAffordanceView;
import com.android.systemui.statusbar.notification.stack.ui.viewmodel.SummarizationOnboardingViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class NotificationListViewBinder$bindSummarizationOnboarding$3 extends SuspendLambda implements Function2 {
    final /* synthetic */ SummarizationOnboardingViewModel $summarizationViewModel;
    int I$0;
    /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ NotificationListViewBinder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationListViewBinder$bindSummarizationOnboarding$3(NotificationListViewBinder notificationListViewBinder, SummarizationOnboardingViewModel summarizationOnboardingViewModel, Continuation continuation) {
        super(2, continuation);
        this.this$0 = notificationListViewBinder;
        this.$summarizationViewModel = summarizationOnboardingViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        NotificationListViewBinder$bindSummarizationOnboarding$3 notificationListViewBinder$bindSummarizationOnboarding$3 = new NotificationListViewBinder$bindSummarizationOnboarding$3(this.this$0, this.$summarizationViewModel, continuation);
        notificationListViewBinder$bindSummarizationOnboarding$3.L$0 = obj;
        return notificationListViewBinder$bindSummarizationOnboarding$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NotificationListViewBinder$bindSummarizationOnboarding$3) create((OnboardingAffordanceView) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        OnboardingAffordanceView onboardingAffordanceView = (OnboardingAffordanceView) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.summarizationOnboardingMgr.setOnboardingAffordanceView(onboardingAffordanceView);
            if (onboardingAffordanceView != null) {
                NotificationListViewBinder notificationListViewBinder = this.this$0;
                SummarizationOnboardingViewModel summarizationOnboardingViewModel = this.$summarizationViewModel;
                SummarizationOnboardingViewBinder summarizationOnboardingViewBinder = (SummarizationOnboardingViewBinder) notificationListViewBinder.summarizationOnboardingBinder.get();
                this.L$0 = SpillingKt.nullOutSpilledVariable(onboardingAffordanceView);
                this.L$1 = SpillingKt.nullOutSpilledVariable(onboardingAffordanceView);
                this.I$0 = 0;
                this.label = 1;
                if (summarizationOnboardingViewBinder.bind(summarizationOnboardingViewModel, onboardingAffordanceView, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
