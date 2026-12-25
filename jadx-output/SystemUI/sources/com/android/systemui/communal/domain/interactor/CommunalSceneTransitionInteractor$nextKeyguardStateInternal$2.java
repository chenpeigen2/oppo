package com.android.systemui.communal.domain.interactor;

import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function6;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final class CommunalSceneTransitionInteractor$nextKeyguardStateInternal$2 extends SuspendLambda implements Function6 {
    final /* synthetic */ KeyguardInteractor $keyguardInteractor;
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    /* synthetic */ boolean Z$2;
    /* synthetic */ boolean Z$3;
    /* synthetic */ boolean Z$4;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommunalSceneTransitionInteractor$nextKeyguardStateInternal$2(KeyguardInteractor keyguardInteractor, Continuation continuation) {
        super(6, continuation);
        this.$keyguardInteractor = keyguardInteractor;
    }

    @Override // kotlin.jvm.functions.Function6
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue3 = ((Boolean) obj3).booleanValue();
        boolean zBooleanValue4 = ((Boolean) obj4).booleanValue();
        boolean zBooleanValue5 = ((Boolean) obj5).booleanValue();
        CommunalSceneTransitionInteractor$nextKeyguardStateInternal$2 communalSceneTransitionInteractor$nextKeyguardStateInternal$2 = new CommunalSceneTransitionInteractor$nextKeyguardStateInternal$2(this.$keyguardInteractor, (Continuation) obj6);
        communalSceneTransitionInteractor$nextKeyguardStateInternal$2.Z$0 = zBooleanValue;
        communalSceneTransitionInteractor$nextKeyguardStateInternal$2.Z$1 = zBooleanValue2;
        communalSceneTransitionInteractor$nextKeyguardStateInternal$2.Z$2 = zBooleanValue3;
        communalSceneTransitionInteractor$nextKeyguardStateInternal$2.Z$3 = zBooleanValue4;
        communalSceneTransitionInteractor$nextKeyguardStateInternal$2.Z$4 = zBooleanValue5;
        return communalSceneTransitionInteractor$nextKeyguardStateInternal$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        boolean z2 = this.Z$1;
        boolean z3 = this.Z$2;
        boolean z4 = this.Z$3;
        boolean z5 = this.Z$4;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (z) {
            return (KeyguardState) this.$keyguardInteractor.getAsleepKeyguardState().getValue();
        }
        if (z4) {
            return KeyguardState.GONE;
        }
        if (z3 && !z2) {
            return KeyguardState.OCCLUDED;
        }
        if (z2) {
            return KeyguardState.DREAMING;
        }
        if (z5) {
            return KeyguardState.LOCKSCREEN;
        }
        return null;
    }
}
