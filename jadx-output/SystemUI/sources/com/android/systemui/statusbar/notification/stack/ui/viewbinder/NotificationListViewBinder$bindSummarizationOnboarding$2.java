package com.android.systemui.statusbar.notification.stack.ui.viewbinder;

import com.android.systemui.R;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class NotificationListViewBinder$bindSummarizationOnboarding$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ NotificationStackScrollLayout $parentView;
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ NotificationListViewBinder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationListViewBinder$bindSummarizationOnboarding$2(NotificationListViewBinder notificationListViewBinder, NotificationStackScrollLayout notificationStackScrollLayout, Continuation continuation) {
        super(2, continuation);
        this.this$0 = notificationListViewBinder;
        this.$parentView = notificationStackScrollLayout;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        NotificationListViewBinder$bindSummarizationOnboarding$2 notificationListViewBinder$bindSummarizationOnboarding$2 = new NotificationListViewBinder$bindSummarizationOnboarding$2(this.this$0, this.$parentView, continuation);
        notificationListViewBinder$bindSummarizationOnboarding$2.Z$0 = ((Boolean) obj).booleanValue();
        return notificationListViewBinder$bindSummarizationOnboarding$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((NotificationListViewBinder$bindSummarizationOnboarding$2) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return z ? FlowKt.flowOn(this.this$0.configuration.inflateLayout(R.layout.onboarding_summaries_affordance, this.$parentView, false), this.this$0.inflationDispatcher) : FlowKt.flowOf((Object) null);
        }
        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
