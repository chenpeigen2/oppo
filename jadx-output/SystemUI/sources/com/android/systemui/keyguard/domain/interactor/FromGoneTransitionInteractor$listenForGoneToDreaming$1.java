package com.android.systemui.keyguard.domain.interactor;

import com.android.systemui.keyguard.shared.model.KeyguardState;
import java.lang.invoke.VarHandle;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class FromGoneTransitionInteractor$listenForGoneToDreaming$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ FromGoneTransitionInteractor this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.domain.interactor.FromGoneTransitionInteractor$listenForGoneToDreaming$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ FromGoneTransitionInteractor this$0;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            switch (this.$r8$classId) {
                case 0:
                    ((Boolean) obj).getClass();
                    Object objStartTransitionTo$default = TransitionInteractor.startTransitionTo$default(this.this$0, KeyguardState.DREAMING, null, null, null, continuation, 14);
                    if (objStartTransitionTo$default != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        break;
                    }
                    break;
                case 1:
                    Object objStartTransitionTo$default2 = TransitionInteractor.startTransitionTo$default(this.this$0, ((Boolean) ((Pair) obj).component2()).booleanValue() ? KeyguardState.GLANCEABLE_HUB : ((Boolean) this.this$0.getKeyguardInteractor().isKeyguardOccluded().getValue()).booleanValue() ? KeyguardState.OCCLUDED : KeyguardState.LOCKSCREEN, null, null, "keyguard interactor says keyguard is showing", continuation, 6);
                    if (objStartTransitionTo$default2 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        break;
                    }
                    break;
                default:
                    ((Number) obj).longValue();
                    if (!((Boolean) this.this$0.getKeyguardInteractor().isKeyguardOccluded().getValue()).booleanValue() || (r7 = TransitionInteractor.startTransitionTo$default(this.this$0, KeyguardState.OCCLUDED, null, null, "Dismissible keyguard with occlusion", continuation, 6)) != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    }
                    break;
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FromGoneTransitionInteractor$listenForGoneToDreaming$1(FromGoneTransitionInteractor fromGoneTransitionInteractor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = fromGoneTransitionInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new FromGoneTransitionInteractor$listenForGoneToDreaming$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FromGoneTransitionInteractor$listenForGoneToDreaming$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FromGoneTransitionInteractor fromGoneTransitionInteractor = this.this$0;
            Flow flowM11149debounceHG0u8IE = FlowKt.m11149debounceHG0u8IE(fromGoneTransitionInteractor.getKeyguardInteractor().isDreaming(), FromGoneTransitionInteractor.IS_DREAMING_DEBOUNCE_DURATION);
            FromGoneTransitionInteractor fromGoneTransitionInteractor2 = this.this$0;
            FromGoneTransitionInteractor$listenForGoneToDreaming$1$$ExternalSyntheticLambda0 fromGoneTransitionInteractor$listenForGoneToDreaming$1$$ExternalSyntheticLambda0 = new FromGoneTransitionInteractor$listenForGoneToDreaming$1$$ExternalSyntheticLambda0();
            fromGoneTransitionInteractor$listenForGoneToDreaming$1$$ExternalSyntheticLambda0.f$0 = fromGoneTransitionInteractor2;
            VarHandle.storeStoreFence();
            Flow flowFilterRelevantKeyguardStateAnd = fromGoneTransitionInteractor.filterRelevantKeyguardStateAnd(flowM11149debounceHG0u8IE, fromGoneTransitionInteractor$listenForGoneToDreaming$1$$ExternalSyntheticLambda0);
            FromGoneTransitionInteractor fromGoneTransitionInteractor3 = this.this$0;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(0);
            anonymousClass2.this$0 = fromGoneTransitionInteractor3;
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
