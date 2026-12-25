package com.android.systemui.keyguard.domain.interactor.scenetransition;

import android.util.Log;
import com.android.compose.animation.scene.ObservableTransitionState;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.util.kotlin.WithPrev;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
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
/* loaded from: classes6.dex */
final class LockscreenSceneTransitionInteractor$collectProgress$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ ObservableTransitionState.Transition $transition;
    int label;
    final /* synthetic */ LockscreenSceneTransitionInteractor this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor$collectProgress$1$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass1 implements FlowCollector {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ LockscreenSceneTransitionInteractor this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            switch (this.$r8$classId) {
                case 0:
                    Object objAccess$updateProgress = LockscreenSceneTransitionInteractor.access$updateProgress(this.this$0, ((Number) obj).floatValue(), continuation);
                    return objAccess$updateProgress == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAccess$updateProgress : Unit.INSTANCE;
                case 1:
                    WithPrev withPrev = (WithPrev) obj;
                    LockscreenSceneTransitionInteractor lockscreenSceneTransitionInteractor = this.this$0;
                    ObservableTransitionState observableTransitionState = (ObservableTransitionState) withPrev.previousValue;
                    ObservableTransitionState observableTransitionState2 = (ObservableTransitionState) withPrev.newValue;
                    if (observableTransitionState2 instanceof ObservableTransitionState.Idle) {
                        Object objAccess$handleIdle = LockscreenSceneTransitionInteractor.access$handleIdle(lockscreenSceneTransitionInteractor, observableTransitionState, (ObservableTransitionState.Idle) observableTransitionState2, continuation);
                        return objAccess$handleIdle == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAccess$handleIdle : Unit.INSTANCE;
                    }
                    if (observableTransitionState2 instanceof ObservableTransitionState.Transition) {
                        Object objAccess$handleTransition = LockscreenSceneTransitionInteractor.access$handleTransition(lockscreenSceneTransitionInteractor, observableTransitionState, (ObservableTransitionState.Transition) observableTransitionState2, continuation);
                        return objAccess$handleTransition == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAccess$handleTransition : Unit.INSTANCE;
                    }
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                default:
                    ((Boolean) obj).getClass();
                    LockscreenSceneTransitionInteractor lockscreenSceneTransitionInteractor2 = this.this$0;
                    KeyguardState keyguardState = (KeyguardState) lockscreenSceneTransitionInteractor2.repository.getNextLockscreenTargetState().getValue();
                    if (keyguardState != null && KeyguardState.Companion.deviceIsAsleepInState(keyguardState, null)) {
                        Log.d("KeyguardUnlock", "Clearing nextLsState; it's a sleep state but we're awake");
                        lockscreenSceneTransitionInteractor2.setNextLockscreenTargetState(null);
                    }
                    return Unit.INSTANCE;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LockscreenSceneTransitionInteractor$collectProgress$1(ObservableTransitionState.Transition transition, LockscreenSceneTransitionInteractor lockscreenSceneTransitionInteractor, Continuation continuation) {
        super(2, continuation);
        this.$transition = transition;
        this.this$0 = lockscreenSceneTransitionInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new LockscreenSceneTransitionInteractor$collectProgress$1(this.$transition, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LockscreenSceneTransitionInteractor$collectProgress$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow progress = this.$transition.getProgress();
            LockscreenSceneTransitionInteractor lockscreenSceneTransitionInteractor = this.this$0;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
            anonymousClass1.this$0 = lockscreenSceneTransitionInteractor;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (progress.collect(anonymousClass1, this) == coroutine_suspended) {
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
