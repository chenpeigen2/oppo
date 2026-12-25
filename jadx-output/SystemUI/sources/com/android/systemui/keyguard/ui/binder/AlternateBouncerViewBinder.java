package com.android.systemui.keyguard.ui.binder;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.keyguard.AuthKeyguardMessageArea;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.android.systemui.CoreStartable;
import com.android.systemui.R;
import com.android.systemui.deviceentry.ui.binder.UdfpsAccessibilityOverlayBinder;
import com.android.systemui.deviceentry.ui.view.UdfpsAccessibilityOverlay;
import com.android.systemui.deviceentry.ui.viewmodel.UdfpsAccessibilityOverlayViewModel;
import com.android.systemui.keyguard.ui.SwipeUpAnywhereGestureHandler;
import com.android.systemui.keyguard.ui.view.AlternateBouncerWindowViewLayoutParams;
import com.android.systemui.keyguard.ui.view.DeviceEntryIconView;
import com.android.systemui.keyguard.ui.viewmodel.AlternateBouncerDependencies;
import com.android.systemui.keyguard.ui.viewmodel.AlternateBouncerUdfpsIconViewModel;
import com.android.systemui.keyguard.ui.viewmodel.AlternateBouncerViewModel;
import com.android.systemui.keyguard.ui.viewmodel.AlternateBouncerWindowViewModel;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.log.TouchHandlingViewLogger;
import com.android.systemui.scrim.ScrimView;
import com.android.systemui.statusbar.gesture.TapGestureDetector;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AlternateBouncerViewBinder implements CoreStartable {
    public static final Companion Companion = new Companion();
    private static final String TAG = "AlternateBouncerViewBinder";
    private static final String swipeTag = "AlternateBouncer-SWIPE";
    private static final String tapTag = "AlternateBouncer-TAP";
    private final Lazy alternateBouncerDependencies;
    private ConstraintLayout alternateBouncerView;
    private final Lazy alternateBouncerWindowViewModel;
    private final CoroutineScope applicationScope;
    private final Lazy layoutInflater;
    private final AlternateBouncerViewBinder$onAttachAddBackGestureHandler$1 onAttachAddBackGestureHandler;
    private final Lazy windowManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.ui.binder.AlternateBouncerViewBinder$bind$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ AlternateBouncerDependencies $alternateBouncerDependencies;
        final /* synthetic */ ScrimView $scrim;
        final /* synthetic */ SwipeUpAnywhereGestureHandler $swipeUpAnywhereGestureHandler;
        final /* synthetic */ TapGestureDetector $tapGestureDetector;
        final /* synthetic */ AlternateBouncerViewModel $viewModel;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.keyguard.ui.binder.AlternateBouncerViewBinder$bind$1$1, reason: invalid class name and collision with other inner class name */
        final class C02331 extends SuspendLambda implements Function2 {
            final /* synthetic */ AlternateBouncerDependencies $alternateBouncerDependencies;
            final /* synthetic */ ScrimView $scrim;
            final /* synthetic */ SwipeUpAnywhereGestureHandler $swipeUpAnywhereGestureHandler;
            final /* synthetic */ TapGestureDetector $tapGestureDetector;
            final /* synthetic */ AlternateBouncerViewModel $viewModel;
            private /* synthetic */ Object L$0;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.keyguard.ui.binder.AlternateBouncerViewBinder$bind$1$1$1, reason: invalid class name and collision with other inner class name */
            final class C02341 extends SuspendLambda implements Function2 {
                final /* synthetic */ AlternateBouncerViewModel $viewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C02341(AlternateBouncerViewModel alternateBouncerViewModel, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = alternateBouncerViewModel;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C02341(this.$viewModel, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C02341) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    int i2 = 1;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow strongFaceAuthLockout = this.$viewModel.getStrongFaceAuthLockout();
                        AlternateBouncerViewModel alternateBouncerViewModel = this.$viewModel;
                        C14151.C02381 c02381 = new C14151.C02381(i2);
                        c02381.this$0 = alternateBouncerViewModel;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (strongFaceAuthLockout.collect(c02381, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.keyguard.ui.binder.AlternateBouncerViewBinder$bind$1$1$2, reason: invalid class name */
            final class AnonymousClass2 extends SuspendLambda implements Function2 {
                final /* synthetic */ AlternateBouncerDependencies $alternateBouncerDependencies;
                final /* synthetic */ SwipeUpAnywhereGestureHandler $swipeUpAnywhereGestureHandler;
                final /* synthetic */ TapGestureDetector $tapGestureDetector;
                final /* synthetic */ AlternateBouncerViewModel $viewModel;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.keyguard.ui.binder.AlternateBouncerViewBinder$bind$1$1$2$1, reason: invalid class name and collision with other inner class name */
                public final class C02351 implements FlowCollector {
                    public /* synthetic */ Object $alternateBouncerDependencies;
                    public final /* synthetic */ int $r8$classId;
                    public /* synthetic */ Object $swipeUpAnywhereGestureHandler;
                    public /* synthetic */ Object $tapGestureDetector;
                    public /* synthetic */ Object $viewModel;

                    public /* synthetic */ C02351(int i) {
                        this.$r8$classId = i;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        switch (this.$r8$classId) {
                            case 0:
                                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                                TapGestureDetector tapGestureDetector = (TapGestureDetector) this.$tapGestureDetector;
                                AlternateBouncerViewModel alternateBouncerViewModel = (AlternateBouncerViewModel) this.$viewModel;
                                AlternateBouncerDependencies alternateBouncerDependencies = (AlternateBouncerDependencies) this.$alternateBouncerDependencies;
                                SwipeUpAnywhereGestureHandler swipeUpAnywhereGestureHandler = (SwipeUpAnywhereGestureHandler) this.$swipeUpAnywhereGestureHandler;
                                if (zBooleanValue) {
                                    AlternateBouncerViewBinder$bind$1$1$$ExternalSyntheticLambda0 alternateBouncerViewBinder$bind$1$1$$ExternalSyntheticLambda0 = new AlternateBouncerViewBinder$bind$1$1$$ExternalSyntheticLambda0(1);
                                    alternateBouncerViewBinder$bind$1$1$$ExternalSyntheticLambda0.f$0 = alternateBouncerDependencies;
                                    alternateBouncerViewBinder$bind$1$1$$ExternalSyntheticLambda0.f$1 = alternateBouncerViewModel;
                                    VarHandle.storeStoreFence();
                                    swipeUpAnywhereGestureHandler.addOnGestureDetectedCallback(AlternateBouncerViewBinder.swipeTag, alternateBouncerViewBinder$bind$1$1$$ExternalSyntheticLambda0);
                                    AlternateBouncerViewBinder$bind$1$1$$ExternalSyntheticLambda0 alternateBouncerViewBinder$bind$1$1$$ExternalSyntheticLambda02 = new AlternateBouncerViewBinder$bind$1$1$$ExternalSyntheticLambda0(2);
                                    alternateBouncerViewBinder$bind$1$1$$ExternalSyntheticLambda02.f$0 = alternateBouncerDependencies;
                                    alternateBouncerViewBinder$bind$1$1$$ExternalSyntheticLambda02.f$1 = alternateBouncerViewModel;
                                    VarHandle.storeStoreFence();
                                    tapGestureDetector.addOnGestureDetectedCallback(AlternateBouncerViewBinder.tapTag, alternateBouncerViewBinder$bind$1$1$$ExternalSyntheticLambda02);
                                } else {
                                    swipeUpAnywhereGestureHandler.removeOnGestureDetectedCallback(AlternateBouncerViewBinder.swipeTag);
                                    tapGestureDetector.removeOnGestureDetectedCallback(AlternateBouncerViewBinder.tapTag);
                                }
                                break;
                            default:
                                AlternateBouncerUdfpsIconViewModel.IconLocation iconLocation = (AlternateBouncerUdfpsIconViewModel.IconLocation) obj;
                                ConstraintLayout constraintLayout = (ConstraintLayout) this.$swipeUpAnywhereGestureHandler;
                                if (constraintLayout.getViewById(R.id.alternate_bouncer_udfps_accessibility_overlay) == null) {
                                    UdfpsAccessibilityOverlay udfpsAccessibilityOverlay = new UdfpsAccessibilityOverlay(constraintLayout.getContext(), null);
                                    udfpsAccessibilityOverlay.setId(R.id.alternate_bouncer_udfps_accessibility_overlay);
                                    constraintLayout.addView(udfpsAccessibilityOverlay);
                                    UdfpsAccessibilityOverlayBinder.bind(udfpsAccessibilityOverlay, (UdfpsAccessibilityOverlayViewModel) ((Lazy) this.$tapGestureDetector).get());
                                }
                                if (constraintLayout.getViewById(R.id.alternate_bouncer_udfps_icon_view) == null) {
                                    DeviceEntryIconView deviceEntryIconView = new DeviceEntryIconView(constraintLayout.getContext(), null, 0, (TouchHandlingViewLogger) this.$alternateBouncerDependencies, 4);
                                    deviceEntryIconView.setId(R.id.alternate_bouncer_udfps_icon_view);
                                    deviceEntryIconView.setContentDescription(deviceEntryIconView.getContext().getResources().getString(R.string.accessibility_fingerprint_label));
                                    constraintLayout.addView(deviceEntryIconView);
                                    AlternateBouncerUdfpsViewBinder.bind(deviceEntryIconView, (AlternateBouncerUdfpsIconViewModel) this.$viewModel);
                                }
                                ConstraintSet constraintSet = new ConstraintSet();
                                constraintSet.clone(constraintLayout);
                                constraintSet.constrainWidth(R.id.alternate_bouncer_udfps_icon_view, iconLocation.getWidth());
                                constraintSet.constrainHeight(R.id.alternate_bouncer_udfps_icon_view, iconLocation.getHeight());
                                constraintSet.connect(R.id.alternate_bouncer_udfps_icon_view, 3, 0, 3, iconLocation.getTop());
                                constraintSet.connect(R.id.alternate_bouncer_udfps_icon_view, 6, 0, 6, iconLocation.getLeft());
                                constraintSet.constrainWidth(R.id.alternate_bouncer_udfps_accessibility_overlay, -1);
                                constraintSet.constrainHeight(R.id.alternate_bouncer_udfps_accessibility_overlay, -1);
                                constraintSet.applyTo(constraintLayout);
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(AlternateBouncerViewModel alternateBouncerViewModel, SwipeUpAnywhereGestureHandler swipeUpAnywhereGestureHandler, TapGestureDetector tapGestureDetector, AlternateBouncerDependencies alternateBouncerDependencies, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = alternateBouncerViewModel;
                    this.$swipeUpAnywhereGestureHandler = swipeUpAnywhereGestureHandler;
                    this.$tapGestureDetector = tapGestureDetector;
                    this.$alternateBouncerDependencies = alternateBouncerDependencies;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass2(this.$viewModel, this.$swipeUpAnywhereGestureHandler, this.$tapGestureDetector, this.$alternateBouncerDependencies, continuation);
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
                        Flow registerForDismissGestures = this.$viewModel.getRegisterForDismissGestures();
                        SwipeUpAnywhereGestureHandler swipeUpAnywhereGestureHandler = this.$swipeUpAnywhereGestureHandler;
                        TapGestureDetector tapGestureDetector = this.$tapGestureDetector;
                        AlternateBouncerDependencies alternateBouncerDependencies = this.$alternateBouncerDependencies;
                        AlternateBouncerViewModel alternateBouncerViewModel = this.$viewModel;
                        C02351 c02351 = new C02351(0);
                        c02351.$swipeUpAnywhereGestureHandler = swipeUpAnywhereGestureHandler;
                        c02351.$tapGestureDetector = tapGestureDetector;
                        c02351.$alternateBouncerDependencies = alternateBouncerDependencies;
                        c02351.$viewModel = alternateBouncerViewModel;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (registerForDismissGestures.collect(c02351, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.keyguard.ui.binder.AlternateBouncerViewBinder$bind$1$1$4, reason: invalid class name */
            final class AnonymousClass4 extends SuspendLambda implements Function2 {
                final /* synthetic */ ScrimView $scrim;
                final /* synthetic */ AlternateBouncerViewModel $viewModel;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.keyguard.ui.binder.AlternateBouncerViewBinder$bind$1$1$4$1, reason: invalid class name and collision with other inner class name */
                public final class C02361 implements FlowCollector {
                    public final /* synthetic */ int $r8$classId;
                    public /* synthetic */ ScrimView $scrim;

                    public /* synthetic */ C02361(int i) {
                        this.$r8$classId = i;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        switch (this.$r8$classId) {
                            case 0:
                                this.$scrim.setViewAlpha(((Number) obj).floatValue());
                                break;
                            default:
                                this.$scrim.setTint(((Number) obj).intValue());
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass4(AlternateBouncerViewModel alternateBouncerViewModel, ScrimView scrimView, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = alternateBouncerViewModel;
                    this.$scrim = scrimView;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass4(this.$viewModel, this.$scrim, continuation);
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
                        Flow scrimAlpha = this.$viewModel.getScrimAlpha();
                        ScrimView scrimView = this.$scrim;
                        C02361 c02361 = new C02361(0);
                        c02361.$scrim = scrimView;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (scrimAlpha.collect(c02361, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.keyguard.ui.binder.AlternateBouncerViewBinder$bind$1$1$5, reason: invalid class name */
            final class AnonymousClass5 extends SuspendLambda implements Function2 {
                final /* synthetic */ ScrimView $scrim;
                final /* synthetic */ AlternateBouncerViewModel $viewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass5(AlternateBouncerViewModel alternateBouncerViewModel, ScrimView scrimView, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = alternateBouncerViewModel;
                    this.$scrim = scrimView;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass5(this.$viewModel, this.$scrim, continuation);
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
                        Flow scrimColor = this.$viewModel.getScrimColor();
                        ScrimView scrimView = this.$scrim;
                        AnonymousClass4.C02361 c02361 = new AnonymousClass4.C02361(i2);
                        c02361.$scrim = scrimView;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (scrimColor.collect(c02361, this) == coroutine_suspended) {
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
            public C02331(AlternateBouncerViewModel alternateBouncerViewModel, SwipeUpAnywhereGestureHandler swipeUpAnywhereGestureHandler, TapGestureDetector tapGestureDetector, AlternateBouncerDependencies alternateBouncerDependencies, ScrimView scrimView, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = alternateBouncerViewModel;
                this.$swipeUpAnywhereGestureHandler = swipeUpAnywhereGestureHandler;
                this.$tapGestureDetector = tapGestureDetector;
                this.$alternateBouncerDependencies = alternateBouncerDependencies;
                this.$scrim = scrimView;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C02331 c02331 = new C02331(this.$viewModel, this.$swipeUpAnywhereGestureHandler, this.$tapGestureDetector, this.$alternateBouncerDependencies, this.$scrim, continuation);
                c02331.L$0 = obj;
                return c02331;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C02331) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                CoroutineTracingKt.launchTraced$default(coroutineScope, "AlternateBouncerViewBinder#viewModel.strongFaceAuthLockout", null, null, new C02341(this.$viewModel, null), 6);
                Job jobLaunchTraced$default = CoroutineTracingKt.launchTraced$default(coroutineScope, "AlternateBouncerViewBinder#viewModel.registerForDismissGestures", null, null, new AnonymousClass2(this.$viewModel, this.$swipeUpAnywhereGestureHandler, this.$tapGestureDetector, this.$alternateBouncerDependencies, null), 6);
                SwipeUpAnywhereGestureHandler swipeUpAnywhereGestureHandler = this.$swipeUpAnywhereGestureHandler;
                TapGestureDetector tapGestureDetector = this.$tapGestureDetector;
                AlternateBouncerViewBinder$bind$1$1$$ExternalSyntheticLambda0 alternateBouncerViewBinder$bind$1$1$$ExternalSyntheticLambda0 = new AlternateBouncerViewBinder$bind$1$1$$ExternalSyntheticLambda0(0);
                alternateBouncerViewBinder$bind$1$1$$ExternalSyntheticLambda0.f$0 = swipeUpAnywhereGestureHandler;
                alternateBouncerViewBinder$bind$1$1$$ExternalSyntheticLambda0.f$1 = tapGestureDetector;
                VarHandle.storeStoreFence();
                jobLaunchTraced$default.invokeOnCompletion(alternateBouncerViewBinder$bind$1$1$$ExternalSyntheticLambda0);
                CoroutineTracingKt.launchTraced$default(coroutineScope, "AlternateBouncerViewBinder#viewModel.scrimAlpha", null, null, new AnonymousClass4(this.$viewModel, this.$scrim, null), 6);
                CoroutineTracingKt.launchTraced$default(coroutineScope, "AlternateBouncerViewBinder#viewModel.scrimColor", null, null, new AnonymousClass5(this.$viewModel, this.$scrim, null), 6);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AlternateBouncerViewModel alternateBouncerViewModel, SwipeUpAnywhereGestureHandler swipeUpAnywhereGestureHandler, TapGestureDetector tapGestureDetector, AlternateBouncerDependencies alternateBouncerDependencies, ScrimView scrimView, Continuation continuation) {
            super(3, continuation);
            this.$viewModel = alternateBouncerViewModel;
            this.$swipeUpAnywhereGestureHandler = swipeUpAnywhereGestureHandler;
            this.$tapGestureDetector = tapGestureDetector;
            this.$alternateBouncerDependencies = alternateBouncerDependencies;
            this.$scrim = scrimView;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$viewModel, this.$swipeUpAnywhereGestureHandler, this.$tapGestureDetector, this.$alternateBouncerDependencies, this.$scrim, (Continuation) obj3);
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
                Lifecycle.State state = Lifecycle.State.STARTED;
                C02331 c02331 = new C02331(this.$viewModel, this.$swipeUpAnywhereGestureHandler, this.$tapGestureDetector, this.$alternateBouncerDependencies, this.$scrim, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(lifecycleOwner);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c02331, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.keyguard.ui.binder.AlternateBouncerViewBinder$start$1, reason: invalid class name and case insensitive filesystem */
    final class C14151 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.keyguard.ui.binder.AlternateBouncerViewBinder$start$1$1, reason: invalid class name and collision with other inner class name */
        public final class C02381 implements FlowCollector {
            public final /* synthetic */ int $r8$classId;
            public /* synthetic */ Object this$0;

            public /* synthetic */ C02381(int i) {
                this.$r8$classId = i;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                switch (this.$r8$classId) {
                    case 0:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        BluetoothUtils$$ExternalSyntheticOutline0.m("alternateBouncerWindowRequired=", AlternateBouncerViewBinder.TAG, zBooleanValue);
                        AlternateBouncerViewBinder alternateBouncerViewBinder = (AlternateBouncerViewBinder) this.this$0;
                        if (zBooleanValue) {
                            AlternateBouncerViewBinder.access$addViewToWindowManager(alternateBouncerViewBinder);
                            ConstraintLayout constraintLayout = alternateBouncerViewBinder.alternateBouncerView;
                            constraintLayout.getClass();
                            ((ScrimView) constraintLayout.requireViewById(R.id.alternate_bouncer_scrim)).setViewAlpha(0.0f);
                            ConstraintLayout constraintLayout2 = alternateBouncerViewBinder.alternateBouncerView;
                            constraintLayout2.getClass();
                            alternateBouncerViewBinder.bind(constraintLayout2, (AlternateBouncerDependencies) alternateBouncerViewBinder.alternateBouncerDependencies.get());
                        } else {
                            AlternateBouncerViewBinder.access$removeViewFromWindowManager(alternateBouncerViewBinder);
                            ((AlternateBouncerDependencies) alternateBouncerViewBinder.alternateBouncerDependencies.get()).getViewModel().onRemovedFromWindow();
                        }
                        break;
                    default:
                        ((AlternateBouncerViewModel) this.this$0).onStrongFaceAuthLockout();
                        break;
                }
                return Unit.INSTANCE;
            }
        }

        public C14151(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AlternateBouncerViewBinder.this.new C14151(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C14151) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow alternateBouncerWindowRequired = ((AlternateBouncerWindowViewModel) AlternateBouncerViewBinder.this.alternateBouncerWindowViewModel.get()).getAlternateBouncerWindowRequired();
                AlternateBouncerViewBinder alternateBouncerViewBinder = AlternateBouncerViewBinder.this;
                C02381 c02381 = new C02381(0);
                c02381.this$0 = alternateBouncerViewBinder;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (alternateBouncerWindowRequired.collect(c02381, this) == coroutine_suspended) {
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

    public AlternateBouncerViewBinder(CoroutineScope coroutineScope, Lazy lazy, Lazy lazy2, Lazy lazy3, Lazy lazy4) {
        this.applicationScope = coroutineScope;
        this.alternateBouncerWindowViewModel = lazy;
        this.alternateBouncerDependencies = lazy2;
        this.windowManager = lazy3;
        this.layoutInflater = lazy4;
        AlternateBouncerViewBinder$onAttachAddBackGestureHandler$1 alternateBouncerViewBinder$onAttachAddBackGestureHandler$1 = new AlternateBouncerViewBinder$onAttachAddBackGestureHandler$1();
        AlternateBouncerViewBinder$onAttachAddBackGestureHandler$1$onBackInvokedCallback$1 alternateBouncerViewBinder$onAttachAddBackGestureHandler$1$onBackInvokedCallback$1 = new AlternateBouncerViewBinder$onAttachAddBackGestureHandler$1$onBackInvokedCallback$1();
        alternateBouncerViewBinder$onAttachAddBackGestureHandler$1$onBackInvokedCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        alternateBouncerViewBinder$onAttachAddBackGestureHandler$1.onBackInvokedCallback = alternateBouncerViewBinder$onAttachAddBackGestureHandler$1$onBackInvokedCallback$1;
        VarHandle.storeStoreFence();
        this.onAttachAddBackGestureHandler = alternateBouncerViewBinder$onAttachAddBackGestureHandler$1;
    }

    public static final void access$addViewToWindowManager(AlternateBouncerViewBinder alternateBouncerViewBinder) {
        if (alternateBouncerViewBinder.alternateBouncerView != null) {
            return;
        }
        alternateBouncerViewBinder.alternateBouncerView = (ConstraintLayout) ((LayoutInflater) alternateBouncerViewBinder.layoutInflater.get()).inflate(R.layout.alternate_bouncer, (ViewGroup) null, false);
        Log.d(TAG, "Adding alternate bouncer view");
        ((WindowManager) alternateBouncerViewBinder.windowManager.get()).addView(alternateBouncerViewBinder.alternateBouncerView, AlternateBouncerWindowViewLayoutParams.INSTANCE.getLayoutParams());
        ConstraintLayout constraintLayout = alternateBouncerViewBinder.alternateBouncerView;
        constraintLayout.getClass();
        constraintLayout.addOnAttachStateChangeListener(alternateBouncerViewBinder.onAttachAddBackGestureHandler);
    }

    public static final void access$removeViewFromWindowManager(AlternateBouncerViewBinder alternateBouncerViewBinder) {
        ConstraintLayout constraintLayout = alternateBouncerViewBinder.alternateBouncerView;
        if (constraintLayout != null) {
            alternateBouncerViewBinder.alternateBouncerView = null;
            if (constraintLayout.isAttachedToWindow()) {
                constraintLayout.removeOnAttachStateChangeListener(alternateBouncerViewBinder.onAttachAddBackGestureHandler);
                Log.d(TAG, "Removing alternate bouncer view immediately");
                ((WindowManager) alternateBouncerViewBinder.windowManager.get()).removeView(constraintLayout);
            } else {
                AlternateBouncerViewBinder$removeViewFromWindowManager$1$1 alternateBouncerViewBinder$removeViewFromWindowManager$1$1 = new AlternateBouncerViewBinder$removeViewFromWindowManager$1$1();
                alternateBouncerViewBinder$removeViewFromWindowManager$1$1.$it = constraintLayout;
                alternateBouncerViewBinder$removeViewFromWindowManager$1$1.this$0 = alternateBouncerViewBinder;
                VarHandle.storeStoreFence();
                constraintLayout.addOnAttachStateChangeListener(alternateBouncerViewBinder$removeViewFromWindowManager$1$1);
            }
        }
    }

    public final void bind(ConstraintLayout constraintLayout, AlternateBouncerDependencies alternateBouncerDependencies) {
        RepeatWhenAttachedKt.repeatWhenAttached$default(constraintLayout, null, new AlternateBouncerViewBinder$optionallyAddUdfpsViews$1(alternateBouncerDependencies.getUdfpsIconViewModel(), constraintLayout, alternateBouncerDependencies.getUdfpsAccessibilityOverlayViewModel(), alternateBouncerDependencies.getLogger(), null), 3);
        AlternateBouncerMessageAreaViewBinder.bind((AuthKeyguardMessageArea) constraintLayout.requireViewById(R.id.alternate_bouncer_message_area), alternateBouncerDependencies.getMessageAreaViewModel());
        RepeatWhenAttachedKt.repeatWhenAttached$default(constraintLayout, null, new AnonymousClass1(alternateBouncerDependencies.getViewModel(), alternateBouncerDependencies.getSwipeUpAnywhereGestureHandler(), alternateBouncerDependencies.getTapGestureDetector(), alternateBouncerDependencies, (ScrimView) constraintLayout.requireViewById(R.id.alternate_bouncer_scrim), null), 3);
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        CoroutineTracingKt.launchTraced$default(this.applicationScope, "AlternateBouncerViewBinder#alternateBouncerWindowViewModel", null, null, new C14151(null), 6);
    }
}
