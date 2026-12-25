package com.oplus.systemui.keyguard.gradientmask;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.systemui.statusbar.StatusBarStateControllerImpl;
import com.oplus.systemui.keyguard.gradientmask.OplusKeyguardGradientMaskController;
import com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController;
import com.oplus.systemui.notification.lockscreen.capsule.NotificationCapsuleContainer;
import com.oplus.systemui.notification.lockscreen.immersive.ImmersiveCardControl;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class OplusKeyguardGradientMaskController$startCollectingSignals$1 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ OplusKeyguardGradientMaskController this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.gradientmask.OplusKeyguardGradientMaskController$startCollectingSignals$1$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ OplusKeyguardGradientMaskController this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.keyguard.gradientmask.OplusKeyguardGradientMaskController$startCollectingSignals$1$1$1, reason: invalid class name and collision with other inner class name */
        final class C07241 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ OplusKeyguardGradientMaskController this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.keyguard.gradientmask.OplusKeyguardGradientMaskController$startCollectingSignals$1$1$1$1, reason: invalid class name and collision with other inner class name */
            public final class C07251 implements FlowCollector {
                public /* synthetic */ OplusKeyguardGradientMaskController this$0;

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    float fFloatValue = ((Number) obj).floatValue();
                    OplusKeyguardGradientMaskController oplusKeyguardGradientMaskController = this.this$0;
                    if (((StatusBarStateControllerImpl) oplusKeyguardGradientMaskController.statusBarStateControllerImpl.get()).getState() != 0) {
                        oplusKeyguardGradientMaskController.lastestClockAlpha = fFloatValue;
                        if (oplusKeyguardGradientMaskController.renderedMaskState.isOcclude) {
                            return Unit.INSTANCE;
                        }
                        oplusKeyguardGradientMaskController.renderingMaskState.setMaskAlpha(fFloatValue);
                        oplusKeyguardGradientMaskController.updateMaskViewState("clockAlpha", fFloatValue == 1.0f || fFloatValue == 0.0f);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C07241(OplusKeyguardGradientMaskController oplusKeyguardGradientMaskController, Continuation continuation) {
                super(2, continuation);
                this.this$0 = oplusKeyguardGradientMaskController;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C07241(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C07241) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow clockAlpha = this.this$0.keyguardClockViewModel.getClockAlpha();
                    OplusKeyguardGradientMaskController oplusKeyguardGradientMaskController = this.this$0;
                    C07251 c07251 = new C07251();
                    c07251.this$0 = oplusKeyguardGradientMaskController;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (clockAlpha.collect(c07251, this) == coroutine_suspended) {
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

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.keyguard.gradientmask.OplusKeyguardGradientMaskController$startCollectingSignals$1$1$2, reason: invalid class name */
        final class AnonymousClass2 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ OplusKeyguardGradientMaskController this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.keyguard.gradientmask.OplusKeyguardGradientMaskController$startCollectingSignals$1$1$2$1, reason: invalid class name and collision with other inner class name */
            /* loaded from: classes.dex */
            final class C07261 extends SuspendLambda implements Function4 {
                /* synthetic */ int I$0;
                /* synthetic */ Object L$0;
                /* synthetic */ Object L$1;
                int label;

                @Override // kotlin.jvm.functions.Function4
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    int iIntValue = ((Number) obj2).intValue();
                    C07261 c07261 = new C07261(4, (Continuation) obj4);
                    c07261.L$0 = (ILockScreenExtStateController.ExtStateEvent) obj;
                    c07261.I$0 = iIntValue;
                    c07261.L$1 = (OplusKeyguardGradientMaskController.NotificationTouchUpEvent) obj3;
                    return c07261.invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    ILockScreenExtStateController.ExtStateEvent extStateEvent = (ILockScreenExtStateController.ExtStateEvent) this.L$0;
                    int i = this.I$0;
                    OplusKeyguardGradientMaskController.NotificationTouchUpEvent notificationTouchUpEvent = (OplusKeyguardGradientMaskController.NotificationTouchUpEvent) this.L$1;
                    IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label == 0) {
                        ResultKt.throwOnFailure(obj);
                        return new Triple(extStateEvent, Boxing.boxInt(i), notificationTouchUpEvent);
                    }
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
            }

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.keyguard.gradientmask.OplusKeyguardGradientMaskController$startCollectingSignals$1$1$2$2, reason: invalid class name and collision with other inner class name */
            /* loaded from: classes2.dex */
            public final class C07272 implements FlowCollector {
                public /* synthetic */ OplusKeyguardGradientMaskController this$0;

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    ImmersiveCardControl immersiveCardControl;
                    Integer numCurrImmersiveBgType;
                    Triple triple = (Triple) obj;
                    ILockScreenExtStateController.ExtStateEvent extStateEvent = (ILockScreenExtStateController.ExtStateEvent) triple.getFirst();
                    int iIntValue = ((Number) triple.getSecond()).intValue();
                    OplusKeyguardGradientMaskController.NotificationTouchUpEvent notificationTouchUpEvent = (OplusKeyguardGradientMaskController.NotificationTouchUpEvent) triple.getThird();
                    OplusKeyguardGradientMaskController oplusKeyguardGradientMaskController = this.this$0;
                    oplusKeyguardGradientMaskController.renderingMaskState.setNotificationTouchUpEvent(notificationTouchUpEvent);
                    int newState = extStateEvent.getNewState();
                    if (newState != 0) {
                        if (newState != 1) {
                            if (newState == 2 && (numCurrImmersiveBgType = (immersiveCardControl = (ImmersiveCardControl) oplusKeyguardGradientMaskController.immersiveCardControl.get()).currImmersiveBgType((ILockScreenExtStateController.ExtStateEvent) ((ILockScreenExtStateController) immersiveCardControl.lockScreenExtStateController.get()).getExtStateEvent().getValue())) != null && numCurrImmersiveBgType.intValue() == 1) {
                                oplusKeyguardGradientMaskController.renderingMaskState.setClockSize(2);
                                oplusKeyguardGradientMaskController.updateMaskViewState("capsuleStateChanged", true);
                            } else {
                                oplusKeyguardGradientMaskController.renderingMaskState.setClockSize(0);
                                oplusKeyguardGradientMaskController.updateMaskViewState("capsuleStateChanged", true);
                            }
                        } else if (extStateEvent.getReason() != 101 || oplusKeyguardGradientMaskController.renderedMaskState.getNotificationTouchUpEvent().getUpTime() != notificationTouchUpEvent.getUpTime() || Intrinsics.areEqual(notificationTouchUpEvent.getType(), "stack")) {
                            oplusKeyguardGradientMaskController.renderingMaskState.setClockSize(iIntValue > 0 ? 1 : 0);
                            oplusKeyguardGradientMaskController.updateMaskViewState("capsuleStateChanged", true);
                        }
                    } else if (extStateEvent.getReason() != 111 || oplusKeyguardGradientMaskController.renderedMaskState.getNotificationTouchUpEvent().getUpTime() != notificationTouchUpEvent.getUpTime() || Intrinsics.areEqual(notificationTouchUpEvent.getType(), "capsule")) {
                        oplusKeyguardGradientMaskController.renderingMaskState.setClockSize(0);
                        oplusKeyguardGradientMaskController.updateMaskViewState("capsuleStateChanged", true);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(OplusKeyguardGradientMaskController oplusKeyguardGradientMaskController, Continuation continuation) {
                super(2, continuation);
                this.this$0 = oplusKeyguardGradientMaskController;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass2(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow flowCombine = FlowKt.combine(this.this$0.lockScreenNotificationExtStateManager.getExtStateEvent(), ((NotificationCapsuleContainer) this.this$0.capsuleContainer.get()).getChildCountFlow(), this.this$0.notificationTouchUpEventFlow, new C07261(4, null));
                    OplusKeyguardGradientMaskController oplusKeyguardGradientMaskController = this.this$0;
                    C07272 c07272 = new C07272();
                    c07272.this$0 = oplusKeyguardGradientMaskController;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (flowCombine.collect(c07272, this) == coroutine_suspended) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(OplusKeyguardGradientMaskController oplusKeyguardGradientMaskController, Continuation continuation) {
            super(2, continuation);
            this.this$0 = oplusKeyguardGradientMaskController;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            BuildersKt.launch$default(coroutineScope, Dispatchers.getMain().getImmediate(), null, new C07241(this.this$0, null), 2);
            BuildersKt.launch$default(coroutineScope, Dispatchers.getMain().getImmediate(), null, new AnonymousClass2(this.this$0, null), 2);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusKeyguardGradientMaskController$startCollectingSignals$1(OplusKeyguardGradientMaskController oplusKeyguardGradientMaskController, Continuation continuation) {
        super(3, continuation);
        this.this$0 = oplusKeyguardGradientMaskController;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        OplusKeyguardGradientMaskController$startCollectingSignals$1 oplusKeyguardGradientMaskController$startCollectingSignals$1 = new OplusKeyguardGradientMaskController$startCollectingSignals$1(this.this$0, (Continuation) obj3);
        oplusKeyguardGradientMaskController$startCollectingSignals$1.L$0 = (LifecycleOwner) obj;
        return oplusKeyguardGradientMaskController$startCollectingSignals$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Lifecycle.State state = Lifecycle.State.CREATED;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(lifecycleOwner);
            this.label = 1;
            if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, anonymousClass1, this) == coroutine_suspended) {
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
