package com.oplus.systemui.notification.lockscreen.capsule;

import com.oplus.systemui.notification.lockscreen.capsule.NotificationCapsuleContainerControllerImpl;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function6;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class NotificationCapsuleContainerControllerImpl$collectAlphaChange$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ StateFlow $bouncerShowing;
    final /* synthetic */ Flow $shortcutButtonAlpha;
    int label;
    final /* synthetic */ NotificationCapsuleContainerControllerImpl this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.lockscreen.capsule.NotificationCapsuleContainerControllerImpl$collectAlphaChange$1$1, reason: invalid class name */
    /* loaded from: classes.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function6 {
        /* synthetic */ float F$0;
        /* synthetic */ float F$1;
        /* synthetic */ float F$2;
        /* synthetic */ float F$3;
        /* synthetic */ boolean Z$0;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(6, continuation);
        }

        @Override // kotlin.jvm.functions.Function6
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
            float fFloatValue = ((Number) obj).floatValue();
            float fFloatValue2 = ((Number) obj2).floatValue();
            float fFloatValue3 = ((Number) obj3).floatValue();
            float fFloatValue4 = ((Number) obj4).floatValue();
            boolean zBooleanValue = ((Boolean) obj5).booleanValue();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1((Continuation) obj6);
            anonymousClass1.F$0 = fFloatValue;
            anonymousClass1.F$1 = fFloatValue2;
            anonymousClass1.F$2 = fFloatValue3;
            anonymousClass1.F$3 = fFloatValue4;
            anonymousClass1.Z$0 = zBooleanValue;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            float f = this.F$0;
            float f2 = this.F$1;
            float f3 = this.F$2;
            float f4 = this.F$3;
            boolean z = this.Z$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            float fMin = Math.min(f, Math.min(f2, f3));
            if (z) {
                fMin = Math.min(fMin, f4);
            }
            return Boxing.boxFloat(fMin);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationCapsuleContainerControllerImpl$collectAlphaChange$1(NotificationCapsuleContainerControllerImpl notificationCapsuleContainerControllerImpl, Flow flow, StateFlow stateFlow, Continuation continuation) {
        super(2, continuation);
        this.this$0 = notificationCapsuleContainerControllerImpl;
        this.$shortcutButtonAlpha = flow;
        this.$bouncerShowing = stateFlow;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new NotificationCapsuleContainerControllerImpl$collectAlphaChange$1(this.this$0, this.$shortcutButtonAlpha, this.$bouncerShowing, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NotificationCapsuleContainerControllerImpl$collectAlphaChange$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow flowCombine = FlowKt.combine(this.this$0.keyguardAlpha, this.this$0.orientationAlpha, this.this$0.lightOSAnimaAlpha, this.$shortcutButtonAlpha, this.$bouncerShowing, new AnonymousClass1(null));
            NotificationCapsuleContainerControllerImpl notificationCapsuleContainerControllerImpl = this.this$0;
            NotificationCapsuleContainerControllerImpl.AnonymousClass1.C07641.C07651.C07661 c07661 = new NotificationCapsuleContainerControllerImpl.AnonymousClass1.C07641.C07651.C07661(1);
            c07661.this$0 = notificationCapsuleContainerControllerImpl;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (flowCombine.collect(c07661, this) == coroutine_suspended) {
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
