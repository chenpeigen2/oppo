package com.android.systemui.user.data.repository;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class UserSwitcherRepositoryImpl$currentUserName$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ UserSwitcherRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserSwitcherRepositoryImpl$currentUserName$1(UserSwitcherRepositoryImpl userSwitcherRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = userSwitcherRepositoryImpl;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r5v6, types: [kotlinx.coroutines.channels.SendChannel] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object invokeSuspend$updateState(kotlinx.coroutines.channels.ProducerScope r5, com.android.systemui.user.data.repository.UserSwitcherRepositoryImpl r6, kotlin.coroutines.jvm.internal.ContinuationImpl r7) {
        /*
            boolean r0 = r7 instanceof com.android.systemui.user.data.repository.UserSwitcherRepositoryImpl$currentUserName$1$updateState$1
            if (r0 == 0) goto L13
            r0 = r7
            com.android.systemui.user.data.repository.UserSwitcherRepositoryImpl$currentUserName$1$updateState$1 r0 = (com.android.systemui.user.data.repository.UserSwitcherRepositoryImpl$currentUserName$1$updateState$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.user.data.repository.UserSwitcherRepositoryImpl$currentUserName$1$updateState$1 r0 = new com.android.systemui.user.data.repository.UserSwitcherRepositoryImpl$currentUserName$1$updateState$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L40
            if (r2 != r3) goto L39
            java.lang.Object r5 = r0.L$3
            kotlinx.coroutines.channels.SendChannel r5 = (kotlinx.coroutines.channels.SendChannel) r5
            java.lang.Object r6 = r0.L$2
            com.android.systemui.common.coroutine.ChannelExt r6 = (com.android.systemui.common.coroutine.ChannelExt) r6
            java.lang.Object r1 = r0.L$1
            com.android.systemui.user.data.repository.UserSwitcherRepositoryImpl r1 = (com.android.systemui.user.data.repository.UserSwitcherRepositoryImpl) r1
            java.lang.Object r0 = r0.L$0
            kotlinx.coroutines.channels.ProducerScope r0 = (kotlinx.coroutines.channels.ProducerScope) r0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L61
        L39:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            r5 = 0
            return r5
        L40:
            kotlin.ResultKt.throwOnFailure(r7)
            com.android.systemui.common.coroutine.ChannelExt r7 = com.android.systemui.common.coroutine.ChannelExt.INSTANCE
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r0.L$0 = r2
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$1 = r2
            r0.L$2 = r7
            r0.L$3 = r5
            r0.label = r3
            java.lang.Object r6 = com.android.systemui.user.data.repository.UserSwitcherRepositoryImpl.access$getCurrentUser(r6, r0)
            if (r6 != r1) goto L5e
            return r1
        L5e:
            r4 = r7
            r7 = r6
            r6 = r4
        L61:
            java.lang.String r0 = "UserSwitcherRepositoryImpl"
            com.android.systemui.common.coroutine.ChannelExt.trySendWithFailureLogging$default(r6, r5, r7, r0)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.user.data.repository.UserSwitcherRepositoryImpl$currentUserName$1.invokeSuspend$updateState(kotlinx.coroutines.channels.ProducerScope, com.android.systemui.user.data.repository.UserSwitcherRepositoryImpl, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        UserSwitcherRepositoryImpl$currentUserName$1 userSwitcherRepositoryImpl$currentUserName$1 = new UserSwitcherRepositoryImpl$currentUserName$1(this.this$0, continuation);
        userSwitcherRepositoryImpl$currentUserName$1.L$0 = obj;
        return userSwitcherRepositoryImpl$currentUserName$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((UserSwitcherRepositoryImpl$currentUserName$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0070, code lost:
    
        if (kotlinx.coroutines.channels.ProduceKt.awaitClose(r0, r5, r6) == r1) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = r6.L$0
            kotlinx.coroutines.channels.ProducerScope r0 = (kotlinx.coroutines.channels.ProducerScope) r0
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r6.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L29
            if (r2 == r4) goto L21
            if (r2 != r3) goto L1a
            java.lang.Object r6 = r6.L$1
            com.android.systemui.statusbar.policy.UserSwitcherController$UserSwitchCallback r6 = (com.android.systemui.statusbar.policy.UserSwitcherController.UserSwitchCallback) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L73
        L1a:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            r6 = 0
            return r6
        L21:
            java.lang.Object r2 = r6.L$1
            com.android.systemui.statusbar.policy.UserSwitcherController$UserSwitchCallback r2 = (com.android.systemui.statusbar.policy.UserSwitcherController.UserSwitchCallback) r2
            kotlin.ResultKt.throwOnFailure(r7)
            goto L50
        L29:
            kotlin.ResultKt.throwOnFailure(r7)
            com.android.systemui.user.data.repository.UserSwitcherRepositoryImpl$currentUserName$1$callback$1 r2 = new com.android.systemui.user.data.repository.UserSwitcherRepositoryImpl$currentUserName$1$callback$1
            com.android.systemui.user.data.repository.UserSwitcherRepositoryImpl r7 = r6.this$0
            r2.<init>()
            r2.$$this$conflatedCallbackFlow = r0
            r2.this$0 = r7
            java.lang.invoke.VarHandle.storeStoreFence()
            com.android.systemui.statusbar.policy.UserSwitcherController r7 = com.android.systemui.user.data.repository.UserSwitcherRepositoryImpl.access$getUserSwitcherController$p(r7)
            r7.addUserSwitchCallback(r2)
            com.android.systemui.user.data.repository.UserSwitcherRepositoryImpl r7 = r6.this$0
            r6.L$0 = r0
            r6.L$1 = r2
            r6.label = r4
            java.lang.Object r7 = invokeSuspend$updateState(r0, r7, r6)
            if (r7 != r1) goto L50
            goto L72
        L50:
            com.android.systemui.user.data.repository.UserSwitcherRepositoryImpl r7 = r6.this$0
            com.android.systemui.user.data.repository.UserSwitcherRepositoryImpl$currentUserInfo$1$$ExternalSyntheticLambda0 r5 = new com.android.systemui.user.data.repository.UserSwitcherRepositoryImpl$currentUserInfo$1$$ExternalSyntheticLambda0
            r5.<init>(r4)
            r5.f$0 = r7
            r5.f$1 = r2
            java.lang.invoke.VarHandle.storeStoreFence()
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r6.L$0 = r7
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r6.L$1 = r7
            r6.label = r3
            java.lang.Object r6 = kotlinx.coroutines.channels.ProduceKt.awaitClose(r0, r5, r6)
            if (r6 != r1) goto L73
        L72:
            return r1
        L73:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.user.data.repository.UserSwitcherRepositoryImpl$currentUserName$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
