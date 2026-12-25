package com.android.systemui.keyguard.domain.interactor;

import com.android.systemui.scene.domain.interactor.SceneInteractor;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class KeyguardEnabledInteractor$isKeyguardEnabledForUser$1 extends SuspendLambda implements Function2 {
    /* synthetic */ int I$0;
    int label;
    final /* synthetic */ KeyguardEnabledInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyguardEnabledInteractor$isKeyguardEnabledForUser$1(KeyguardEnabledInteractor keyguardEnabledInteractor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = keyguardEnabledInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        KeyguardEnabledInteractor$isKeyguardEnabledForUser$1 keyguardEnabledInteractor$isKeyguardEnabledForUser$1 = new KeyguardEnabledInteractor$isKeyguardEnabledForUser$1(this.this$0, continuation);
        keyguardEnabledInteractor$isKeyguardEnabledForUser$1.I$0 = ((Number) obj).intValue();
        return keyguardEnabledInteractor$isKeyguardEnabledForUser$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((KeyguardEnabledInteractor$isKeyguardEnabledForUser$1) create(Integer.valueOf(((Number) obj).intValue()), (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = this.I$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        StateFlow transitionStateFlow = ((SceneInteractor) this.this$0.sceneInteractor.get()).getTransitionStateFlow();
        KeyguardEnabledInteractor$special$$inlined$map$2 keyguardEnabledInteractor$special$$inlined$map$2 = new KeyguardEnabledInteractor$special$$inlined$map$2(1);
        keyguardEnabledInteractor$special$$inlined$map$2.$this_unsafeTransform$inlined = transitionStateFlow;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(keyguardEnabledInteractor$special$$inlined$map$2);
        KeyguardEnabledInteractor keyguardEnabledInteractor = this.this$0;
        KeyguardEnabledInteractor$isKeyguardEnabledForUser$1$invokeSuspend$$inlined$map$2 keyguardEnabledInteractor$isKeyguardEnabledForUser$1$invokeSuspend$$inlined$map$2 = new KeyguardEnabledInteractor$isKeyguardEnabledForUser$1$invokeSuspend$$inlined$map$2();
        keyguardEnabledInteractor$isKeyguardEnabledForUser$1$invokeSuspend$$inlined$map$2.$this_unsafeTransform$inlined = flowDistinctUntilChanged;
        keyguardEnabledInteractor$isKeyguardEnabledForUser$1$invokeSuspend$$inlined$map$2.this$0 = keyguardEnabledInteractor;
        keyguardEnabledInteractor$isKeyguardEnabledForUser$1$invokeSuspend$$inlined$map$2.$selectedUser$inlined = i;
        VarHandle.storeStoreFence();
        return keyguardEnabledInteractor$isKeyguardEnabledForUser$1$invokeSuspend$$inlined$map$2;
    }
}
