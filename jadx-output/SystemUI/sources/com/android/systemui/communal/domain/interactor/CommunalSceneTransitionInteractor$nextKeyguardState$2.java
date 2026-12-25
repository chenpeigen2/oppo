package com.android.systemui.communal.domain.interactor;

import com.android.systemui.keyguard.shared.model.KeyguardState;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final class CommunalSceneTransitionInteractor$nextKeyguardState$2 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        CommunalSceneTransitionInteractor$nextKeyguardState$2 communalSceneTransitionInteractor$nextKeyguardState$2 = new CommunalSceneTransitionInteractor$nextKeyguardState$2(3, (Continuation) obj3);
        communalSceneTransitionInteractor$nextKeyguardState$2.L$0 = (KeyguardState) obj;
        communalSceneTransitionInteractor$nextKeyguardState$2.L$1 = (KeyguardState) obj2;
        return communalSceneTransitionInteractor$nextKeyguardState$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        KeyguardState keyguardState = (KeyguardState) this.L$0;
        KeyguardState keyguardState2 = (KeyguardState) this.L$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return keyguardState == null ? keyguardState2 : keyguardState;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
