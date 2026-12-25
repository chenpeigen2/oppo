package com.android.systemui.keyguard.domain.interactor;

import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class FromPrimaryBouncerTransitionInteractor$listenForPrimaryBouncerToGone$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ FromPrimaryBouncerTransitionInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FromPrimaryBouncerTransitionInteractor$listenForPrimaryBouncerToGone$1(FromPrimaryBouncerTransitionInteractor fromPrimaryBouncerTransitionInteractor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = fromPrimaryBouncerTransitionInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new FromPrimaryBouncerTransitionInteractor$listenForPrimaryBouncerToGone$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FromPrimaryBouncerTransitionInteractor$listenForPrimaryBouncerToGone$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FromPrimaryBouncerTransitionInteractor fromPrimaryBouncerTransitionInteractor = this.this$0;
            Flow flowFilterRelevantKeyguardStateAnd = fromPrimaryBouncerTransitionInteractor.filterRelevantKeyguardStateAnd(fromPrimaryBouncerTransitionInteractor.getKeyguardInteractor().isKeyguardGoingAway(), new FromAlternateBouncerTransitionInteractor$listenForAlternateBouncerToPrimaryBouncer$1$$ExternalSyntheticLambda0());
            FromPrimaryBouncerTransitionInteractor fromPrimaryBouncerTransitionInteractor2 = this.this$0;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.this$0 = fromPrimaryBouncerTransitionInteractor2;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (flowFilterRelevantKeyguardStateAnd.collect(anonymousClass2, this) == coroutine_suspended) {
                return coroutine_suspended;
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

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.domain.interactor.FromPrimaryBouncerTransitionInteractor$listenForPrimaryBouncerToGone$1$2, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FromPrimaryBouncerTransitionInteractor this$0;

        /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(boolean r11, kotlin.coroutines.Continuation r12) {
            /*
                r10 = this;
                com.android.systemui.keyguard.domain.interactor.FromPrimaryBouncerTransitionInteractor r0 = r10.this$0
                boolean r1 = r12 instanceof com.android.systemui.keyguard.domain.interactor.FromPrimaryBouncerTransitionInteractor$listenForPrimaryBouncerToGone$1$2$emit$1
                if (r1 == 0) goto L16
                r1 = r12
                com.android.systemui.keyguard.domain.interactor.FromPrimaryBouncerTransitionInteractor$listenForPrimaryBouncerToGone$1$2$emit$1 r1 = (com.android.systemui.keyguard.domain.interactor.FromPrimaryBouncerTransitionInteractor$listenForPrimaryBouncerToGone$1$2$emit$1) r1
                int r2 = r1.label
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r4 = r2 & r3
                if (r4 == 0) goto L16
                int r2 = r2 - r3
                r1.label = r2
            L14:
                r5 = r1
                goto L1c
            L16:
                com.android.systemui.keyguard.domain.interactor.FromPrimaryBouncerTransitionInteractor$listenForPrimaryBouncerToGone$1$2$emit$1 r1 = new com.android.systemui.keyguard.domain.interactor.FromPrimaryBouncerTransitionInteractor$listenForPrimaryBouncerToGone$1$2$emit$1
                r1.<init>(r10, r12)
                goto L14
            L1c:
                java.lang.Object r10 = r5.result
                java.lang.Object r12 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r5.label
                r2 = 1
                if (r1 == 0) goto L3d
                if (r1 != r2) goto L36
                java.lang.Object r11 = r5.L$1
                com.android.keyguard.KeyguardSecurityModel$SecurityMode r11 = (com.android.keyguard.KeyguardSecurityModel.SecurityMode) r11
                java.lang.Object r11 = r5.L$0
                com.android.systemui.communal.shared.model.EditModeState r11 = (com.android.systemui.communal.shared.model.EditModeState) r11
                kotlin.ResultKt.throwOnFailure(r10)
                goto Lb6
            L36:
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r10)
                r10 = 0
                return r10
            L3d:
                kotlin.ResultKt.throwOnFailure(r10)
                com.android.systemui.communal.domain.interactor.CommunalSceneInteractor r10 = com.android.systemui.keyguard.domain.interactor.FromPrimaryBouncerTransitionInteractor.access$getCommunalSceneInteractor$p(r0)
                kotlinx.coroutines.flow.StateFlow r10 = r10.getEditModeState()
                java.lang.Object r10 = r10.getValue()
                com.android.systemui.communal.shared.model.EditModeState r10 = (com.android.systemui.communal.shared.model.EditModeState) r10
                if (r10 == 0) goto L66
                java.lang.StringBuilder r11 = new java.lang.StringBuilder
                java.lang.String r12 = "Ignoring isKeyguardGoingAway due to editModeState: "
                r11.<init>(r12)
                r11.append(r10)
                java.lang.String r10 = r11.toString()
                java.lang.String r11 = "FromPrimaryBouncerTransitionInteractor"
                android.util.Log.i(r11, r10)
                kotlin.Unit r10 = kotlin.Unit.INSTANCE
                return r10
            L66:
                com.android.keyguard.KeyguardSecurityModel r1 = com.android.systemui.keyguard.domain.interactor.FromPrimaryBouncerTransitionInteractor.access$getKeyguardSecurityModel$p(r0)
                com.android.systemui.user.domain.interactor.SelectedUserInteractor r3 = com.android.systemui.keyguard.domain.interactor.FromPrimaryBouncerTransitionInteractor.access$getSelectedUserInteractor$p(r0)
                int r3 = r3.getSelectedUserId()
                com.android.keyguard.KeyguardSecurityModel$SecurityMode r1 = r1.getSecurityMode(r3)
                com.android.keyguard.KeyguardSecurityModel$SecurityMode r3 = com.android.keyguard.KeyguardSecurityModel.SecurityMode.Password
                if (r1 != r3) goto L82
                com.android.systemui.keyguard.domain.interactor.FromPrimaryBouncerTransitionInteractor$Companion r3 = com.android.systemui.keyguard.domain.interactor.FromPrimaryBouncerTransitionInteractor.Companion
                long r3 = r3.m6014getTO_GONE_SHORT_DURATIONUwyO8pc()
            L80:
                r6 = r1
                goto L89
            L82:
                com.android.systemui.keyguard.domain.interactor.FromPrimaryBouncerTransitionInteractor$Companion r3 = com.android.systemui.keyguard.domain.interactor.FromPrimaryBouncerTransitionInteractor.Companion
                long r3 = r3.m6013getTO_GONE_DURATIONUwyO8pc()
                goto L80
            L89:
                com.android.systemui.keyguard.shared.model.KeyguardState r1 = com.android.systemui.keyguard.shared.model.KeyguardState.GONE
                r7 = r2
                android.animation.ValueAnimator r2 = r0.getDefaultAnimatorForTransitionsToState(r1)
                long r8 = kotlin.time.Duration.m11083getInWholeMillisecondsimpl(r3)
                r2.setDuration(r8)
                r8 = r3
                com.android.systemui.keyguard.shared.model.TransitionModeOnCanceled r3 = com.android.systemui.keyguard.shared.model.TransitionModeOnCanceled.RESET
                java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
                r5.L$0 = r10
                java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
                r5.L$1 = r10
                r5.Z$0 = r11
                r5.J$0 = r8
                r5.label = r7
                r4 = 0
                r6 = 8
                java.lang.Object r10 = com.android.systemui.keyguard.domain.interactor.TransitionInteractor.startTransitionTo$default(r0, r1, r2, r3, r4, r5, r6)
                if (r10 != r12) goto Lb6
                return r12
            Lb6:
                com.android.systemui.keyguard.domain.interactor.FromPrimaryBouncerTransitionInteractor.access$closeHubImmediatelyIfNeeded(r0)
                kotlin.Unit r10 = kotlin.Unit.INSTANCE
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.domain.interactor.FromPrimaryBouncerTransitionInteractor$listenForPrimaryBouncerToGone$1.AnonymousClass2.emit(boolean, kotlin.coroutines.Continuation):java.lang.Object");
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
            return emit(((Boolean) obj).booleanValue(), continuation);
        }
    }
}
