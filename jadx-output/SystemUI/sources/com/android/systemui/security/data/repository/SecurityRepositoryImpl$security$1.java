package com.android.systemui.security.data.repository;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class SecurityRepositoryImpl$security$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ SecurityRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SecurityRepositoryImpl$security$1(SecurityRepositoryImpl securityRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = securityRepositoryImpl;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r8v6, types: [kotlinx.coroutines.channels.SendChannel] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object invokeSuspend$updateState(kotlinx.coroutines.channels.ProducerScope r8, com.android.systemui.security.data.repository.SecurityRepositoryImpl r9, kotlin.coroutines.jvm.internal.ContinuationImpl r10) {
        /*
            boolean r0 = r10 instanceof com.android.systemui.security.data.repository.SecurityRepositoryImpl$security$1$updateState$1
            if (r0 == 0) goto L13
            r0 = r10
            com.android.systemui.security.data.repository.SecurityRepositoryImpl$security$1$updateState$1 r0 = (com.android.systemui.security.data.repository.SecurityRepositoryImpl$security$1$updateState$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.security.data.repository.SecurityRepositoryImpl$security$1$updateState$1 r0 = new com.android.systemui.security.data.repository.SecurityRepositoryImpl$security$1$updateState$1
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L40
            if (r2 != r3) goto L39
            java.lang.Object r8 = r0.L$3
            kotlinx.coroutines.channels.SendChannel r8 = (kotlinx.coroutines.channels.SendChannel) r8
            java.lang.Object r9 = r0.L$2
            com.android.systemui.common.coroutine.ChannelExt r9 = (com.android.systemui.common.coroutine.ChannelExt) r9
            java.lang.Object r1 = r0.L$1
            com.android.systemui.security.data.repository.SecurityRepositoryImpl r1 = (com.android.systemui.security.data.repository.SecurityRepositoryImpl) r1
            java.lang.Object r0 = r0.L$0
            kotlinx.coroutines.channels.ProducerScope r0 = (kotlinx.coroutines.channels.ProducerScope) r0
            kotlin.ResultKt.throwOnFailure(r10)
            goto L6b
        L39:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
            r8 = 0
            return r8
        L40:
            kotlin.ResultKt.throwOnFailure(r10)
            com.android.systemui.common.coroutine.ChannelExt r10 = com.android.systemui.common.coroutine.ChannelExt.INSTANCE
            com.android.systemui.security.data.model.SecurityModel$Companion r2 = com.android.systemui.security.data.model.SecurityModel.Companion
            com.android.systemui.statusbar.policy.SecurityController r4 = com.android.systemui.security.data.repository.SecurityRepositoryImpl.access$getSecurityController$p(r9)
            kotlinx.coroutines.CoroutineDispatcher r5 = com.android.systemui.security.data.repository.SecurityRepositoryImpl.access$getBgDispatcher$p(r9)
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r0.L$0 = r6
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r0.L$1 = r9
            r0.L$2 = r10
            r0.L$3 = r8
            r0.label = r3
            java.lang.Object r9 = r2.create(r4, r5, r0)
            if (r9 != r1) goto L68
            return r1
        L68:
            r7 = r10
            r10 = r9
            r9 = r7
        L6b:
            java.lang.String r0 = "SecurityRepositoryImpl"
            com.android.systemui.common.coroutine.ChannelExt.trySendWithFailureLogging$default(r9, r8, r10, r0)
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.security.data.repository.SecurityRepositoryImpl$security$1.invokeSuspend$updateState(kotlinx.coroutines.channels.ProducerScope, com.android.systemui.security.data.repository.SecurityRepositoryImpl, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        SecurityRepositoryImpl$security$1 securityRepositoryImpl$security$1 = new SecurityRepositoryImpl$security$1(this.this$0, continuation);
        securityRepositoryImpl$security$1.L$0 = obj;
        return securityRepositoryImpl$security$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SecurityRepositoryImpl$security$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0072, code lost:
    
        if (kotlinx.coroutines.channels.ProduceKt.awaitClose(r0, r4, r5) == r1) goto L15;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [com.android.systemui.statusbar.policy.SecurityController$SecurityControllerCallback] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = r5.L$0
            kotlinx.coroutines.channels.ProducerScope r0 = (kotlinx.coroutines.channels.ProducerScope) r0
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r5.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L29
            if (r2 == r4) goto L21
            if (r2 != r3) goto L1a
            java.lang.Object r5 = r5.L$1
            com.android.systemui.statusbar.policy.SecurityController$SecurityControllerCallback r5 = (com.android.systemui.statusbar.policy.SecurityController.SecurityControllerCallback) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L75
        L1a:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            r5 = 0
            return r5
        L21:
            java.lang.Object r2 = r5.L$1
            com.android.systemui.statusbar.policy.SecurityController$SecurityControllerCallback r2 = (com.android.systemui.statusbar.policy.SecurityController.SecurityControllerCallback) r2
            kotlin.ResultKt.throwOnFailure(r6)
            goto L52
        L29:
            kotlin.ResultKt.throwOnFailure(r6)
            com.android.systemui.security.data.repository.SecurityRepositoryImpl$security$1$callback$1 r2 = new com.android.systemui.security.data.repository.SecurityRepositoryImpl$security$1$callback$1
            com.android.systemui.security.data.repository.SecurityRepositoryImpl r6 = r5.this$0
            r2.<init>()
            r2.$$this$conflatedCallbackFlow = r0
            r2.this$0 = r6
            java.lang.invoke.VarHandle.storeStoreFence()
            com.android.systemui.statusbar.policy.SecurityController r6 = com.android.systemui.security.data.repository.SecurityRepositoryImpl.access$getSecurityController$p(r6)
            com.android.systemui.statusbar.policy.SecurityControllerImpl r6 = (com.android.systemui.statusbar.policy.SecurityControllerImpl) r6
            r6.addCallback(r2)
            com.android.systemui.security.data.repository.SecurityRepositoryImpl r6 = r5.this$0
            r5.L$0 = r0
            r5.L$1 = r2
            r5.label = r4
            java.lang.Object r6 = invokeSuspend$updateState(r0, r6, r5)
            if (r6 != r1) goto L52
            goto L74
        L52:
            com.android.systemui.security.data.repository.SecurityRepositoryImpl r6 = r5.this$0
            com.android.systemui.security.data.repository.SecurityRepositoryImpl$security$1$$ExternalSyntheticLambda0 r4 = new com.android.systemui.security.data.repository.SecurityRepositoryImpl$security$1$$ExternalSyntheticLambda0
            r4.<init>()
            r4.f$0 = r6
            r4.f$1 = r2
            java.lang.invoke.VarHandle.storeStoreFence()
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r5.L$0 = r6
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r5.L$1 = r6
            r5.label = r3
            java.lang.Object r5 = kotlinx.coroutines.channels.ProduceKt.awaitClose(r0, r4, r5)
            if (r5 != r1) goto L75
        L74:
            return r1
        L75:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.security.data.repository.SecurityRepositoryImpl$security$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
