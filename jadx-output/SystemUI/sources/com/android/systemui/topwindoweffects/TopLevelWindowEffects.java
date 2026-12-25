package com.android.systemui.topwindoweffects;

import android.os.Handler;
import android.view.Choreographer;
import androidx.compose.ui.input.pointer.util.VelocityTracker1D;
import androidx.core.animation.Interpolator;
import androidx.core.animation.ValueAnimator;
import com.android.app.animation.InterpolatorsAndroidX;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.CoreStartable;
import com.android.systemui.biometrics.BiometricMessageDeferral$$ExternalSyntheticOutline0;
import com.android.systemui.topui.TopUiController;
import com.android.systemui.topwindoweffects.data.repository.SqueezeEffectRepository;
import com.android.systemui.topwindoweffects.domain.interactor.PowerButtonSemantics;
import com.android.systemui.topwindoweffects.domain.interactor.SqueezeEffectInteractor;
import com.android.systemui.topwindoweffects.ui.viewmodel.SqueezeEffectHapticPlayer;
import com.android.wm.shell.appzoomout.AppZoomOut;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Optional;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class TopLevelWindowEffects implements CoreStartable {
    public static final Companion Companion = new Companion();
    public static final String TAG = "TopLevelWindowEffects";
    private ValueAnimator animator;
    private final Optional<AppZoomOut> appZoomOutOptional;
    private final CoroutineScope applicationScope;
    private final Lazy hapticPlayer$delegate;
    public boolean isGestureOngoing;
    private final Handler mainHandler;
    private final SqueezeEffectInteractor squeezeEffectInteractor;
    public float squeezeProgress;
    private final TopUiController topUiController;
    public boolean isAnimationInterruptible = true;
    private final VelocityTracker1D velocityTracker = new VelocityTracker1D(false);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        public static /* synthetic */ void getGESTURE_MAX_EFFECT$annotations() {
        }

        public static /* synthetic */ void getHAPTIC_OUTWARD_EFFECT_DURATION_SCALE$annotations() {
        }

        public static /* synthetic */ void getTAG$annotations() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.topwindoweffects.TopLevelWindowEffects$start$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.topwindoweffects.TopLevelWindowEffects$start$1$1, reason: invalid class name and collision with other inner class name */
        final class C05821 extends SuspendLambda implements Function2 {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ TopLevelWindowEffects this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C05821(TopLevelWindowEffects topLevelWindowEffects, Continuation continuation) {
                super(2, continuation);
                this.this$0 = topLevelWindowEffects;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C05821 c05821 = new C05821(this.this$0, continuation);
                c05821.L$0 = obj;
                return c05821;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C05821) create((PowerButtonSemantics) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code restructure failed: missing block: B:21:0x0065, code lost:
            
                if (com.android.systemui.topwindoweffects.TopLevelWindowEffects.startSqueeze$default(r2, true, r3, r6, 0.0f, r11, 8) == r1) goto L25;
             */
            /* JADX WARN: Code restructure failed: missing block: B:24:0x008e, code lost:
            
                if (com.android.systemui.topwindoweffects.TopLevelWindowEffects.startSqueeze$default(r2, false, r11, r6, 0.0f, r11, 8) == r1) goto L25;
             */
            /* JADX WARN: Code restructure failed: missing block: B:25:0x0090, code lost:
            
                return r1;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r12) {
                /*
                    r11 = this;
                    java.lang.Object r0 = r11.L$0
                    com.android.systemui.topwindoweffects.domain.interactor.PowerButtonSemantics r0 = (com.android.systemui.topwindoweffects.domain.interactor.PowerButtonSemantics) r0
                    java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r2 = r11.label
                    r3 = 0
                    r4 = 2
                    r5 = 1
                    if (r2 == 0) goto L1f
                    if (r2 == r5) goto L1a
                    if (r2 != r4) goto L14
                    goto L1a
                L14:
                    java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                    okio.Path$$ExternalSyntheticBUOutline0.m$1(r11)
                    return r3
                L1a:
                    kotlin.ResultKt.throwOnFailure(r12)
                    goto L91
                L1f:
                    kotlin.ResultKt.throwOnFailure(r12)
                    int r12 = r0.ordinal()
                    if (r12 == 0) goto L68
                    if (r12 == r5) goto L3f
                    if (r12 == r4) goto L39
                    r0 = 3
                    if (r12 != r0) goto L35
                    com.android.systemui.topwindoweffects.TopLevelWindowEffects r11 = r11.this$0
                    com.android.systemui.topwindoweffects.TopLevelWindowEffects.access$playDefaultAssistantHaptic(r11)
                    goto L91
                L35:
                    kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m()
                    return r3
                L39:
                    com.android.systemui.topwindoweffects.TopLevelWindowEffects r11 = r11.this$0
                    com.android.systemui.topwindoweffects.TopLevelWindowEffects.access$cancelSqueeze(r11)
                    goto L91
                L3f:
                    com.android.systemui.topwindoweffects.TopLevelWindowEffects r2 = r11.this$0
                    com.android.systemui.topwindoweffects.domain.interactor.SqueezeEffectInteractor r12 = com.android.systemui.topwindoweffects.TopLevelWindowEffects.access$getSqueezeEffectInteractor$p(r2)
                    long r3 = r12.getLppInvocationEffectInAnimationDurationMillis()
                    com.android.systemui.topwindoweffects.TopLevelWindowEffects r12 = r11.this$0
                    com.android.systemui.topwindoweffects.domain.interactor.SqueezeEffectInteractor r12 = com.android.systemui.topwindoweffects.TopLevelWindowEffects.access$getSqueezeEffectInteractor$p(r12)
                    long r6 = r12.getLppInvocationEffectInitialDelayMillis()
                    java.lang.Object r12 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                    r11.L$0 = r12
                    r11.label = r5
                    r4 = r3
                    r3 = 1
                    r8 = 0
                    r10 = 8
                    r9 = r11
                    java.lang.Object r11 = com.android.systemui.topwindoweffects.TopLevelWindowEffects.startSqueeze$default(r2, r3, r4, r6, r8, r9, r10)
                    if (r11 != r1) goto L91
                    goto L90
                L68:
                    r9 = r11
                    com.android.systemui.topwindoweffects.TopLevelWindowEffects r2 = r9.this$0
                    com.android.systemui.topwindoweffects.domain.interactor.SqueezeEffectInteractor r11 = com.android.systemui.topwindoweffects.TopLevelWindowEffects.access$getSqueezeEffectInteractor$p(r2)
                    long r11 = r11.getLppInvocationEffectInAnimationDurationMillis()
                    com.android.systemui.topwindoweffects.TopLevelWindowEffects r3 = r9.this$0
                    com.android.systemui.topwindoweffects.domain.interactor.SqueezeEffectInteractor r3 = com.android.systemui.topwindoweffects.TopLevelWindowEffects.access$getSqueezeEffectInteractor$p(r3)
                    long r6 = r3.getLppInvocationEffectInitialDelayMillis()
                    java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                    r9.L$0 = r0
                    r9.label = r4
                    r3 = 0
                    r8 = 0
                    r10 = 8
                    r4 = r11
                    java.lang.Object r11 = com.android.systemui.topwindoweffects.TopLevelWindowEffects.startSqueeze$default(r2, r3, r4, r6, r8, r9, r10)
                    if (r11 != r1) goto L91
                L90:
                    return r1
                L91:
                    kotlin.Unit r11 = kotlin.Unit.INSTANCE
                    return r11
                */
                throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.topwindoweffects.TopLevelWindowEffects.AnonymousClass1.C05821.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return TopLevelWindowEffects.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow powerButtonSemantics = TopLevelWindowEffects.this.squeezeEffectInteractor.getPowerButtonSemantics();
                C05821 c05821 = new C05821(TopLevelWindowEffects.this, null);
                this.label = 1;
                if (FlowKt.collectLatest(powerButtonSemantics, c05821, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.topwindoweffects.TopLevelWindowEffects$start$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.topwindoweffects.TopLevelWindowEffects$start$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ TopLevelWindowEffects this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(TopLevelWindowEffects topLevelWindowEffects, Continuation continuation) {
                super(2, continuation);
                this.this$0 = topLevelWindowEffects;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((SqueezeEffectRepository.GestureProgress) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                SqueezeEffectRepository.GestureProgress gestureProgress = (SqueezeEffectRepository.GestureProgress) this.L$0;
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    int iOrdinal = gestureProgress.getStatus().ordinal();
                    if (iOrdinal != 0) {
                        if (iOrdinal != 1) {
                            if (iOrdinal != 2) {
                                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                                return null;
                            }
                            TopLevelWindowEffects topLevelWindowEffects = this.this$0;
                            topLevelWindowEffects.isGestureOngoing = false;
                            topLevelWindowEffects.setSqueezeProgress(0.0f);
                            this.this$0.finishAnimation();
                        } else if (this.this$0.animator == null) {
                            TopLevelWindowEffects topLevelWindowEffects2 = this.this$0;
                            topLevelWindowEffects2.isGestureOngoing = false;
                            long gestureInvocationEffectInAnimationDurationMillis = topLevelWindowEffects2.squeezeEffectInteractor.getGestureInvocationEffectInAnimationDurationMillis();
                            float fCalculateVelocity = this.this$0.velocityTracker.calculateVelocity() / 1000.0f;
                            this.L$0 = SpillingKt.nullOutSpilledVariable(gestureProgress);
                            this.label = 1;
                            if (TopLevelWindowEffects.startSqueeze$default(topLevelWindowEffects2, false, gestureInvocationEffectInAnimationDurationMillis, 0L, fCalculateVelocity, this, 4) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    } else if (this.this$0.animator == null) {
                        if (this.this$0.isGestureOngoing && gestureProgress.getProgress() == 0.0f) {
                            TopLevelWindowEffects topLevelWindowEffects3 = this.this$0;
                            topLevelWindowEffects3.isGestureOngoing = false;
                            topLevelWindowEffects3.setSqueezeProgress(0.0f);
                            this.this$0.setRequestTopUi(false);
                        } else if (gestureProgress.getProgress() > 0.0f) {
                            TopLevelWindowEffects topLevelWindowEffects4 = this.this$0;
                            if (!topLevelWindowEffects4.isGestureOngoing) {
                                topLevelWindowEffects4.velocityTracker.resetTracking();
                                TopLevelWindowEffects topLevelWindowEffects5 = this.this$0;
                                topLevelWindowEffects5.isGestureOngoing = true;
                                topLevelWindowEffects5.setRequestTopUi(true);
                            }
                            this.this$0.setSqueezeProgress(gestureProgress.getProgress() * 0.25f);
                            this.this$0.velocityTracker.addDataPoint(this.this$0.squeezeProgress, Choreographer.getInstance().getLastFrameTimeNanos() / 1000000);
                        }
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

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return TopLevelWindowEffects.this.new AnonymousClass2(continuation);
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
                Flow gestureProgress = TopLevelWindowEffects.this.squeezeEffectInteractor.getGestureProgress();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(TopLevelWindowEffects.this, null);
                this.label = 1;
                if (FlowKt.collectLatest(gestureProgress, anonymousClass1, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.topwindoweffects.TopLevelWindowEffects$startSqueeze$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final class C16891 extends ContinuationImpl {
        float F$0;
        long J$0;
        long J$1;
        long J$2;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C16891(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TopLevelWindowEffects.this.startSqueeze(false, 0L, 0L, 0.0f, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.topwindoweffects.TopLevelWindowEffects$startSqueeze$3, reason: invalid class name */
    /* loaded from: classes7.dex */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        /* synthetic */ boolean Z$0;
        int label;

        public AnonymousClass3(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass3 anonymousClass3 = TopLevelWindowEffects.this.new AnonymousClass3(continuation);
            anonymousClass3.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            return ((AnonymousClass3) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            if (z) {
                TopLevelWindowEffects topLevelWindowEffects = TopLevelWindowEffects.this;
                topLevelWindowEffects.isAnimationInterruptible = false;
                topLevelWindowEffects.getHapticPlayer().playLppIndicator();
            }
            return Unit.INSTANCE;
        }
    }

    /* renamed from: $r8$lambda$0ElcWq7NQHwANA4-dWfWQXhEV_w, reason: not valid java name */
    public static Unit m6882$r8$lambda$0ElcWq7NQHwANA4dWfWQXhEV_w(TopLevelWindowEffects topLevelWindowEffects, long j) {
        topLevelWindowEffects.getHapticPlayer().startZoomOutEffect((int) (j * 0.53d));
        Interpolator interpolator = InterpolatorsAndroidX.EMPHASIZED;
        TopLevelWindowEffects$$ExternalSyntheticLambda2 topLevelWindowEffects$$ExternalSyntheticLambda2 = new TopLevelWindowEffects$$ExternalSyntheticLambda2(1);
        topLevelWindowEffects$$ExternalSyntheticLambda2.f$0 = topLevelWindowEffects;
        VarHandle.storeStoreFence();
        topLevelWindowEffects.animateSqueezeProgressTo(0.0f, j, interpolator, topLevelWindowEffects$$ExternalSyntheticLambda2);
        return Unit.INSTANCE;
    }

    public TopLevelWindowEffects(CoroutineScope coroutineScope, SqueezeEffectInteractor squeezeEffectInteractor, Optional<AppZoomOut> optional, SqueezeEffectHapticPlayer.Factory factory, TopUiController topUiController, Handler handler) {
        this.applicationScope = coroutineScope;
        this.squeezeEffectInteractor = squeezeEffectInteractor;
        this.appZoomOutOptional = optional;
        this.topUiController = topUiController;
        this.mainHandler = handler;
        TopLevelWindowEffects$$ExternalSyntheticLambda0 topLevelWindowEffects$$ExternalSyntheticLambda0 = new TopLevelWindowEffects$$ExternalSyntheticLambda0(0);
        topLevelWindowEffects$$ExternalSyntheticLambda0.f$0 = factory;
        VarHandle.storeStoreFence();
        this.hapticPlayer$delegate = LazyKt__LazyJVMKt.lazy(topLevelWindowEffects$$ExternalSyntheticLambda0);
    }

    public static final void access$cancelSqueeze(TopLevelWindowEffects topLevelWindowEffects) {
        if (!topLevelWindowEffects.isAnimationInterruptible || topLevelWindowEffects.animator == null) {
            return;
        }
        topLevelWindowEffects.getHapticPlayer().cancel();
        long invocationEffectOutAnimationDurationMillis = topLevelWindowEffects.squeezeEffectInteractor.getInvocationEffectOutAnimationDurationMillis();
        Interpolator interpolator = InterpolatorsAndroidX.EMPHASIZED;
        TopLevelWindowEffects$$ExternalSyntheticLambda2 topLevelWindowEffects$$ExternalSyntheticLambda2 = new TopLevelWindowEffects$$ExternalSyntheticLambda2(0);
        topLevelWindowEffects$$ExternalSyntheticLambda2.f$0 = topLevelWindowEffects;
        VarHandle.storeStoreFence();
        topLevelWindowEffects.animateSqueezeProgressTo(0.0f, invocationEffectOutAnimationDurationMillis, interpolator, topLevelWindowEffects$$ExternalSyntheticLambda2);
    }

    public static final void access$playDefaultAssistantHaptic(TopLevelWindowEffects topLevelWindowEffects) {
        topLevelWindowEffects.getHapticPlayer().playDefaultAssistantEffect();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SqueezeEffectHapticPlayer getHapticPlayer() {
        return (SqueezeEffectHapticPlayer) this.hapticPlayer$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setRequestTopUi(boolean z) {
        this.topUiController.setRequestTopUi(z, TAG);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setSqueezeProgress(float f) {
        this.squeezeProgress = f;
        Optional<AppZoomOut> optional = this.appZoomOutOptional;
        TopLevelWindowEffects$squeezeProgress$1 topLevelWindowEffects$squeezeProgress$1 = new TopLevelWindowEffects$squeezeProgress$1();
        topLevelWindowEffects$squeezeProgress$1.this$0 = this;
        VarHandle.storeStoreFence();
        optional.ifPresent(topLevelWindowEffects$squeezeProgress$1);
    }

    public static /* synthetic */ Object startSqueeze$default(TopLevelWindowEffects topLevelWindowEffects, boolean z, long j, long j2, float f, SuspendLambda suspendLambda, int i) {
        if ((i & 4) != 0) {
            j2 = 0;
        }
        return topLevelWindowEffects.startSqueeze(z, j, j2, (i & 8) != 0 ? 0.0f : f, suspendLambda);
    }

    public final void animateSqueezeProgressTo(float f, long j, Interpolator interpolator, Function0 function0) {
        ValueAnimator valueAnimator = this.animator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.squeezeProgress, f);
        valueAnimatorOfFloat.setDuration(j);
        valueAnimatorOfFloat.setInterpolator(interpolator);
        TopLevelWindowEffects$animateSqueezeProgressTo$1$1 topLevelWindowEffects$animateSqueezeProgressTo$1$1 = new TopLevelWindowEffects$animateSqueezeProgressTo$1$1();
        topLevelWindowEffects$animateSqueezeProgressTo$1$1.this$0 = this;
        topLevelWindowEffects$animateSqueezeProgressTo$1$1.$this_apply = valueAnimatorOfFloat;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(topLevelWindowEffects$animateSqueezeProgressTo$1$1);
        TopLevelWindowEffects$$ExternalSyntheticLambda0 topLevelWindowEffects$$ExternalSyntheticLambda0 = new TopLevelWindowEffects$$ExternalSyntheticLambda0(1);
        topLevelWindowEffects$$ExternalSyntheticLambda0.f$0 = function0;
        VarHandle.storeStoreFence();
        TopLevelWindowEffectsKt$setListenerForNaturalCompletion$1 topLevelWindowEffectsKt$setListenerForNaturalCompletion$1 = new TopLevelWindowEffectsKt$setListenerForNaturalCompletion$1();
        topLevelWindowEffectsKt$setListenerForNaturalCompletion$1.$onNaturallyCompletedAction = topLevelWindowEffects$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addListener(topLevelWindowEffectsKt$setListenerForNaturalCompletion$1);
        valueAnimatorOfFloat.start(false);
        this.animator = valueAnimatorOfFloat;
    }

    @Override // com.android.systemui.CoreStartable, com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("TopLevelWindowEffects:");
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "  isAnimationInterruptible=", this.isAnimationInterruptible);
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "  isGestureOngoing=", this.isGestureOngoing);
        BiometricMessageDeferral$$ExternalSyntheticOutline0.m("  squeezeProgress=", this.squeezeProgress, printWriter);
        this.squeezeEffectInteractor.dump(printWriter, strArr);
    }

    public final void finishAnimation() {
        ValueAnimator valueAnimator = this.animator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.animator = null;
        this.isAnimationInterruptible = true;
        setRequestTopUi(false);
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        BuildersKt.launch$default(this.applicationScope, null, null, new AnonymousClass1(null), 3);
        BuildersKt.launch$default(this.applicationScope, null, null, new AnonymousClass2(null), 3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x00ec, code lost:
    
        if (kotlinx.coroutines.flow.FlowKt.collectLatest(r3, r6, r4) == r5) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object startSqueeze(boolean r20, long r21, long r23, float r25, kotlin.coroutines.jvm.internal.ContinuationImpl r26) {
        /*
            Method dump skipped, instructions count: 242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.topwindoweffects.TopLevelWindowEffects.startSqueeze(boolean, long, long, float, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
