package com.android.systemui.keyguard.ui.binder;

import android.view.View;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.R;
import com.android.systemui.customization.clocks.ClockLogger;
import com.android.systemui.keyguard.shared.model.KeyguardBlueprint;
import com.android.systemui.keyguard.ui.view.layout.blueprints.transitions.IntraBlueprintTransition;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardBlueprintViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardClockViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardSmartspaceViewModel;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockController;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockViewIds;
import com.android.systemui.util.kotlin.FlowKt;
import com.android.systemui.util.kotlin.WithPrev;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableSharedFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class KeyguardBlueprintViewBinder {
    public static final KeyguardBlueprintViewBinder INSTANCE = new KeyguardBlueprintViewBinder();
    private static final String TAG = "KeyguardBlueprintViewBinder";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardBlueprintViewBinder$bind$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ KeyguardClockViewModel $clockViewModel;
        final /* synthetic */ ConstraintLayout $constraintLayout;
        final /* synthetic */ LogBuffer $log;
        final /* synthetic */ Logger $logger;
        final /* synthetic */ KeyguardSmartspaceViewModel $smartspaceViewModel;
        final /* synthetic */ KeyguardBlueprintViewModel $viewModel;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardBlueprintViewBinder$bind$1$1, reason: invalid class name and collision with other inner class name */
        final class C02511 extends SuspendLambda implements Function2 {
            final /* synthetic */ KeyguardClockViewModel $clockViewModel;
            final /* synthetic */ ConstraintLayout $constraintLayout;
            final /* synthetic */ LogBuffer $log;
            final /* synthetic */ Logger $logger;
            final /* synthetic */ KeyguardSmartspaceViewModel $smartspaceViewModel;
            final /* synthetic */ KeyguardBlueprintViewModel $viewModel;
            private /* synthetic */ Object L$0;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardBlueprintViewBinder$bind$1$1$1, reason: invalid class name and collision with other inner class name */
            final class C02521 extends SuspendLambda implements Function2 {
                final /* synthetic */ KeyguardClockViewModel $clockViewModel;
                final /* synthetic */ ConstraintLayout $constraintLayout;
                final /* synthetic */ LogBuffer $log;
                final /* synthetic */ Logger $logger;
                final /* synthetic */ KeyguardSmartspaceViewModel $smartspaceViewModel;
                final /* synthetic */ KeyguardBlueprintViewModel $viewModel;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardBlueprintViewBinder$bind$1$1$1$1, reason: invalid class name and collision with other inner class name */
                public final class C02531 implements FlowCollector {
                    public /* synthetic */ KeyguardClockViewModel $clockViewModel;
                    public /* synthetic */ ConstraintLayout $constraintLayout;
                    public /* synthetic */ LogBuffer $log;
                    public /* synthetic */ Logger $logger;
                    public /* synthetic */ KeyguardSmartspaceViewModel $smartspaceViewModel;
                    public /* synthetic */ KeyguardBlueprintViewModel $viewModel;

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        WithPrev withPrev = (WithPrev) obj;
                        KeyguardBlueprint keyguardBlueprint = (KeyguardBlueprint) withPrev.previousValue;
                        KeyguardBlueprint keyguardBlueprint2 = (KeyguardBlueprint) withPrev.newValue;
                        IntraBlueprintTransition.Config config = IntraBlueprintTransition.Config.Companion.getDEFAULT();
                        KeyguardClockViewModel keyguardClockViewModel = this.$clockViewModel;
                        IntraBlueprintTransition intraBlueprintTransition = new IntraBlueprintTransition(config, keyguardClockViewModel, this.$smartspaceViewModel, this.$log);
                        KeyguardBlueprintViewModel keyguardBlueprintViewModel = this.$viewModel;
                        ConstraintLayout constraintLayout = this.$constraintLayout;
                        Logger logger = this.$logger;
                        KeyguardBlueprintViewBinder$bind$1$1$1$1$$ExternalSyntheticLambda0 keyguardBlueprintViewBinder$bind$1$1$1$1$$ExternalSyntheticLambda0 = new KeyguardBlueprintViewBinder$bind$1$1$1$1$$ExternalSyntheticLambda0();
                        keyguardBlueprintViewBinder$bind$1$1$1$1$$ExternalSyntheticLambda0.f$0 = keyguardBlueprint2;
                        keyguardBlueprintViewBinder$bind$1$1$1$1$$ExternalSyntheticLambda0.f$1 = constraintLayout;
                        keyguardBlueprintViewBinder$bind$1$1$1$1$$ExternalSyntheticLambda0.f$2 = keyguardBlueprint;
                        keyguardBlueprintViewBinder$bind$1$1$1$1$$ExternalSyntheticLambda0.f$3 = config;
                        keyguardBlueprintViewBinder$bind$1$1$1$1$$ExternalSyntheticLambda0.f$4 = logger;
                        keyguardBlueprintViewBinder$bind$1$1$1$1$$ExternalSyntheticLambda0.f$5 = keyguardClockViewModel;
                        VarHandle.storeStoreFence();
                        keyguardBlueprintViewModel.runTransition(constraintLayout, intraBlueprintTransition, config, keyguardBlueprintViewBinder$bind$1$1$1$1$$ExternalSyntheticLambda0);
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C02521(KeyguardBlueprintViewModel keyguardBlueprintViewModel, KeyguardClockViewModel keyguardClockViewModel, KeyguardSmartspaceViewModel keyguardSmartspaceViewModel, LogBuffer logBuffer, ConstraintLayout constraintLayout, Logger logger, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = keyguardBlueprintViewModel;
                    this.$clockViewModel = keyguardClockViewModel;
                    this.$smartspaceViewModel = keyguardSmartspaceViewModel;
                    this.$log = logBuffer;
                    this.$constraintLayout = constraintLayout;
                    this.$logger = logger;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C02521(this.$viewModel, this.$clockViewModel, this.$smartspaceViewModel, this.$log, this.$constraintLayout, this.$logger, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C02521) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow flowPairwise = FlowKt.pairwise(this.$viewModel.getBlueprint(), null);
                        KeyguardClockViewModel keyguardClockViewModel = this.$clockViewModel;
                        KeyguardSmartspaceViewModel keyguardSmartspaceViewModel = this.$smartspaceViewModel;
                        LogBuffer logBuffer = this.$log;
                        KeyguardBlueprintViewModel keyguardBlueprintViewModel = this.$viewModel;
                        ConstraintLayout constraintLayout = this.$constraintLayout;
                        Logger logger = this.$logger;
                        C02531 c02531 = new C02531();
                        c02531.$clockViewModel = keyguardClockViewModel;
                        c02531.$smartspaceViewModel = keyguardSmartspaceViewModel;
                        c02531.$log = logBuffer;
                        c02531.$viewModel = keyguardBlueprintViewModel;
                        c02531.$constraintLayout = constraintLayout;
                        c02531.$logger = logger;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (flowPairwise.collect(c02531, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardBlueprintViewBinder$bind$1$1$2, reason: invalid class name */
            final class AnonymousClass2 extends SuspendLambda implements Function2 {
                final /* synthetic */ KeyguardClockViewModel $clockViewModel;
                final /* synthetic */ ConstraintLayout $constraintLayout;
                final /* synthetic */ Logger $logger;
                final /* synthetic */ KeyguardSmartspaceViewModel $smartspaceViewModel;
                final /* synthetic */ KeyguardBlueprintViewModel $viewModel;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardBlueprintViewBinder$bind$1$1$2$1, reason: invalid class name and collision with other inner class name */
                /* loaded from: classes.dex */
                public final class C02541 implements FlowCollector {
                    public /* synthetic */ KeyguardClockViewModel $clockViewModel;
                    public /* synthetic */ ConstraintLayout $constraintLayout;
                    public /* synthetic */ Logger $logger;
                    public /* synthetic */ KeyguardSmartspaceViewModel $smartspaceViewModel;
                    public /* synthetic */ KeyguardBlueprintViewModel $viewModel;

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        IntraBlueprintTransition.Config config = (IntraBlueprintTransition.Config) obj;
                        KeyguardBlueprint keyguardBlueprint = (KeyguardBlueprint) this.$viewModel.getBlueprint().getValue();
                        KeyguardBlueprintViewModel keyguardBlueprintViewModel = this.$viewModel;
                        ConstraintLayout constraintLayout = this.$constraintLayout;
                        KeyguardClockViewModel keyguardClockViewModel = this.$clockViewModel;
                        KeyguardSmartspaceViewModel keyguardSmartspaceViewModel = this.$smartspaceViewModel;
                        Logger logger = this.$logger;
                        KeyguardBlueprintViewBinder$bind$1$1$2$1$$ExternalSyntheticLambda0 keyguardBlueprintViewBinder$bind$1$1$2$1$$ExternalSyntheticLambda0 = new KeyguardBlueprintViewBinder$bind$1$1$2$1$$ExternalSyntheticLambda0();
                        keyguardBlueprintViewBinder$bind$1$1$2$1$$ExternalSyntheticLambda0.f$0 = keyguardBlueprint;
                        keyguardBlueprintViewBinder$bind$1$1$2$1$$ExternalSyntheticLambda0.f$1 = constraintLayout;
                        keyguardBlueprintViewBinder$bind$1$1$2$1$$ExternalSyntheticLambda0.f$2 = config;
                        keyguardBlueprintViewBinder$bind$1$1$2$1$$ExternalSyntheticLambda0.f$3 = logger;
                        keyguardBlueprintViewBinder$bind$1$1$2$1$$ExternalSyntheticLambda0.f$4 = keyguardClockViewModel;
                        VarHandle.storeStoreFence();
                        keyguardBlueprintViewModel.runTransition(constraintLayout, keyguardClockViewModel, keyguardSmartspaceViewModel, config, keyguardBlueprintViewBinder$bind$1$1$2$1$$ExternalSyntheticLambda0);
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(KeyguardBlueprintViewModel keyguardBlueprintViewModel, ConstraintLayout constraintLayout, KeyguardClockViewModel keyguardClockViewModel, KeyguardSmartspaceViewModel keyguardSmartspaceViewModel, Logger logger, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = keyguardBlueprintViewModel;
                    this.$constraintLayout = constraintLayout;
                    this.$clockViewModel = keyguardClockViewModel;
                    this.$smartspaceViewModel = keyguardSmartspaceViewModel;
                    this.$logger = logger;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass2(this.$viewModel, this.$constraintLayout, this.$clockViewModel, this.$smartspaceViewModel, this.$logger, continuation);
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
                        MutableSharedFlow refreshTransition = this.$viewModel.getRefreshTransition();
                        KeyguardBlueprintViewModel keyguardBlueprintViewModel = this.$viewModel;
                        ConstraintLayout constraintLayout = this.$constraintLayout;
                        KeyguardClockViewModel keyguardClockViewModel = this.$clockViewModel;
                        KeyguardSmartspaceViewModel keyguardSmartspaceViewModel = this.$smartspaceViewModel;
                        Logger logger = this.$logger;
                        C02541 c02541 = new C02541();
                        c02541.$viewModel = keyguardBlueprintViewModel;
                        c02541.$constraintLayout = constraintLayout;
                        c02541.$clockViewModel = keyguardClockViewModel;
                        c02541.$smartspaceViewModel = keyguardSmartspaceViewModel;
                        c02541.$logger = logger;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (refreshTransition.collect(c02541, this) == coroutine_suspended) {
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C02511(KeyguardBlueprintViewModel keyguardBlueprintViewModel, KeyguardClockViewModel keyguardClockViewModel, KeyguardSmartspaceViewModel keyguardSmartspaceViewModel, LogBuffer logBuffer, ConstraintLayout constraintLayout, Logger logger, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = keyguardBlueprintViewModel;
                this.$clockViewModel = keyguardClockViewModel;
                this.$smartspaceViewModel = keyguardSmartspaceViewModel;
                this.$log = logBuffer;
                this.$constraintLayout = constraintLayout;
                this.$logger = logger;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C02511 c02511 = new C02511(this.$viewModel, this.$clockViewModel, this.$smartspaceViewModel, this.$log, this.$constraintLayout, this.$logger, continuation);
                c02511.L$0 = obj;
                return c02511;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C02511) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                CoroutineTracingKt.launchTraced$default(coroutineScope, Bundler$$ExternalSyntheticOutline0.m(KeyguardBlueprintViewBinder.TAG, "#viewModel.blueprint"), null, null, new C02521(this.$viewModel, this.$clockViewModel, this.$smartspaceViewModel, this.$log, this.$constraintLayout, this.$logger, null), 6);
                CoroutineTracingKt.launchTraced$default(coroutineScope, Bundler$$ExternalSyntheticOutline0.m(KeyguardBlueprintViewBinder.TAG, "#viewModel.refreshTransition"), null, null, new AnonymousClass2(this.$viewModel, this.$constraintLayout, this.$clockViewModel, this.$smartspaceViewModel, this.$logger, null), 6);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(KeyguardBlueprintViewModel keyguardBlueprintViewModel, KeyguardClockViewModel keyguardClockViewModel, KeyguardSmartspaceViewModel keyguardSmartspaceViewModel, LogBuffer logBuffer, ConstraintLayout constraintLayout, Logger logger, Continuation continuation) {
            super(3, continuation);
            this.$viewModel = keyguardBlueprintViewModel;
            this.$clockViewModel = keyguardClockViewModel;
            this.$smartspaceViewModel = keyguardSmartspaceViewModel;
            this.$log = logBuffer;
            this.$constraintLayout = constraintLayout;
            this.$logger = logger;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$viewModel, this.$clockViewModel, this.$smartspaceViewModel, this.$log, this.$constraintLayout, this.$logger, (Continuation) obj3);
            anonymousClass1.L$0 = (LifecycleOwner) obj;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Lifecycle.State state = Lifecycle.State.CREATED;
                C02511 c02511 = new C02511(this.$viewModel, this.$clockViewModel, this.$smartspaceViewModel, this.$log, this.$constraintLayout, this.$logger, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(lifecycleOwner);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c02511, this) == coroutine_suspended) {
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

    public static final void access$logConstraintSet(KeyguardBlueprintViewBinder keyguardBlueprintViewBinder, Logger logger, ConstraintSet constraintSet, KeyguardClockViewModel keyguardClockViewModel) {
        keyguardBlueprintViewBinder.getClass();
        ClockController clockController = (ClockController) keyguardClockViewModel.getCurrentClock().getValue();
        if (clockController == null) {
            return;
        }
        final int i = 0;
        Function1 function1 = new Function1() { // from class: com.android.systemui.keyguard.ui.binder.KeyguardBlueprintViewBinder$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                LogMessage logMessage = (LogMessage) obj;
                switch (i) {
                    case 0:
                        String visText = ClockLogger.Companion.getVisText(logMessage.getInt1());
                        String str1 = logMessage.getStr1();
                        String str2 = logMessage.getStr2();
                        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("applyCsToSmallClock: vis=", visText, "; alpha=", str1, "; scale=");
                        sbM.append(str2);
                        return sbM.toString();
                    case 1:
                        return Fragment$5$$ExternalSyntheticOutline0.m(logMessage.getStr2(), "; pivotX=", logMessage.getStr3(), ExifInterface$$ExternalSyntheticOutline1.m("applyCsToLargeClock: vis=", ClockLogger.Companion.getVisText(logMessage.getInt1()), "; alpha=", logMessage.getStr1(), "; scale="));
                    case 2:
                        return CursorUtil$$ExternalSyntheticOutline0.m("applyCsToSmartspaceDate: vis=", ClockLogger.Companion.getVisText(logMessage.getInt1()), "; alpha=", logMessage.getStr1());
                    case 3:
                        return CursorUtil$$ExternalSyntheticOutline0.m("applyCsToSmartspaceWeather: vis=", ClockLogger.Companion.getVisText(logMessage.getInt1()), "; alpha=", logMessage.getStr1());
                    case 4:
                        return CursorUtil$$ExternalSyntheticOutline0.m("applyCsToSmartspaceDateLarge: vis=", ClockLogger.Companion.getVisText(logMessage.getInt1()), "; alpha=", logMessage.getStr1());
                    default:
                        return CursorUtil$$ExternalSyntheticOutline0.m("applyCsToSmartspaceWeatherLarge: vis=", ClockLogger.Companion.getVisText(logMessage.getInt1()), "; alpha=", logMessage.getStr1());
                }
            }
        };
        LogLevel logLevel = LogLevel.INFO;
        LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), logLevel, function1, null);
        int lockscreen_clock_view_small = ClockViewIds.INSTANCE.getLOCKSCREEN_CLOCK_VIEW_SMALL();
        logMessageObtain.setInt1(constraintSet.getVisibility(lockscreen_clock_view_small));
        logMessageObtain.setStr1(String.valueOf(constraintSet.getConstraint(lockscreen_clock_view_small).propertySet.alpha));
        logMessageObtain.setStr2(String.valueOf(constraintSet.getConstraint(lockscreen_clock_view_small).transform.scaleX));
        logger.getBuffer().commit(logMessageObtain);
        final int i2 = 1;
        LogMessage logMessageObtain2 = logger.getBuffer().obtain(logger.getTag(), logLevel, new Function1() { // from class: com.android.systemui.keyguard.ui.binder.KeyguardBlueprintViewBinder$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                LogMessage logMessage = (LogMessage) obj;
                switch (i2) {
                    case 0:
                        String visText = ClockLogger.Companion.getVisText(logMessage.getInt1());
                        String str1 = logMessage.getStr1();
                        String str2 = logMessage.getStr2();
                        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("applyCsToSmallClock: vis=", visText, "; alpha=", str1, "; scale=");
                        sbM.append(str2);
                        return sbM.toString();
                    case 1:
                        return Fragment$5$$ExternalSyntheticOutline0.m(logMessage.getStr2(), "; pivotX=", logMessage.getStr3(), ExifInterface$$ExternalSyntheticOutline1.m("applyCsToLargeClock: vis=", ClockLogger.Companion.getVisText(logMessage.getInt1()), "; alpha=", logMessage.getStr1(), "; scale="));
                    case 2:
                        return CursorUtil$$ExternalSyntheticOutline0.m("applyCsToSmartspaceDate: vis=", ClockLogger.Companion.getVisText(logMessage.getInt1()), "; alpha=", logMessage.getStr1());
                    case 3:
                        return CursorUtil$$ExternalSyntheticOutline0.m("applyCsToSmartspaceWeather: vis=", ClockLogger.Companion.getVisText(logMessage.getInt1()), "; alpha=", logMessage.getStr1());
                    case 4:
                        return CursorUtil$$ExternalSyntheticOutline0.m("applyCsToSmartspaceDateLarge: vis=", ClockLogger.Companion.getVisText(logMessage.getInt1()), "; alpha=", logMessage.getStr1());
                    default:
                        return CursorUtil$$ExternalSyntheticOutline0.m("applyCsToSmartspaceWeatherLarge: vis=", ClockLogger.Companion.getVisText(logMessage.getInt1()), "; alpha=", logMessage.getStr1());
                }
            }
        }, null);
        int id = clockController.getLargeClock().getLayout().getViews().get(0).getId();
        logMessageObtain2.setInt1(constraintSet.getVisibility(id));
        logMessageObtain2.setStr1(String.valueOf(constraintSet.getConstraint(id).propertySet.alpha));
        logMessageObtain2.setStr2(String.valueOf(constraintSet.getConstraint(id).transform.scaleX));
        logMessageObtain2.setStr3(String.valueOf(constraintSet.getConstraint(id).transform.transformPivotX));
        logger.getBuffer().commit(logMessageObtain2);
        final int i3 = 2;
        LogMessage logMessageObtain3 = logger.getBuffer().obtain(logger.getTag(), logLevel, new Function1() { // from class: com.android.systemui.keyguard.ui.binder.KeyguardBlueprintViewBinder$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                LogMessage logMessage = (LogMessage) obj;
                switch (i3) {
                    case 0:
                        String visText = ClockLogger.Companion.getVisText(logMessage.getInt1());
                        String str1 = logMessage.getStr1();
                        String str2 = logMessage.getStr2();
                        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("applyCsToSmallClock: vis=", visText, "; alpha=", str1, "; scale=");
                        sbM.append(str2);
                        return sbM.toString();
                    case 1:
                        return Fragment$5$$ExternalSyntheticOutline0.m(logMessage.getStr2(), "; pivotX=", logMessage.getStr3(), ExifInterface$$ExternalSyntheticOutline1.m("applyCsToLargeClock: vis=", ClockLogger.Companion.getVisText(logMessage.getInt1()), "; alpha=", logMessage.getStr1(), "; scale="));
                    case 2:
                        return CursorUtil$$ExternalSyntheticOutline0.m("applyCsToSmartspaceDate: vis=", ClockLogger.Companion.getVisText(logMessage.getInt1()), "; alpha=", logMessage.getStr1());
                    case 3:
                        return CursorUtil$$ExternalSyntheticOutline0.m("applyCsToSmartspaceWeather: vis=", ClockLogger.Companion.getVisText(logMessage.getInt1()), "; alpha=", logMessage.getStr1());
                    case 4:
                        return CursorUtil$$ExternalSyntheticOutline0.m("applyCsToSmartspaceDateLarge: vis=", ClockLogger.Companion.getVisText(logMessage.getInt1()), "; alpha=", logMessage.getStr1());
                    default:
                        return CursorUtil$$ExternalSyntheticOutline0.m("applyCsToSmartspaceWeatherLarge: vis=", ClockLogger.Companion.getVisText(logMessage.getInt1()), "; alpha=", logMessage.getStr1());
                }
            }
        }, null);
        logMessageObtain3.setInt1(constraintSet.getVisibility(R.id.date_smartspace_view));
        logMessageObtain3.setStr1(String.valueOf(constraintSet.getConstraint(R.id.date_smartspace_view).propertySet.alpha));
        logger.getBuffer().commit(logMessageObtain3);
        final int i4 = 3;
        LogMessage logMessageObtain4 = logger.getBuffer().obtain(logger.getTag(), logLevel, new Function1() { // from class: com.android.systemui.keyguard.ui.binder.KeyguardBlueprintViewBinder$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                LogMessage logMessage = (LogMessage) obj;
                switch (i4) {
                    case 0:
                        String visText = ClockLogger.Companion.getVisText(logMessage.getInt1());
                        String str1 = logMessage.getStr1();
                        String str2 = logMessage.getStr2();
                        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("applyCsToSmallClock: vis=", visText, "; alpha=", str1, "; scale=");
                        sbM.append(str2);
                        return sbM.toString();
                    case 1:
                        return Fragment$5$$ExternalSyntheticOutline0.m(logMessage.getStr2(), "; pivotX=", logMessage.getStr3(), ExifInterface$$ExternalSyntheticOutline1.m("applyCsToLargeClock: vis=", ClockLogger.Companion.getVisText(logMessage.getInt1()), "; alpha=", logMessage.getStr1(), "; scale="));
                    case 2:
                        return CursorUtil$$ExternalSyntheticOutline0.m("applyCsToSmartspaceDate: vis=", ClockLogger.Companion.getVisText(logMessage.getInt1()), "; alpha=", logMessage.getStr1());
                    case 3:
                        return CursorUtil$$ExternalSyntheticOutline0.m("applyCsToSmartspaceWeather: vis=", ClockLogger.Companion.getVisText(logMessage.getInt1()), "; alpha=", logMessage.getStr1());
                    case 4:
                        return CursorUtil$$ExternalSyntheticOutline0.m("applyCsToSmartspaceDateLarge: vis=", ClockLogger.Companion.getVisText(logMessage.getInt1()), "; alpha=", logMessage.getStr1());
                    default:
                        return CursorUtil$$ExternalSyntheticOutline0.m("applyCsToSmartspaceWeatherLarge: vis=", ClockLogger.Companion.getVisText(logMessage.getInt1()), "; alpha=", logMessage.getStr1());
                }
            }
        }, null);
        logMessageObtain4.setInt1(constraintSet.getVisibility(R.id.weather_smartspace_view));
        logMessageObtain4.setStr1(String.valueOf(constraintSet.getConstraint(R.id.weather_smartspace_view).propertySet.alpha));
        logger.getBuffer().commit(logMessageObtain4);
        final int i5 = 4;
        LogMessage logMessageObtain5 = logger.getBuffer().obtain(logger.getTag(), logLevel, new Function1() { // from class: com.android.systemui.keyguard.ui.binder.KeyguardBlueprintViewBinder$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                LogMessage logMessage = (LogMessage) obj;
                switch (i5) {
                    case 0:
                        String visText = ClockLogger.Companion.getVisText(logMessage.getInt1());
                        String str1 = logMessage.getStr1();
                        String str2 = logMessage.getStr2();
                        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("applyCsToSmallClock: vis=", visText, "; alpha=", str1, "; scale=");
                        sbM.append(str2);
                        return sbM.toString();
                    case 1:
                        return Fragment$5$$ExternalSyntheticOutline0.m(logMessage.getStr2(), "; pivotX=", logMessage.getStr3(), ExifInterface$$ExternalSyntheticOutline1.m("applyCsToLargeClock: vis=", ClockLogger.Companion.getVisText(logMessage.getInt1()), "; alpha=", logMessage.getStr1(), "; scale="));
                    case 2:
                        return CursorUtil$$ExternalSyntheticOutline0.m("applyCsToSmartspaceDate: vis=", ClockLogger.Companion.getVisText(logMessage.getInt1()), "; alpha=", logMessage.getStr1());
                    case 3:
                        return CursorUtil$$ExternalSyntheticOutline0.m("applyCsToSmartspaceWeather: vis=", ClockLogger.Companion.getVisText(logMessage.getInt1()), "; alpha=", logMessage.getStr1());
                    case 4:
                        return CursorUtil$$ExternalSyntheticOutline0.m("applyCsToSmartspaceDateLarge: vis=", ClockLogger.Companion.getVisText(logMessage.getInt1()), "; alpha=", logMessage.getStr1());
                    default:
                        return CursorUtil$$ExternalSyntheticOutline0.m("applyCsToSmartspaceWeatherLarge: vis=", ClockLogger.Companion.getVisText(logMessage.getInt1()), "; alpha=", logMessage.getStr1());
                }
            }
        }, null);
        logMessageObtain5.setInt1(constraintSet.getVisibility(R.id.date_smartspace_view_large));
        logMessageObtain5.setStr1(String.valueOf(constraintSet.getConstraint(R.id.date_smartspace_view_large).propertySet.alpha));
        logger.getBuffer().commit(logMessageObtain5);
        final int i6 = 5;
        LogMessage logMessageObtain6 = logger.getBuffer().obtain(logger.getTag(), logLevel, new Function1() { // from class: com.android.systemui.keyguard.ui.binder.KeyguardBlueprintViewBinder$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                LogMessage logMessage = (LogMessage) obj;
                switch (i6) {
                    case 0:
                        String visText = ClockLogger.Companion.getVisText(logMessage.getInt1());
                        String str1 = logMessage.getStr1();
                        String str2 = logMessage.getStr2();
                        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("applyCsToSmallClock: vis=", visText, "; alpha=", str1, "; scale=");
                        sbM.append(str2);
                        return sbM.toString();
                    case 1:
                        return Fragment$5$$ExternalSyntheticOutline0.m(logMessage.getStr2(), "; pivotX=", logMessage.getStr3(), ExifInterface$$ExternalSyntheticOutline1.m("applyCsToLargeClock: vis=", ClockLogger.Companion.getVisText(logMessage.getInt1()), "; alpha=", logMessage.getStr1(), "; scale="));
                    case 2:
                        return CursorUtil$$ExternalSyntheticOutline0.m("applyCsToSmartspaceDate: vis=", ClockLogger.Companion.getVisText(logMessage.getInt1()), "; alpha=", logMessage.getStr1());
                    case 3:
                        return CursorUtil$$ExternalSyntheticOutline0.m("applyCsToSmartspaceWeather: vis=", ClockLogger.Companion.getVisText(logMessage.getInt1()), "; alpha=", logMessage.getStr1());
                    case 4:
                        return CursorUtil$$ExternalSyntheticOutline0.m("applyCsToSmartspaceDateLarge: vis=", ClockLogger.Companion.getVisText(logMessage.getInt1()), "; alpha=", logMessage.getStr1());
                    default:
                        return CursorUtil$$ExternalSyntheticOutline0.m("applyCsToSmartspaceWeatherLarge: vis=", ClockLogger.Companion.getVisText(logMessage.getInt1()), "; alpha=", logMessage.getStr1());
                }
            }
        }, null);
        logMessageObtain6.setInt1(constraintSet.getVisibility(R.id.weather_smartspace_view_large));
        logMessageObtain6.setStr1(String.valueOf(constraintSet.getConstraint(R.id.weather_smartspace_view_large).propertySet.alpha));
        logger.getBuffer().commit(logMessageObtain6);
    }

    public static final void access$manuallySetDateWeatherConstraintsOnConstraintLayout(KeyguardBlueprintViewBinder keyguardBlueprintViewBinder, ConstraintSet constraintSet, ConstraintLayout constraintLayout) {
        keyguardBlueprintViewBinder.getClass();
        Iterator it = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.id.date_smartspace_view), Integer.valueOf(R.id.date_smartspace_view_large)}).iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            View viewById = constraintLayout.getViewById(iIntValue);
            if (viewById != null) {
                viewById.setVisibility(constraintSet.getVisibility(iIntValue));
            }
            View viewById2 = constraintLayout.getViewById(iIntValue);
            if (viewById2 != null) {
                viewById2.setAlpha(constraintSet.getConstraint(iIntValue).propertySet.alpha);
            }
        }
    }

    public static final void bind(ConstraintLayout constraintLayout, KeyguardBlueprintViewModel keyguardBlueprintViewModel, KeyguardClockViewModel keyguardClockViewModel, KeyguardSmartspaceViewModel keyguardSmartspaceViewModel, LogBuffer logBuffer) {
        RepeatWhenAttachedKt.repeatWhenAttached$default(constraintLayout, null, new AnonymousClass1(keyguardBlueprintViewModel, keyguardClockViewModel, keyguardSmartspaceViewModel, logBuffer, constraintLayout, new Logger(logBuffer, TAG), null), 3);
    }
}
