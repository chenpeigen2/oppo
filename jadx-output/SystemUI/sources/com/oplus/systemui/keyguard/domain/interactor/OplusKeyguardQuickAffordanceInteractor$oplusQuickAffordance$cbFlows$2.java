package com.oplus.systemui.keyguard.domain.interactor;

import com.android.systemui.keyguard.domain.model.KeyguardQuickAffordanceModel;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function5;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
final class OplusKeyguardQuickAffordanceInteractor$oplusQuickAffordance$cbFlows$2 extends SuspendLambda implements Function5 {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    /* synthetic */ boolean Z$2;
    int label;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractor$oplusQuickAffordance$cbFlows$2$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 {
        public KeyguardQuickAffordanceModel affordance;
        public boolean isDisableQuickAffordance;
        public boolean isKeyguardShowing;
        public boolean isQuickSettingsVisible;

        public final KeyguardQuickAffordanceModel getAffordance() {
            return this.affordance;
        }
    }

    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        boolean zBooleanValue3 = ((Boolean) obj4).booleanValue();
        OplusKeyguardQuickAffordanceInteractor$oplusQuickAffordance$cbFlows$2 oplusKeyguardQuickAffordanceInteractor$oplusQuickAffordance$cbFlows$2 = new OplusKeyguardQuickAffordanceInteractor$oplusQuickAffordance$cbFlows$2(5, (Continuation) obj5);
        oplusKeyguardQuickAffordanceInteractor$oplusQuickAffordance$cbFlows$2.L$0 = (KeyguardQuickAffordanceModel) obj;
        oplusKeyguardQuickAffordanceInteractor$oplusQuickAffordance$cbFlows$2.Z$0 = zBooleanValue;
        oplusKeyguardQuickAffordanceInteractor$oplusQuickAffordance$cbFlows$2.Z$1 = zBooleanValue2;
        oplusKeyguardQuickAffordanceInteractor$oplusQuickAffordance$cbFlows$2.Z$2 = zBooleanValue3;
        return oplusKeyguardQuickAffordanceInteractor$oplusQuickAffordance$cbFlows$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        KeyguardQuickAffordanceModel keyguardQuickAffordanceModel = (KeyguardQuickAffordanceModel) this.L$0;
        boolean z = this.Z$0;
        boolean z2 = this.Z$1;
        boolean z3 = this.Z$2;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.affordance = keyguardQuickAffordanceModel;
        anonymousClass1.isKeyguardShowing = z;
        anonymousClass1.isQuickSettingsVisible = z2;
        anonymousClass1.isDisableQuickAffordance = z3;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }
}
