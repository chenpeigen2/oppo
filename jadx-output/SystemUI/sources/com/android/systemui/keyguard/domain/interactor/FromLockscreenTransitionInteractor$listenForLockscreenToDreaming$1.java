package com.android.systemui.keyguard.domain.interactor;

import com.android.systemui.DependencyEx;
import com.android.systemui.OplusUtilsEx;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.shared.model.TransitionInfo;
import com.oplusos.systemui.util.OpUtils;
import java.lang.invoke.VarHandle;
import java.util.Set;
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
final class FromLockscreenTransitionInteractor$listenForLockscreenToDreaming$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Set<KeyguardState> $invalidFromStates;
    int label;
    final /* synthetic */ FromLockscreenTransitionInteractor this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.domain.interactor.FromLockscreenTransitionInteractor$listenForLockscreenToDreaming$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements FlowCollector {
        public /* synthetic */ Set $invalidFromStates;
        public /* synthetic */ FromLockscreenTransitionInteractor this$0;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            Object objStartTransitionTo$default;
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            FromLockscreenTransitionInteractor fromLockscreenTransitionInteractor = this.this$0;
            Object value = fromLockscreenTransitionInteractor.getTransitionInteractor().getFinishedKeyguardState().getValue();
            KeyguardState keyguardState = KeyguardState.LOCKSCREEN;
            boolean z = false;
            boolean z2 = value == keyguardState;
            TransitionInfo transitionInfoCurrentTransitionInfoInternal$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core = fromLockscreenTransitionInteractor.getInternalTransitionInteractor().currentTransitionInfoInternal$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core();
            if (transitionInfoCurrentTransitionInfoInternal$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core.getTo() == keyguardState && !this.$invalidFromStates.contains(transitionInfoCurrentTransitionInfoInternal$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core.getFrom())) {
                z = true;
            }
            return (zBooleanValue && (z2 || z)) ? ((!((OplusUtilsEx) DependencyEx.sDependency.getDependency(OplusUtilsEx.class)).isOplusLogic() || OpUtils.sIsClosedSuperFirewall) && (objStartTransitionTo$default = TransitionInteractor.startTransitionTo$default(this.this$0, KeyguardState.DREAMING, null, null, null, continuation, 14)) == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objStartTransitionTo$default : Unit.INSTANCE : Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FromLockscreenTransitionInteractor$listenForLockscreenToDreaming$1(FromLockscreenTransitionInteractor fromLockscreenTransitionInteractor, Set set, Continuation continuation) {
        super(2, continuation);
        this.this$0 = fromLockscreenTransitionInteractor;
        this.$invalidFromStates = set;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new FromLockscreenTransitionInteractor$listenForLockscreenToDreaming$1(this.this$0, this.$invalidFromStates, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FromLockscreenTransitionInteractor$listenForLockscreenToDreaming$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FromLockscreenTransitionInteractor fromLockscreenTransitionInteractor = this.this$0;
            Flow flowFilterRelevantKeyguardState = fromLockscreenTransitionInteractor.filterRelevantKeyguardState(fromLockscreenTransitionInteractor.getKeyguardInteractor().isDreamingNotDozing());
            FromLockscreenTransitionInteractor fromLockscreenTransitionInteractor2 = this.this$0;
            Set<KeyguardState> set = this.$invalidFromStates;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = fromLockscreenTransitionInteractor2;
            anonymousClass1.$invalidFromStates = set;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (flowFilterRelevantKeyguardState.collect(anonymousClass1, this) == coroutine_suspended) {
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
