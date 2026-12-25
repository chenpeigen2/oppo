package com.oplus.systemui.notification.mediapanel.aon;

import android.content.Context;
import android.database.ContentObserver;
import android.os.Handler;
import android.provider.Settings;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import androidx.core.util.Consumer;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.statusbar.policy.BatteryController;
import com.android.systemui.statusbar.policy.BatteryControllerImpl;
import com.oplus.systemui.aon.AonFaceGazeController;
import com.oplus.systemui.aon.AonSmartAodV2Controller;
import com.oplus.systemui.aon.BaseAonController;
import com.oplus.systemui.aon.IAonController;
import com.oplus.systemui.notification.mediapanel.util.AodMediaStatisticUtil;
import com.oplus.systemui.notification.mediapanel.util.AonStateUtils;
import com.oplus.systemui.qs.observer.SuperPowerSaveSettingsObserver;
import com.oplusos.systemui.aod.mediapanel.AodMediaController;
import com.oplusos.systemui.common.feature.NotificationFeatureOption;
import com.oplusos.systemui.common.observer.IObserverListener;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import java.lang.invoke.VarHandle;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.BiConsumer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AodMediaAonNewController implements BatteryController.BatteryStateChangeCallback, IObserverListener, IAodMediaAonController {
    public static final Companion Companion = new Companion();
    private static final String KEY_AON_ENABLE_STATE = "Setting_AodSceneMusicUseAoN";
    private static final String TAG = "AodMediaAonNewController";
    private AodMediaController aodMediaController;
    private final Lazy aonDispatcher$delegate;
    public boolean aonEnable;
    private final AodMediaAonNewController$aonEnableStateObserver$1 aonEnableStateObserver;
    private final AonGazeDetector aonFaceAndGazeDetector;
    private final AonGazeDetector aonGazeDetector;
    private final Context context;
    private final Lazy expandedPollingDuration$delegate;
    private final ConcurrentHashMap<GazeType, Job> gazeJobs;
    private final Handler mainHandler;
    private final CoroutineScope scope;
    private final AtomicBoolean curIsLowBatteryLevel = new AtomicBoolean(false);
    private final AtomicBoolean curIsPowerSave = new AtomicBoolean(false);
    private final AtomicBoolean curIsSuperPowerSave = new AtomicBoolean(false);
    private final AtomicBoolean curIsAodMediaInShow = new AtomicBoolean(true);
    private final AtomicInteger curModeAndState = new AtomicInteger(0);
    private final AtomicLong faceGazeTotalDuration = new AtomicLong(0);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AonGazeDetector {
        private final BaseAonController aonFaceGazeController;
        private final AtomicReference<IAonController.EventCallback> currentAonGazeCallback = new AtomicReference<>();
        private final Flow gazeStateFlow;
        private final String name;

        public AonGazeDetector(AodMediaAonNewController aodMediaAonNewController, String str, BaseAonController baseAonController) {
            this.name = str;
            this.aonFaceGazeController = baseAonController;
            this.gazeStateFlow = FlowKt.callbackFlow(new AodMediaAonNewController$AonGazeDetector$gazeStateFlow$1(this, aodMediaAonNewController, null));
        }

        public final Flow getGazeStateFlow() {
            return this.gazeStateFlow;
        }

        public final void stopAon(String str) {
            IAonController.EventCallback andSet = this.currentAonGazeCallback.getAndSet(null);
            if (andSet != null) {
                OplusNotificationLogger.logAodMediaPanel(AodMediaAonNewController.TAG, this.name + ", stopAon, reason=" + str + "  " + andSet.hashCode());
                this.aonFaceGazeController.stopAon(andSet, "stopAon");
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class GazeState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ GazeState[] $VALUES;
        public static final GazeState Gazing;
        public static final GazeState HaveNoGaze;

        static {
            GazeState gazeState = new GazeState("HaveNoGaze", 0);
            HaveNoGaze = gazeState;
            GazeState gazeState2 = new GazeState("Gazing", 1);
            Gazing = gazeState2;
            GazeState[] gazeStateArr = {gazeState, gazeState2};
            $VALUES = gazeStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(gazeStateArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static GazeState valueOf(String str) {
            return (GazeState) Enum.valueOf(GazeState.class, str);
        }

        public static GazeState[] values() {
            return (GazeState[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class GazeType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ GazeType[] $VALUES;
        public static final GazeType DelayReDetectForCapsule;
        public static final GazeType DelayReDetectForExpand;
        public static final GazeType DetectGaze;

        static {
            GazeType gazeType = new GazeType("DetectGaze", 0);
            DetectGaze = gazeType;
            GazeType gazeType2 = new GazeType("DelayReDetectForCapsule", 1);
            DelayReDetectForCapsule = gazeType2;
            GazeType gazeType3 = new GazeType("DelayReDetectForExpand", 2);
            DelayReDetectForExpand = gazeType3;
            GazeType[] gazeTypeArr = {gazeType, gazeType2, gazeType3};
            $VALUES = gazeTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(gazeTypeArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static GazeType valueOf(String str) {
            return (GazeType) Enum.valueOf(GazeType.class, str);
        }

        public static GazeType[] values() {
            return (GazeType[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.mediapanel.aon.AodMediaAonNewController$detectGaze$1, reason: invalid class name */
    public final class AnonymousClass1 implements BiConsumer {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        @Override // java.util.function.BiConsumer
        public final void accept(Object obj, Object obj2) {
            Job.Key key = Job.Key;
            ((Job) obj2).cancel(null);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.mediapanel.aon.AodMediaAonNewController$detectGaze$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Consumer $consumer;
        final /* synthetic */ String $reason;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ AodMediaAonNewController this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.notification.mediapanel.aon.AodMediaAonNewController$detectGaze$2$1, reason: invalid class name */
        public final class AnonymousClass1 implements FlowCollector {
            public /* synthetic */ CoroutineScope $$this$launch;
            public /* synthetic */ Consumer $consumer;
            public /* synthetic */ AtomicBoolean $firstGazeEvent;
            public /* synthetic */ AtomicBoolean $isGaze;
            public /* synthetic */ String $reason;
            public /* synthetic */ AodMediaAonNewController this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.notification.mediapanel.aon.AodMediaAonNewController$detectGaze$2$1$1, reason: invalid class name and collision with other inner class name */
            final class C07741 extends SuspendLambda implements Function2 {
                final /* synthetic */ String $reason;
                int label;
                final /* synthetic */ AodMediaAonNewController this$0;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.oplus.systemui.notification.mediapanel.aon.AodMediaAonNewController$detectGaze$2$1$1$1, reason: invalid class name and collision with other inner class name */
                final class C07751 extends SuspendLambda implements Function2 {
                    final /* synthetic */ String $reason;
                    int label;
                    final /* synthetic */ AodMediaAonNewController this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C07751(AodMediaAonNewController aodMediaAonNewController, String str, Continuation continuation) {
                        super(2, continuation);
                        this.this$0 = aodMediaAonNewController;
                        this.$reason = str;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new C07751(this.this$0, this.$reason, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((C07751) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label != 0) {
                            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                        this.this$0.stopAon$1("detectGaze-gazeTimeout-" + this.$reason, false);
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C07741(AodMediaAonNewController aodMediaAonNewController, String str, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = aodMediaAonNewController;
                    this.$reason = str;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C07741(this.this$0, this.$reason, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C07741) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                /* JADX WARN: Code restructure failed: missing block: B:14:0x0041, code lost:
                
                    if (kotlinx.coroutines.BuildersKt.withContext(r7, r1, r6) == r0) goto L15;
                 */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                    /*
                        r6 = this;
                        java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r1 = r6.label
                        r2 = 2
                        r3 = 1
                        if (r1 == 0) goto L1d
                        if (r1 == r3) goto L19
                        if (r1 != r2) goto L12
                        kotlin.ResultKt.throwOnFailure(r7)
                        goto L44
                    L12:
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
                        r6 = 0
                        return r6
                    L19:
                        kotlin.ResultKt.throwOnFailure(r7)
                        goto L2b
                    L1d:
                        kotlin.ResultKt.throwOnFailure(r7)
                        r6.label = r3
                        r3 = 1000(0x3e8, double:4.94E-321)
                        java.lang.Object r7 = kotlinx.coroutines.DelayKt.delay(r3, r6)
                        if (r7 != r0) goto L2b
                        goto L43
                    L2b:
                        com.oplus.systemui.notification.mediapanel.aon.AodMediaAonNewController r7 = r6.this$0
                        kotlinx.coroutines.ExecutorCoroutineDispatcher r7 = com.oplus.systemui.notification.mediapanel.aon.AodMediaAonNewController.access$getAonDispatcher(r7)
                        com.oplus.systemui.notification.mediapanel.aon.AodMediaAonNewController$detectGaze$2$1$1$1 r1 = new com.oplus.systemui.notification.mediapanel.aon.AodMediaAonNewController$detectGaze$2$1$1$1
                        com.oplus.systemui.notification.mediapanel.aon.AodMediaAonNewController r3 = r6.this$0
                        java.lang.String r4 = r6.$reason
                        r5 = 0
                        r1.<init>(r3, r4, r5)
                        r6.label = r2
                        java.lang.Object r6 = kotlinx.coroutines.BuildersKt.withContext(r7, r1, r6)
                        if (r6 != r0) goto L44
                    L43:
                        return r0
                    L44:
                        kotlin.Unit r6 = kotlin.Unit.INSTANCE
                        return r6
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.mediapanel.aon.AodMediaAonNewController.AnonymousClass2.AnonymousClass1.C07741.invokeSuspend(java.lang.Object):java.lang.Object");
                }
            }

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.notification.mediapanel.aon.AodMediaAonNewController$detectGaze$2$1$2, reason: invalid class name and collision with other inner class name */
            final class C07762 extends SuspendLambda implements Function2 {
                final /* synthetic */ Consumer $consumer;
                final /* synthetic */ GazeState $gazeState;
                int label;
                final /* synthetic */ AodMediaAonNewController this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C07762(AodMediaAonNewController aodMediaAonNewController, Consumer consumer, GazeState gazeState, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = aodMediaAonNewController;
                    this.$consumer = consumer;
                    this.$gazeState = gazeState;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C07762(this.this$0, this.$consumer, this.$gazeState, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C07762) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    AodMediaController aodMediaController = this.this$0.aodMediaController;
                    if (aodMediaController != null) {
                        aodMediaController.updateAodMediaMode(2, "detectGaze-HumanGaze");
                        aodMediaController.requestWakeLockInMode();
                    }
                    this.$consumer.accept(this.$gazeState);
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                GazeState gazeState = (GazeState) obj;
                AodMediaAonNewController aodMediaAonNewController = this.this$0;
                if (this.$firstGazeEvent.compareAndSet(true, false)) {
                    BuildersKt.async$default(this.$$this$launch, null, 3, new C07741(aodMediaAonNewController, this.$reason, null));
                }
                this.$isGaze.set(gazeState == GazeState.Gazing);
                Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new C07762(aodMediaAonNewController, this.$consumer, gazeState, null), continuation);
                return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.notification.mediapanel.aon.AodMediaAonNewController$detectGaze$2$2, reason: invalid class name and collision with other inner class name */
        final class C07772 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ AodMediaAonNewController this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C07772(AodMediaAonNewController aodMediaAonNewController, Continuation continuation) {
                super(2, continuation);
                this.this$0 = aodMediaAonNewController;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C07772(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C07772) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                AodMediaController aodMediaController = this.this$0.aodMediaController;
                if (aodMediaController != null) {
                    aodMediaController.updateAodMediaMode(1, "detectGaze-NoGaze");
                }
                AodMediaAonNewController.delayDetectForCapsule$default(this.this$0);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, AodMediaAonNewController aodMediaAonNewController, Consumer consumer, Continuation continuation) {
            super(2, continuation);
            this.$reason = str;
            this.this$0 = aodMediaAonNewController;
            this.$consumer = consumer;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$reason, this.this$0, this.$consumer, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x00bc, code lost:
        
            if (kotlinx.coroutines.BuildersKt.withContext(r12, r6, r11) == r1) goto L20;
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
                kotlinx.coroutines.CoroutineScope r0 = (kotlinx.coroutines.CoroutineScope) r0
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r11.label
                r3 = 0
                r4 = 2
                r5 = 1
                if (r2 == 0) goto L32
                if (r2 == r5) goto L26
                if (r2 != r4) goto L20
                java.lang.Object r0 = r11.L$2
                java.util.concurrent.atomic.AtomicBoolean r0 = (java.util.concurrent.atomic.AtomicBoolean) r0
                java.lang.Object r11 = r11.L$1
                java.util.concurrent.atomic.AtomicBoolean r11 = (java.util.concurrent.atomic.AtomicBoolean) r11
                kotlin.ResultKt.throwOnFailure(r12)
                goto Lbf
            L20:
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r11)
                return r3
            L26:
                java.lang.Object r2 = r11.L$2
                java.util.concurrent.atomic.AtomicBoolean r2 = (java.util.concurrent.atomic.AtomicBoolean) r2
                java.lang.Object r5 = r11.L$1
                java.util.concurrent.atomic.AtomicBoolean r5 = (java.util.concurrent.atomic.AtomicBoolean) r5
                kotlin.ResultKt.throwOnFailure(r12)
                goto L8d
            L32:
                kotlin.ResultKt.throwOnFailure(r12)
                java.lang.String r12 = r11.$reason
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                java.lang.String r6 = "detectGaze, reason:"
                r2.<init>(r6)
                r2.append(r12)
                java.lang.String r12 = r2.toString()
                java.lang.String r2 = "AodMediaAonNewController"
                com.oplusos.systemui.notification.logger.OplusNotificationLogger.logAodMediaPanelNormal(r2, r12)
                java.util.concurrent.atomic.AtomicBoolean r12 = new java.util.concurrent.atomic.AtomicBoolean
                r2 = 0
                r12.<init>(r2)
                java.util.concurrent.atomic.AtomicBoolean r2 = new java.util.concurrent.atomic.AtomicBoolean
                r2.<init>(r5)
                com.oplus.systemui.notification.mediapanel.aon.AodMediaAonNewController r6 = r11.this$0
                com.oplus.systemui.notification.mediapanel.aon.AodMediaAonNewController$AonGazeDetector r6 = com.oplus.systemui.notification.mediapanel.aon.AodMediaAonNewController.access$getAonFaceAndGazeDetector$p(r6)
                kotlinx.coroutines.flow.Flow r6 = r6.getGazeStateFlow()
                com.oplus.systemui.notification.mediapanel.aon.AodMediaAonNewController$detectGaze$2$1 r7 = new com.oplus.systemui.notification.mediapanel.aon.AodMediaAonNewController$detectGaze$2$1
                com.oplus.systemui.notification.mediapanel.aon.AodMediaAonNewController r8 = r11.this$0
                java.lang.String r9 = r11.$reason
                androidx.core.util.Consumer r10 = r11.$consumer
                r7.<init>()
                r7.$firstGazeEvent = r2
                r7.$$this$launch = r0
                r7.$isGaze = r12
                r7.this$0 = r8
                r7.$reason = r9
                r7.$consumer = r10
                java.lang.invoke.VarHandle.storeStoreFence()
                r11.L$0 = r0
                r11.L$1 = r12
                java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
                r11.L$2 = r8
                r11.label = r5
                java.lang.Object r5 = r6.collect(r7, r11)
                if (r5 != r1) goto L8c
                goto Lbe
            L8c:
                r5 = r12
            L8d:
                boolean r12 = r5.get()
                if (r12 != 0) goto Lbf
                boolean r12 = kotlinx.coroutines.CoroutineScopeKt.isActive(r0)
                if (r12 == 0) goto Lbf
                kotlinx.coroutines.MainCoroutineDispatcher r12 = kotlinx.coroutines.Dispatchers.getMain()
                com.oplus.systemui.notification.mediapanel.aon.AodMediaAonNewController$detectGaze$2$2 r6 = new com.oplus.systemui.notification.mediapanel.aon.AodMediaAonNewController$detectGaze$2$2
                com.oplus.systemui.notification.mediapanel.aon.AodMediaAonNewController r7 = r11.this$0
                r6.<init>(r7, r3)
                java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r11.L$0 = r0
                java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
                r11.L$1 = r0
                java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
                r11.L$2 = r0
                r11.label = r4
                java.lang.Object r11 = kotlinx.coroutines.BuildersKt.withContext(r12, r6, r11)
                if (r11 != r1) goto Lbf
            Lbe:
                return r1
            Lbf:
                kotlin.Unit r11 = kotlin.Unit.INSTANCE
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.mediapanel.aon.AodMediaAonNewController.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v11, types: [android.database.ContentObserver, com.oplus.systemui.notification.mediapanel.aon.AodMediaAonNewController$aonEnableStateObserver$1] */
    public AodMediaAonNewController(Context context, final Handler handler, AonSmartAodV2Controller aonSmartAodV2Controller, AonFaceGazeController aonFaceGazeController, CoroutineScope coroutineScope) {
        this.context = context;
        this.mainHandler = handler;
        this.scope = coroutineScope;
        AodMediaAonNewController$$ExternalSyntheticLambda0 aodMediaAonNewController$$ExternalSyntheticLambda0 = new AodMediaAonNewController$$ExternalSyntheticLambda0();
        aodMediaAonNewController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.expandedPollingDuration$delegate = LazyKt__LazyJVMKt.lazy(aodMediaAonNewController$$ExternalSyntheticLambda0);
        this.aonDispatcher$delegate = LazyKt__LazyJVMKt.lazy(new AodMediaAonNewController$$ExternalSyntheticLambda1(0));
        ?? r8 = new ContentObserver(handler) { // from class: com.oplus.systemui.notification.mediapanel.aon.AodMediaAonNewController$aonEnableStateObserver$1
            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                super.onChange(z);
                if (this.this$0.initAonEnableState$1()) {
                    AodMediaAonNewController aodMediaAonNewController = this.this$0;
                    if (!aodMediaAonNewController.aonEnable) {
                        aodMediaAonNewController.applyModeOrState$1(0, false);
                    }
                }
                OplusNotificationLogger.logAodMediaPanel("AodMediaAonNewController", "aonEnableStateObserver, onChange : aonEnable=" + this.this$0.aonEnable);
            }
        };
        this.aonEnableStateObserver = r8;
        this.aonFaceAndGazeDetector = new AonGazeDetector(this, "smartAodV2Controller", aonSmartAodV2Controller);
        this.aonGazeDetector = new AonGazeDetector(this, "aonFaceGazeController", aonFaceGazeController);
        this.gazeJobs = new ConcurrentHashMap<>();
        NotificationFeatureOption.INSTANCE.getClass();
        if (NotificationFeatureOption.isSensorhubAonAodEnable()) {
            BatteryController batteryController = (BatteryController) DependencyEx.sDependency.getDependency(BatteryController.class);
            if (batteryController != null) {
                ((BatteryControllerImpl) batteryController).addCallback(this);
            }
            SuperPowerSaveSettingsObserver.Companion.getInstance().addListener(this);
            initAonEnableState$1();
            context.getContentResolver().registerContentObserver(Settings.Secure.getUriFor(KEY_AON_ENABLE_STATE), false, r8, 0);
            OplusNotificationLogger.logAodMediaPanel(TAG, "init, isSensorhubAonAodEnable=true, aonEnable=" + this.aonEnable);
        }
    }

    public static final void access$startCapsuleProgressAnim(AodMediaAonNewController aodMediaAonNewController) {
        AodMediaController aodMediaController = aodMediaAonNewController.aodMediaController;
        if (aodMediaController != null) {
            AodMediaAonNewController$startCapsuleProgressAnim$1 aodMediaAonNewController$startCapsuleProgressAnim$1 = new AodMediaAonNewController$startCapsuleProgressAnim$1();
            aodMediaAonNewController$startCapsuleProgressAnim$1.this$0 = aodMediaAonNewController;
            VarHandle.storeStoreFence();
            aodMediaController.startCapsuleProgressAnim(1000L, aodMediaAonNewController$startCapsuleProgressAnim$1, "AodMediaAonNewControllerstartCapsuleProgressAnim");
        }
    }

    public static void delayDetectForCapsule$default(AodMediaAonNewController aodMediaAonNewController) {
        aodMediaAonNewController.gazeJobs.forEach(AodMediaAonNewController$delayDetectForCapsule$1.INSTANCE);
        aodMediaAonNewController.gazeJobs.put(GazeType.DelayReDetectForCapsule, BuildersKt.launch$default(aodMediaAonNewController.scope, aodMediaAonNewController.getAonDispatcher(), null, new AodMediaAonNewController$delayDetectForCapsule$2(1000L, aodMediaAonNewController, null), 2));
    }

    public static void delayDetectForExpand$default(AodMediaAonNewController aodMediaAonNewController, String str) {
        long expandedPollingDuration = aodMediaAonNewController.getExpandedPollingDuration();
        aodMediaAonNewController.gazeJobs.forEach(AodMediaAonNewController$delayDetectForExpand$1.INSTANCE);
        aodMediaAonNewController.gazeJobs.put(GazeType.DelayReDetectForExpand, BuildersKt.launch$default(aodMediaAonNewController.scope, aodMediaAonNewController.getAonDispatcher(), null, new AodMediaAonNewController$delayDetectForExpand$2(expandedPollingDuration, str, aodMediaAonNewController, null), 2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ExecutorCoroutineDispatcher getAonDispatcher() {
        return (ExecutorCoroutineDispatcher) this.aonDispatcher$delegate.getValue();
    }

    private final long getExpandedPollingDuration() {
        return ((Number) this.expandedPollingDuration$delegate.getValue()).longValue();
    }

    public static boolean isCollapseState(AtomicInteger atomicInteger) {
        return (atomicInteger.get() & 3) == 1;
    }

    @Override // com.oplus.systemui.notification.mediapanel.aon.IAodMediaAonController
    public final void applyModeOrState(int i) {
        applyModeOrState$1(i, false);
    }

    public final void applyModeOrState$1(int i, boolean z) {
        AodMediaController aodMediaController;
        Job job;
        boolean z2 = false;
        if (i <= 0 || (aodMediaController = this.aodMediaController) == null || !aodMediaController.hasMediaPlayer()) {
            if (this.curModeAndState.get() != 0) {
                this.curModeAndState.set(0);
                onDumpModeAndState$1(i);
                this.gazeJobs.forEach(AodMediaAonNewController$onMediaClose$1.INSTANCE);
                stopAon$1("AodMediaPanel_close", true);
                return;
            }
            return;
        }
        int i2 = this.curModeAndState.get();
        int i3 = i & 12;
        if (i3 != 0) {
            i2 = (i2 & 3) | i3;
        }
        int i4 = i & 3;
        if (i4 != 0) {
            i2 = (i2 & 12) | i4;
        }
        if (i2 != this.curModeAndState.get() || z) {
            onDumpModeAndState$1(i);
            this.curModeAndState.set(i2);
            if (!isAonEnable()) {
                AodMediaController aodMediaController2 = this.aodMediaController;
                if (aodMediaController2 != null) {
                    aodMediaController2.cancelCapsuleProgressAnim("AodMediaAonNewControlleraon disable");
                }
                stopAon$1("AodMediaPanel_refresh", true);
                return;
            }
            AodMediaStatisticUtil.writeAodMediaAonInitTime(this.context);
            if ((this.curModeAndState.get() & 12) == 8 || ((job = this.gazeJobs.get(GazeType.DetectGaze)) != null && job.isActive())) {
                z2 = true;
            }
            if (isCollapseState(this.curModeAndState) && !z2) {
                detectGaze("applyNewModeOrStateInternal");
            } else if ((this.curModeAndState.get() & 3) == 3) {
                AodMediaController aodMediaController3 = this.aodMediaController;
                if (aodMediaController3 != null) {
                    aodMediaController3.cancelCapsuleProgressAnim("AodMediaAonNewControllerisAonEnable & isExpandedState");
                }
                delayDetectForExpand$default(this, "applyNewModeOrStateInternal-isExpandedState");
            }
        }
    }

    @Override // com.oplus.systemui.notification.mediapanel.aon.IAodMediaAonController
    public void bindAodMediaController(AodMediaController aodMediaController) {
        this.aodMediaController = aodMediaController;
    }

    public final void checkAonEnableState(String str) {
        if (isAonEnable()) {
            applyModeOrState$1(this.curModeAndState.get(), true);
        } else {
            stopAon$1(str, true);
        }
    }

    public final void detectGaze(String str) {
        AodMediaAonNewController$detectGaze$consumer$1 aodMediaAonNewController$detectGaze$consumer$1 = new AodMediaAonNewController$detectGaze$consumer$1();
        aodMediaAonNewController$detectGaze$consumer$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.gazeJobs.forEach(AnonymousClass1.INSTANCE);
        this.gazeJobs.put(GazeType.DetectGaze, BuildersKt.launch$default(this.scope, getAonDispatcher(), null, new AnonymousClass2(str, this, aodMediaAonNewController$detectGaze$consumer$1, null), 2));
    }

    public final boolean initAonEnableState$1() {
        boolean z = this.aonEnable;
        boolean z2 = Settings.Secure.getIntForUser(this.context.getContentResolver(), KEY_AON_ENABLE_STATE, 0, 0) == 1;
        this.aonEnable = z2;
        return z2 != z;
    }

    public final boolean isAonEnable() {
        if (!this.aonEnable) {
            return false;
        }
        NotificationFeatureOption.INSTANCE.getClass();
        return (!NotificationFeatureOption.isSensorhubAonAodEnable() || this.curIsLowBatteryLevel.get() || this.curIsPowerSave.get() || this.curIsSuperPowerSave.get() || !this.curIsAodMediaInShow.get()) ? false : true;
    }

    @Override // com.oplus.systemui.notification.mediapanel.aon.IAodMediaAonController
    public final void onAodMediaVisibilityChanged(boolean z) {
        if (z != this.curIsAodMediaInShow.get()) {
            this.curIsAodMediaInShow.set(z);
            checkAonEnableState("AodMediaPanel_aodMediaVisibilityChanged");
        }
    }

    @Override // com.android.systemui.statusbar.policy.BatteryController.BatteryStateChangeCallback
    public final void onBatteryLevelChanged(int i, boolean z, boolean z2) {
        boolean z3 = i <= 10;
        if (z3 != this.curIsLowBatteryLevel.get()) {
            this.curIsLowBatteryLevel.set(z3);
            checkAonEnableState("AodMediaPanel_batteryLow");
        }
    }

    @Override // com.oplusos.systemui.common.observer.IObserverListener
    public final void onChange(boolean z) {
        boolean z2 = SuperPowerSaveSettingsObserver.Companion.getInstance().isSuperPowerSaveState;
        if (z2 != this.curIsSuperPowerSave.get()) {
            this.curIsSuperPowerSave.set(z2);
            checkAonEnableState("AodMediaPanel_superPowerSave");
        }
    }

    public final void onDumpModeAndState$1(int i) {
        if (LogUtil.getNormalDebug()) {
            String modeString = AonStateUtils.getModeString(i);
            String stateString = AonStateUtils.getStateString(i);
            String modeString2 = AonStateUtils.getModeString(this.curModeAndState.get());
            String stateString2 = AonStateUtils.getStateString(this.curModeAndState.get());
            boolean z = this.aonEnable;
            NotificationFeatureOption.INSTANCE.getClass();
            boolean zIsSensorhubAonAodEnable = NotificationFeatureOption.isSensorhubAonAodEnable();
            boolean z2 = this.curIsLowBatteryLevel.get();
            boolean z3 = this.curIsPowerSave.get();
            boolean z4 = this.curIsSuperPowerSave.get();
            StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("applyModeOrState newMode: ", modeString, " newState: ", stateString, " oldMode: ");
            ConstraintWidget$$ExternalSyntheticOutline0.m(sbM, modeString2, " oldState: ", stateString2, " aonEnable: ");
            KeyguardLogger$$ExternalSyntheticOutline0.m(" isSensorhubAonAodEnable: ", " curIsLowBatteryLevel: ", sbM, z, zIsSensorhubAonAodEnable);
            KeyguardLogger$$ExternalSyntheticOutline0.m(" curIsPowerSave: ", " curIsSuperPowerSave: ", sbM, z2, z3);
            sbM.append(z4);
            OplusNotificationLogger.logAodMediaPanel(TAG, sbM.toString());
        }
    }

    @Override // com.android.systemui.statusbar.policy.BatteryController.BatteryStateChangeCallback
    public final void onPowerSaveChanged(boolean z) {
        if (z != this.curIsPowerSave.get()) {
            this.curIsPowerSave.set(z);
            checkAonEnableState("AodMediaPanel_powerSave");
        }
    }

    @Override // com.oplus.systemui.notification.mediapanel.aon.IAodMediaAonController
    public final void resetFaceGazeHEIfNeed() {
        if (isAonEnable() && (this.curModeAndState.get() & 12) == 8 && (this.curModeAndState.get() & 3) == 3) {
            delayDetectForExpand$default(this, "resetFaceGazeHEIfNeed");
        }
    }

    public final void stopAon$1(String str, boolean z) {
        this.aonFaceAndGazeDetector.stopAon(str);
        this.aonGazeDetector.stopAon(str);
        if (!z || this.faceGazeTotalDuration.get() <= 0) {
            return;
        }
        AodMediaStatisticUtil.writeAodMediaAonTotalTime(this.context, 0L, this.faceGazeTotalDuration.get());
        this.faceGazeTotalDuration.set(0L);
        OplusNotificationLogger.logAodMediaPanelNormal(TAG, "stopAon and collectData, ".concat(str));
    }
}
