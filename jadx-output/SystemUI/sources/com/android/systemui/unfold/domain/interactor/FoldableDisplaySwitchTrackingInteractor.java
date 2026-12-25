package com.android.systemui.unfold.domain.interactor;

import android.os.Build;
import com.android.systemui.CoreStartable;
import com.android.systemui.display.data.repository.DeviceStateRepository;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.power.shared.model.WakefulnessModel;
import com.android.systemui.power.shared.model.WakefulnessState;
import com.android.systemui.unfold.domain.interactor.DisplaySwitchState;
import com.android.systemui.util.animation.data.repository.AnimationStatusRepository;
import com.android.systemui.util.kotlin.FlowKt;
import com.android.systemui.util.kotlin.WithPrev;
import com.android.systemui.util.time.SystemClock;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class FoldableDisplaySwitchTrackingInteractor implements DisplaySwitchTrackingInteractor, CoreStartable {
    public static final long COOL_DOWN_DURATION;
    public static final Companion Companion = new Companion();
    public static final boolean DEBUG = Build.IS_DEBUGGABLE;
    public static final long SCREEN_EVENT_TIMEOUT;
    private static final String TAG = "FoldableDisplaySwitch";
    private final MutableStateFlow _displaySwitchState;
    private final AnimationStatusRepository animationStatusRepository;
    private final DeviceStateRepository deviceStateRepository;
    private final Flow displaySwitchStarted;
    private final StateFlow displaySwitchState;
    public boolean isCoolingDown;
    private final KeyguardInteractor keyguardInteractor;
    private final PowerInteractor powerInteractor;
    private final CoroutineScope scope;
    private final Flow startOrEndEvent;
    private final SystemClock systemClock;
    private final UnfoldTransitionInteractor unfoldTransitionInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: getCOOL_DOWN_DURATION-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m6889getCOOL_DOWN_DURATIONUwyO8pc$annotations() {
        }

        /* renamed from: getSCREEN_EVENT_TIMEOUT-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m6890getSCREEN_EVENT_TIMEOUTUwyO8pc$annotations() {
        }

        /* renamed from: getCOOL_DOWN_DURATION-UwyO8pc, reason: not valid java name */
        public final long m6891getCOOL_DOWN_DURATIONUwyO8pc() {
            return FoldableDisplaySwitchTrackingInteractor.COOL_DOWN_DURATION;
        }

        /* renamed from: getSCREEN_EVENT_TIMEOUT-UwyO8pc, reason: not valid java name */
        public final long m6892getSCREEN_EVENT_TIMEOUTUwyO8pc() {
            return FoldableDisplaySwitchTrackingInteractor.SCREEN_EVENT_TIMEOUT;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor$start$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor$start$1$1, reason: invalid class name and collision with other inner class name */
        final class C05861 extends SuspendLambda implements Function2 {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ FoldableDisplaySwitchTrackingInteractor this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C05861(FoldableDisplaySwitchTrackingInteractor foldableDisplaySwitchTrackingInteractor, Continuation continuation) {
                super(2, continuation);
                this.this$0 = foldableDisplaySwitchTrackingInteractor;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C05861 c05861 = new C05861(this.this$0, continuation);
                c05861.L$0 = obj;
                return c05861;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C05861) create((DeviceStateRepository.DeviceState) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Removed duplicated region for block: B:12:0x0024  */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r3) {
                /*
                    r2 = this;
                    java.lang.Object r0 = r2.L$0
                    com.android.systemui.display.data.repository.DeviceStateRepository$DeviceState r0 = (com.android.systemui.display.data.repository.DeviceStateRepository.DeviceState) r0
                    kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r2.label
                    if (r1 != 0) goto L2a
                    kotlin.ResultKt.throwOnFailure(r3)
                    com.android.systemui.display.data.repository.DeviceStateRepository$DeviceState r3 = com.android.systemui.display.data.repository.DeviceStateRepository.DeviceState.FOLDED
                    if (r0 == r3) goto L24
                    com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor r2 = r2.this$0
                    com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor$Companion r3 = com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor.Companion
                    r2.getClass()
                    com.android.systemui.display.data.repository.DeviceStateRepository$DeviceState r2 = com.android.systemui.display.data.repository.DeviceStateRepository.DeviceState.HALF_FOLDED
                    if (r0 == r2) goto L24
                    com.android.systemui.display.data.repository.DeviceStateRepository$DeviceState r2 = com.android.systemui.display.data.repository.DeviceStateRepository.DeviceState.UNFOLDED
                    if (r0 != r2) goto L22
                    goto L24
                L22:
                    r2 = 0
                    goto L25
                L24:
                    r2 = 1
                L25:
                    java.lang.Boolean r2 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r2)
                    return r2
                L2a:
                    java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                    okio.Path$$ExternalSyntheticBUOutline0.m$1(r2)
                    r2 = 0
                    return r2
                */
                throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor.AnonymousClass1.C05861.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor$start$1$2, reason: invalid class name */
        /* loaded from: classes7.dex */
        final class AnonymousClass2 extends SuspendLambda implements Function2 {
            final /* synthetic */ CoroutineScope $$this$launch;
            /* synthetic */ Object L$0;
            Object L$1;
            Object L$2;
            int label;
            final /* synthetic */ FoldableDisplaySwitchTrackingInteractor this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor$start$1$2$2, reason: invalid class name and collision with other inner class name */
            final class C05872 extends SuspendLambda implements Function2 {
                final /* synthetic */ DeviceStateRepository.DeviceState $newState;
                int I$0;
                int I$1;
                int I$2;
                int I$3;
                int I$4;
                long J$0;
                long J$1;
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                int label;
                final /* synthetic */ FoldableDisplaySwitchTrackingInteractor this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C05872(FoldableDisplaySwitchTrackingInteractor foldableDisplaySwitchTrackingInteractor, DeviceStateRepository.DeviceState deviceState, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = foldableDisplaySwitchTrackingInteractor;
                    this.$newState = deviceState;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C05872(this.this$0, this.$newState, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C05872) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                /* JADX WARN: Removed duplicated region for block: B:24:0x008e  */
                /* JADX WARN: Removed duplicated region for block: B:30:0x00b8  */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object invokeSuspend(java.lang.Object r12) throws java.lang.Throwable {
                    /*
                        r11 = this;
                        java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r1 = r11.label
                        r2 = 1
                        r3 = -1
                        r4 = 0
                        if (r1 == 0) goto L33
                        if (r1 != r2) goto L2c
                        int r0 = r11.I$3
                        long r1 = r11.J$1
                        java.lang.Object r5 = r11.L$4
                        java.lang.String r5 = (java.lang.String) r5
                        java.lang.Object r6 = r11.L$3
                        java.lang.String r6 = (java.lang.String) r6
                        java.lang.Object r6 = r11.L$2
                        java.lang.String r6 = (java.lang.String) r6
                        java.lang.Object r6 = r11.L$1
                        java.lang.String r6 = (java.lang.String) r6
                        java.lang.Object r6 = r11.L$0
                        java.lang.String r6 = (java.lang.String) r6
                        kotlin.ResultKt.throwOnFailure(r12)     // Catch: java.lang.Throwable -> L29
                        goto L8c
                    L29:
                        r11 = move-exception
                        goto Lb6
                    L2c:
                        java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                        okio.Path$$ExternalSyntheticBUOutline0.m$1(r11)
                        r11 = 0
                        return r11
                    L33:
                        kotlin.ResultKt.throwOnFailure(r12)
                        com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor r12 = r11.this$0
                        com.android.systemui.display.data.repository.DeviceStateRepository$DeviceState r1 = r11.$newState
                        boolean r5 = android.os.Trace.isEnabled()
                        if (r5 == 0) goto L4c
                        java.util.concurrent.ThreadLocalRandom r5 = java.util.concurrent.ThreadLocalRandom.current()
                        r6 = 2147483647(0x7fffffff, float:NaN)
                        int r5 = r5.nextInt(r2, r6)
                        goto L4d
                    L4c:
                        r5 = r3
                    L4d:
                        java.lang.String r6 = "FoldableDisplaySwitch"
                        java.lang.String r7 = "displaySwitch"
                        r8 = 4096(0x1000, double:2.0237E-320)
                        if (r5 == r3) goto L58
                        android.os.Trace.asyncTraceForTrackBegin(r8, r6, r7, r5)
                    L58:
                        java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)     // Catch: java.lang.Throwable -> Lb2
                        r11.L$0 = r10     // Catch: java.lang.Throwable -> Lb2
                        java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)     // Catch: java.lang.Throwable -> Lb2
                        r11.L$1 = r10     // Catch: java.lang.Throwable -> Lb2
                        java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)     // Catch: java.lang.Throwable -> Lb2
                        r11.L$2 = r10     // Catch: java.lang.Throwable -> Lb2
                        java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)     // Catch: java.lang.Throwable -> Lb2
                        r11.L$3 = r7     // Catch: java.lang.Throwable -> Lb2
                        r11.L$4 = r6     // Catch: java.lang.Throwable -> Lb2
                        r11.I$0 = r4     // Catch: java.lang.Throwable -> Lb2
                        r11.J$0 = r8     // Catch: java.lang.Throwable -> Lb2
                        r11.I$1 = r4     // Catch: java.lang.Throwable -> Lb2
                        r11.J$1 = r8     // Catch: java.lang.Throwable -> Lb2
                        r11.I$2 = r4     // Catch: java.lang.Throwable -> Lb2
                        r11.I$3 = r5     // Catch: java.lang.Throwable -> Lb2
                        r11.I$4 = r4     // Catch: java.lang.Throwable -> Lb2
                        r11.label = r2     // Catch: java.lang.Throwable -> Lb2
                        java.lang.Object r12 = com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor.access$waitForDisplaySwitch(r12, r1, r11)     // Catch: java.lang.Throwable -> Lb2
                        if (r12 != r0) goto L89
                        return r0
                    L89:
                        r0 = r5
                        r5 = r6
                        r1 = r8
                    L8c:
                        if (r0 == r3) goto L91
                        android.os.Trace.asyncTraceForTrackEnd(r1, r5, r0)
                    L91:
                        com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor r12 = r11.this$0
                        kotlinx.coroutines.flow.MutableStateFlow r12 = com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor.access$get_displaySwitchState$p(r12)
                        com.android.systemui.unfold.domain.interactor.DisplaySwitchState$Idle r0 = new com.android.systemui.unfold.domain.interactor.DisplaySwitchState$Idle
                        com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor r11 = r11.this$0
                        com.android.systemui.display.data.repository.DeviceStateRepository r11 = com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor.access$getDeviceStateRepository$p(r11)
                        kotlinx.coroutines.flow.StateFlow r11 = r11.getState()
                        java.lang.Object r11 = r11.getValue()
                        com.android.systemui.display.data.repository.DeviceStateRepository$DeviceState r11 = (com.android.systemui.display.data.repository.DeviceStateRepository.DeviceState) r11
                        r0.<init>(r11, r4)
                        r12.setValue(r0)
                        kotlin.Unit r11 = kotlin.Unit.INSTANCE
                        return r11
                    Lb2:
                        r11 = move-exception
                        r0 = r5
                        r5 = r6
                        r1 = r8
                    Lb6:
                        if (r0 == r3) goto Lbb
                        android.os.Trace.asyncTraceForTrackEnd(r1, r5, r0)
                    Lbb:
                        throw r11
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor.AnonymousClass1.AnonymousClass2.C05872.invokeSuspend(java.lang.Object):java.lang.Object");
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(FoldableDisplaySwitchTrackingInteractor foldableDisplaySwitchTrackingInteractor, CoroutineScope coroutineScope, Continuation continuation) {
                super(2, continuation);
                this.this$0 = foldableDisplaySwitchTrackingInteractor;
                this.$$this$launch = coroutineScope;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, this.$$this$launch, continuation);
                anonymousClass2.L$0 = obj;
                return anonymousClass2;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass2) create((WithPrev) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Removed duplicated region for block: B:24:0x0090  */
            /* JADX WARN: Removed duplicated region for block: B:28:0x00ac  */
            /* JADX WARN: Removed duplicated region for block: B:31:0x00bc  */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r11) {
                /*
                    r10 = this;
                    java.lang.Object r0 = r10.L$0
                    com.android.systemui.util.kotlin.WithPrev r0 = (com.android.systemui.util.kotlin.WithPrev) r0
                    java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r2 = r10.label
                    r3 = 0
                    java.lang.String r4 = "FoldableDisplaySwitch"
                    r5 = 1
                    if (r2 == 0) goto L25
                    if (r2 != r5) goto L1f
                    java.lang.Object r0 = r10.L$2
                    com.android.systemui.display.data.repository.DeviceStateRepository$DeviceState r0 = (com.android.systemui.display.data.repository.DeviceStateRepository.DeviceState) r0
                    java.lang.Object r1 = r10.L$1
                    com.android.systemui.display.data.repository.DeviceStateRepository$DeviceState r1 = (com.android.systemui.display.data.repository.DeviceStateRepository.DeviceState) r1
                    kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.util.concurrent.CancellationException -> L8c kotlinx.coroutines.TimeoutCancellationException -> Lb8
                    goto Lcf
                L1f:
                    java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                    okio.Path$$ExternalSyntheticBUOutline0.m$1(r10)
                    return r3
                L25:
                    kotlin.ResultKt.throwOnFailure(r11)
                    java.lang.Object r11 = r0.previousValue
                    com.android.systemui.display.data.repository.DeviceStateRepository$DeviceState r11 = (com.android.systemui.display.data.repository.DeviceStateRepository.DeviceState) r11
                    java.lang.Object r2 = r0.newValue
                    com.android.systemui.display.data.repository.DeviceStateRepository$DeviceState r2 = (com.android.systemui.display.data.repository.DeviceStateRepository.DeviceState) r2
                    com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor r6 = r10.this$0
                    boolean r6 = r6.isCoolingDown
                    if (r6 == 0) goto L39
                    kotlin.Unit r10 = kotlin.Unit.INSTANCE
                    return r10
                L39:
                    boolean r6 = com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor.DEBUG
                    if (r6 == 0) goto L56
                    java.lang.StringBuilder r6 = new java.lang.StringBuilder
                    java.lang.String r7 = "received previousState="
                    r6.<init>(r7)
                    r6.append(r11)
                    java.lang.String r7 = ", newState="
                    r6.append(r7)
                    r6.append(r2)
                    java.lang.String r6 = r6.toString()
                    android.util.Log.d(r4, r6)
                L56:
                    com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor r6 = r10.this$0     // Catch: java.util.concurrent.CancellationException -> L88 kotlinx.coroutines.TimeoutCancellationException -> L8a
                    kotlinx.coroutines.flow.MutableStateFlow r6 = com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor.access$get_displaySwitchState$p(r6)     // Catch: java.util.concurrent.CancellationException -> L88 kotlinx.coroutines.TimeoutCancellationException -> L8a
                    com.android.systemui.unfold.domain.interactor.DisplaySwitchState$Switching r7 = new com.android.systemui.unfold.domain.interactor.DisplaySwitchState$Switching     // Catch: java.util.concurrent.CancellationException -> L88 kotlinx.coroutines.TimeoutCancellationException -> L8a
                    r7.<init>(r2)     // Catch: java.util.concurrent.CancellationException -> L88 kotlinx.coroutines.TimeoutCancellationException -> L8a
                    r6.setValue(r7)     // Catch: java.util.concurrent.CancellationException -> L88 kotlinx.coroutines.TimeoutCancellationException -> L8a
                    com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor$Companion r6 = com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor.Companion     // Catch: java.util.concurrent.CancellationException -> L88 kotlinx.coroutines.TimeoutCancellationException -> L8a
                    long r6 = r6.m6892getSCREEN_EVENT_TIMEOUTUwyO8pc()     // Catch: java.util.concurrent.CancellationException -> L88 kotlinx.coroutines.TimeoutCancellationException -> L8a
                    com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor$start$1$2$2 r8 = new com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor$start$1$2$2     // Catch: java.util.concurrent.CancellationException -> L88 kotlinx.coroutines.TimeoutCancellationException -> L8a
                    com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor r9 = r10.this$0     // Catch: java.util.concurrent.CancellationException -> L88 kotlinx.coroutines.TimeoutCancellationException -> L8a
                    r8.<init>(r9, r2, r3)     // Catch: java.util.concurrent.CancellationException -> L88 kotlinx.coroutines.TimeoutCancellationException -> L8a
                    java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)     // Catch: java.util.concurrent.CancellationException -> L88 kotlinx.coroutines.TimeoutCancellationException -> L8a
                    r10.L$0 = r0     // Catch: java.util.concurrent.CancellationException -> L88 kotlinx.coroutines.TimeoutCancellationException -> L8a
                    java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)     // Catch: java.util.concurrent.CancellationException -> L88 kotlinx.coroutines.TimeoutCancellationException -> L8a
                    r10.L$1 = r11     // Catch: java.util.concurrent.CancellationException -> L88 kotlinx.coroutines.TimeoutCancellationException -> L8a
                    r10.L$2 = r2     // Catch: java.util.concurrent.CancellationException -> L88 kotlinx.coroutines.TimeoutCancellationException -> L8a
                    r10.label = r5     // Catch: java.util.concurrent.CancellationException -> L88 kotlinx.coroutines.TimeoutCancellationException -> L8a
                    java.lang.Object r10 = kotlinx.coroutines.TimeoutKt.m11127withTimeoutKLykuaI(r6, r8, r10)     // Catch: java.util.concurrent.CancellationException -> L88 kotlinx.coroutines.TimeoutCancellationException -> L8a
                    if (r10 != r1) goto Lcf
                    return r1
                L88:
                    r0 = r2
                    goto L8c
                L8a:
                    r0 = r2
                    goto Lb8
                L8c:
                    boolean r11 = com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor.DEBUG
                    if (r11 == 0) goto L95
                    java.lang.String r11 = "new state interrupted, entering cool down"
                    android.util.Log.d(r4, r11)
                L95:
                    com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor r11 = r10.this$0
                    kotlinx.coroutines.flow.MutableStateFlow r11 = com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor.access$get_displaySwitchState$p(r11)
                    com.android.systemui.unfold.domain.interactor.DisplaySwitchState$Corrupted r1 = new com.android.systemui.unfold.domain.interactor.DisplaySwitchState$Corrupted
                    r1.<init>(r0)
                    r11.setValue(r1)
                    com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor r11 = r10.this$0
                    kotlinx.coroutines.CoroutineScope r10 = r10.$$this$launch
                    boolean r0 = r11.isCoolingDown
                    if (r0 == 0) goto Lac
                    goto Lcf
                Lac:
                    r11.isCoolingDown = r5
                    com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor$startCoolDown$1 r0 = new com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor$startCoolDown$1
                    r0.<init>(r11, r3)
                    r11 = 3
                    kotlinx.coroutines.BuildersKt.launch$default(r10, r3, r3, r0, r11)
                    goto Lcf
                Lb8:
                    boolean r11 = com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor.DEBUG
                    if (r11 == 0) goto Lc1
                    java.lang.String r11 = "tracking timed out"
                    android.util.Log.d(r4, r11)
                Lc1:
                    com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor r10 = r10.this$0
                    kotlinx.coroutines.flow.MutableStateFlow r10 = com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor.access$get_displaySwitchState$p(r10)
                    com.android.systemui.unfold.domain.interactor.DisplaySwitchState$Idle r11 = new com.android.systemui.unfold.domain.interactor.DisplaySwitchState$Idle
                    r11.<init>(r0, r5)
                    r10.setValue(r11)
                Lcf:
                    kotlin.Unit r10 = kotlin.Unit.INSTANCE
                    return r10
                */
                throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor.AnonymousClass1.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = FoldableDisplaySwitchTrackingInteractor.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0073, code lost:
        
            if (kotlinx.coroutines.flow.FlowKt.collectLatest(r9, r2, r8) == r1) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = r8.L$0
                kotlinx.coroutines.CoroutineScope r0 = (kotlinx.coroutines.CoroutineScope) r0
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r8.label
                r3 = 1
                r4 = 2
                r5 = 0
                if (r2 == 0) goto L26
                if (r2 == r3) goto L1e
                if (r2 != r4) goto L17
                kotlin.ResultKt.throwOnFailure(r9)
                goto L76
            L17:
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
                r8 = 0
                return r8
            L1e:
                java.lang.Object r2 = r8.L$1
                kotlinx.coroutines.flow.MutableStateFlow r2 = (kotlinx.coroutines.flow.MutableStateFlow) r2
                kotlin.ResultKt.throwOnFailure(r9)
                goto L4d
            L26:
                kotlin.ResultKt.throwOnFailure(r9)
                com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor r9 = com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor.this
                kotlinx.coroutines.flow.MutableStateFlow r2 = com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor.access$get_displaySwitchState$p(r9)
                com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor r9 = com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor.this
                com.android.systemui.display.data.repository.DeviceStateRepository r9 = com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor.access$getDeviceStateRepository$p(r9)
                kotlinx.coroutines.flow.StateFlow r9 = r9.getState()
                com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor$start$1$1 r6 = new com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor$start$1$1
                com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor r7 = com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor.this
                r6.<init>(r7, r5)
                r8.L$0 = r0
                r8.L$1 = r2
                r8.label = r3
                java.lang.Object r9 = kotlinx.coroutines.flow.FlowKt.first(r9, r6, r8)
                if (r9 != r1) goto L4d
                goto L75
            L4d:
                com.android.systemui.display.data.repository.DeviceStateRepository$DeviceState r9 = (com.android.systemui.display.data.repository.DeviceStateRepository.DeviceState) r9
                com.android.systemui.unfold.domain.interactor.DisplaySwitchState$Idle r3 = new com.android.systemui.unfold.domain.interactor.DisplaySwitchState$Idle
                r6 = 0
                r3.<init>(r9, r6)
                r2.setValue(r3)
                com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor r9 = com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor.this
                kotlinx.coroutines.flow.Flow r9 = com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor.access$getDisplaySwitchStarted$p(r9)
                com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor$start$1$2 r2 = new com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor$start$1$2
                com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor r3 = com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor.this
                r2.<init>(r3, r0, r5)
                java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r8.L$0 = r0
                r8.L$1 = r5
                r8.label = r4
                java.lang.Object r8 = kotlinx.coroutines.flow.FlowKt.collectLatest(r9, r2, r8)
                if (r8 != r1) goto L76
            L75:
                return r1
            L76:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    static {
        Duration.Companion companion = Duration.Companion;
        DurationUnit durationUnit = DurationUnit.SECONDS;
        COOL_DOWN_DURATION = DurationKt.toDuration(2, durationUnit);
        SCREEN_EVENT_TIMEOUT = DurationKt.toDuration(15, durationUnit);
    }

    public FoldableDisplaySwitchTrackingInteractor(DeviceStateRepository deviceStateRepository, PowerInteractor powerInteractor, UnfoldTransitionInteractor unfoldTransitionInteractor, AnimationStatusRepository animationStatusRepository, KeyguardInteractor keyguardInteractor, SystemClock systemClock, CoroutineScope coroutineScope) {
        this.deviceStateRepository = deviceStateRepository;
        this.powerInteractor = powerInteractor;
        this.unfoldTransitionInteractor = unfoldTransitionInteractor;
        this.animationStatusRepository = animationStatusRepository;
        this.keyguardInteractor = keyguardInteractor;
        this.systemClock = systemClock;
        this.scope = coroutineScope;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(DisplaySwitchState.Unknown.INSTANCE);
        this._displaySwitchState = MutableStateFlow;
        this.displaySwitchState = MutableStateFlow;
        Flow flowPairwise = FlowKt.pairwise(deviceStateRepository.getState());
        FoldableDisplaySwitchTrackingInteractor$special$$inlined$filter$1 foldableDisplaySwitchTrackingInteractor$special$$inlined$filter$1 = new FoldableDisplaySwitchTrackingInteractor$special$$inlined$filter$1(0);
        foldableDisplaySwitchTrackingInteractor$special$$inlined$filter$1.$this_unsafeTransform$inlined = flowPairwise;
        foldableDisplaySwitchTrackingInteractor$special$$inlined$filter$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.displaySwitchStarted = foldableDisplaySwitchTrackingInteractor$special$$inlined$filter$1;
        Flow unfoldTransitionStatus = unfoldTransitionInteractor.getUnfoldTransitionStatus();
        FoldableDisplaySwitchTrackingInteractor$anyEndEventFlow$$inlined$filter$1 foldableDisplaySwitchTrackingInteractor$anyEndEventFlow$$inlined$filter$1 = new FoldableDisplaySwitchTrackingInteractor$anyEndEventFlow$$inlined$filter$1(0);
        foldableDisplaySwitchTrackingInteractor$anyEndEventFlow$$inlined$filter$1.$this_unsafeTransform$inlined = unfoldTransitionStatus;
        VarHandle.storeStoreFence();
        Flow flowDrop = kotlinx.coroutines.flow.FlowKt.drop(powerInteractor.getScreenPowerState(), 1);
        FoldableDisplaySwitchTrackingInteractor$anyEndEventFlow$$inlined$filter$1 foldableDisplaySwitchTrackingInteractor$anyEndEventFlow$$inlined$filter$12 = new FoldableDisplaySwitchTrackingInteractor$anyEndEventFlow$$inlined$filter$1(1);
        foldableDisplaySwitchTrackingInteractor$anyEndEventFlow$$inlined$filter$12.$this_unsafeTransform$inlined = flowDrop;
        VarHandle.storeStoreFence();
        Flow flowDrop2 = kotlinx.coroutines.flow.FlowKt.drop(powerInteractor.getDetailedWakefulness(), 1);
        FoldableDisplaySwitchTrackingInteractor$special$$inlined$filter$1 foldableDisplaySwitchTrackingInteractor$special$$inlined$filter$12 = new FoldableDisplaySwitchTrackingInteractor$special$$inlined$filter$1(1);
        foldableDisplaySwitchTrackingInteractor$special$$inlined$filter$12.$this_unsafeTransform$inlined = flowDrop2;
        foldableDisplaySwitchTrackingInteractor$special$$inlined$filter$12.this$0 = this;
        VarHandle.storeStoreFence();
        this.startOrEndEvent = kotlinx.coroutines.flow.FlowKt.merge(foldableDisplaySwitchTrackingInteractor$special$$inlined$filter$1, kotlinx.coroutines.flow.FlowKt.merge(foldableDisplaySwitchTrackingInteractor$anyEndEventFlow$$inlined$filter$12, foldableDisplaySwitchTrackingInteractor$special$$inlined$filter$12, foldableDisplaySwitchTrackingInteractor$anyEndEventFlow$$inlined$filter$1));
    }

    public static final boolean access$sleepWithScreenOff(FoldableDisplaySwitchTrackingInteractor foldableDisplaySwitchTrackingInteractor, WakefulnessModel wakefulnessModel) {
        foldableDisplaySwitchTrackingInteractor.getClass();
        return wakefulnessModel.getInternalWakefulnessState() == WakefulnessState.ASLEEP && !((Boolean) foldableDisplaySwitchTrackingInteractor.keyguardInteractor.isAodAvailable().getValue()).booleanValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0085, code lost:
    
        if (r13 == r1) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0125, code lost:
    
        if (com.android.systemui.util.kotlin.SuspendKt.race(r11, r0) != r1) goto L57;
     */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$waitForDisplaySwitch(com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor r11, com.android.systemui.display.data.repository.DeviceStateRepository.DeviceState r12, kotlin.coroutines.jvm.internal.ContinuationImpl r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 299
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor.access$waitForDisplaySwitch(com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor, com.android.systemui.display.data.repository.DeviceStateRepository$DeviceState, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$waitForGoToSleepWithScreenOff(com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor r11, kotlin.coroutines.jvm.internal.ContinuationImpl r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 210
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor.access$waitForGoToSleepWithScreenOff(com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$waitForScreenTurnedOn(com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor r10, kotlin.coroutines.jvm.internal.ContinuationImpl r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 212
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor.access$waitForScreenTurnedOn(com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Override // com.android.systemui.unfold.domain.interactor.DisplaySwitchTrackingInteractor
    public StateFlow getDisplaySwitchState() {
        return this.displaySwitchState;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        BuildersKt.launch$default(this.scope, null, null, new AnonymousClass1(null), 3);
    }
}
