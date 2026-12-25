package com.android.systemui.keyguard.domain.interactor;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class FromPrimaryBouncerTransitionInteractor$listenForPrimaryBouncerToAsleep$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ FromPrimaryBouncerTransitionInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FromPrimaryBouncerTransitionInteractor$listenForPrimaryBouncerToAsleep$1(FromPrimaryBouncerTransitionInteractor fromPrimaryBouncerTransitionInteractor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = fromPrimaryBouncerTransitionInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new FromPrimaryBouncerTransitionInteractor$listenForPrimaryBouncerToAsleep$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FromPrimaryBouncerTransitionInteractor$listenForPrimaryBouncerToAsleep$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0053, code lost:
    
        if (r6.collect(r1, r5) == r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0061, code lost:
    
        if (r1.listenForSleepTransition(new com.android.systemui.keyguard.domain.interactor.TransitionInteractor$$ExternalSyntheticLambda0(), r5) == r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0063, code lost:
    
        return r0;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1a
            if (r1 == r3) goto L16
            if (r1 != r2) goto Lf
            goto L16
        Lf:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            r5 = 0
            return r5
        L16:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L64
        L1a:
            kotlin.ResultKt.throwOnFailure(r6)
            com.android.systemui.keyguard.domain.interactor.FromPrimaryBouncerTransitionInteractor r6 = r5.this$0
            com.android.systemui.communal.domain.interactor.CommunalSettingsInteractor r6 = com.android.systemui.keyguard.domain.interactor.FromPrimaryBouncerTransitionInteractor.access$getCommunalSettingsInteractor$p(r6)
            boolean r6 = r6.isV2FlagEnabled()
            com.android.systemui.keyguard.domain.interactor.FromPrimaryBouncerTransitionInteractor r1 = r5.this$0
            if (r6 == 0) goto L56
            com.android.systemui.power.domain.interactor.PowerInteractor r6 = r1.getPowerInteractor()
            kotlinx.coroutines.flow.Flow r6 = r6.isAsleep()
            com.android.systemui.keyguard.domain.interactor.FromPrimaryBouncerTransitionInteractor$special$$inlined$map$1 r4 = new com.android.systemui.keyguard.domain.interactor.FromPrimaryBouncerTransitionInteractor$special$$inlined$map$1
            r4.<init>(r3)
            r4.$this_unsafeTransform$inlined = r6
            java.lang.invoke.VarHandle.storeStoreFence()
            kotlinx.coroutines.flow.Flow r6 = r1.filterRelevantKeyguardState(r4)
            com.android.systemui.keyguard.domain.interactor.FromPrimaryBouncerTransitionInteractor$listenForBouncerToDreaming$1$2 r1 = new com.android.systemui.keyguard.domain.interactor.FromPrimaryBouncerTransitionInteractor$listenForBouncerToDreaming$1$2
            com.android.systemui.keyguard.domain.interactor.FromPrimaryBouncerTransitionInteractor r4 = r5.this$0
            r1.<init>(r2)
            r1.this$0 = r4
            java.lang.invoke.VarHandle.storeStoreFence()
            r5.label = r3
            java.lang.Object r5 = r6.collect(r1, r5)
            if (r5 != r0) goto L64
            goto L63
        L56:
            r5.label = r2
            com.android.systemui.keyguard.domain.interactor.TransitionInteractor$$ExternalSyntheticLambda0 r6 = new com.android.systemui.keyguard.domain.interactor.TransitionInteractor$$ExternalSyntheticLambda0
            r6.<init>()
            java.lang.Object r5 = r1.listenForSleepTransition(r6, r5)
            if (r5 != r0) goto L64
        L63:
            return r0
        L64:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.domain.interactor.FromPrimaryBouncerTransitionInteractor$listenForPrimaryBouncerToAsleep$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
