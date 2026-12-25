package com.android.systemui.education.domain.interactor;

import android.os.SystemProperties;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.CoreStartable;
import com.android.systemui.LauncherProxyService;
import com.android.systemui.contextualeducation.GestureType;
import com.android.systemui.education.ContextualEducationMetricsLogger;
import com.android.systemui.education.data.model.GestureEduModel;
import com.android.systemui.inputdevice.data.repository.UserInputDeviceRepository;
import com.android.systemui.inputdevice.tutorial.data.repository.DeviceType;
import com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import java.time.Clock;
import java.time.Instant;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyboardTouchpadEduInteractor implements CoreStartable {
    public static final Companion Companion;
    public static final String TAG = "KeyboardTouchpadEduInteractor";
    public static final long initialDelayDuration;
    public static final long minIntervalBetweenEdu;
    public static final long usageSessionDuration;
    private final MutableStateFlow _educationTriggered;
    private final CoroutineScope backgroundScope;
    private final Clock clock;
    private final ContextualEducationInteractor contextualEducationInteractor;
    private final StateFlow educationTriggered;
    private final Flow gestureModelMap;
    private final LauncherProxyService launcherProxyService;
    private final ContextualEducationMetricsLogger metricsLogger;
    private final Flow statsUpdateRequests;
    private final TutorialSchedulerRepository tutorialRepository;
    private final UserInputDeviceRepository userInputDeviceRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: access$getDurationForConfig-hgUFU34, reason: not valid java name */
        public static final long m5757access$getDurationForConfighgUFU34(Companion companion, String str, long j) {
            Duration.Companion companion2 = Duration.Companion;
            DurationUnit durationUnit = DurationUnit.SECONDS;
            return DurationKt.toDuration(SystemProperties.getLong(str, Duration.m11104toLongimpl(j, durationUnit)), durationUnit);
        }

        /* renamed from: getInitialDelayDuration-UwyO8pc, reason: not valid java name */
        public final long m5758getInitialDelayDurationUwyO8pc() {
            return KeyboardTouchpadEduInteractor.initialDelayDuration;
        }

        /* renamed from: getMinIntervalBetweenEdu-UwyO8pc, reason: not valid java name */
        public final long m5759getMinIntervalBetweenEduUwyO8pc() {
            return KeyboardTouchpadEduInteractor.minIntervalBetweenEdu;
        }

        /* renamed from: getUsageSessionDuration-UwyO8pc, reason: not valid java name */
        public final long m5760getUsageSessionDurationUwyO8pc() {
            return KeyboardTouchpadEduInteractor.usageSessionDuration;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class StatsUpdateRequest {
        private final GestureType gestureType;
        public final boolean isTrackpadGesture;

        public StatsUpdateRequest(boolean z, GestureType gestureType) {
            this.isTrackpadGesture = z;
            this.gestureType = gestureType;
        }

        public final GestureType component2() {
            return this.gestureType;
        }

        public final StatsUpdateRequest copy(boolean z, GestureType gestureType) {
            return new StatsUpdateRequest(z, gestureType);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof StatsUpdateRequest)) {
                return false;
            }
            StatsUpdateRequest statsUpdateRequest = (StatsUpdateRequest) obj;
            return this.isTrackpadGesture == statsUpdateRequest.isTrackpadGesture && this.gestureType == statsUpdateRequest.gestureType;
        }

        public final GestureType getGestureType() {
            return this.gestureType;
        }

        public final int hashCode() {
            return this.gestureType.hashCode() + (Boolean.hashCode(this.isTrackpadGesture) * 31);
        }

        public String toString() {
            return "StatsUpdateRequest(isTrackpadGesture=" + this.isTrackpadGesture + ", gestureType=" + this.gestureType + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[DeviceType.values().length];
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                DeviceType deviceType = DeviceType.KEYBOARD;
                iArr[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[GestureType.values().length];
            try {
                iArr2[3] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor$hasInitialDelayElapsed$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            KeyboardTouchpadEduInteractor keyboardTouchpadEduInteractor = KeyboardTouchpadEduInteractor.this;
            Companion companion = KeyboardTouchpadEduInteractor.Companion;
            return keyboardTouchpadEduInteractor.hasInitialDelayElapsed(null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor$isMinIntervalForToastEduElapsed$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C13251 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C13251(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            KeyboardTouchpadEduInteractor keyboardTouchpadEduInteractor = KeyboardTouchpadEduInteractor.this;
            Companion companion = KeyboardTouchpadEduInteractor.Companion;
            return keyboardTouchpadEduInteractor.isMinIntervalForToastEduElapsed(null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor$isTargetDeviceConnected$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C13261 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C13261(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            KeyboardTouchpadEduInteractor keyboardTouchpadEduInteractor = KeyboardTouchpadEduInteractor.this;
            Companion companion = KeyboardTouchpadEduInteractor.Companion;
            return keyboardTouchpadEduInteractor.isTargetDeviceConnected(null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor$start$1, reason: invalid class name and case insensitive filesystem */
    final class C13271 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor$start$1$2, reason: invalid class name */
        public final class AnonymousClass2 implements FlowCollector {
            public /* synthetic */ KeyboardTouchpadEduInteractor this$0;

            /* JADX WARN: Code restructure failed: missing block: B:19:0x0064, code lost:
            
                if (r7.startNewUsageSession(r0, r1) == r9) goto L31;
             */
            /* JADX WARN: Code restructure failed: missing block: B:30:0x00a1, code lost:
            
                if (r2.updateOnEduTriggered(r4, r1) == r9) goto L31;
             */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
            @Override // kotlinx.coroutines.flow.FlowCollector
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(com.android.systemui.education.data.model.GestureEduModel r8, kotlin.coroutines.Continuation r9) {
                /*
                    r7 = this;
                    com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor r0 = r7.this$0
                    boolean r1 = r9 instanceof com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor$start$1$2$emit$1
                    if (r1 == 0) goto L15
                    r1 = r9
                    com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor$start$1$2$emit$1 r1 = (com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor$start$1$2$emit$1) r1
                    int r2 = r1.label
                    r3 = -2147483648(0xffffffff80000000, float:-0.0)
                    r4 = r2 & r3
                    if (r4 == 0) goto L15
                    int r2 = r2 - r3
                    r1.label = r2
                    goto L1a
                L15:
                    com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor$start$1$2$emit$1 r1 = new com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor$start$1$2$emit$1
                    r1.<init>(r7, r9)
                L1a:
                    java.lang.Object r7 = r1.result
                    java.lang.Object r9 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r2 = r1.label
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L47
                    if (r2 == r4) goto L3f
                    if (r2 != r3) goto L38
                    java.lang.Object r8 = r1.L$1
                    com.android.systemui.education.shared.model.EducationUiType r8 = (com.android.systemui.education.shared.model.EducationUiType) r8
                    java.lang.Object r9 = r1.L$0
                    com.android.systemui.education.data.model.GestureEduModel r9 = (com.android.systemui.education.data.model.GestureEduModel) r9
                    kotlin.ResultKt.throwOnFailure(r7)
                    r7 = r8
                    r8 = r9
                    goto La4
                L38:
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
                    r7 = 0
                    return r7
                L3f:
                    java.lang.Object r8 = r1.L$0
                    com.android.systemui.education.data.model.GestureEduModel r8 = (com.android.systemui.education.data.model.GestureEduModel) r8
                    kotlin.ResultKt.throwOnFailure(r7)
                    goto L67
                L47:
                    kotlin.ResultKt.throwOnFailure(r7)
                    boolean r7 = com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor.access$isUsageSessionExpired(r0, r8)
                    if (r7 == 0) goto L6a
                    com.android.systemui.education.domain.interactor.ContextualEducationInteractor r7 = com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor.access$getContextualEducationInteractor$p(r0)
                    com.android.systemui.contextualeducation.GestureType r0 = r8.getGestureType()
                    java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
                    r1.L$0 = r8
                    r1.label = r4
                    java.lang.Object r7 = r7.startNewUsageSession(r0, r1)
                    if (r7 != r9) goto L67
                    goto La3
                L67:
                    kotlin.Unit r7 = kotlin.Unit.INSTANCE
                    return r7
                L6a:
                    boolean r7 = com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor.access$isEducationNeeded(r0, r8)
                    if (r7 == 0) goto Laf
                    int r7 = r8.getEducationShownCount()
                    if (r7 <= 0) goto L79
                    com.android.systemui.education.shared.model.EducationUiType r7 = com.android.systemui.education.shared.model.EducationUiType.Notification
                    goto L7b
                L79:
                    com.android.systemui.education.shared.model.EducationUiType r7 = com.android.systemui.education.shared.model.EducationUiType.Toast
                L7b:
                    kotlinx.coroutines.flow.MutableStateFlow r2 = com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor.access$get_educationTriggered$p(r0)
                    com.android.systemui.education.shared.model.EducationInfo r4 = new com.android.systemui.education.shared.model.EducationInfo
                    com.android.systemui.contextualeducation.GestureType r5 = r8.getGestureType()
                    int r6 = r8.getUserId()
                    r4.<init>(r5, r7, r6)
                    r2.setValue(r4)
                    com.android.systemui.education.domain.interactor.ContextualEducationInteractor r2 = com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor.access$getContextualEducationInteractor$p(r0)
                    com.android.systemui.contextualeducation.GestureType r4 = r8.getGestureType()
                    r1.L$0 = r8
                    r1.L$1 = r7
                    r1.label = r3
                    java.lang.Object r1 = r2.updateOnEduTriggered(r4, r1)
                    if (r1 != r9) goto La4
                La3:
                    return r9
                La4:
                    com.android.systemui.education.ContextualEducationMetricsLogger r9 = com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor.access$getMetricsLogger$p(r0)
                    com.android.systemui.contextualeducation.GestureType r8 = r8.getGestureType()
                    r9.logContextualEducationTriggered(r8, r7)
                Laf:
                    kotlin.Unit r7 = kotlin.Unit.INSTANCE
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor.C13271.AnonymousClass2.emit(com.android.systemui.education.data.model.GestureEduModel, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public C13271(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyboardTouchpadEduInteractor.this.new C13271(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C13271) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flowTransformLatest = FlowKt.transformLatest(KeyboardTouchpadEduInteractor.this.contextualEducationInteractor.getEduDeviceConnectionTimeFlow(), new KeyboardTouchpadEduInteractor$start$1$invokeSuspend$$inlined$flatMapLatest$1(KeyboardTouchpadEduInteractor.this, null));
                KeyboardTouchpadEduInteractor keyboardTouchpadEduInteractor = KeyboardTouchpadEduInteractor.this;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.this$0 = keyboardTouchpadEduInteractor;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flowTransformLatest.collect(anonymousClass2, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor$start$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor$start$2$1, reason: invalid class name */
        public final class AnonymousClass1 implements FlowCollector {
            public /* synthetic */ KeyboardTouchpadEduInteractor this$0;

            /* JADX WARN: Code restructure failed: missing block: B:24:0x0073, code lost:
            
                if (r5.updateTouchpadFirstConnectionTime(r1) == r7) goto L25;
             */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
            @Override // kotlinx.coroutines.flow.FlowCollector
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(com.android.systemui.inputdevice.data.model.UserDeviceConnectionStatus r6, kotlin.coroutines.Continuation r7) {
                /*
                    r5 = this;
                    com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor r0 = r5.this$0
                    boolean r1 = r7 instanceof com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor$start$2$1$emit$1
                    if (r1 == 0) goto L15
                    r1 = r7
                    com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor$start$2$1$emit$1 r1 = (com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor$start$2$1$emit$1) r1
                    int r2 = r1.label
                    r3 = -2147483648(0xffffffff80000000, float:-0.0)
                    r4 = r2 & r3
                    if (r4 == 0) goto L15
                    int r2 = r2 - r3
                    r1.label = r2
                    goto L1a
                L15:
                    com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor$start$2$1$emit$1 r1 = new com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor$start$2$1$emit$1
                    r1.<init>(r5, r7)
                L1a:
                    java.lang.Object r5 = r1.result
                    java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r2 = r1.label
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L41
                    if (r2 == r4) goto L39
                    if (r2 != r3) goto L32
                    java.lang.Object r6 = r1.L$0
                    com.android.systemui.inputdevice.data.model.UserDeviceConnectionStatus r6 = (com.android.systemui.inputdevice.data.model.UserDeviceConnectionStatus) r6
                    kotlin.ResultKt.throwOnFailure(r5)
                    goto L76
                L32:
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
                    r5 = 0
                    return r5
                L39:
                    java.lang.Object r6 = r1.L$0
                    com.android.systemui.inputdevice.data.model.UserDeviceConnectionStatus r6 = (com.android.systemui.inputdevice.data.model.UserDeviceConnectionStatus) r6
                    kotlin.ResultKt.throwOnFailure(r5)
                    goto L5b
                L41:
                    kotlin.ResultKt.throwOnFailure(r5)
                    boolean r5 = r6.isConnected
                    if (r5 == 0) goto L79
                    com.android.systemui.education.domain.interactor.ContextualEducationInteractor r5 = com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor.access$getContextualEducationInteractor$p(r0)
                    java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
                    r1.L$0 = r2
                    r1.label = r4
                    java.lang.Object r5 = r5.getEduDeviceConnectionTime(r1)
                    if (r5 != r7) goto L5b
                    goto L75
                L5b:
                    com.android.systemui.education.data.model.EduDeviceConnectionTime r5 = (com.android.systemui.education.data.model.EduDeviceConnectionTime) r5
                    java.time.Instant r5 = r5.getTouchpadFirstConnectionTime()
                    if (r5 != 0) goto L79
                    com.android.systemui.education.domain.interactor.ContextualEducationInteractor r5 = com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor.access$getContextualEducationInteractor$p(r0)
                    java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
                    r1.L$0 = r6
                    r1.label = r3
                    java.lang.Object r5 = r5.updateTouchpadFirstConnectionTime(r1)
                    if (r5 != r7) goto L76
                L75:
                    return r7
                L76:
                    kotlin.Unit r5 = kotlin.Unit.INSTANCE
                    return r5
                L79:
                    kotlin.Unit r5 = kotlin.Unit.INSTANCE
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor.AnonymousClass2.AnonymousClass1.emit(com.android.systemui.inputdevice.data.model.UserDeviceConnectionStatus, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyboardTouchpadEduInteractor.this.new AnonymousClass2(continuation);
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
                Flow flowIsAnyTouchpadConnectedForUser = KeyboardTouchpadEduInteractor.this.userInputDeviceRepository.isAnyTouchpadConnectedForUser();
                KeyboardTouchpadEduInteractor keyboardTouchpadEduInteractor = KeyboardTouchpadEduInteractor.this;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                anonymousClass1.this$0 = keyboardTouchpadEduInteractor;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flowIsAnyTouchpadConnectedForUser.collect(anonymousClass1, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor$start$3, reason: invalid class name */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor$start$3$1, reason: invalid class name */
        public final class AnonymousClass1 implements FlowCollector {
            public /* synthetic */ KeyboardTouchpadEduInteractor this$0;

            /* JADX WARN: Code restructure failed: missing block: B:24:0x0073, code lost:
            
                if (r5.updateKeyboardFirstConnectionTime(r1) == r7) goto L25;
             */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
            @Override // kotlinx.coroutines.flow.FlowCollector
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(com.android.systemui.inputdevice.data.model.UserDeviceConnectionStatus r6, kotlin.coroutines.Continuation r7) {
                /*
                    r5 = this;
                    com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor r0 = r5.this$0
                    boolean r1 = r7 instanceof com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor$start$3$1$emit$1
                    if (r1 == 0) goto L15
                    r1 = r7
                    com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor$start$3$1$emit$1 r1 = (com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor$start$3$1$emit$1) r1
                    int r2 = r1.label
                    r3 = -2147483648(0xffffffff80000000, float:-0.0)
                    r4 = r2 & r3
                    if (r4 == 0) goto L15
                    int r2 = r2 - r3
                    r1.label = r2
                    goto L1a
                L15:
                    com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor$start$3$1$emit$1 r1 = new com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor$start$3$1$emit$1
                    r1.<init>(r5, r7)
                L1a:
                    java.lang.Object r5 = r1.result
                    java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r2 = r1.label
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L41
                    if (r2 == r4) goto L39
                    if (r2 != r3) goto L32
                    java.lang.Object r6 = r1.L$0
                    com.android.systemui.inputdevice.data.model.UserDeviceConnectionStatus r6 = (com.android.systemui.inputdevice.data.model.UserDeviceConnectionStatus) r6
                    kotlin.ResultKt.throwOnFailure(r5)
                    goto L76
                L32:
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
                    r5 = 0
                    return r5
                L39:
                    java.lang.Object r6 = r1.L$0
                    com.android.systemui.inputdevice.data.model.UserDeviceConnectionStatus r6 = (com.android.systemui.inputdevice.data.model.UserDeviceConnectionStatus) r6
                    kotlin.ResultKt.throwOnFailure(r5)
                    goto L5b
                L41:
                    kotlin.ResultKt.throwOnFailure(r5)
                    boolean r5 = r6.isConnected
                    if (r5 == 0) goto L79
                    com.android.systemui.education.domain.interactor.ContextualEducationInteractor r5 = com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor.access$getContextualEducationInteractor$p(r0)
                    java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
                    r1.L$0 = r2
                    r1.label = r4
                    java.lang.Object r5 = r5.getEduDeviceConnectionTime(r1)
                    if (r5 != r7) goto L5b
                    goto L75
                L5b:
                    com.android.systemui.education.data.model.EduDeviceConnectionTime r5 = (com.android.systemui.education.data.model.EduDeviceConnectionTime) r5
                    java.time.Instant r5 = r5.getKeyboardFirstConnectionTime()
                    if (r5 != 0) goto L79
                    com.android.systemui.education.domain.interactor.ContextualEducationInteractor r5 = com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor.access$getContextualEducationInteractor$p(r0)
                    java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
                    r1.L$0 = r6
                    r1.label = r3
                    java.lang.Object r5 = r5.updateKeyboardFirstConnectionTime(r1)
                    if (r5 != r7) goto L76
                L75:
                    return r7
                L76:
                    kotlin.Unit r5 = kotlin.Unit.INSTANCE
                    return r5
                L79:
                    kotlin.Unit r5 = kotlin.Unit.INSTANCE
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor.AnonymousClass3.AnonymousClass1.emit(com.android.systemui.inputdevice.data.model.UserDeviceConnectionStatus, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public AnonymousClass3(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyboardTouchpadEduInteractor.this.new AnonymousClass3(continuation);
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
                Flow flowIsAnyKeyboardConnectedForUser = KeyboardTouchpadEduInteractor.this.userInputDeviceRepository.isAnyKeyboardConnectedForUser();
                KeyboardTouchpadEduInteractor keyboardTouchpadEduInteractor = KeyboardTouchpadEduInteractor.this;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                anonymousClass1.this$0 = keyboardTouchpadEduInteractor;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flowIsAnyKeyboardConnectedForUser.collect(anonymousClass1, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor$start$4, reason: invalid class name */
    final class AnonymousClass4 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor$start$4$1, reason: invalid class name */
        public final class AnonymousClass1 implements FlowCollector {
            public final /* synthetic */ int $r8$classId;
            public /* synthetic */ KeyboardTouchpadEduInteractor this$0;

            public /* synthetic */ AnonymousClass1(int i) {
                this.$r8$classId = i;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                switch (this.$r8$classId) {
                    case 0:
                        Object objUpdateShortcutTriggerTime = this.this$0.contextualEducationInteractor.updateShortcutTriggerTime((GestureType) obj, continuation);
                        if (objUpdateShortcutTriggerTime != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            break;
                        }
                        break;
                    default:
                        StatsUpdateRequest statsUpdateRequest = (StatsUpdateRequest) obj;
                        boolean z = statsUpdateRequest.isTrackpadGesture;
                        KeyboardTouchpadEduInteractor keyboardTouchpadEduInteractor = this.this$0;
                        if (!z) {
                            Object objAccess$incrementSignalCount = KeyboardTouchpadEduInteractor.access$incrementSignalCount(keyboardTouchpadEduInteractor, statsUpdateRequest.getGestureType(), continuation);
                            if (objAccess$incrementSignalCount != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                break;
                            }
                        } else {
                            Object objUpdateShortcutTriggerTime2 = keyboardTouchpadEduInteractor.contextualEducationInteractor.updateShortcutTriggerTime(statsUpdateRequest.getGestureType(), continuation);
                            if (objUpdateShortcutTriggerTime2 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                break;
                            }
                        }
                        break;
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass4(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyboardTouchpadEduInteractor.this.new AnonymousClass4(continuation);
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
                Flow keyboardShortcutTriggered = KeyboardTouchpadEduInteractor.this.contextualEducationInteractor.getKeyboardShortcutTriggered();
                KeyboardTouchpadEduInteractor keyboardTouchpadEduInteractor = KeyboardTouchpadEduInteractor.this;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
                anonymousClass1.this$0 = keyboardTouchpadEduInteractor;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (keyboardShortcutTriggered.collect(anonymousClass1, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor$start$5, reason: invalid class name */
    final class AnonymousClass5 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass5(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyboardTouchpadEduInteractor.this.new AnonymousClass5(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass5) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            int i2 = 1;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flow = KeyboardTouchpadEduInteractor.this.statsUpdateRequests;
                KeyboardTouchpadEduInteractor keyboardTouchpadEduInteractor = KeyboardTouchpadEduInteractor.this;
                AnonymousClass4.AnonymousClass1 anonymousClass1 = new AnonymousClass4.AnonymousClass1(i2);
                anonymousClass1.this$0 = keyboardTouchpadEduInteractor;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flow.collect(anonymousClass1, this) == coroutine_suspended) {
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

    static {
        Companion companion = new Companion();
        Companion = companion;
        Duration.Companion companion2 = Duration.Companion;
        DurationUnit durationUnit = DurationUnit.DAYS;
        usageSessionDuration = Companion.m5757access$getDurationForConfighgUFU34(companion, "persist.contextual_edu.usage_session_sec", DurationKt.toDuration(3, durationUnit));
        minIntervalBetweenEdu = Companion.m5757access$getDurationForConfighgUFU34(companion, "persist.contextual_edu.edu_interval_sec", DurationKt.toDuration(7, durationUnit));
        initialDelayDuration = Companion.m5757access$getDurationForConfighgUFU34(companion, "persist.contextual_edu.initial_delay_sec", DurationKt.toDuration(7, durationUnit));
    }

    public KeyboardTouchpadEduInteractor(CoroutineScope coroutineScope, ContextualEducationInteractor contextualEducationInteractor, UserInputDeviceRepository userInputDeviceRepository, TutorialSchedulerRepository tutorialSchedulerRepository, LauncherProxyService launcherProxyService, ContextualEducationMetricsLogger contextualEducationMetricsLogger, Clock clock) {
        this.backgroundScope = coroutineScope;
        this.contextualEducationInteractor = contextualEducationInteractor;
        this.userInputDeviceRepository = userInputDeviceRepository;
        this.tutorialRepository = tutorialSchedulerRepository;
        this.launcherProxyService = launcherProxyService;
        this.metricsLogger = contextualEducationMetricsLogger;
        this.clock = clock;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this._educationTriggered = MutableStateFlow;
        this.educationTriggered = FlowKt.asStateFlow(MutableStateFlow);
        this.statsUpdateRequests = FlowConflatedKt.conflatedCallbackFlow(new KeyboardTouchpadEduInteractor$statsUpdateRequests$1(this, null));
        this.gestureModelMap = FlowKt.combine(contextualEducationInteractor.getBackGestureModelFlow(), contextualEducationInteractor.getHomeGestureModelFlow(), contextualEducationInteractor.getOverviewGestureModelFlow(), contextualEducationInteractor.getAllAppsGestureModelFlow(), new KeyboardTouchpadEduInteractor$gestureModelMap$1(5, null));
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00db, code lost:
    
        if (r8.incrementSignalCount(r2, r0) == r1) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$incrementSignalCount(com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor r8, com.android.systemui.contextualeducation.GestureType r9, kotlin.coroutines.Continuation r10) {
        /*
            Method dump skipped, instructions count: 228
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor.access$incrementSignalCount(com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor, com.android.systemui.contextualeducation.GestureType, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final boolean access$isEducationNeeded(KeyboardTouchpadEduInteractor keyboardTouchpadEduInteractor, GestureEduModel gestureEduModel) {
        Instant lastEducationTime;
        Instant instantPlusSeconds;
        keyboardTouchpadEduInteractor.getClass();
        return (gestureEduModel.getEducationShownCount() < 2) && (gestureEduModel.getLastShortcutTriggeredTime() == null) && (gestureEduModel.getSignalCount() >= 2) && ((gestureEduModel.getEducationShownCount() != 1 || (lastEducationTime = gestureEduModel.getLastEducationTime()) == null || (instantPlusSeconds = lastEducationTime.plusSeconds(Duration.m11104toLongimpl(minIntervalBetweenEdu, DurationUnit.SECONDS))) == null) ? true : instantPlusSeconds.isBefore(keyboardTouchpadEduInteractor.clock.instant()));
    }

    public static final boolean access$isUsageSessionExpired(KeyboardTouchpadEduInteractor keyboardTouchpadEduInteractor, GestureEduModel gestureEduModel) {
        Instant instantPlusSeconds;
        keyboardTouchpadEduInteractor.getClass();
        Instant usageSessionStartTime = gestureEduModel.getUsageSessionStartTime();
        if (usageSessionStartTime == null || (instantPlusSeconds = usageSessionStartTime.plusSeconds(Duration.m11104toLongimpl(usageSessionDuration, DurationUnit.SECONDS))) == null) {
            return false;
        }
        return instantPlusSeconds.isBefore(keyboardTouchpadEduInteractor.clock.instant());
    }

    public final StateFlow getEducationTriggered() {
        return this.educationTriggered;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0061, code lost:
    
        if (r7 == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object hasInitialDelayElapsed(com.android.systemui.inputdevice.tutorial.data.repository.DeviceType r6, kotlin.coroutines.jvm.internal.ContinuationImpl r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r7
            com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor$hasInitialDelayElapsed$1 r0 = (com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor$hasInitialDelayElapsed$1 r0 = new com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor$hasInitialDelayElapsed$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3f
            if (r2 == r4) goto L37
            if (r2 != r3) goto L30
            java.lang.Object r6 = r0.L$0
            com.android.systemui.inputdevice.tutorial.data.repository.DeviceType r6 = (com.android.systemui.inputdevice.tutorial.data.repository.DeviceType) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L64
        L30:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            r5 = 0
            return r5
        L37:
            java.lang.Object r6 = r0.L$0
            com.android.systemui.inputdevice.tutorial.data.repository.DeviceType r6 = (com.android.systemui.inputdevice.tutorial.data.repository.DeviceType) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L4f
        L3f:
            kotlin.ResultKt.throwOnFailure(r7)
            com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository r7 = r5.tutorialRepository
            r0.L$0 = r6
            r0.label = r4
            java.lang.Object r7 = r7.getScheduledTutorialLaunchTime(r6, r0)
            if (r7 != r1) goto L4f
            goto L63
        L4f:
            java.time.Instant r7 = (java.time.Instant) r7
            if (r7 != 0) goto L6e
            com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository r7 = r5.tutorialRepository
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$0 = r2
            r0.label = r3
            java.lang.Object r7 = r7.getNotifiedTime(r6, r0)
            if (r7 != r1) goto L64
        L63:
            return r1
        L64:
            java.time.Instant r7 = (java.time.Instant) r7
            if (r7 != 0) goto L6e
            r5 = 0
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r5)
            return r5
        L6e:
            java.time.Clock r5 = r5.clock
            java.time.Instant r5 = r5.instant()
            long r0 = com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor.initialDelayDuration
            kotlin.time.DurationUnit r6 = kotlin.time.DurationUnit.SECONDS
            long r0 = kotlin.time.Duration.m11104toLongimpl(r0, r6)
            java.time.Instant r6 = r7.plusSeconds(r0)
            boolean r5 = r5.isAfter(r6)
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor.hasInitialDelayElapsed(com.android.systemui.inputdevice.tutorial.data.repository.DeviceType, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object isMinIntervalForToastEduElapsed(com.android.systemui.contextualeducation.GestureType r11, kotlin.coroutines.jvm.internal.ContinuationImpl r12) {
        /*
            Method dump skipped, instructions count: 249
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor.isMinIntervalForToastEduElapsed(com.android.systemui.contextualeducation.GestureType, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x005c, code lost:
    
        if (r8 == r1) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x007a, code lost:
    
        if (r8 == r1) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object isTargetDeviceConnected(com.android.systemui.inputdevice.tutorial.data.repository.DeviceType r7, kotlin.coroutines.jvm.internal.ContinuationImpl r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor.C13261
            if (r0 == 0) goto L13
            r0 = r8
            com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor$isTargetDeviceConnected$1 r0 = (com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor.C13261) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor$isTargetDeviceConnected$1 r0 = new com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor$isTargetDeviceConnected$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3f
            if (r2 == r5) goto L37
            if (r2 != r4) goto L31
            java.lang.Object r6 = r0.L$0
            com.android.systemui.inputdevice.tutorial.data.repository.DeviceType r6 = (com.android.systemui.inputdevice.tutorial.data.repository.DeviceType) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto L5f
        L31:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            return r3
        L37:
            java.lang.Object r6 = r0.L$0
            com.android.systemui.inputdevice.tutorial.data.repository.DeviceType r6 = (com.android.systemui.inputdevice.tutorial.data.repository.DeviceType) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto L7d
        L3f:
            kotlin.ResultKt.throwOnFailure(r8)
            int r8 = r7.ordinal()
            if (r8 == 0) goto L68
            if (r8 != r5) goto L64
            com.android.systemui.inputdevice.data.repository.UserInputDeviceRepository r6 = r6.userInputDeviceRepository
            kotlinx.coroutines.flow.Flow r6 = r6.isAnyTouchpadConnectedForUser()
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$0 = r7
            r0.label = r4
            java.lang.Object r8 = kotlinx.coroutines.flow.FlowKt.first(r6, r0)
            if (r8 != r1) goto L5f
            goto L7c
        L5f:
            com.android.systemui.inputdevice.data.model.UserDeviceConnectionStatus r8 = (com.android.systemui.inputdevice.data.model.UserDeviceConnectionStatus) r8
            boolean r6 = r8.isConnected
            goto L81
        L64:
            kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m()
            return r3
        L68:
            com.android.systemui.inputdevice.data.repository.UserInputDeviceRepository r6 = r6.userInputDeviceRepository
            kotlinx.coroutines.flow.Flow r6 = r6.isAnyKeyboardConnectedForUser()
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$0 = r7
            r0.label = r5
            java.lang.Object r8 = kotlinx.coroutines.flow.FlowKt.first(r6, r0)
            if (r8 != r1) goto L7d
        L7c:
            return r1
        L7d:
            com.android.systemui.inputdevice.data.model.UserDeviceConnectionStatus r8 = (com.android.systemui.inputdevice.data.model.UserDeviceConnectionStatus) r8
            boolean r6 = r8.isConnected
        L81:
            java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor.isTargetDeviceConnected(com.android.systemui.inputdevice.tutorial.data.repository.DeviceType, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        CoroutineTracingKt.launchTraced$default(this.backgroundScope, null, null, null, new C13271(null), 7);
        CoroutineTracingKt.launchTraced$default(this.backgroundScope, null, null, null, new AnonymousClass2(null), 7);
        CoroutineTracingKt.launchTraced$default(this.backgroundScope, null, null, null, new AnonymousClass3(null), 7);
        CoroutineTracingKt.launchTraced$default(this.backgroundScope, null, null, null, new AnonymousClass4(null), 7);
        CoroutineTracingKt.launchTraced$default(this.backgroundScope, null, null, null, new AnonymousClass5(null), 7);
    }
}
