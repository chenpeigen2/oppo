package com.android.systemui.communal.domain.interactor;

import android.app.DreamManager;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.common.usagestats.domain.UsageStatsInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.Logger;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.shared.system.TaskStackChangeListeners;
import com.android.systemui.util.kotlin.SuspendKt;
import com.android.systemui.util.time.SystemClock;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class WidgetTrampolineInteractor {
    private static final Companion Companion = new Companion();

    @Deprecated
    public static final String TAG = "WidgetTrampolineInteractor";
    private final ActivityStarter activityStarter;
    private final CoroutineScope bgScope;
    private final DreamManager dreamManager;
    private final KeyguardTransitionInteractor keyguardTransitionInteractor;
    private final Logger logger;
    private final SystemClock systemClock;
    private final TaskStackChangeListeners taskStackChangeListeners;
    private final UsageStatsInteractor usageStatsInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.domain.interactor.WidgetTrampolineInteractor$waitForActivityStartAndDismissKeyguard$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WidgetTrampolineInteractor.this.waitForActivityStartAndDismissKeyguard(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.domain.interactor.WidgetTrampolineInteractor$waitForActivityStartAndDismissKeyguard$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass2 implements ActivityStarter.OnDismissAction {
        public /* synthetic */ WidgetTrampolineInteractor this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.communal.domain.interactor.WidgetTrampolineInteractor$waitForActivityStartAndDismissKeyguard$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ WidgetTrampolineInteractor this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(WidgetTrampolineInteractor widgetTrampolineInteractor, Continuation continuation) {
                super(2, continuation);
                this.this$0 = widgetTrampolineInteractor;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.dreamManager.stopDream();
                return Unit.INSTANCE;
            }
        }

        @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
        public final boolean onDismiss() {
            WidgetTrampolineInteractor widgetTrampolineInteractor = this.this$0;
            CoroutineTracingKt.launchTraced$default(widgetTrampolineInteractor.bgScope, null, null, null, new AnonymousClass1(widgetTrampolineInteractor, null), 7);
            return false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.domain.interactor.WidgetTrampolineInteractor$waitForActivityStartWhileOnHub$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C12791 extends ContinuationImpl {
        long J$0;
        int label;
        /* synthetic */ Object result;

        public C12791(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WidgetTrampolineInteractor.this.waitForActivityStartWhileOnHub(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.domain.interactor.WidgetTrampolineInteractor$waitForActivityStartWhileOnHub$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C12802 extends SuspendLambda implements Function2 {
        final /* synthetic */ long $startTime;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.communal.domain.interactor.WidgetTrampolineInteractor$waitForActivityStartWhileOnHub$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function1 {
            int label;
            final /* synthetic */ WidgetTrampolineInteractor this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(WidgetTrampolineInteractor widgetTrampolineInteractor, Continuation continuation) {
                super(1, continuation);
                this.this$0 = widgetTrampolineInteractor;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Continuation continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ((AnonymousClass1) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    WidgetTrampolineInteractor widgetTrampolineInteractor = this.this$0;
                    this.label = 1;
                    if (WidgetTrampolineInteractor.access$waitForNewForegroundTask(widgetTrampolineInteractor, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Boxing.boxBoolean(true);
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.communal.domain.interactor.WidgetTrampolineInteractor$waitForActivityStartWhileOnHub$2$2, reason: invalid class name and collision with other inner class name */
        final class C01602 extends SuspendLambda implements Function1 {
            final /* synthetic */ long $startTime;
            int label;
            final /* synthetic */ WidgetTrampolineInteractor this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C01602(WidgetTrampolineInteractor widgetTrampolineInteractor, long j, Continuation continuation) {
                super(1, continuation);
                this.this$0 = widgetTrampolineInteractor;
                this.$startTime = j;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Continuation continuation) {
                return new C01602(this.this$0, this.$startTime, continuation);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ((C01602) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i != 0) {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                        return obj;
                    }
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                WidgetTrampolineInteractor widgetTrampolineInteractor = this.this$0;
                long j = this.$startTime;
                this.label = 1;
                Object objAccess$waitForActivityStartByPolling = WidgetTrampolineInteractor.access$waitForActivityStartByPolling(widgetTrampolineInteractor, j, this);
                return objAccess$waitForActivityStartByPolling == coroutine_suspended ? coroutine_suspended : objAccess$waitForActivityStartByPolling;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.communal.domain.interactor.WidgetTrampolineInteractor$waitForActivityStartWhileOnHub$2$3, reason: invalid class name */
        final class AnonymousClass3 extends SuspendLambda implements Function1 {
            int label;
            final /* synthetic */ WidgetTrampolineInteractor this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(WidgetTrampolineInteractor widgetTrampolineInteractor, Continuation continuation) {
                super(1, continuation);
                this.this$0 = widgetTrampolineInteractor;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Continuation continuation) {
                return new AnonymousClass3(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ((AnonymousClass3) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    WidgetTrampolineInteractor widgetTrampolineInteractor = this.this$0;
                    this.label = 1;
                    if (WidgetTrampolineInteractor.access$waitForTransitionAwayFromHub(widgetTrampolineInteractor, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Boxing.boxBoolean(false);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12802(long j, Continuation continuation) {
            super(2, continuation);
            this.$startTime = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return WidgetTrampolineInteractor.this.new C12802(this.$startTime, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C12802) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            Function1[] function1Arr = {new AnonymousClass1(WidgetTrampolineInteractor.this, null), new C01602(WidgetTrampolineInteractor.this, this.$startTime, null), new AnonymousClass3(WidgetTrampolineInteractor.this, null)};
            this.label = 1;
            Object objRace = SuspendKt.race(function1Arr, this);
            return objRace == coroutine_suspended ? coroutine_suspended : objRace;
        }
    }

    public WidgetTrampolineInteractor(ActivityStarter activityStarter, SystemClock systemClock, KeyguardTransitionInteractor keyguardTransitionInteractor, TaskStackChangeListeners taskStackChangeListeners, UsageStatsInteractor usageStatsInteractor, DreamManager dreamManager, CoroutineScope coroutineScope, LogBuffer logBuffer) {
        this.activityStarter = activityStarter;
        this.systemClock = systemClock;
        this.keyguardTransitionInteractor = keyguardTransitionInteractor;
        this.taskStackChangeListeners = taskStackChangeListeners;
        this.usageStatsInteractor = usageStatsInteractor;
        this.dreamManager = dreamManager;
        this.bgScope = coroutineScope;
        this.logger = new Logger(logBuffer, TAG);
    }

    /* JADX WARN: Path cross not found for [B:22:0x005a, B:25:0x0064], limit reached: 36 */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0042 A[PHI: r9
  0x0042: PHI (r9v2 long) = (r9v1 long), (r9v3 long) binds: [B:16:0x003f, B:33:0x0099] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0051 A[PHI: r9 r11
  0x0051: PHI (r9v3 long) = (r9v2 long), (r9v4 long) binds: [B:18:0x004e, B:15:0x0039] A[DONT_GENERATE, DONT_INLINE]
  0x0051: PHI (r11v4 java.lang.Object) = (r11v3 java.lang.Object), (r11v1 java.lang.Object) binds: [B:18:0x004e, B:15:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0099 -> B:17:0x0042). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$waitForActivityStartByPolling(com.android.systemui.communal.domain.interactor.WidgetTrampolineInteractor r8, long r9, kotlin.coroutines.jvm.internal.ContinuationImpl r11) {
        /*
            r8.getClass()
            boolean r0 = r11 instanceof com.android.systemui.communal.domain.interactor.WidgetTrampolineInteractor$waitForActivityStartByPolling$1
            if (r0 == 0) goto L16
            r0 = r11
            com.android.systemui.communal.domain.interactor.WidgetTrampolineInteractor$waitForActivityStartByPolling$1 r0 = (com.android.systemui.communal.domain.interactor.WidgetTrampolineInteractor$waitForActivityStartByPolling$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.systemui.communal.domain.interactor.WidgetTrampolineInteractor$waitForActivityStartByPolling$1 r0 = new com.android.systemui.communal.domain.interactor.WidgetTrampolineInteractor$waitForActivityStartByPolling$1
            r0.<init>(r8, r11)
        L1b:
            java.lang.Object r11 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3f
            if (r2 == r5) goto L39
            if (r2 != r4) goto L33
            long r9 = r0.J$0
            java.lang.Object r2 = r0.L$0
            java.util.List r2 = (java.util.List) r2
            goto L3f
        L33:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
            return r3
        L39:
            long r9 = r0.J$0
            kotlin.ResultKt.throwOnFailure(r11)
            goto L51
        L3f:
            kotlin.ResultKt.throwOnFailure(r11)
        L42:
            com.android.systemui.common.usagestats.domain.UsageStatsInteractor r11 = r8.usageStatsInteractor
            r0.L$0 = r3
            r0.J$0 = r9
            r0.label = r5
            java.lang.Object r11 = com.android.systemui.common.usagestats.domain.UsageStatsInteractor.queryActivityEvents$default(r11, r9, r0)
            if (r11 != r1) goto L51
            goto L9b
        L51:
            java.util.List r11 = (java.util.List) r11
            r2 = r11
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            boolean r6 = r2 instanceof java.util.Collection
            if (r6 == 0) goto L64
            r6 = r2
            java.util.Collection r6 = (java.util.Collection) r6
            boolean r6 = r6.isEmpty()
            if (r6 == 0) goto L64
            goto L81
        L64:
            java.util.Iterator r2 = r2.iterator()
        L68:
            boolean r6 = r2.hasNext()
            if (r6 == 0) goto L81
            java.lang.Object r6 = r2.next()
            com.android.systemui.common.usagestats.shared.model.ActivityEventModel r6 = (com.android.systemui.common.usagestats.shared.model.ActivityEventModel) r6
            com.android.systemui.common.usagestats.shared.model.ActivityEventModel$Lifecycle r6 = r6.getLifecycle()
            com.android.systemui.common.usagestats.shared.model.ActivityEventModel$Lifecycle r7 = com.android.systemui.common.usagestats.shared.model.ActivityEventModel.Lifecycle.RESUMED
            if (r6 != r7) goto L68
            java.lang.Boolean r8 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r5)
            return r8
        L81:
            kotlin.time.Duration$Companion r2 = kotlin.time.Duration.Companion
            r2 = 200(0xc8, float:2.8E-43)
            kotlin.time.DurationUnit r6 = kotlin.time.DurationUnit.MILLISECONDS
            long r6 = kotlin.time.DurationKt.toDuration(r2, r6)
            java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)
            r0.L$0 = r11
            r0.J$0 = r9
            r0.label = r4
            java.lang.Object r11 = kotlinx.coroutines.DelayKt.m11125delayVtjQ1oo(r6, r0)
            if (r11 != r1) goto L42
        L9b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.domain.interactor.WidgetTrampolineInteractor.access$waitForActivityStartByPolling(com.android.systemui.communal.domain.interactor.WidgetTrampolineInteractor, long, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static final Object access$waitForNewForegroundTask(WidgetTrampolineInteractor widgetTrampolineInteractor, Continuation continuation) {
        widgetTrampolineInteractor.getClass();
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        WidgetTrampolineInteractor$waitForNewForegroundTask$2$listener$1 widgetTrampolineInteractor$waitForNewForegroundTask$2$listener$1 = new WidgetTrampolineInteractor$waitForNewForegroundTask$2$listener$1();
        widgetTrampolineInteractor$waitForNewForegroundTask$2$listener$1.$cont = cancellableContinuationImpl;
        VarHandle.storeStoreFence();
        widgetTrampolineInteractor.taskStackChangeListeners.registerTaskStackListener(widgetTrampolineInteractor$waitForNewForegroundTask$2$listener$1);
        WidgetTrampolineInteractor$waitForNewForegroundTask$2$1 widgetTrampolineInteractor$waitForNewForegroundTask$2$1 = new WidgetTrampolineInteractor$waitForNewForegroundTask$2$1();
        widgetTrampolineInteractor$waitForNewForegroundTask$2$1.this$0 = widgetTrampolineInteractor;
        widgetTrampolineInteractor$waitForNewForegroundTask$2$1.$listener = widgetTrampolineInteractor$waitForNewForegroundTask$2$listener$1;
        VarHandle.storeStoreFence();
        cancellableContinuationImpl.invokeOnCancellation(widgetTrampolineInteractor$waitForNewForegroundTask$2$1);
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? result : Unit.INSTANCE;
    }

    public static final Object access$waitForTransitionAwayFromHub(WidgetTrampolineInteractor widgetTrampolineInteractor, Continuation continuation) {
        Object objCollect = FlowKt.takeWhile(widgetTrampolineInteractor.keyguardTransitionInteractor.isFinishedIn(Scenes.Communal, KeyguardState.GLANCEABLE_HUB), new WidgetTrampolineInteractor$waitForTransitionAwayFromHub$2(2, null)).collect(WidgetTrampolineInteractor$waitForTransitionAwayFromHub$3.INSTANCE, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @android.annotation.SuppressLint({"MissingPermission"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object waitForActivityStartAndDismissKeyguard(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.android.systemui.communal.domain.interactor.WidgetTrampolineInteractor.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.communal.domain.interactor.WidgetTrampolineInteractor$waitForActivityStartAndDismissKeyguard$1 r0 = (com.android.systemui.communal.domain.interactor.WidgetTrampolineInteractor.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.communal.domain.interactor.WidgetTrampolineInteractor$waitForActivityStartAndDismissKeyguard$1 r0 = new com.android.systemui.communal.domain.interactor.WidgetTrampolineInteractor$waitForActivityStartAndDismissKeyguard$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L30
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r6)
            goto L3c
        L2a:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r4
        L30:
            kotlin.ResultKt.throwOnFailure(r6)
            r0.label = r3
            java.lang.Object r6 = r5.waitForActivityStartWhileOnHub(r0)
            if (r6 != r1) goto L3c
            return r1
        L3c:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 == 0) goto L5c
            com.android.systemui.log.core.Logger r6 = r5.logger
            java.lang.String r0 = "Detected trampoline, requesting unlock"
            r1 = 2
            com.android.systemui.log.core.Logger.d$default(r6, r0, r4, r1, r4)
            com.android.systemui.plugins.ActivityStarter r6 = r5.activityStarter
            com.android.systemui.communal.domain.interactor.WidgetTrampolineInteractor$waitForActivityStartAndDismissKeyguard$2 r0 = new com.android.systemui.communal.domain.interactor.WidgetTrampolineInteractor$waitForActivityStartAndDismissKeyguard$2
            r0.<init>()
            r0.this$0 = r5
            java.lang.invoke.VarHandle.storeStoreFence()
            r5 = 0
            r6.dismissKeyguardThenExecute(r0, r4, r5)
        L5c:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.domain.interactor.WidgetTrampolineInteractor.waitForActivityStartAndDismissKeyguard(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object waitForActivityStartWhileOnHub(kotlin.coroutines.jvm.internal.ContinuationImpl r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof com.android.systemui.communal.domain.interactor.WidgetTrampolineInteractor.C12791
            if (r0 == 0) goto L13
            r0 = r10
            com.android.systemui.communal.domain.interactor.WidgetTrampolineInteractor$waitForActivityStartWhileOnHub$1 r0 = (com.android.systemui.communal.domain.interactor.WidgetTrampolineInteractor.C12791) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.communal.domain.interactor.WidgetTrampolineInteractor$waitForActivityStartWhileOnHub$1 r0 = new com.android.systemui.communal.domain.interactor.WidgetTrampolineInteractor$waitForActivityStartWhileOnHub$1
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L30
            if (r2 != r4) goto L2a
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L57
            return r10
        L2a:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r9)
            return r3
        L30:
            kotlin.ResultKt.throwOnFailure(r10)
            com.android.systemui.util.time.SystemClock r10 = r9.systemClock
            com.android.systemui.util.time.SystemClockImpl r10 = (com.android.systemui.util.time.SystemClockImpl) r10
            r10.getClass()
            long r5 = java.lang.System.currentTimeMillis()
            kotlin.time.Duration$Companion r10 = kotlin.time.Duration.Companion     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L57
            kotlin.time.DurationUnit r10 = kotlin.time.DurationUnit.SECONDS     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L57
            long r7 = kotlin.time.DurationKt.toDuration(r4, r10)     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L57
            com.android.systemui.communal.domain.interactor.WidgetTrampolineInteractor$waitForActivityStartWhileOnHub$2 r10 = new com.android.systemui.communal.domain.interactor.WidgetTrampolineInteractor$waitForActivityStartWhileOnHub$2     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L57
            r10.<init>(r5, r3)     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L57
            r0.J$0 = r5     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L57
            r0.label = r4     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L57
            java.lang.Object r9 = kotlinx.coroutines.TimeoutKt.m11127withTimeoutKLykuaI(r7, r10, r0)     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L57
            if (r9 != r1) goto L56
            return r1
        L56:
            return r9
        L57:
            r9 = 0
            java.lang.Boolean r9 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r9)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.domain.interactor.WidgetTrampolineInteractor.waitForActivityStartWhileOnHub(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
