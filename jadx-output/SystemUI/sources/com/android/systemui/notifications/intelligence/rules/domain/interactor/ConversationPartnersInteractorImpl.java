package com.android.systemui.notifications.intelligence.rules.domain.interactor;

import com.android.systemui.notifications.intelligence.rules.data.repository.ConversationPartnersRepository;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ConversationPartnersInteractorImpl implements ConversationPartnersInteractor {
    private final ConversationPartnersRepository repository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.notifications.intelligence.rules.domain.interactor.ConversationPartnersInteractorImpl$fetchRecentConversationPartners$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ConversationPartnersInteractorImpl.this.fetchRecentConversationPartners(null, this);
        }
    }

    public ConversationPartnersInteractorImpl(ConversationPartnersRepository conversationPartnersRepository) {
        this.repository = conversationPartnersRepository;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.notifications.intelligence.rules.domain.interactor.ConversationPartnersInteractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object fetchRecentConversationPartners(java.lang.String r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.android.systemui.notifications.intelligence.rules.domain.interactor.ConversationPartnersInteractorImpl.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.notifications.intelligence.rules.domain.interactor.ConversationPartnersInteractorImpl$fetchRecentConversationPartners$1 r0 = (com.android.systemui.notifications.intelligence.rules.domain.interactor.ConversationPartnersInteractorImpl.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.notifications.intelligence.rules.domain.interactor.ConversationPartnersInteractorImpl$fetchRecentConversationPartners$1 r0 = new com.android.systemui.notifications.intelligence.rules.domain.interactor.ConversationPartnersInteractorImpl$fetchRecentConversationPartners$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2e
            java.lang.Object r4 = r0.L$0
            r5 = r4
            java.lang.String r5 = (java.lang.String) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L45
        L2e:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            r4 = 0
            return r4
        L35:
            kotlin.ResultKt.throwOnFailure(r6)
            com.android.systemui.notifications.intelligence.rules.data.repository.ConversationPartnersRepository r4 = r4.repository
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r6 = r4.fetchRecentConversationPartners(r0)
            if (r6 != r1) goto L45
            return r1
        L45:
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r6 = r6.iterator()
        L50:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L6b
            java.lang.Object r0 = r6.next()
            r1 = r0
            com.android.systemui.notifications.intelligence.rules.shared.model.PersonModel$ConversationPartner r1 = (com.android.systemui.notifications.intelligence.rules.shared.model.PersonModel.ConversationPartner) r1
            java.lang.String r1 = r1.getDisplayLabel()
            boolean r1 = kotlin.text.StringsKt__StringsKt.contains(r1, r5, r3)
            if (r1 == 0) goto L50
            r4.add(r0)
            goto L50
        L6b:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.notifications.intelligence.rules.domain.interactor.ConversationPartnersInteractorImpl.fetchRecentConversationPartners(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
