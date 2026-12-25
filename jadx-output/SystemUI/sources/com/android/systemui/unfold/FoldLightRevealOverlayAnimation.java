package com.android.systemui.unfold;

import android.animation.ValueAnimator;
import android.os.SystemProperties;
import android.view.DisplayInfo;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.internal.foldables.FoldLockSettingAvailabilityProvider;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.systemui.display.data.repository.DeviceStateRepository;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.power.shared.model.ScreenPowerState;
import com.android.systemui.statusbar.LinearSideLightRevealEffect;
import com.android.systemui.unfold.FullscreenLightRevealAnimationController;
import com.android.systemui.util.animation.data.repository.AnimationStatusRepository;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredImpl;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class FoldLightRevealOverlayAnimation implements FullscreenLightRevealAnimation {
    private static final Companion Companion = new Companion();

    @Deprecated
    public static final String OVERLAY_TITLE = "fold-animation-overlay";

    @Deprecated
    public static final String TAG = "FoldLightRevealOverlayAnimation";
    private final AnimationStatusRepository animationStatusRepository;
    private final CoroutineScope applicationScope;
    private final CoroutineDispatcher bgDispatcher;
    public FullscreenLightRevealAnimationController controller;
    private final FullscreenLightRevealAnimationController.Factory controllerFactory;
    private final DeviceStateRepository deviceStateRepository;
    private final FoldLockSettingAvailabilityProvider foldLockSettingAvailabilityProvider;
    private final InteractionJankMonitor interactionJankMonitor;
    private final PowerInteractor powerInteractor;
    private volatile CompletableDeferred readyCallback;
    private final ValueAnimator revealProgressValueAnimator = ValueAnimator.ofFloat(0.0f, 1.0f);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final long getANIMATION_DURATION() {
            return SystemProperties.getLong("persist.fold_animation_duration", 200L);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.unfold.FoldLightRevealOverlayAnimation$init$3, reason: invalid class name */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.unfold.FoldLightRevealOverlayAnimation$init$3$1, reason: invalid class name */
        public final class AnonymousClass1 implements FlowCollector {
            public /* synthetic */ FoldLightRevealOverlayAnimation this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                if (((ScreenPowerState) obj) == ScreenPowerState.SCREEN_ON) {
                    this.this$0.readyCallback = null;
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass3(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return FoldLightRevealOverlayAnimation.this.new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow screenPowerState = FoldLightRevealOverlayAnimation.this.powerInteractor.getScreenPowerState();
                FoldLightRevealOverlayAnimation foldLightRevealOverlayAnimation = FoldLightRevealOverlayAnimation.this;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                anonymousClass1.this$0 = foldLightRevealOverlayAnimation;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (screenPowerState.collect(anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            Regex$$ExternalSyntheticBUOutline0.m$1();
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.unfold.FoldLightRevealOverlayAnimation$init$4, reason: invalid class name */
    final class AnonymousClass4 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.unfold.FoldLightRevealOverlayAnimation$init$4$3, reason: invalid class name */
        public final class AnonymousClass3 implements FlowCollector {
            public static final AnonymousClass3 INSTANCE = new AnonymousClass3();

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass4(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return FoldLightRevealOverlayAnimation.this.new AnonymousClass4(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow state = FoldLightRevealOverlayAnimation.this.deviceStateRepository.getState();
                FoldLightRevealOverlayAnimation$init$4$invokeSuspend$$inlined$map$1 foldLightRevealOverlayAnimation$init$4$invokeSuspend$$inlined$map$1 = new FoldLightRevealOverlayAnimation$init$4$invokeSuspend$$inlined$map$1(0);
                foldLightRevealOverlayAnimation$init$4$invokeSuspend$$inlined$map$1.$this_unsafeTransform$inlined = state;
                VarHandle.storeStoreFence();
                Flow flowTransformLatest = FlowKt.transformLatest(FlowKt.distinctUntilChanged(foldLightRevealOverlayAnimation$init$4$invokeSuspend$$inlined$map$1), new FoldLightRevealOverlayAnimation$init$4$invokeSuspend$$inlined$flatMapLatest$1(FoldLightRevealOverlayAnimation.this, null));
                this.label = 1;
                if (flowTransformLatest.collect(AnonymousClass3.INSTANCE, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.unfold.FoldLightRevealOverlayAnimation$trackCuj$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FoldLightRevealOverlayAnimation.this.trackCuj(0, null, null, this);
        }
    }

    public FoldLightRevealOverlayAnimation(CoroutineDispatcher coroutineDispatcher, DeviceStateRepository deviceStateRepository, PowerInteractor powerInteractor, CoroutineScope coroutineScope, AnimationStatusRepository animationStatusRepository, FullscreenLightRevealAnimationController.Factory factory, FoldLockSettingAvailabilityProvider foldLockSettingAvailabilityProvider, InteractionJankMonitor interactionJankMonitor) {
        this.bgDispatcher = coroutineDispatcher;
        this.deviceStateRepository = deviceStateRepository;
        this.powerInteractor = powerInteractor;
        this.applicationScope = coroutineScope;
        this.animationStatusRepository = animationStatusRepository;
        this.controllerFactory = factory;
        this.foldLockSettingAvailabilityProvider = foldLockSettingAvailabilityProvider;
        this.interactionJankMonitor = interactionJankMonitor;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$waitForGoToSleep(com.android.systemui.unfold.FoldLightRevealOverlayAnimation r10, kotlin.coroutines.jvm.internal.ContinuationImpl r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 214
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.unfold.FoldLightRevealOverlayAnimation.access$waitForGoToSleep(com.android.systemui.unfold.FoldLightRevealOverlayAnimation, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$waitForScreenTurnedOn(com.android.systemui.unfold.FoldLightRevealOverlayAnimation r9, kotlin.coroutines.jvm.internal.ContinuationImpl r10) throws java.lang.Throwable {
        /*
            r9.getClass()
            boolean r0 = r10 instanceof com.android.systemui.unfold.FoldLightRevealOverlayAnimation$waitForScreenTurnedOn$1
            if (r0 == 0) goto L16
            r0 = r10
            com.android.systemui.unfold.FoldLightRevealOverlayAnimation$waitForScreenTurnedOn$1 r0 = (com.android.systemui.unfold.FoldLightRevealOverlayAnimation$waitForScreenTurnedOn$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.systemui.unfold.FoldLightRevealOverlayAnimation$waitForScreenTurnedOn$1 r0 = new com.android.systemui.unfold.FoldLightRevealOverlayAnimation$waitForScreenTurnedOn$1
            r0.<init>(r9, r10)
        L1b:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            r4 = -1
            if (r2 == 0) goto L50
            if (r2 != r3) goto L49
            int r9 = r0.I$3
            long r1 = r0.J$1
            java.lang.Object r3 = r0.L$4
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r5 = r0.L$3
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r5 = r0.L$2
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r5 = r0.L$1
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r0 = r0.L$0
            java.lang.String r0 = (java.lang.String) r0
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L46
            goto Lb9
        L46:
            r10 = move-exception
            goto Lc7
        L49:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r9)
            r9 = 0
            return r9
        L50:
            kotlin.ResultKt.throwOnFailure(r10)
            boolean r10 = android.os.Trace.isEnabled()
            if (r10 == 0) goto L65
            java.util.concurrent.ThreadLocalRandom r10 = java.util.concurrent.ThreadLocalRandom.current()
            r2 = 2147483647(0x7fffffff, float:NaN)
            int r10 = r10.nextInt(r3, r2)
            goto L66
        L65:
            r10 = r4
        L66:
            java.lang.String r2 = "FoldLightRevealOverlayAnimation"
            java.lang.String r5 = "waitForScreenTurnedOn()"
            r6 = 4096(0x1000, double:2.0237E-320)
            if (r10 == r4) goto L72
            android.os.Trace.asyncTraceForTrackBegin(r6, r2, r5, r10)
        L72:
            com.android.systemui.power.domain.interactor.PowerInteractor r9 = r9.powerInteractor     // Catch: java.lang.Throwable -> Lc1
            kotlinx.coroutines.flow.StateFlow r9 = r9.getScreenPowerState()     // Catch: java.lang.Throwable -> Lc1
            com.android.systemui.unfold.FoldLightRevealOverlayAnimation$init$4$invokeSuspend$$inlined$map$1 r8 = new com.android.systemui.unfold.FoldLightRevealOverlayAnimation$init$4$invokeSuspend$$inlined$map$1     // Catch: java.lang.Throwable -> Lc1
            r8.<init>(r3)     // Catch: java.lang.Throwable -> Lc1
            r8.$this_unsafeTransform$inlined = r9     // Catch: java.lang.Throwable -> Lc1
            java.lang.invoke.VarHandle.storeStoreFence()     // Catch: java.lang.Throwable -> Lc1
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)     // Catch: java.lang.Throwable -> Lc1
            r0.L$0 = r9     // Catch: java.lang.Throwable -> Lc1
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)     // Catch: java.lang.Throwable -> Lc1
            r0.L$1 = r9     // Catch: java.lang.Throwable -> Lc1
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)     // Catch: java.lang.Throwable -> Lc1
            r0.L$2 = r9     // Catch: java.lang.Throwable -> Lc1
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)     // Catch: java.lang.Throwable -> Lc1
            r0.L$3 = r9     // Catch: java.lang.Throwable -> Lc1
            r0.L$4 = r2     // Catch: java.lang.Throwable -> Lc1
            r9 = 0
            r0.I$0 = r9     // Catch: java.lang.Throwable -> Lc1
            r0.J$0 = r6     // Catch: java.lang.Throwable -> Lc1
            r0.I$1 = r9     // Catch: java.lang.Throwable -> Lc1
            r0.J$1 = r6     // Catch: java.lang.Throwable -> Lc1
            r0.I$2 = r9     // Catch: java.lang.Throwable -> Lc1
            r0.I$3 = r10     // Catch: java.lang.Throwable -> Lc1
            r0.I$4 = r9     // Catch: java.lang.Throwable -> Lc1
            r0.label = r3     // Catch: java.lang.Throwable -> Lc1
            java.lang.Object r9 = kotlinx.coroutines.flow.FlowKt.first(r8, r0)     // Catch: java.lang.Throwable -> Lc1
            if (r9 != r1) goto Lb4
            return r1
        Lb4:
            r1 = r10
            r10 = r9
            r9 = r1
            r3 = r2
            r1 = r6
        Lb9:
            com.android.systemui.power.shared.model.ScreenPowerState r10 = (com.android.systemui.power.shared.model.ScreenPowerState) r10     // Catch: java.lang.Throwable -> L46
            if (r9 == r4) goto Lc0
            android.os.Trace.asyncTraceForTrackEnd(r1, r3, r9)
        Lc0:
            return r10
        Lc1:
            r9 = move-exception
            r1 = r10
            r10 = r9
            r9 = r1
            r3 = r2
            r1 = r6
        Lc7:
            if (r9 == r4) goto Lcc
            android.os.Trace.asyncTraceForTrackEnd(r1, r3, r9)
        Lcc:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.unfold.FoldLightRevealOverlayAnimation.access$waitForScreenTurnedOn(com.android.systemui.unfold.FoldLightRevealOverlayAnimation, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Flow getAreAnimationEnabled() {
        return this.animationStatusRepository.areAnimationsEnabled();
    }

    @Override // com.android.systemui.unfold.FullscreenLightRevealAnimation
    public final void init() {
        if (this.foldLockSettingAvailabilityProvider.isFoldLockBehaviorAvailable()) {
            final int i = 0;
            final int i2 = 1;
            FullscreenLightRevealAnimationController fullscreenLightRevealAnimationControllerCreate = this.controllerFactory.create(new Function1() { // from class: com.android.systemui.unfold.FoldLightRevealOverlayAnimation$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Object obj2;
                    switch (i) {
                        case 0:
                            Iterator it = ((List) obj).iterator();
                            if (it.hasNext()) {
                                Object next = it.next();
                                if (it.hasNext()) {
                                    int naturalWidth = ((DisplayInfo) next).getNaturalWidth();
                                    do {
                                        Object next2 = it.next();
                                        int naturalWidth2 = ((DisplayInfo) next2).getNaturalWidth();
                                        if (naturalWidth > naturalWidth2) {
                                            next = next2;
                                            naturalWidth = naturalWidth2;
                                        }
                                    } while (it.hasNext());
                                }
                                obj2 = next;
                            } else {
                                obj2 = null;
                            }
                            return (DisplayInfo) obj2;
                        default:
                            int iIntValue = ((Integer) obj).intValue();
                            FullscreenLightRevealAnimationController.Companion.getClass();
                            return new LinearSideLightRevealEffect(iIntValue == 0 || iIntValue == 2);
                    }
                }
            }, new Function1() { // from class: com.android.systemui.unfold.FoldLightRevealOverlayAnimation$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Object obj2;
                    switch (i2) {
                        case 0:
                            Iterator it = ((List) obj).iterator();
                            if (it.hasNext()) {
                                Object next = it.next();
                                if (it.hasNext()) {
                                    int naturalWidth = ((DisplayInfo) next).getNaturalWidth();
                                    do {
                                        Object next2 = it.next();
                                        int naturalWidth2 = ((DisplayInfo) next2).getNaturalWidth();
                                        if (naturalWidth > naturalWidth2) {
                                            next = next2;
                                            naturalWidth = naturalWidth2;
                                        }
                                    } while (it.hasNext());
                                }
                                obj2 = next;
                            } else {
                                obj2 = null;
                            }
                            return (DisplayInfo) obj2;
                        default:
                            int iIntValue = ((Integer) obj).intValue();
                            FullscreenLightRevealAnimationController.Companion.getClass();
                            return new LinearSideLightRevealEffect(iIntValue == 0 || iIntValue == 2);
                    }
                }
            }, OVERLAY_TITLE);
            this.controller = fullscreenLightRevealAnimationControllerCreate;
            if (fullscreenLightRevealAnimationControllerCreate == null) {
                fullscreenLightRevealAnimationControllerCreate = null;
            }
            fullscreenLightRevealAnimationControllerCreate.init();
            CoroutineTracingKt.launchTraced$default(this.applicationScope, null, this.bgDispatcher, null, new AnonymousClass3(null), 5);
            CoroutineTracingKt.launchTraced$default(this.applicationScope, null, this.bgDispatcher, null, new AnonymousClass4(null), 5);
        }
    }

    @Override // com.android.systemui.unfold.FullscreenLightRevealAnimation
    public void onScreenTurningOn(Runnable runnable) {
        CompletableDeferred completableDeferred = this.readyCallback;
        if (completableDeferred != null) {
            ((CompletableDeferredImpl) completableDeferred).makeCompleting$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(runnable);
        } else {
            runnable.run();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r6v6, types: [android.view.View] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object trackCuj(int r5, com.android.systemui.statusbar.LightRevealScrim r6, kotlin.jvm.functions.Function1 r7, kotlin.coroutines.jvm.internal.ContinuationImpl r8) {
        /*
            r4 = this;
            boolean r0 = r8 instanceof com.android.systemui.unfold.FoldLightRevealOverlayAnimation.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r8
            com.android.systemui.unfold.FoldLightRevealOverlayAnimation$trackCuj$1 r0 = (com.android.systemui.unfold.FoldLightRevealOverlayAnimation.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.unfold.FoldLightRevealOverlayAnimation$trackCuj$1 r0 = new com.android.systemui.unfold.FoldLightRevealOverlayAnimation$trackCuj$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L35
            int r5 = r0.I$0
            java.lang.Object r6 = r0.L$1
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            java.lang.Object r6 = r0.L$0
            android.view.View r6 = (android.view.View) r6
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L33
            goto L5f
        L33:
            r7 = move-exception
            goto L69
        L35:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            r4 = 0
            return r4
        L3c:
            kotlin.ResultKt.throwOnFailure(r8)
            if (r6 == 0) goto L4a
            com.android.internal.jank.InteractionJankMonitor r8 = r4.interactionJankMonitor
            boolean r8 = r8.begin(r6, r5)
            kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r8)
        L4a:
            r0.L$0 = r6     // Catch: java.lang.Throwable -> L33
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)     // Catch: java.lang.Throwable -> L33
            r0.L$1 = r8     // Catch: java.lang.Throwable -> L33
            r0.I$0 = r5     // Catch: java.lang.Throwable -> L33
            r0.label = r3     // Catch: java.lang.Throwable -> L33
            com.android.systemui.unfold.FoldLightRevealOverlayAnimation$playFoldLightRevealOverlayAnimation$2 r7 = (com.android.systemui.unfold.FoldLightRevealOverlayAnimation$playFoldLightRevealOverlayAnimation$2) r7     // Catch: java.lang.Throwable -> L33
            java.lang.Object r7 = r7.invoke(r0)     // Catch: java.lang.Throwable -> L33
            if (r7 != r1) goto L5f
            return r1
        L5f:
            if (r6 == 0) goto L66
            com.android.internal.jank.InteractionJankMonitor r4 = r4.interactionJankMonitor
            r4.end(r5)
        L66:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        L69:
            if (r6 == 0) goto L70
            com.android.internal.jank.InteractionJankMonitor r4 = r4.interactionJankMonitor
            r4.end(r5)
        L70:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.unfold.FoldLightRevealOverlayAnimation.trackCuj(int, com.android.systemui.statusbar.LightRevealScrim, kotlin.jvm.functions.Function1, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
