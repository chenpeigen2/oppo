package com.android.keyguard;

import android.R;
import android.app.NotificationManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.os.Trace;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.internal.colorextraction.ColorExtractor;
import com.android.settingslib.notification.modes.ZenMode;
import com.android.systemui.Dependency;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.colorextraction.SysuiColorExtractor;
import com.android.systemui.customization.clocks.R$dimen;
import com.android.systemui.display.data.repository.DisplayWindowPropertiesRepository;
import com.android.systemui.display.shared.model.DisplayWindowProperties;
import com.android.systemui.flags.FeatureFlagsClassic;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.shared.model.TransitionStep;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import com.android.systemui.plugins.keyguard.VPointF;
import com.android.systemui.plugins.keyguard.VRectF;
import com.android.systemui.plugins.keyguard.data.model.AlarmData;
import com.android.systemui.plugins.keyguard.data.model.WeatherData;
import com.android.systemui.plugins.keyguard.data.model.ZenData;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockController;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceController;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockMessageBuffers;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockTickRate;
import com.android.systemui.plugins.keyguard.ui.clocks.TimeFormatKind;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.shared.regionsampling.RegionSampler;
import com.android.systemui.statusbar.policy.BatteryController;
import com.android.systemui.statusbar.policy.BatteryControllerImpl;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.ZenModeController;
import com.android.systemui.statusbar.policy.ZenModeControllerImpl;
import com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.Locale;
import java.util.concurrent.Executor;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class ClockEventController {
    public static final Companion Companion = new Companion();
    private static final String TAG = "ClockEventController";
    private AlarmData alarmData;
    private final ClockEventController$batteryCallback$1 batteryCallback;
    private final BatteryController batteryController;
    private final Executor bgExecutor;
    private final BroadcastDispatcher broadcastDispatcher;
    private ClockController clock;
    private final ClockMessageBuffers clockBuffers;
    private final ClockEventController$clockListener$1 clockListener;
    private final SysuiColorExtractor colorExtractor;
    private final ColorExtractor.OnColorsChangedListener colorsChangedListener;
    private final ClockEventController$configListener$1 configListener;
    private final ConfigurationController configurationController;
    private final Context context;
    private final DisplayWindowPropertiesRepository displayWindowPropertiesRepository;
    private final MutableStateFlow dozeAmount;
    private final Lazy dozingToLockscreenViewModel;
    private final FeatureFlagsClassic featureFlags;
    public boolean isCharging;
    public boolean isKeyguardVisible;
    public boolean isPreview;
    public boolean isRegistered;
    private final KeyguardTransitionInteractor keyguardTransitionInteractor;
    private final KeyguardUpdateMonitor keyguardUpdateMonitor;
    private final ClockEventController$keyguardUpdateMonitorCallback$1 keyguardUpdateMonitorCallback;
    private final MutableStateFlow largeClockBounds;
    public int largeClockDisplayId;
    private final MutableStateFlow largeClockMaxSize;
    private View.OnAttachStateChangeListener largeClockOnAttachStateChangeListener;
    private RegionSampler largeRegionSampler;
    private TimeListener largeTimeListener;
    private final ClockEventController$localeBroadcastReceiver$1 localeBroadcastReceiver;
    private final Logger logger;
    private final WakefulnessLifecycle.Observer mWakefulnessObserver;
    private final DelayableExecutor mainExecutor;
    private ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener;
    public final Resources resources;
    private final MutableStateFlow smallClockBounds;
    private ViewGroup smallClockFrame;
    private final MutableStateFlow smallClockMaxSize;
    private View.OnAttachStateChangeListener smallClockOnAttachStateChangeListener;
    private RegionSampler smallRegionSampler;
    private TimeListener smallTimeListener;
    private final UserTracker userTracker;
    private WeatherData weatherData;
    private ZenData zenData;
    private final ClockEventController$zenModeCallback$1 zenModeCallback;
    private final ZenModeController zenModeController;
    private final ZenModeInteractor zenModeInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class TimeListener {
        private final ClockFaceController clockFace;
        private final DelayableExecutor executor;
        public boolean isRunning;
        private final ViewTreeObserver.OnPreDrawListener predrawListener;
        private final Runnable secondsRunnable;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes5.dex */
        public abstract /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ClockTickRate.values().length];
                try {
                    iArr[ClockTickRate.PER_MINUTE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ClockTickRate.PER_SECOND.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ClockTickRate.PER_FRAME.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public TimeListener(ClockFaceController clockFaceController, DelayableExecutor delayableExecutor) {
            this.clockFace = clockFaceController;
            this.executor = delayableExecutor;
            ClockEventController$TimeListener$predrawListener$1 clockEventController$TimeListener$predrawListener$1 = new ClockEventController$TimeListener$predrawListener$1();
            clockEventController$TimeListener$predrawListener$1.this$0 = this;
            VarHandle.storeStoreFence();
            this.predrawListener = clockEventController$TimeListener$predrawListener$1;
            RunnableC11581 runnableC11581 = new RunnableC11581(1);
            runnableC11581.this$0 = this;
            VarHandle.storeStoreFence();
            this.secondsRunnable = runnableC11581;
        }

        public final ClockFaceController getClockFace() {
            return this.clockFace;
        }

        public final DelayableExecutor getExecutor() {
            return this.executor;
        }

        public final ViewTreeObserver.OnPreDrawListener getPredrawListener() {
            return this.predrawListener;
        }

        public final Runnable getSecondsRunnable() {
            return this.secondsRunnable;
        }

        public final void stop() {
            if (this.isRunning) {
                this.isRunning = false;
                this.clockFace.getView().getViewTreeObserver().removeOnPreDrawListener(this.predrawListener);
            }
        }

        public final void update(boolean z) {
            if (!z) {
                stop();
                return;
            }
            if (this.isRunning) {
                return;
            }
            this.isRunning = true;
            int i = WhenMappings.$EnumSwitchMapping$0[this.clockFace.getConfig().getTickRate().ordinal()];
            if (i != 1) {
                if (i == 2) {
                    ((ExecutorImpl) this.executor).execute(this.secondsRunnable);
                } else if (i != 3) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                } else {
                    this.clockFace.getView().getViewTreeObserver().addOnPreDrawListener(this.predrawListener);
                    this.clockFace.getView().invalidate();
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.keyguard.ClockEventController$bind$3, reason: invalid class name */
    /* loaded from: classes5.dex */
    final class AnonymousClass3 extends SuspendLambda implements Function3 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.keyguard.ClockEventController$bind$3$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ ClockEventController this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(ClockEventController clockEventController, Continuation continuation) {
                super(2, continuation);
                this.this$0 = clockEventController;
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
                this.this$0.listenForDnd(coroutineScope);
                this.this$0.listenForDozeAmountTransition(coroutineScope);
                this.this$0.listenForAnyStateToAodTransition(coroutineScope);
                this.this$0.listenForAnyStateToLockscreenTransition(coroutineScope);
                this.this$0.listenForAnyStateToDozingTransition(coroutineScope);
                ClockEventController clockEventController = this.this$0;
                clockEventController.getClass();
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new ClockEventController$listenForDozingToLockscreen$1(clockEventController, null), 7);
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass3(Continuation continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass3 anonymousClass3 = ClockEventController.this.new AnonymousClass3((Continuation) obj3);
            anonymousClass3.L$0 = (LifecycleOwner) obj;
            return anonymousClass3.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Lifecycle.State state = Lifecycle.State.CREATED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(ClockEventController.this, null);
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

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.keyguard.ClockEventController$listenForAnyStateToAodTransition$1, reason: invalid class name */
    /* loaded from: classes5.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ClockEventController.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            int i2 = 1;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flowTransition = ClockEventController.this.keyguardTransitionInteractor.transition(Edge.Companion.create$default(Edge.Companion, null, KeyguardState.AOD, 1));
                ClockEventController clockEventController = ClockEventController.this;
                C11561.C00651 c00651 = new C11561.C00651(i2);
                c00651.this$0 = clockEventController;
                VarHandle.storeStoreFence();
                this.label = 1;
                ClockEventController$listenForAnyStateToAodTransition$1$invokeSuspend$$inlined$filter$2$2 clockEventController$listenForAnyStateToAodTransition$1$invokeSuspend$$inlined$filter$2$2 = new ClockEventController$listenForAnyStateToAodTransition$1$invokeSuspend$$inlined$filter$2$2();
                clockEventController$listenForAnyStateToAodTransition$1$invokeSuspend$$inlined$filter$2$2.$this_unsafeFlow = c00651;
                VarHandle.storeStoreFence();
                ClockEventController$listenForAnyStateToAodTransition$1$invokeSuspend$$inlined$filter$1$2 clockEventController$listenForAnyStateToAodTransition$1$invokeSuspend$$inlined$filter$1$2 = new ClockEventController$listenForAnyStateToAodTransition$1$invokeSuspend$$inlined$filter$1$2();
                clockEventController$listenForAnyStateToAodTransition$1$invokeSuspend$$inlined$filter$1$2.$this_unsafeFlow = clockEventController$listenForAnyStateToAodTransition$1$invokeSuspend$$inlined$filter$2$2;
                VarHandle.storeStoreFence();
                Object objCollect = flowTransition.collect(clockEventController$listenForAnyStateToAodTransition$1$invokeSuspend$$inlined$filter$1$2, this);
                if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objCollect = Unit.INSTANCE;
                }
                if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objCollect = Unit.INSTANCE;
                }
                if (objCollect == coroutine_suspended) {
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
    /* renamed from: com.android.keyguard.ClockEventController$listenForAnyStateToDozingTransition$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes5.dex */
    final class C11541 extends SuspendLambda implements Function2 {
        int label;

        public C11541(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ClockEventController.this.new C11541(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C11541) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flowTransition = ClockEventController.this.keyguardTransitionInteractor.transition(Edge.Companion.create$default(Edge.Companion, null, KeyguardState.DOZING, 1));
                ClockEventController clockEventController = ClockEventController.this;
                C11561.C00651 c00651 = new C11561.C00651(2);
                c00651.this$0 = clockEventController;
                VarHandle.storeStoreFence();
                this.label = 1;
                ClockEventController$listenForAnyStateToDozingTransition$1$invokeSuspend$$inlined$filter$1$2 clockEventController$listenForAnyStateToDozingTransition$1$invokeSuspend$$inlined$filter$1$2 = new ClockEventController$listenForAnyStateToDozingTransition$1$invokeSuspend$$inlined$filter$1$2();
                clockEventController$listenForAnyStateToDozingTransition$1$invokeSuspend$$inlined$filter$1$2.$this_unsafeFlow = c00651;
                VarHandle.storeStoreFence();
                Object objCollect = flowTransition.collect(clockEventController$listenForAnyStateToDozingTransition$1$invokeSuspend$$inlined$filter$1$2, this);
                if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objCollect = Unit.INSTANCE;
                }
                if (objCollect == coroutine_suspended) {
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
    /* renamed from: com.android.keyguard.ClockEventController$listenForAnyStateToLockscreenTransition$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes5.dex */
    final class C11551 extends SuspendLambda implements Function2 {
        int label;

        public C11551(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ClockEventController.this.new C11551(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C11551) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flowTransition = ClockEventController.this.keyguardTransitionInteractor.transition(Edge.Companion.create$default(Edge.Companion, null, KeyguardState.LOCKSCREEN, 1));
                ClockEventController clockEventController = ClockEventController.this;
                C11561.C00651 c00651 = new C11561.C00651(3);
                c00651.this$0 = clockEventController;
                VarHandle.storeStoreFence();
                this.label = 1;
                ClockEventController$listenForAnyStateToLockscreenTransition$1$invokeSuspend$$inlined$filter$3$2 clockEventController$listenForAnyStateToLockscreenTransition$1$invokeSuspend$$inlined$filter$3$2 = new ClockEventController$listenForAnyStateToLockscreenTransition$1$invokeSuspend$$inlined$filter$3$2();
                clockEventController$listenForAnyStateToLockscreenTransition$1$invokeSuspend$$inlined$filter$3$2.$this_unsafeFlow = c00651;
                VarHandle.storeStoreFence();
                ClockEventController$listenForAnyStateToLockscreenTransition$1$invokeSuspend$$inlined$filter$2$2 clockEventController$listenForAnyStateToLockscreenTransition$1$invokeSuspend$$inlined$filter$2$2 = new ClockEventController$listenForAnyStateToLockscreenTransition$1$invokeSuspend$$inlined$filter$2$2();
                clockEventController$listenForAnyStateToLockscreenTransition$1$invokeSuspend$$inlined$filter$2$2.$this_unsafeFlow = clockEventController$listenForAnyStateToLockscreenTransition$1$invokeSuspend$$inlined$filter$3$2;
                VarHandle.storeStoreFence();
                ClockEventController$listenForAnyStateToLockscreenTransition$1$invokeSuspend$$inlined$filter$1$2 clockEventController$listenForAnyStateToLockscreenTransition$1$invokeSuspend$$inlined$filter$1$2 = new ClockEventController$listenForAnyStateToLockscreenTransition$1$invokeSuspend$$inlined$filter$1$2();
                clockEventController$listenForAnyStateToLockscreenTransition$1$invokeSuspend$$inlined$filter$1$2.$this_unsafeFlow = clockEventController$listenForAnyStateToLockscreenTransition$1$invokeSuspend$$inlined$filter$2$2;
                VarHandle.storeStoreFence();
                Object objCollect = flowTransition.collect(clockEventController$listenForAnyStateToLockscreenTransition$1$invokeSuspend$$inlined$filter$1$2, this);
                if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objCollect = Unit.INSTANCE;
                }
                if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objCollect = Unit.INSTANCE;
                }
                if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objCollect = Unit.INSTANCE;
                }
                if (objCollect == coroutine_suspended) {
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
    /* renamed from: com.android.keyguard.ClockEventController$listenForDnd$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes5.dex */
    final class C11561 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.keyguard.ClockEventController$listenForDnd$1$1, reason: invalid class name and collision with other inner class name */
        public final class C00651 implements FlowCollector {
            public final /* synthetic */ int $r8$classId;
            public /* synthetic */ ClockEventController this$0;

            public /* synthetic */ C00651(int i) {
                this.$r8$classId = i;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                switch (this.$r8$classId) {
                    case 0:
                        ZenMode zenMode = (ZenMode) obj;
                        ClockEventController.access$handleZenMode(this.this$0, (zenMode == null || !zenMode.isActive()) ? 0 : NotificationManager.zenModeFromInterruptionFilter(zenMode.getInterruptionFilter(), 1));
                        break;
                    case 1:
                        ClockEventController.access$handleDoze(this.this$0, 1.0f);
                        break;
                    case 2:
                        ClockEventController.access$handleDoze(this.this$0, 1.0f);
                        break;
                    case 3:
                        ClockEventController.access$handleDoze(this.this$0, 0.0f);
                        break;
                    case 4:
                        ClockEventController.access$handleDoze(this.this$0, ((TransitionStep) obj).getValue());
                        break;
                    default:
                        ClockEventController.access$handleDoze(this.this$0, ((Number) obj).floatValue());
                        break;
                }
                return Unit.INSTANCE;
            }
        }

        public C11561(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ClockEventController.this.new C11561(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C11561) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow stateFlowM6863getDndMode = ClockEventController.this.zenModeInteractor.m6863getDndMode();
                ClockEventController clockEventController = ClockEventController.this;
                C00651 c00651 = new C00651(0);
                c00651.this$0 = clockEventController;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (stateFlowM6863getDndMode.collect(c00651, this) == coroutine_suspended) {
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
    /* renamed from: com.android.keyguard.ClockEventController$listenForDozeAmountTransition$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes5.dex */
    final class C11571 extends SuspendLambda implements Function2 {
        int label;

        public C11571(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ClockEventController.this.new C11571(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C11571) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                KeyguardTransitionInteractor keyguardTransitionInteractor = ClockEventController.this.keyguardTransitionInteractor;
                Edge.Companion companion = Edge.Companion;
                KeyguardState keyguardState = KeyguardState.AOD;
                KeyguardState keyguardState2 = KeyguardState.LOCKSCREEN;
                Flow flowTransition = keyguardTransitionInteractor.transition(companion.create(keyguardState, keyguardState2));
                ClockEventController$listenForDozeAmountTransition$1$invokeSuspend$$inlined$map$1 clockEventController$listenForDozeAmountTransition$1$invokeSuspend$$inlined$map$1 = new ClockEventController$listenForDozeAmountTransition$1$invokeSuspend$$inlined$map$1();
                clockEventController$listenForDozeAmountTransition$1$invokeSuspend$$inlined$map$1.$this_unsafeTransform$inlined = flowTransition;
                VarHandle.storeStoreFence();
                Flow flowMerge = FlowKt.merge(clockEventController$listenForDozeAmountTransition$1$invokeSuspend$$inlined$map$1, ClockEventController.this.keyguardTransitionInteractor.transition(companion.create(keyguardState2, keyguardState)));
                ClockEventController clockEventController = ClockEventController.this;
                C11561.C00651 c00651 = new C11561.C00651(4);
                c00651.this$0 = clockEventController;
                VarHandle.storeStoreFence();
                this.label = 1;
                ClockEventController$listenForDozeAmountTransition$1$invokeSuspend$$inlined$filter$1$2 clockEventController$listenForDozeAmountTransition$1$invokeSuspend$$inlined$filter$1$2 = new ClockEventController$listenForDozeAmountTransition$1$invokeSuspend$$inlined$filter$1$2();
                clockEventController$listenForDozeAmountTransition$1$invokeSuspend$$inlined$filter$1$2.$this_unsafeFlow = c00651;
                VarHandle.storeStoreFence();
                Object objCollect = flowMerge.collect(clockEventController$listenForDozeAmountTransition$1$invokeSuspend$$inlined$filter$1$2, this);
                if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objCollect = Unit.INSTANCE;
                }
                if (objCollect == coroutine_suspended) {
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
    /* renamed from: com.android.keyguard.ClockEventController$registerListeners$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes3.dex */
    public final class RunnableC11581 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ Object this$0;

        public /* synthetic */ RunnableC11581(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    ((ClockEventController) this.this$0).zenModeCallback.onNextAlarmChanged();
                    break;
                default:
                    TimeListener timeListener = (TimeListener) this.this$0;
                    if (timeListener.isRunning) {
                        timeListener.getExecutor().executeDelayed(this, 990L);
                        ((TimeListener) this.this$0).getClockFace().getEvents().onTimeTick();
                        break;
                    }
                    break;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v19, types: [com.android.keyguard.ClockEventController$localeBroadcastReceiver$1] */
    public ClockEventController(KeyguardTransitionInteractor keyguardTransitionInteractor, BroadcastDispatcher broadcastDispatcher, BatteryController batteryController, KeyguardUpdateMonitor keyguardUpdateMonitor, ConfigurationController configurationController, Context context, DelayableExecutor delayableExecutor, Executor executor, ClockMessageBuffers clockMessageBuffers, FeatureFlagsClassic featureFlagsClassic, ZenModeController zenModeController, ZenModeInteractor zenModeInteractor, UserTracker userTracker, Lazy lazy, SysuiColorExtractor sysuiColorExtractor, DisplayWindowPropertiesRepository displayWindowPropertiesRepository) {
        this.keyguardTransitionInteractor = keyguardTransitionInteractor;
        this.broadcastDispatcher = broadcastDispatcher;
        this.batteryController = batteryController;
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        this.configurationController = configurationController;
        this.context = context;
        this.mainExecutor = delayableExecutor;
        this.bgExecutor = executor;
        this.clockBuffers = clockMessageBuffers;
        this.featureFlags = featureFlagsClassic;
        this.zenModeController = zenModeController;
        this.zenModeInteractor = zenModeInteractor;
        this.userTracker = userTracker;
        this.dozingToLockscreenViewModel = lazy;
        this.colorExtractor = sysuiColorExtractor;
        this.displayWindowPropertiesRepository = displayWindowPropertiesRepository;
        this.logger = new Logger(clockMessageBuffers.getInfraMessageBuffer(), TAG);
        this.resources = context.getResources();
        ClockEventController$mWakefulnessObserver$1 clockEventController$mWakefulnessObserver$1 = new ClockEventController$mWakefulnessObserver$1();
        clockEventController$mWakefulnessObserver$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mWakefulnessObserver = clockEventController$mWakefulnessObserver$1;
        this.dozeAmount = StateFlowKt.MutableStateFlow(Float.valueOf(0.0f));
        VRectF.Companion companion = VRectF.Companion;
        this.smallClockBounds = StateFlowKt.MutableStateFlow(VRectF.m6343boximpl(companion.m6371getZEROqtTiCRM()));
        this.largeClockBounds = StateFlowKt.MutableStateFlow(VRectF.m6343boximpl(companion.m6371getZEROqtTiCRM()));
        VPointF.Companion companion2 = VPointF.Companion;
        this.smallClockMaxSize = StateFlowKt.MutableStateFlow(VPointF.m6258boximpl(companion2.m6305getZEROksJYWW8()));
        this.largeClockMaxSize = StateFlowKt.MutableStateFlow(VPointF.m6258boximpl(companion2.m6305getZEROksJYWW8()));
        ClockEventController$clockListener$1 clockEventController$clockListener$1 = new ClockEventController$clockListener$1();
        clockEventController$clockListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.clockListener = clockEventController$clockListener$1;
        ClockEventController$configListener$1 clockEventController$configListener$1 = new ClockEventController$configListener$1();
        clockEventController$configListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.configListener = clockEventController$configListener$1;
        ClockEventController$batteryCallback$1 clockEventController$batteryCallback$1 = new ClockEventController$batteryCallback$1();
        clockEventController$batteryCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.batteryCallback = clockEventController$batteryCallback$1;
        this.localeBroadcastReceiver = new BroadcastReceiver() { // from class: com.android.keyguard.ClockEventController$localeBroadcastReceiver$1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                ClockController clock = this.this$0.getClock();
                if (clock != null) {
                    ClockEventController clockEventController = this.this$0;
                    clock.getEvents().onLocaleChanged(Locale.getDefault());
                    clock.getEvents().onTimeFormatChanged(clockEventController.getTimeFormatKind(null));
                }
            }
        };
        ClockEventController$keyguardUpdateMonitorCallback$1 clockEventController$keyguardUpdateMonitorCallback$1 = new ClockEventController$keyguardUpdateMonitorCallback$1();
        clockEventController$keyguardUpdateMonitorCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.keyguardUpdateMonitorCallback = clockEventController$keyguardUpdateMonitorCallback$1;
        ClockEventController$colorsChangedListener$1 clockEventController$colorsChangedListener$1 = new ClockEventController$colorsChangedListener$1();
        clockEventController$colorsChangedListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.colorsChangedListener = clockEventController$colorsChangedListener$1;
        ClockEventController$zenModeCallback$1 clockEventController$zenModeCallback$1 = new ClockEventController$zenModeCallback$1();
        clockEventController$zenModeCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.zenModeCallback = clockEventController$zenModeCallback$1;
    }

    public static final void access$handleDoze(ClockEventController clockEventController, float f) {
        if (clockEventController.isPreview) {
            clockEventController.dozeAmount.setValue(Float.valueOf(f));
            return;
        }
        ClockController clock = clockEventController.getClock();
        if (clock != null) {
            Trace.beginSection("ClockEventController#smallClock.animations.doze");
            clock.getSmallClock().getAnimations().doze(f);
            Trace.endSection();
            Trace.beginSection("ClockEventController#largeClock.animations.doze");
            clock.getLargeClock().getAnimations().doze(f);
            Trace.endSection();
        }
        TimeListener timeListener = clockEventController.smallTimeListener;
        if (timeListener != null) {
            timeListener.update(f < 0.99f);
        }
        TimeListener timeListener2 = clockEventController.largeTimeListener;
        if (timeListener2 != null) {
            timeListener2.update(f < 0.99f);
        }
        clockEventController.dozeAmount.setValue(Float.valueOf(f));
    }

    public static final void access$handleZenMode(ClockEventController clockEventController, int i) {
        clockEventController.getClass();
        ZenData.ZenMode zenModeFromInt = ZenData.ZenMode.Companion.fromInt(i);
        if (zenModeFromInt == null) {
            Logger logger = clockEventController.logger;
            LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.ERROR, new ClockEventController$$ExternalSyntheticLambda1(1), null);
            logMessageObtain.setStr1(String.valueOf(zenModeFromInt));
            logMessageObtain.setInt1(i);
            logger.getBuffer().commit(logMessageObtain);
            return;
        }
        ZenData zenData = new ZenData(zenModeFromInt, zenModeFromInt == ZenData.ZenMode.OFF ? "dnd_is_off" : "dnd_is_on");
        DelayableExecutor delayableExecutor = clockEventController.mainExecutor;
        ClockEventController$handleZenMode$3$1 clockEventController$handleZenMode$3$1 = new ClockEventController$handleZenMode$3$1(0);
        clockEventController$handleZenMode$3$1.this$0 = clockEventController;
        clockEventController$handleZenMode$3$1.$data = zenData;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) delayableExecutor).execute(clockEventController$handleZenMode$3$1);
        clockEventController.zenData = zenData;
    }

    public static /* synthetic */ void getLargeClockOnAttachStateChangeListener$annotations() {
    }

    private final float getLargeClockSizePx() throws Resources.NotFoundException {
        int dimensionPixelSize;
        Context context;
        int i = this.largeClockDisplayId;
        if (i != 0) {
            DisplayWindowProperties displayWindowProperties = this.displayWindowPropertiesRepository.get(i, 2000);
            if (displayWindowProperties == null || (context = displayWindowProperties.getContext()) == null) {
                context = this.context;
            }
            dimensionPixelSize = context.getResources().getDimensionPixelSize(R$dimen.presentation_clock_text_size);
        } else {
            dimensionPixelSize = this.resources.getDimensionPixelSize(R$dimen.large_clock_text_size);
        }
        return dimensionPixelSize;
    }

    public static /* synthetic */ void getSmallClockOnAttachStateChangeListener$annotations() {
    }

    private final float getSmallClockSizePx() {
        return this.resources.getDimensionPixelSize(R$dimen.small_clock_text_size);
    }

    public final DisposableHandle bind(View view) {
        Logger logger = this.logger;
        ClockEventController$$ExternalSyntheticLambda1 clockEventController$$ExternalSyntheticLambda1 = new ClockEventController$$ExternalSyntheticLambda1(0);
        LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.INFO, clockEventController$$ExternalSyntheticLambda1, null);
        logMessageObtain.setStr1(String.valueOf(view));
        logger.getBuffer().commit(logMessageObtain);
        return RepeatWhenAttachedKt.repeatWhenAttached$default(view, null, new AnonymousClass3(null), 3);
    }

    public RegionSampler createRegionSampler(View view, Executor executor, Executor executor2, boolean z, boolean z2, Function0 function0) {
        ClockEventController$$ExternalSyntheticLambda5 clockEventController$$ExternalSyntheticLambda5 = new ClockEventController$$ExternalSyntheticLambda5();
        clockEventController$$ExternalSyntheticLambda5.f$0 = function0;
        VarHandle.storeStoreFence();
        return new RegionSampler(view, executor, executor2, z, z2, clockEventController$$ExternalSyntheticLambda5, 32);
    }

    public final ClockController getClock() {
        return this.clock;
    }

    public final Context getContext() {
        return this.context;
    }

    public final MutableStateFlow getDozeAmount() {
        return this.dozeAmount;
    }

    public final MutableStateFlow getLargeClockBounds() {
        return this.largeClockBounds;
    }

    public final MutableStateFlow getLargeClockMaxSize() {
        return this.largeClockMaxSize;
    }

    public final View.OnAttachStateChangeListener getLargeClockOnAttachStateChangeListener() {
        return this.largeClockOnAttachStateChangeListener;
    }

    public final RegionSampler getLargeRegionSampler() {
        return this.largeRegionSampler;
    }

    public final TimeListener getLargeTimeListener() {
        return this.largeTimeListener;
    }

    public final Logger getLogger() {
        return this.logger;
    }

    public final boolean getShouldTimeListenerRun() {
        return !this.isPreview && this.isKeyguardVisible && ((Number) this.dozeAmount.getValue()).floatValue() < 0.99f;
    }

    public final MutableStateFlow getSmallClockBounds() {
        return this.smallClockBounds;
    }

    public final MutableStateFlow getSmallClockMaxSize() {
        return this.smallClockMaxSize;
    }

    public final View.OnAttachStateChangeListener getSmallClockOnAttachStateChangeListener() {
        return this.smallClockOnAttachStateChangeListener;
    }

    public final RegionSampler getSmallRegionSampler() {
        return this.smallRegionSampler;
    }

    public final TimeListener getSmallTimeListener() {
        return this.smallTimeListener;
    }

    public final TimeFormatKind getTimeFormatKind(Integer num) {
        return TimeFormatKind.Companion.getFromContext(this.context, num != null ? num.intValue() : this.userTracker.getUserId());
    }

    public final Job listenForAnyStateToAodTransition(CoroutineScope coroutineScope) {
        return CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(null), 7);
    }

    public final Job listenForAnyStateToDozingTransition(CoroutineScope coroutineScope) {
        return CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C11541(null), 7);
    }

    public final Job listenForAnyStateToLockscreenTransition(CoroutineScope coroutineScope) {
        return CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C11551(null), 7);
    }

    public final Job listenForDnd(CoroutineScope coroutineScope) {
        return CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C11561(null), 7);
    }

    public final Job listenForDozeAmountTransition(CoroutineScope coroutineScope) {
        return CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C11571(null), 7);
    }

    public final void registerListeners() {
        if (this.isRegistered) {
            return;
        }
        this.isRegistered = true;
        Logger.i$default(this.logger, OplusLockIconView$$ExternalSyntheticOutline0.m("registerListeners(isPreview = ", ")", this.isPreview), null, 2, null);
        BroadcastDispatcher.registerReceiver$default(this.broadcastDispatcher, this.localeBroadcastReceiver, new IntentFilter("android.intent.action.LOCALE_CHANGED"), null, null, 0, 60);
        this.configurationController.addCallback(this.configListener);
        ((BatteryControllerImpl) this.batteryController).addCallback(this.batteryCallback);
        this.keyguardUpdateMonitor.registerCallback(this.keyguardUpdateMonitorCallback);
        ((WakefulnessLifecycle) Dependency.sDependency.getDependencyInner(WakefulnessLifecycle.class)).addObserver(this.mWakefulnessObserver);
        this.colorExtractor.addOnColorsChangedListener(this.colorsChangedListener);
        ((ZenModeControllerImpl) this.zenModeController).addCallback(this.zenModeCallback);
        TimeListener timeListener = this.smallTimeListener;
        if (timeListener != null) {
            timeListener.update(getShouldTimeListenerRun());
        }
        TimeListener timeListener2 = this.largeTimeListener;
        if (timeListener2 != null) {
            timeListener2.update(getShouldTimeListenerRun());
        }
        Executor executor = this.bgExecutor;
        RunnableC11581 runnableC11581 = new RunnableC11581(0);
        runnableC11581.this$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(runnableC11581);
    }

    public final void setClock(ClockController clockController) {
        ViewTreeObserver viewTreeObserver;
        ClockController clockController2 = this.clock;
        if (clockController2 != null) {
            View.OnAttachStateChangeListener onAttachStateChangeListener = this.smallClockOnAttachStateChangeListener;
            if (onAttachStateChangeListener != null) {
                clockController2.getSmallClock().getView().removeOnAttachStateChangeListener(onAttachStateChangeListener);
                ViewGroup viewGroup = this.smallClockFrame;
                if (viewGroup != null && (viewTreeObserver = viewGroup.getViewTreeObserver()) != null) {
                    viewTreeObserver.removeOnGlobalLayoutListener(this.onGlobalLayoutListener);
                }
            }
            View.OnAttachStateChangeListener onAttachStateChangeListener2 = this.largeClockOnAttachStateChangeListener;
            if (onAttachStateChangeListener2 != null) {
                clockController2.getLargeClock().getView().removeOnAttachStateChangeListener(onAttachStateChangeListener2);
            }
        }
        this.clock = clockController;
        if (clockController == null) {
            return;
        }
        String string = clockController.toString();
        Logger logger = this.logger;
        ClockEventController$$ExternalSyntheticLambda1 clockEventController$$ExternalSyntheticLambda1 = new ClockEventController$$ExternalSyntheticLambda1(2);
        LogLevel logLevel = LogLevel.INFO;
        LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), logLevel, clockEventController$$ExternalSyntheticLambda1, null);
        logMessageObtain.setStr1(string);
        logger.getBuffer().commit(logMessageObtain);
        clockController.getEventListeners().attach(this.clockListener);
        TypedValue typedValue = new TypedValue();
        this.context.getTheme().resolveAttribute(R.attr.isLightTheme, typedValue, true);
        clockController.initialize(typedValue.data == 0, ((Number) this.dozeAmount.getValue()).floatValue(), 0.0f);
        updateColors();
        updateFontSizes();
        TimeListener timeListener = this.smallTimeListener;
        if (timeListener != null) {
            timeListener.stop();
        }
        TimeListener timeListener2 = this.largeTimeListener;
        if (timeListener2 != null) {
            timeListener2.stop();
        }
        this.smallTimeListener = null;
        this.largeTimeListener = null;
        ClockController clock = getClock();
        if (clock != null) {
            TimeListener timeListener3 = new TimeListener(clock.getSmallClock(), this.mainExecutor);
            timeListener3.update(getShouldTimeListenerRun());
            this.smallTimeListener = timeListener3;
            TimeListener timeListener4 = new TimeListener(clock.getLargeClock(), this.mainExecutor);
            timeListener4.update(getShouldTimeListenerRun());
            this.largeTimeListener = timeListener4;
        }
        WeatherData weatherData = this.weatherData;
        if (weatherData != null) {
            Logger logger2 = this.logger;
            LogMessage logMessageObtain2 = logger2.getBuffer().obtain(logger2.getTag(), logLevel, new ClockEventController$$ExternalSyntheticLambda1(3), null);
            logMessageObtain2.setStr1(String.valueOf(weatherData));
            logger2.getBuffer().commit(logMessageObtain2);
            clockController.getEvents().onWeatherDataChanged(weatherData);
        }
        ZenData zenData = this.zenData;
        if (zenData != null) {
            clockController.getEvents().onZenDataChanged(zenData);
        }
        AlarmData alarmData = this.alarmData;
        if (alarmData != null) {
            clockController.getEvents().onAlarmDataChanged(alarmData);
        }
        ClockEventController$connectClock$10 clockEventController$connectClock$10 = new ClockEventController$connectClock$10();
        clockEventController$connectClock$10.$clock = clockController;
        clockEventController$connectClock$10.this$0 = this;
        VarHandle.storeStoreFence();
        this.smallClockOnAttachStateChangeListener = clockEventController$connectClock$10;
        clockController.getSmallClock().getView().addOnAttachStateChangeListener(this.smallClockOnAttachStateChangeListener);
        ClockEventController$connectClock$11 clockEventController$connectClock$11 = new ClockEventController$connectClock$11();
        clockEventController$connectClock$11.$clock = clockController;
        clockEventController$connectClock$11.this$0 = this;
        VarHandle.storeStoreFence();
        this.largeClockOnAttachStateChangeListener = clockEventController$connectClock$11;
        clockController.getLargeClock().getView().addOnAttachStateChangeListener(this.largeClockOnAttachStateChangeListener);
    }

    public final void setFallbackWeatherData(WeatherData weatherData) {
        if (this.weatherData != null) {
            return;
        }
        this.weatherData = weatherData;
        ClockController clock = getClock();
        if (clock != null) {
            clock.getEvents().onWeatherDataChanged(weatherData);
        }
    }

    public final void setLargeClockDisplayId(int i) {
        this.largeClockDisplayId = i;
        updateFontSizes();
    }

    public final void setLargeClockOnAttachStateChangeListener(View.OnAttachStateChangeListener onAttachStateChangeListener) {
        this.largeClockOnAttachStateChangeListener = onAttachStateChangeListener;
    }

    public final void setLargeTimeListener(TimeListener timeListener) {
        this.largeTimeListener = timeListener;
    }

    public final void setPreview(boolean z) {
        this.isPreview = z;
    }

    public final void setSmallClockOnAttachStateChangeListener(View.OnAttachStateChangeListener onAttachStateChangeListener) {
        this.smallClockOnAttachStateChangeListener = onAttachStateChangeListener;
    }

    public final void setSmallTimeListener(TimeListener timeListener) {
        this.smallTimeListener = timeListener;
    }

    public final void unregisterListeners() {
        ViewTreeObserver viewTreeObserver;
        if (this.isRegistered) {
            this.isRegistered = false;
            Logger.i$default(this.logger, OplusLockIconView$$ExternalSyntheticOutline0.m("unregisterListeners(isPreview = ", ")", this.isPreview), null, 2, null);
            this.broadcastDispatcher.unregisterReceiver(this.localeBroadcastReceiver);
            this.configurationController.removeCallback(this.configListener);
            ((BatteryControllerImpl) this.batteryController).removeCallback(this.batteryCallback);
            this.keyguardUpdateMonitor.removeCallback(this.keyguardUpdateMonitorCallback);
            ((ZenModeControllerImpl) this.zenModeController).removeCallback(this.zenModeCallback);
            RegionSampler regionSampler = this.smallRegionSampler;
            if (regionSampler != null) {
                regionSampler.stopRegionSampler();
            }
            RegionSampler regionSampler2 = this.largeRegionSampler;
            if (regionSampler2 != null) {
                regionSampler2.stopRegionSampler();
            }
            TimeListener timeListener = this.smallTimeListener;
            if (timeListener != null) {
                timeListener.stop();
            }
            TimeListener timeListener2 = this.largeTimeListener;
            if (timeListener2 != null) {
                timeListener2.stop();
            }
            ClockController clock = getClock();
            if (clock != null) {
                clock.getSmallClock().getView().removeOnAttachStateChangeListener(this.smallClockOnAttachStateChangeListener);
                clock.getLargeClock().getView().removeOnAttachStateChangeListener(this.largeClockOnAttachStateChangeListener);
            }
            ViewGroup viewGroup = this.smallClockFrame;
            if (viewGroup != null && (viewTreeObserver = viewGroup.getViewTreeObserver()) != null) {
                viewTreeObserver.removeOnGlobalLayoutListener(this.onGlobalLayoutListener);
            }
            ((WakefulnessLifecycle) Dependency.sDependency.getDependencyInner(WakefulnessLifecycle.class)).removeObserver(this.mWakefulnessObserver);
            this.colorExtractor.removeOnColorsChangedListener(this.colorsChangedListener);
        }
    }

    public final void updateColors() {
        ClockEvents events;
        TypedValue typedValue = new TypedValue();
        this.context.getTheme().resolveAttribute(R.attr.isLightTheme, typedValue, true);
        boolean z = typedValue.data == 0;
        ClockController clock = getClock();
        if (clock != null) {
            Logger logger = this.logger;
            LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.INFO, new ClockEventController$$ExternalSyntheticLambda1(4), null);
            logMessageObtain.setBool1(z);
            logger.getBuffer().commit(logMessageObtain);
            ClockFaceController.Companion companion = ClockFaceController.Companion;
            ClockFaceController smallClock = clock.getSmallClock();
            ClockEventController$$ExternalSyntheticLambda7 clockEventController$$ExternalSyntheticLambda7 = new ClockEventController$$ExternalSyntheticLambda7(0);
            clockEventController$$ExternalSyntheticLambda7.f$0 = z;
            VarHandle.storeStoreFence();
            companion.updateTheme(smallClock, clockEventController$$ExternalSyntheticLambda7);
            ClockFaceController largeClock = clock.getLargeClock();
            ClockEventController$$ExternalSyntheticLambda7 clockEventController$$ExternalSyntheticLambda72 = new ClockEventController$$ExternalSyntheticLambda7(1);
            clockEventController$$ExternalSyntheticLambda72.f$0 = z;
            VarHandle.storeStoreFence();
            companion.updateTheme(largeClock, clockEventController$$ExternalSyntheticLambda72);
        }
        ClockController clock2 = getClock();
        if (clock2 == null || (events = clock2.getEvents()) == null) {
            return;
        }
        events.onColorChange();
    }

    public final void updateFontSizes() {
        ClockController clock = getClock();
        if (clock != null) {
            clock.getSmallClock().getEvents().onFontSettingChanged(getSmallClockSizePx());
            clock.getLargeClock().getEvents().onFontSettingChanged(getLargeClockSizePx());
        }
    }
}
