package com.android.systemui.keyguard.domain.interactor;

import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.util.kotlin.Quint;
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
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class FromOccludedTransitionInteractor$listenForOccludedToGone$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ FromOccludedTransitionInteractor this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.domain.interactor.FromOccludedTransitionInteractor$listenForOccludedToGone$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ FromOccludedTransitionInteractor this$0;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            switch (this.$r8$classId) {
                case 0:
                    ((Boolean) obj).getClass();
                    Object objStartTransitionTo$default = TransitionInteractor.startTransitionTo$default(this.this$0, KeyguardState.GONE, null, null, null, continuation, 14);
                    if (objStartTransitionTo$default != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        break;
                    }
                    break;
                case 1:
                    ((Boolean) obj).getClass();
                    Object objStartTransitionTo$default2 = TransitionInteractor.startTransitionTo$default(this.this$0, KeyguardState.ALTERNATE_BOUNCER, null, null, null, continuation, 14);
                    if (objStartTransitionTo$default2 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        break;
                    }
                    break;
                case 2:
                    ((Boolean) obj).getClass();
                    Object objStartTransitionTo$default3 = TransitionInteractor.startTransitionTo$default(this.this$0, KeyguardState.DREAMING, null, null, null, continuation, 14);
                    if (objStartTransitionTo$default3 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        break;
                    }
                    break;
                case 3:
                    Quint quint = (Quint) obj;
                    boolean zBooleanValue = ((Boolean) quint.third).booleanValue();
                    boolean zBooleanValue2 = ((Boolean) quint.fourth).booleanValue();
                    ((Boolean) quint.fifth).getClass();
                    Object objAccess$startTransitionToLockscreenOrHub = FromOccludedTransitionInteractor.access$startTransitionToLockscreenOrHub(this.this$0, zBooleanValue, zBooleanValue2, continuation);
                    if (objAccess$startTransitionToLockscreenOrHub != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        break;
                    }
                    break;
                default:
                    ((Boolean) obj).getClass();
                    Object objStartTransitionTo$default4 = TransitionInteractor.startTransitionTo$default(this.this$0, KeyguardState.PRIMARY_BOUNCER, null, null, null, continuation, 14);
                    if (objStartTransitionTo$default4 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        break;
                    }
                    break;
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FromOccludedTransitionInteractor$listenForOccludedToGone$1(FromOccludedTransitionInteractor fromOccludedTransitionInteractor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = fromOccludedTransitionInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new FromOccludedTransitionInteractor$listenForOccludedToGone$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FromOccludedTransitionInteractor$listenForOccludedToGone$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FromOccludedTransitionInteractor fromOccludedTransitionInteractor = this.this$0;
            StateFlow stateFlowIsKeyguardOccluded = fromOccludedTransitionInteractor.getKeyguardInteractor().isKeyguardOccluded();
            FromOccludedTransitionInteractor fromOccludedTransitionInteractor2 = this.this$0;
            FromOccludedTransitionInteractor$listenForOccludedToGone$1$$ExternalSyntheticLambda0 fromOccludedTransitionInteractor$listenForOccludedToGone$1$$ExternalSyntheticLambda0 = new FromOccludedTransitionInteractor$listenForOccludedToGone$1$$ExternalSyntheticLambda0();
            fromOccludedTransitionInteractor$listenForOccludedToGone$1$$ExternalSyntheticLambda0.f$0 = fromOccludedTransitionInteractor2;
            VarHandle.storeStoreFence();
            Flow flowFilterRelevantKeyguardStateAnd = fromOccludedTransitionInteractor.filterRelevantKeyguardStateAnd(stateFlowIsKeyguardOccluded, fromOccludedTransitionInteractor$listenForOccludedToGone$1$$ExternalSyntheticLambda0);
            FromOccludedTransitionInteractor fromOccludedTransitionInteractor3 = this.this$0;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(0);
            anonymousClass2.this$0 = fromOccludedTransitionInteractor3;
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
}
