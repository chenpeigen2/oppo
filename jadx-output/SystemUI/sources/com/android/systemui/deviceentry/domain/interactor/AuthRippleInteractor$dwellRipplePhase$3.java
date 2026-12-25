package com.android.systemui.deviceentry.domain.interactor;

import com.android.systemui.deviceentry.domain.interactor.AuthRippleInteractor;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class AuthRippleInteractor$dwellRipplePhase$3 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        AuthRippleInteractor$dwellRipplePhase$3 authRippleInteractor$dwellRipplePhase$3 = new AuthRippleInteractor$dwellRipplePhase$3(3, (Continuation) obj3);
        authRippleInteractor$dwellRipplePhase$3.L$0 = (AuthRippleInteractor.DwellRipplePhase) obj;
        authRippleInteractor$dwellRipplePhase$3.L$1 = (AuthRippleInteractor.AuthRippleEvent) obj2;
        return authRippleInteractor$dwellRipplePhase$3.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AuthRippleInteractor.DwellRipplePhase dwellRipplePhase = (AuthRippleInteractor.DwellRipplePhase) this.L$0;
        AuthRippleInteractor.AuthRippleEvent authRippleEvent = (AuthRippleInteractor.AuthRippleEvent) this.L$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (authRippleEvent instanceof AuthRippleInteractor.AuthRippleEvent.PulseOut) {
            if (dwellRipplePhase != AuthRippleInteractor.DwellRipplePhase.FADE_OUT) {
                return AuthRippleInteractor.DwellRipplePhase.PULSE_OUT;
            }
        } else if (authRippleEvent instanceof AuthRippleInteractor.AuthRippleEvent.Retract) {
            if (dwellRipplePhase == AuthRippleInteractor.DwellRipplePhase.PULSE_OUT) {
                return AuthRippleInteractor.DwellRipplePhase.RETRACT;
            }
        } else {
            if (authRippleEvent instanceof AuthRippleInteractor.AuthRippleEvent.Reset) {
                return AuthRippleInteractor.DwellRipplePhase.IDLE;
            }
            if (!(authRippleEvent instanceof AuthRippleInteractor.AuthRippleEvent.FadeOut) && !(authRippleEvent instanceof AuthRippleInteractor.AuthRippleEvent.PlayUnlockRipple)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            if (dwellRipplePhase != AuthRippleInteractor.DwellRipplePhase.IDLE) {
                return AuthRippleInteractor.DwellRipplePhase.FADE_OUT;
            }
        }
        return dwellRipplePhase;
    }
}
