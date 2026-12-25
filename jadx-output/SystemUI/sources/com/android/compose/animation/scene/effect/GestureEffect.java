package com.android.compose.animation.scene.effect;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.DelegatableNode;
import androidx.compose.ui.unit.Velocity;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class GestureEffect implements OverscrollEffect {
    private final OverscrollEffect delegate;
    public boolean shouldFling;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.compose.animation.scene.effect.GestureEffect$ensureApplyToFlingIsCalled$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create(Velocity.m4600boximpl(((Velocity) obj).packedValue), (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Velocity.m4600boximpl(Velocity.Companion.m4609getZero9UxMQ8M());
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    public GestureEffect(OverscrollEffect overscrollEffect) {
        this.delegate = overscrollEffect;
    }

    @Override // androidx.compose.foundation.OverscrollEffect
    /* renamed from: applyToFling-BMRW4eQ */
    public Object mo122applyToFlingBMRW4eQ(long j, Function2 function2, Continuation continuation) {
        if (!this.shouldFling) {
            Object objInvoke = function2.invoke(Velocity.m4600boximpl(j), continuation);
            return objInvoke == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInvoke : Unit.INSTANCE;
        }
        this.shouldFling = false;
        Object objMo122applyToFlingBMRW4eQ = this.delegate.mo122applyToFlingBMRW4eQ(j, function2, continuation);
        return objMo122applyToFlingBMRW4eQ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo122applyToFlingBMRW4eQ : Unit.INSTANCE;
    }

    @Override // androidx.compose.foundation.OverscrollEffect
    /* renamed from: applyToScroll-Rhakbz0 */
    public long mo123applyToScrollRhakbz0(long j, int i, Function1 function1) {
        this.shouldFling = true;
        return this.delegate.mo123applyToScrollRhakbz0(j, i, function1);
    }

    public final Object ensureApplyToFlingIsCalled(Continuation continuation) {
        Object objMo122applyToFlingBMRW4eQ = mo122applyToFlingBMRW4eQ(Velocity.Companion.m4609getZero9UxMQ8M(), new AnonymousClass2(2, null), continuation);
        return objMo122applyToFlingBMRW4eQ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo122applyToFlingBMRW4eQ : Unit.INSTANCE;
    }

    @Override // androidx.compose.foundation.OverscrollEffect
    public Modifier getEffectModifier() {
        return this.delegate.getEffectModifier();
    }

    @Override // androidx.compose.foundation.OverscrollEffect
    public DelegatableNode getNode() {
        return this.delegate.getNode();
    }

    @Override // androidx.compose.foundation.OverscrollEffect
    public final boolean isInProgress() {
        return this.delegate.isInProgress();
    }
}
