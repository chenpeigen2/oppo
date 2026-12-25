package com.android.systemui.notifications.intelligence.rules.ui.viewmodel;

import com.android.systemui.notifications.intelligence.rules.domain.interactor.ConversationPartnersInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class NotificationRuleEditViewModelImpl$fetchPeople$conversationPartners$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ String $searchQuery;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ NotificationRuleEditViewModelImpl this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRuleEditViewModelImpl$fetchPeople$conversationPartners$1$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $searchQuery;
        int label;
        final /* synthetic */ NotificationRuleEditViewModelImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(NotificationRuleEditViewModelImpl notificationRuleEditViewModelImpl, String str, Continuation continuation) {
            super(2, continuation);
            this.this$0 = notificationRuleEditViewModelImpl;
            this.$searchQuery = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.this$0, this.$searchQuery, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
            ConversationPartnersInteractor conversationPartnersInteractor = this.this$0.conversationPartnersInteractor;
            String str = this.$searchQuery;
            this.label = 1;
            Object objFetchRecentConversationPartners = conversationPartnersInteractor.fetchRecentConversationPartners(str, this);
            return objFetchRecentConversationPartners == coroutine_suspended ? coroutine_suspended : objFetchRecentConversationPartners;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationRuleEditViewModelImpl$fetchPeople$conversationPartners$1(NotificationRuleEditViewModelImpl notificationRuleEditViewModelImpl, String str, Continuation continuation) {
        super(2, continuation);
        this.this$0 = notificationRuleEditViewModelImpl;
        this.$searchQuery = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        NotificationRuleEditViewModelImpl$fetchPeople$conversationPartners$1 notificationRuleEditViewModelImpl$fetchPeople$conversationPartners$1 = new NotificationRuleEditViewModelImpl$fetchPeople$conversationPartners$1(this.this$0, this.$searchQuery, continuation);
        notificationRuleEditViewModelImpl$fetchPeople$conversationPartners$1.L$0 = obj;
        return notificationRuleEditViewModelImpl$fetchPeople$conversationPartners$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NotificationRuleEditViewModelImpl$fetchPeople$conversationPartners$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return BuildersKt.async$default(coroutineScope, null, 3, new AnonymousClass1(this.this$0, this.$searchQuery, null));
        }
        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
