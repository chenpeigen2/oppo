package com.android.systemui.keyguard.domain.interactor;

import com.android.systemui.keyguard.data.repository.LightRevealScrimRepository;
import com.android.systemui.keyguard.data.repository.LightRevealScrimRepositoryImpl;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.shared.model.TransitionStep;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class LightRevealScrimInteractor$listenForStartedKeyguardTransitionStep$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ LightRevealScrimInteractor this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.domain.interactor.LightRevealScrimInteractor$listenForStartedKeyguardTransitionStep$1$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass1 implements FlowCollector {
        public /* synthetic */ LightRevealScrimInteractor this$0;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            boolean z;
            TransitionStep transitionStep = (TransitionStep) obj;
            LightRevealScrimInteractor lightRevealScrimInteractor = this.this$0;
            lightRevealScrimInteractor.scrimLogger.d(LightRevealScrimInteractor.Companion.getTAG(), "listenForStartedKeyguardTransitionStep", transitionStep);
            long j = (transitionStep.getTo() == KeyguardState.AOD && LightRevealScrimInteractor.access$isLastSleepDueToFold(lightRevealScrimInteractor)) ? 0L : 500L;
            LightRevealScrimRepository lightRevealScrimRepository = lightRevealScrimInteractor.repository;
            switch (transitionStep.getTo().ordinal()) {
                case 0:
                case 1:
                case 3:
                    z = false;
                    break;
                case 2:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                    z = true;
                    break;
                default:
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
            }
            ((LightRevealScrimRepositoryImpl) lightRevealScrimRepository).startRevealAmountAnimator(j, z);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LightRevealScrimInteractor$listenForStartedKeyguardTransitionStep$1(LightRevealScrimInteractor lightRevealScrimInteractor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = lightRevealScrimInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new LightRevealScrimInteractor$listenForStartedKeyguardTransitionStep$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LightRevealScrimInteractor$listenForStartedKeyguardTransitionStep$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            StateFlow startedKeyguardTransitionStep = this.this$0.transitionInteractor.getStartedKeyguardTransitionStep();
            LightRevealScrimInteractor lightRevealScrimInteractor = this.this$0;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = lightRevealScrimInteractor;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (startedKeyguardTransitionStep.collect(anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        Regex$$ExternalSyntheticBUOutline0.m$1();
        return null;
    }
}
