package com.android.compose.animation.scene;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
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
/* loaded from: classes5.dex */
final class AnimatedStateImpl$unsafeCompositionState$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ AnimatedStateImpl $animatedState;
    final /* synthetic */ MutableState $state;
    int label;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.compose.animation.scene.AnimatedStateImpl$unsafeCompositionState$1$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ MutableState $state;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            this.$state.setValue(obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnimatedStateImpl$unsafeCompositionState$1$1(AnimatedStateImpl animatedStateImpl, MutableState mutableState, Continuation continuation) {
        super(2, continuation);
        this.$animatedState = animatedStateImpl;
        this.$state = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AnimatedStateImpl$unsafeCompositionState$1$1(this.$animatedState, this.$state, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AnimatedStateImpl$unsafeCompositionState$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            AnimatedStateImpl animatedStateImpl = this.$animatedState;
            AnimatedStateImpl$unsafeCompositionState$1$1$$ExternalSyntheticLambda0 animatedStateImpl$unsafeCompositionState$1$1$$ExternalSyntheticLambda0 = new AnimatedStateImpl$unsafeCompositionState$1$1$$ExternalSyntheticLambda0();
            animatedStateImpl$unsafeCompositionState$1$1$$ExternalSyntheticLambda0.f$0 = animatedStateImpl;
            VarHandle.storeStoreFence();
            Flow flowSnapshotFlow = SnapshotStateKt.snapshotFlow(animatedStateImpl$unsafeCompositionState$1$1$$ExternalSyntheticLambda0);
            MutableState mutableState = this.$state;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.$state = mutableState;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (flowSnapshotFlow.collect(anonymousClass2, this) == coroutine_suspended) {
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
