package com.android.systemui.keyguard.ui.binder;

import android.annotation.SuppressLint;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.keyguard.AuthInteractionProperties;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.R;
import com.android.systemui.common.ui.ConfigurationState;
import com.android.systemui.common.ui.view.ViewExtKt;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryHapticsInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.StateToValue;
import com.android.systemui.keyguard.ui.view.layout.blueprints.transitions.IntraBlueprintTransition;
import com.android.systemui.keyguard.ui.view.layout.sections.AodPromotedNotificationSection;
import com.android.systemui.keyguard.ui.viewmodel.BurnInParameters;
import com.android.systemui.keyguard.ui.viewmodel.BurnInScaleViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardBlueprintViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardRootViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardSmartspaceViewModel;
import com.android.systemui.keyguard.ui.viewmodel.TransitionData;
import com.android.systemui.keyguard.ui.viewmodel.ViewStateAccessor;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.Logger;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockViewIds;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.statusbar.CrossFadeHelper;
import com.android.systemui.statusbar.VibratorHelper;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import com.android.systemui.util.kotlin.DisposableHandles;
import com.android.systemui.util.ui.AnimatedValue;
import com.google.android.msdl.data.model.MSDLToken;
import com.google.android.msdl.domain.MSDLPlayer;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyguardRootViewBinder {
    private static final String TAG = "KeyguardRootViewBinder";
    private static final AuthInteractionProperties authInteractionProperties;
    private static final Set<Integer> authUiIds;
    public static final int bcSmartspaceId;
    public static final int deviceEntryIcon;
    public static final int endButton;
    public static final int indicationArea;
    public static final int largeClockDateId;
    public static final int largeClockId;
    public static final int nsslPlaceholderId;
    public static final int startButton;
    public static final KeyguardRootViewBinder INSTANCE = new KeyguardRootViewBinder();
    public static final int aodPromotedNotificationId = AodPromotedNotificationSection.Companion.getViewId();
    public static final int aodNotificationIconContainerId = R.id.aod_notification_icon_container;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public final class OnLayoutChange implements View.OnLayoutChangeListener {
        private final KeyguardBlueprintViewModel blueprintViewModel;
        private final MutableStateFlow burnInParams;
        private final Map<Integer, View> childViews;
        private final Logger logger;
        private TransitionData prevTransition;
        private final KeyguardSmartspaceViewModel smartspaceViewModel;
        private final KeyguardRootViewModel viewModel;

        /* JADX WARN: Multi-variable type inference failed */
        public OnLayoutChange(KeyguardRootViewModel keyguardRootViewModel, KeyguardBlueprintViewModel keyguardBlueprintViewModel, KeyguardSmartspaceViewModel keyguardSmartspaceViewModel, Map<Integer, ? extends View> map, MutableStateFlow mutableStateFlow, Logger logger) {
            this.viewModel = keyguardRootViewModel;
            this.blueprintViewModel = keyguardBlueprintViewModel;
            this.smartspaceViewModel = keyguardSmartspaceViewModel;
            this.childViews = map;
            this.burnInParams = mutableStateFlow;
            this.logger = logger;
        }

        public final TransitionData getPrevTransition() {
            return this.prevTransition;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            Object value;
            KeyguardRootViewBinder$OnLayoutChange$$ExternalSyntheticLambda0 keyguardRootViewBinder$OnLayoutChange$$ExternalSyntheticLambda0;
            int iIntValue = ((Number) this.smartspaceViewModel.getBcSmartspaceVisibility().getValue()).intValue();
            View view2 = this.childViews.get(Integer.valueOf(KeyguardRootViewBinder.bcSmartspaceId));
            boolean z = iIntValue != (view2 != null ? view2.getVisibility() : 8);
            if (this.childViews.get(Integer.valueOf(KeyguardRootViewBinder.nsslPlaceholderId)) != null) {
                TransitionData transitionData = (TransitionData) this.blueprintViewModel.getCurrentTransition().getValue();
                boolean z2 = transitionData != null && transitionData.getConfig().getType().getAnimateNotifChanges();
                if (Intrinsics.areEqual(this.prevTransition, transitionData) && z2 && !z) {
                    Logger.w$default(this.logger, "Skipping onNotificationContainerBoundsChanged during transition", null, 2, null);
                    return;
                } else {
                    this.prevTransition = transitionData;
                    this.viewModel.onNotificationContainerBoundsChanged(r2.getTop(), r2.getBottom(), z2 || z);
                }
            }
            Iterator<T> it = this.childViews.entrySet().iterator();
            int iMin = Integer.MAX_VALUE;
            while (it.hasNext()) {
                View view3 = (View) ((Map.Entry) it.next()).getValue();
                int id = view3.getId();
                KeyguardRootViewBinder keyguardRootViewBinder = KeyguardRootViewBinder.INSTANCE;
                iMin = Math.min(iMin, (id == R.id.burn_in_layer || view3.getVisibility() != 0 || view3.getWidth() <= 0 || view3.getHeight() <= 0) ? Integer.MAX_VALUE : view3.getTop());
            }
            if (iMin != ((Number) ((BurnInParameters) this.burnInParams.getValue()).getMinViewY().invoke()).intValue()) {
                MutableStateFlow mutableStateFlow = this.burnInParams;
                do {
                    value = mutableStateFlow.getValue();
                    keyguardRootViewBinder$OnLayoutChange$$ExternalSyntheticLambda0 = new KeyguardRootViewBinder$OnLayoutChange$$ExternalSyntheticLambda0();
                    keyguardRootViewBinder$OnLayoutChange$$ExternalSyntheticLambda0.f$0 = iMin;
                    VarHandle.storeStoreFence();
                } while (!((StateFlowImpl) mutableStateFlow).compareAndSet(value, BurnInParameters.copy$default((BurnInParameters) value, null, keyguardRootViewBinder$OnLayoutChange$$ExternalSyntheticLambda0, null, null, 13)));
            }
        }

        public final void setPrevTransition(TransitionData transitionData) {
            this.prevTransition = transitionData;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardRootViewBinder$bind$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnTouchListener {
        public /* synthetic */ FalsingManager $falsingManager;
        public /* synthetic */ KeyguardRootViewModel $viewModel;

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            FalsingManager falsingManager = this.$falsingManager;
            if (falsingManager != null && !falsingManager.isFalseTap(1)) {
                this.$viewModel.setRootViewLastTapPosition(new Point((int) motionEvent.getX(), (int) motionEvent.getY()));
            }
            return false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardRootViewBinder$bind$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function3 {
        final /* synthetic */ Map<Integer, View> $childViews;
        final /* synthetic */ DeviceEntryHapticsInteractor $deviceEntryHapticsInteractor;
        final /* synthetic */ KeyguardUpdateMonitor $keyguardUpdateMonitor;
        final /* synthetic */ MSDLPlayer $msdlPlayer;
        final /* synthetic */ VibratorHelper $vibratorHelper;
        final /* synthetic */ ViewGroup $view;
        final /* synthetic */ KeyguardRootViewModel $viewModel;
        final /* synthetic */ ViewStateAccessor $viewState;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardRootViewBinder$bind$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ Map<Integer, View> $childViews;
            final /* synthetic */ DeviceEntryHapticsInteractor $deviceEntryHapticsInteractor;
            final /* synthetic */ KeyguardUpdateMonitor $keyguardUpdateMonitor;
            final /* synthetic */ MSDLPlayer $msdlPlayer;
            final /* synthetic */ VibratorHelper $vibratorHelper;
            final /* synthetic */ ViewGroup $view;
            final /* synthetic */ KeyguardRootViewModel $viewModel;
            final /* synthetic */ ViewStateAccessor $viewState;
            private /* synthetic */ Object L$0;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardRootViewBinder$bind$2$1$1, reason: invalid class name and collision with other inner class name */
            /* loaded from: classes6.dex */
            final class C02791 extends SuspendLambda implements Function2 {
                final /* synthetic */ DeviceEntryHapticsInteractor $deviceEntryHapticsInteractor;
                final /* synthetic */ MSDLPlayer $msdlPlayer;
                final /* synthetic */ VibratorHelper $vibratorHelper;
                final /* synthetic */ ViewGroup $view;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardRootViewBinder$bind$2$1$1$1, reason: invalid class name and collision with other inner class name */
                /* loaded from: classes3.dex */
                public final class C02801 implements FlowCollector {
                    public /* synthetic */ Object $msdlPlayer;
                    public final /* synthetic */ int $r8$classId;

                    public /* synthetic */ C02801(int i) {
                        this.$r8$classId = i;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        switch (this.$r8$classId) {
                            case 0:
                                MSDLPlayer mSDLPlayer = (MSDLPlayer) this.$msdlPlayer;
                                if (mSDLPlayer != null) {
                                    mSDLPlayer.playToken(MSDLToken.UNLOCK, KeyguardRootViewBinder.authInteractionProperties);
                                }
                                break;
                            case 1:
                                MSDLPlayer mSDLPlayer2 = (MSDLPlayer) this.$msdlPlayer;
                                if (mSDLPlayer2 != null) {
                                    mSDLPlayer2.playToken(MSDLToken.FAILURE, KeyguardRootViewBinder.authInteractionProperties);
                                }
                                break;
                            default:
                                ((KeyguardRootViewModel) this.$msdlPlayer).updateBurnInParams((BurnInParameters) obj);
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C02791(DeviceEntryHapticsInteractor deviceEntryHapticsInteractor, MSDLPlayer mSDLPlayer, VibratorHelper vibratorHelper, ViewGroup viewGroup, Continuation continuation) {
                    super(2, continuation);
                    this.$deviceEntryHapticsInteractor = deviceEntryHapticsInteractor;
                    this.$msdlPlayer = mSDLPlayer;
                    this.$vibratorHelper = vibratorHelper;
                    this.$view = viewGroup;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C02791(this.$deviceEntryHapticsInteractor, this.$msdlPlayer, this.$vibratorHelper, this.$view, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C02791) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow playSuccessHapticOnDeviceEntry = this.$deviceEntryHapticsInteractor.getPlaySuccessHapticOnDeviceEntry();
                        MSDLPlayer mSDLPlayer = this.$msdlPlayer;
                        C02801 c02801 = new C02801(0);
                        c02801.$msdlPlayer = mSDLPlayer;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (playSuccessHapticOnDeviceEntry.collect(c02801, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardRootViewBinder$bind$2$1$2, reason: invalid class name and collision with other inner class name */
            /* loaded from: classes6.dex */
            final class C02812 extends SuspendLambda implements Function2 {
                final /* synthetic */ DeviceEntryHapticsInteractor $deviceEntryHapticsInteractor;
                final /* synthetic */ MSDLPlayer $msdlPlayer;
                final /* synthetic */ VibratorHelper $vibratorHelper;
                final /* synthetic */ ViewGroup $view;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C02812(DeviceEntryHapticsInteractor deviceEntryHapticsInteractor, MSDLPlayer mSDLPlayer, VibratorHelper vibratorHelper, ViewGroup viewGroup, Continuation continuation) {
                    super(2, continuation);
                    this.$deviceEntryHapticsInteractor = deviceEntryHapticsInteractor;
                    this.$msdlPlayer = mSDLPlayer;
                    this.$vibratorHelper = vibratorHelper;
                    this.$view = viewGroup;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C02812(this.$deviceEntryHapticsInteractor, this.$msdlPlayer, this.$vibratorHelper, this.$view, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C02812) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    int i2 = 1;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow playErrorHaptic = this.$deviceEntryHapticsInteractor.getPlayErrorHaptic();
                        MSDLPlayer mSDLPlayer = this.$msdlPlayer;
                        C02791.C02801 c02801 = new C02791.C02801(i2);
                        c02801.$msdlPlayer = mSDLPlayer;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (playErrorHaptic.collect(c02801, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardRootViewBinder$bind$2$1$3, reason: invalid class name */
            final class AnonymousClass3 extends SuspendLambda implements Function2 {
                final /* synthetic */ ViewGroup $view;
                final /* synthetic */ KeyguardRootViewModel $viewModel;
                Object L$0;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardRootViewBinder$bind$2$1$3$1, reason: invalid class name and collision with other inner class name */
                /* loaded from: classes.dex */
                public final class C02821 implements FlowCollector {
                    public /* synthetic */ Object $clipBounds;
                    public final /* synthetic */ int $r8$classId;
                    public /* synthetic */ Object $view;

                    public /* synthetic */ C02821(int i) {
                        this.$r8$classId = i;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        View view;
                        switch (this.$r8$classId) {
                            case 0:
                                Integer num = (Integer) obj;
                                if (num == null) {
                                    ((ViewGroup) this.$view).setClipBounds(null);
                                } else {
                                    Rect rect = (Rect) this.$clipBounds;
                                    ViewGroup viewGroup = (ViewGroup) this.$view;
                                    rect.top = num.intValue();
                                    rect.left = viewGroup.getLeft();
                                    rect.right = viewGroup.getRight();
                                    rect.bottom = viewGroup.getBottom();
                                    ((ViewGroup) this.$view).setClipBounds((Rect) this.$clipBounds);
                                }
                                break;
                            case 1:
                                float fFloatValue = ((Number) obj).floatValue();
                                ((ViewGroup) this.$view).setAlpha(fFloatValue);
                                Map map = (Map) this.$clipBounds;
                                KeyguardRootViewBinder keyguardRootViewBinder = KeyguardRootViewBinder.INSTANCE;
                                View view2 = (View) map.get(Boxing.boxInt(R.id.burn_in_layer));
                                if (view2 != null) {
                                    view2.setAlpha(fFloatValue);
                                }
                                break;
                            default:
                                if (((TransitionData) obj) == null && (view = (View) ((Map) this.$view).get(Boxing.boxInt(KeyguardRootViewBinder.nsslPlaceholderId))) != null) {
                                    ((KeyguardRootViewModel) this.$clipBounds).onNotificationContainerBoundsChanged(view.getTop(), view.getBottom(), true);
                                }
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass3(KeyguardRootViewModel keyguardRootViewModel, ViewGroup viewGroup, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = keyguardRootViewModel;
                    this.$view = viewGroup;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass3(this.$viewModel, this.$view, continuation);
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
                        Rect rect = new Rect();
                        Flow topClippingBounds = this.$viewModel.getTopClippingBounds();
                        ViewGroup viewGroup = this.$view;
                        C02821 c02821 = new C02821(0);
                        c02821.$view = viewGroup;
                        c02821.$clipBounds = rect;
                        VarHandle.storeStoreFence();
                        this.L$0 = SpillingKt.nullOutSpilledVariable(rect);
                        this.label = 1;
                        if (topClippingBounds.collect(c02821, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardRootViewBinder$bind$2$1$4, reason: invalid class name */
            final class AnonymousClass4 extends SuspendLambda implements Function2 {
                final /* synthetic */ Map<Integer, View> $childViews;
                final /* synthetic */ ViewGroup $view;
                final /* synthetic */ KeyguardRootViewModel $viewModel;
                final /* synthetic */ ViewStateAccessor $viewState;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass4(KeyguardRootViewModel keyguardRootViewModel, ViewStateAccessor viewStateAccessor, ViewGroup viewGroup, Map map, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = keyguardRootViewModel;
                    this.$viewState = viewStateAccessor;
                    this.$view = viewGroup;
                    this.$childViews = map;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass4(this.$viewModel, this.$viewState, this.$view, this.$childViews, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    int i2 = 1;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow flowAlpha = this.$viewModel.alpha(this.$viewState);
                        ViewGroup viewGroup = this.$view;
                        Map<Integer, View> map = this.$childViews;
                        AnonymousClass3.C02821 c02821 = new AnonymousClass3.C02821(i2);
                        c02821.$view = viewGroup;
                        c02821.$clipBounds = map;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (flowAlpha.collect(c02821, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardRootViewBinder$bind$2$1$5, reason: invalid class name */
            final class AnonymousClass5 extends SuspendLambda implements Function2 {
                final /* synthetic */ Map<Integer, View> $childViews;
                final /* synthetic */ KeyguardRootViewModel $viewModel;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardRootViewBinder$bind$2$1$5$1, reason: invalid class name and collision with other inner class name */
                public final class C02831 implements FlowCollector {
                    public /* synthetic */ Map $childViews;
                    public final /* synthetic */ int $r8$classId;

                    public /* synthetic */ C02831(int i) {
                        this.$r8$classId = i;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        View view;
                        switch (this.$r8$classId) {
                            case 0:
                                float fFloatValue = ((Number) obj).floatValue();
                                for (Map.Entry entry : this.$childViews.entrySet()) {
                                    if (!KeyguardRootViewBinder.authUiIds.contains(entry.getKey())) {
                                        ((View) entry.getValue()).setAlpha(fFloatValue);
                                    }
                                }
                                break;
                            case 1:
                                float fFloatValue2 = ((Number) obj).floatValue();
                                Map map = this.$childViews;
                                KeyguardRootViewBinder keyguardRootViewBinder = KeyguardRootViewBinder.INSTANCE;
                                View view2 = (View) map.get(Boxing.boxInt(R.id.burn_in_layer));
                                if (view2 != null) {
                                    view2.setTranslationY(fFloatValue2);
                                }
                                View view3 = (View) this.$childViews.get(Boxing.boxInt(KeyguardRootViewBinder.largeClockId));
                                if (view3 != null) {
                                    view3.setTranslationY(fFloatValue2);
                                }
                                View view4 = (View) this.$childViews.get(Boxing.boxInt(KeyguardRootViewBinder.largeClockDateId));
                                if (view4 != null) {
                                    view4.setTranslationY(fFloatValue2);
                                }
                                View view5 = (View) this.$childViews.get(Boxing.boxInt(KeyguardRootViewBinder.aodPromotedNotificationId));
                                if (view5 != null) {
                                    view5.setTranslationY(fFloatValue2);
                                }
                                View view6 = (View) this.$childViews.get(Boxing.boxInt(KeyguardRootViewBinder.aodNotificationIconContainerId));
                                if (view6 != null) {
                                    view6.setTranslationY(fFloatValue2);
                                }
                                break;
                            case 2:
                                StateToValue stateToValue = (StateToValue) obj;
                                Float value = stateToValue.getValue();
                                if (value != null) {
                                    float fFloatValue3 = value.floatValue();
                                    if (stateToValue.isToOrFrom(KeyguardState.AOD)) {
                                        Map map2 = this.$childViews;
                                        KeyguardRootViewBinder keyguardRootViewBinder2 = KeyguardRootViewBinder.INSTANCE;
                                        View view7 = (View) map2.get(Boxing.boxInt(R.id.burn_in_layer));
                                        if (view7 != null) {
                                            view7.setTranslationX(fFloatValue3);
                                        }
                                        View view8 = (View) this.$childViews.get(Boxing.boxInt(KeyguardRootViewBinder.aodPromotedNotificationId));
                                        if (view8 != null) {
                                            view8.setTranslationX(fFloatValue3);
                                        }
                                        View view9 = (View) this.$childViews.get(Boxing.boxInt(KeyguardRootViewBinder.aodNotificationIconContainerId));
                                        if (view9 != null) {
                                            view9.setTranslationX(fFloatValue3);
                                        }
                                    } else if (stateToValue.isToOrFrom(KeyguardState.GLANCEABLE_HUB)) {
                                        for (Map.Entry entry2 : this.$childViews.entrySet()) {
                                            int iIntValue = ((Number) entry2.getKey()).intValue();
                                            View view10 = (View) entry2.getValue();
                                            if (iIntValue != KeyguardRootViewBinder.indicationArea && iIntValue != KeyguardRootViewBinder.startButton && iIntValue != KeyguardRootViewBinder.endButton && iIntValue != KeyguardRootViewBinder.deviceEntryIcon) {
                                                view10.setTranslationX(fFloatValue3);
                                            }
                                        }
                                    }
                                    break;
                                } else {
                                    break;
                                }
                                break;
                            case 3:
                                int iIntValue2 = ((Number) obj).intValue();
                                Map map3 = this.$childViews;
                                KeyguardRootViewBinder keyguardRootViewBinder3 = KeyguardRootViewBinder.INSTANCE;
                                View view11 = (View) map3.get(Boxing.boxInt(R.id.burn_in_layer));
                                if (view11 != null) {
                                    view11.setVisibility(iIntValue2);
                                }
                                break;
                            default:
                                BurnInScaleViewModel burnInScaleViewModel = (BurnInScaleViewModel) obj;
                                if (burnInScaleViewModel.getScaleClockOnly() && (view = (View) this.$childViews.get(Boxing.boxInt(KeyguardRootViewBinder.largeClockId))) != null) {
                                    view.setScaleX(burnInScaleViewModel.getScale());
                                    view.setScaleY(burnInScaleViewModel.getScale());
                                }
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass5(KeyguardRootViewModel keyguardRootViewModel, Map map, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = keyguardRootViewModel;
                    this.$childViews = map;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass5(this.$viewModel, this.$childViews, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass5) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow nonAuthUIAlpha = this.$viewModel.getNonAuthUIAlpha();
                        Map<Integer, View> map = this.$childViews;
                        C02831 c02831 = new C02831(0);
                        c02831.$childViews = map;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (nonAuthUIAlpha.collect(c02831, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardRootViewBinder$bind$2$1$6, reason: invalid class name */
            final class AnonymousClass6 extends SuspendLambda implements Function2 {
                final /* synthetic */ ViewGroup $view;
                final /* synthetic */ KeyguardRootViewModel $viewModel;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardRootViewBinder$bind$2$1$6$1, reason: invalid class name and collision with other inner class name */
                /* loaded from: classes.dex */
                public final class C02841 implements FlowCollector {
                    public final /* synthetic */ int $r8$classId;
                    public /* synthetic */ ViewGroup $view;

                    public /* synthetic */ C02841(int i) {
                        this.$r8$classId = i;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        switch (this.$r8$classId) {
                            case 0:
                                float fFloatValue = ((Number) obj).floatValue();
                                this.$view.setScaleX(fFloatValue);
                                this.$view.setScaleY(fFloatValue);
                                break;
                            default:
                                this.$view.setVisibility(((Boolean) obj).booleanValue() ? 4 : 0);
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass6(KeyguardRootViewModel keyguardRootViewModel, ViewGroup viewGroup, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = keyguardRootViewModel;
                    this.$view = viewGroup;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass6(this.$viewModel, this.$view, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass6) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow scaleFromZoomOut = this.$viewModel.getScaleFromZoomOut();
                        ViewGroup viewGroup = this.$view;
                        C02841 c02841 = new C02841(0);
                        c02841.$view = viewGroup;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (scaleFromZoomOut.collect(c02841, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardRootViewBinder$bind$2$1$7, reason: invalid class name */
            final class AnonymousClass7 extends SuspendLambda implements Function2 {
                final /* synthetic */ Map<Integer, View> $childViews;
                final /* synthetic */ KeyguardRootViewModel $viewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass7(KeyguardRootViewModel keyguardRootViewModel, Map map, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = keyguardRootViewModel;
                    this.$childViews = map;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass7(this.$viewModel, this.$childViews, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass7) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    int i2 = 1;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow translationY = this.$viewModel.getTranslationY();
                        Map<Integer, View> map = this.$childViews;
                        AnonymousClass5.C02831 c02831 = new AnonymousClass5.C02831(i2);
                        c02831.$childViews = map;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (translationY.collect(c02831, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardRootViewBinder$bind$2$1$8, reason: invalid class name */
            final class AnonymousClass8 extends SuspendLambda implements Function2 {
                final /* synthetic */ Map<Integer, View> $childViews;
                final /* synthetic */ KeyguardRootViewModel $viewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass8(KeyguardRootViewModel keyguardRootViewModel, Map map, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = keyguardRootViewModel;
                    this.$childViews = map;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass8(this.$viewModel, this.$childViews, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass8) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow translationX = this.$viewModel.getTranslationX();
                        Map<Integer, View> map = this.$childViews;
                        AnonymousClass5.C02831 c02831 = new AnonymousClass5.C02831(2);
                        c02831.$childViews = map;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (translationX.collect(c02831, this) == coroutine_suspended) {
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
            public AnonymousClass1(DeviceEntryHapticsInteractor deviceEntryHapticsInteractor, VibratorHelper vibratorHelper, KeyguardUpdateMonitor keyguardUpdateMonitor, MSDLPlayer mSDLPlayer, ViewGroup viewGroup, KeyguardRootViewModel keyguardRootViewModel, ViewStateAccessor viewStateAccessor, Map map, Continuation continuation) {
                super(2, continuation);
                this.$deviceEntryHapticsInteractor = deviceEntryHapticsInteractor;
                this.$vibratorHelper = vibratorHelper;
                this.$keyguardUpdateMonitor = keyguardUpdateMonitor;
                this.$msdlPlayer = mSDLPlayer;
                this.$view = viewGroup;
                this.$viewModel = keyguardRootViewModel;
                this.$viewState = viewStateAccessor;
                this.$childViews = map;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$deviceEntryHapticsInteractor, this.$vibratorHelper, this.$keyguardUpdateMonitor, this.$msdlPlayer, this.$view, this.$viewModel, this.$viewState, this.$childViews, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                KeyguardUpdateMonitor keyguardUpdateMonitor;
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                if (this.$deviceEntryHapticsInteractor != null && this.$vibratorHelper != null && ((keyguardUpdateMonitor = this.$keyguardUpdateMonitor) == null || !keyguardUpdateMonitor.useOplusBiometricUnlock())) {
                    CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C02791(this.$deviceEntryHapticsInteractor, this.$msdlPlayer, this.$vibratorHelper, this.$view, null), 7);
                    CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C02812(this.$deviceEntryHapticsInteractor, this.$msdlPlayer, this.$vibratorHelper, this.$view, null), 7);
                }
                CoroutineTracingKt.launchTraced$default(coroutineScope, "KeyguardRootViewBinder#topClippingBounds", null, null, new AnonymousClass3(this.$viewModel, this.$view, null), 6);
                CoroutineTracingKt.launchTraced$default(coroutineScope, "KeyguardRootViewBinder#alpha", null, null, new AnonymousClass4(this.$viewModel, this.$viewState, this.$view, this.$childViews, null), 6);
                CoroutineTracingKt.launchTraced$default(coroutineScope, "KeyguardRootViewBinder#nonAuthUIAlpha", null, null, new AnonymousClass5(this.$viewModel, this.$childViews, null), 6);
                CoroutineTracingKt.launchTraced$default(coroutineScope, "KeyguardRootViewBinder#zoomOut", null, null, new AnonymousClass6(this.$viewModel, this.$view, null), 6);
                CoroutineTracingKt.launchTraced$default(coroutineScope, "KeyguardRootViewBinder#translationY", null, null, new AnonymousClass7(this.$viewModel, this.$childViews, null), 6);
                CoroutineTracingKt.launchTraced$default(coroutineScope, "KeyguardRootViewBinder#translationX", null, null, new AnonymousClass8(this.$viewModel, this.$childViews, null), 6);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(DeviceEntryHapticsInteractor deviceEntryHapticsInteractor, VibratorHelper vibratorHelper, KeyguardUpdateMonitor keyguardUpdateMonitor, MSDLPlayer mSDLPlayer, ViewGroup viewGroup, KeyguardRootViewModel keyguardRootViewModel, ViewStateAccessor viewStateAccessor, Map map, Continuation continuation) {
            super(3, continuation);
            this.$deviceEntryHapticsInteractor = deviceEntryHapticsInteractor;
            this.$vibratorHelper = vibratorHelper;
            this.$keyguardUpdateMonitor = keyguardUpdateMonitor;
            this.$msdlPlayer = mSDLPlayer;
            this.$view = viewGroup;
            this.$viewModel = keyguardRootViewModel;
            this.$viewState = viewStateAccessor;
            this.$childViews = map;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$deviceEntryHapticsInteractor, this.$vibratorHelper, this.$keyguardUpdateMonitor, this.$msdlPlayer, this.$view, this.$viewModel, this.$viewState, this.$childViews, (Continuation) obj3);
            anonymousClass2.L$0 = (LifecycleOwner) obj;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Lifecycle.State state = Lifecycle.State.CREATED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$deviceEntryHapticsInteractor, this.$vibratorHelper, this.$keyguardUpdateMonitor, this.$msdlPlayer, this.$view, this.$viewModel, this.$viewState, this.$childViews, null);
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
    /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardRootViewBinder$bind$3, reason: invalid class name */
    final class AnonymousClass3 extends SuspendLambda implements Function3 {
        final /* synthetic */ KeyguardBlueprintViewModel $blueprintViewModel;
        final /* synthetic */ MutableStateFlow $burnInParams;
        final /* synthetic */ Map<Integer, View> $childViews;
        final /* synthetic */ ConfigurationState $configuration;
        final /* synthetic */ ShadeInteractor $shadeInteractor;
        final /* synthetic */ ViewGroup $view;
        final /* synthetic */ KeyguardRootViewModel $viewModel;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardRootViewBinder$bind$3$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ LifecycleOwner $$this$repeatWhenAttached;
            final /* synthetic */ KeyguardBlueprintViewModel $blueprintViewModel;
            final /* synthetic */ MutableStateFlow $burnInParams;
            final /* synthetic */ Map<Integer, View> $childViews;
            final /* synthetic */ ConfigurationState $configuration;
            final /* synthetic */ ShadeInteractor $shadeInteractor;
            final /* synthetic */ ViewGroup $view;
            final /* synthetic */ KeyguardRootViewModel $viewModel;
            private /* synthetic */ Object L$0;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardRootViewBinder$bind$3$1$1, reason: invalid class name and collision with other inner class name */
            final class C02851 extends SuspendLambda implements Function2 {
                final /* synthetic */ Map<Integer, View> $childViews;
                final /* synthetic */ KeyguardRootViewModel $viewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C02851(KeyguardRootViewModel keyguardRootViewModel, Map map, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = keyguardRootViewModel;
                    this.$childViews = map;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C02851(this.$viewModel, this.$childViews, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C02851) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow burnInLayerVisibility = this.$viewModel.getBurnInLayerVisibility();
                        Map<Integer, View> map = this.$childViews;
                        AnonymousClass2.AnonymousClass1.AnonymousClass5.C02831 c02831 = new AnonymousClass2.AnonymousClass1.AnonymousClass5.C02831(3);
                        c02831.$childViews = map;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (burnInLayerVisibility.collect(c02831, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardRootViewBinder$bind$3$1$2, reason: invalid class name */
            final class AnonymousClass2 extends SuspendLambda implements Function2 {
                final /* synthetic */ Map<Integer, View> $childViews;
                final /* synthetic */ KeyguardRootViewModel $viewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(KeyguardRootViewModel keyguardRootViewModel, Map map, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = keyguardRootViewModel;
                    this.$childViews = map;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass2(this.$viewModel, this.$childViews, continuation);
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
                        Flow scale = this.$viewModel.getScale();
                        Map<Integer, View> map = this.$childViews;
                        AnonymousClass2.AnonymousClass1.AnonymousClass5.C02831 c02831 = new AnonymousClass2.AnonymousClass1.AnonymousClass5.C02831(4);
                        c02831.$childViews = map;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (scale.collect(c02831, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardRootViewBinder$bind$3$1$3, reason: invalid class name and collision with other inner class name */
            final class C02863 extends SuspendLambda implements Function2 {
                final /* synthetic */ KeyguardBlueprintViewModel $blueprintViewModel;
                final /* synthetic */ Map<Integer, View> $childViews;
                final /* synthetic */ KeyguardRootViewModel $viewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C02863(KeyguardBlueprintViewModel keyguardBlueprintViewModel, KeyguardRootViewModel keyguardRootViewModel, Map map, Continuation continuation) {
                    super(2, continuation);
                    this.$blueprintViewModel = keyguardBlueprintViewModel;
                    this.$childViews = map;
                    this.$viewModel = keyguardRootViewModel;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C02863(this.$blueprintViewModel, this.$viewModel, this.$childViews, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C02863) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        StateFlow currentTransition = this.$blueprintViewModel.getCurrentTransition();
                        Map<Integer, View> map = this.$childViews;
                        KeyguardRootViewModel keyguardRootViewModel = this.$viewModel;
                        AnonymousClass2.AnonymousClass1.AnonymousClass3.C02821 c02821 = new AnonymousClass2.AnonymousClass1.AnonymousClass3.C02821(2);
                        c02821.$view = map;
                        c02821.$clipBounds = keyguardRootViewModel;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (currentTransition.collect(c02821, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardRootViewBinder$bind$3$1$4, reason: invalid class name */
            final class AnonymousClass4 extends SuspendLambda implements Function2 {
                final /* synthetic */ KeyguardBlueprintViewModel $blueprintViewModel;
                final /* synthetic */ Map<Integer, View> $childViews;
                final /* synthetic */ ConfigurationState $configuration;
                final /* synthetic */ KeyguardRootViewModel $viewModel;
                private /* synthetic */ Object L$0;
                Object L$1;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardRootViewBinder$bind$3$1$4$1, reason: invalid class name and collision with other inner class name */
                public final class C02871 implements FlowCollector {
                    public /* synthetic */ KeyguardBlueprintViewModel $blueprintViewModel;
                    public /* synthetic */ Map $childViews;
                    public final /* synthetic */ int $r8$classId;

                    public /* synthetic */ C02871(int i) {
                        this.$r8$classId = i;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        Object value;
                        Object value2;
                        switch (this.$r8$classId) {
                            case 0:
                                AnimatedValue animatedValue = (AnimatedValue) obj;
                                if (!(animatedValue instanceof AnimatedValue.Animating)) {
                                    if (!(animatedValue instanceof AnimatedValue.NotAnimating)) {
                                        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                                        break;
                                    } else {
                                        value = ((AnimatedValue.NotAnimating) animatedValue).getValue();
                                    }
                                } else {
                                    value = ((AnimatedValue.Animating) animatedValue).getValue();
                                }
                                if (((Boolean) value).booleanValue()) {
                                    this.$blueprintViewModel.refreshBlueprint(IntraBlueprintTransition.Type.NoTransition);
                                }
                                View view = (View) this.$childViews.get(Boxing.boxInt(KeyguardRootViewBinder.aodNotificationIconContainerId));
                                if (view != null) {
                                    KeyguardRootViewBinder.INSTANCE.getClass();
                                    KeyguardRootViewBinder.setAodNotifIconContainerIsVisible(view, animatedValue);
                                }
                                break;
                            default:
                                AnimatedValue animatedValue2 = (AnimatedValue) obj;
                                if (!(animatedValue2 instanceof AnimatedValue.Animating)) {
                                    if (!(animatedValue2 instanceof AnimatedValue.NotAnimating)) {
                                        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                                        break;
                                    } else {
                                        value2 = ((AnimatedValue.NotAnimating) animatedValue2).getValue();
                                    }
                                } else {
                                    value2 = ((AnimatedValue.Animating) animatedValue2).getValue();
                                }
                                if (((Boolean) value2).booleanValue()) {
                                    this.$blueprintViewModel.refreshBlueprint(IntraBlueprintTransition.Type.NoTransition);
                                }
                                View view2 = (View) this.$childViews.get(Boxing.boxInt(KeyguardRootViewBinder.aodPromotedNotificationId));
                                if (view2 != null) {
                                    KeyguardRootViewBinder.INSTANCE.getClass();
                                    KeyguardRootViewBinder.setAodPromotedNotifIsVisible(view2, animatedValue2);
                                }
                                break;
                        }
                        return null;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass4(ConfigurationState configurationState, KeyguardRootViewModel keyguardRootViewModel, KeyguardBlueprintViewModel keyguardBlueprintViewModel, Map map, Continuation continuation) {
                    super(2, continuation);
                    this.$configuration = configurationState;
                    this.$viewModel = keyguardRootViewModel;
                    this.$blueprintViewModel = keyguardBlueprintViewModel;
                    this.$childViews = map;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    AnonymousClass4 anonymousClass4 = new AnonymousClass4(this.$configuration, this.$viewModel, this.$blueprintViewModel, this.$childViews, continuation);
                    anonymousClass4.L$0 = obj;
                    return anonymousClass4;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                /* JADX WARN: Code restructure failed: missing block: B:14:0x006b, code lost:
                
                    if (r2.collect(r5, r9) == r1) goto L15;
                 */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                    /*
                        r9 = this;
                        java.lang.Object r0 = r9.L$0
                        kotlinx.coroutines.CoroutineScope r0 = (kotlinx.coroutines.CoroutineScope) r0
                        java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r2 = r9.label
                        r3 = 0
                        r4 = 2
                        r5 = 1
                        if (r2 == 0) goto L25
                        if (r2 == r5) goto L21
                        if (r2 == r4) goto L19
                        java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                        okio.Path$$ExternalSyntheticBUOutline0.m$1(r9)
                        return r3
                    L19:
                        java.lang.Object r9 = r9.L$1
                        kotlinx.coroutines.flow.StateFlow r9 = (kotlinx.coroutines.flow.StateFlow) r9
                        kotlin.ResultKt.throwOnFailure(r10)
                        goto L6e
                    L21:
                        kotlin.ResultKt.throwOnFailure(r10)
                        goto L40
                    L25:
                        kotlin.ResultKt.throwOnFailure(r10)
                        com.android.systemui.common.ui.ConfigurationState r10 = r9.$configuration
                        r2 = 2131172633(0x7f071d19, float:1.7959686E38)
                        kotlinx.coroutines.flow.Flow r10 = r10.getDimensionPixelSize(r2)
                        java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                        r9.L$0 = r2
                        r9.label = r5
                        java.lang.Object r10 = kotlinx.coroutines.flow.FlowKt.stateIn(r10, r0, r9)
                        if (r10 != r1) goto L40
                        goto L6d
                    L40:
                        kotlinx.coroutines.flow.StateFlow r10 = (kotlinx.coroutines.flow.StateFlow) r10
                        com.android.systemui.keyguard.ui.viewmodel.KeyguardRootViewModel r2 = r9.$viewModel
                        kotlinx.coroutines.flow.StateFlow r2 = r2.isNotifIconContainerVisible()
                        com.android.systemui.keyguard.ui.binder.KeyguardRootViewBinder$bind$3$1$4$1 r5 = new com.android.systemui.keyguard.ui.binder.KeyguardRootViewBinder$bind$3$1$4$1
                        com.android.systemui.keyguard.ui.viewmodel.KeyguardBlueprintViewModel r6 = r9.$blueprintViewModel
                        java.util.Map<java.lang.Integer, android.view.View> r7 = r9.$childViews
                        r8 = 0
                        r5.<init>(r8)
                        r5.$blueprintViewModel = r6
                        r5.$childViews = r7
                        java.lang.invoke.VarHandle.storeStoreFence()
                        java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                        r9.L$0 = r0
                        java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
                        r9.L$1 = r10
                        r9.label = r4
                        java.lang.Object r9 = r2.collect(r5, r9)
                        if (r9 != r1) goto L6e
                    L6d:
                        return r1
                    L6e:
                        kotlin.text.Regex$$ExternalSyntheticBUOutline0.m$1()
                        return r3
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.binder.KeyguardRootViewBinder.AnonymousClass3.AnonymousClass1.AnonymousClass4.invokeSuspend(java.lang.Object):java.lang.Object");
                }
            }

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardRootViewBinder$bind$3$1$5, reason: invalid class name */
            final class AnonymousClass5 extends SuspendLambda implements Function2 {
                final /* synthetic */ KeyguardBlueprintViewModel $blueprintViewModel;
                final /* synthetic */ Map<Integer, View> $childViews;
                final /* synthetic */ KeyguardRootViewModel $viewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass5(KeyguardBlueprintViewModel keyguardBlueprintViewModel, KeyguardRootViewModel keyguardRootViewModel, Map map, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = keyguardRootViewModel;
                    this.$blueprintViewModel = keyguardBlueprintViewModel;
                    this.$childViews = map;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass5(this.$blueprintViewModel, this.$viewModel, this.$childViews, continuation);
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
                        StateFlow stateFlowIsAodPromotedNotifVisible = this.$viewModel.isAodPromotedNotifVisible();
                        KeyguardBlueprintViewModel keyguardBlueprintViewModel = this.$blueprintViewModel;
                        Map<Integer, View> map = this.$childViews;
                        AnonymousClass4.C02871 c02871 = new AnonymousClass4.C02871(i2);
                        c02871.$blueprintViewModel = keyguardBlueprintViewModel;
                        c02871.$childViews = map;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (stateFlowIsAodPromotedNotifVisible.collect(c02871, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardRootViewBinder$bind$3$1$6, reason: invalid class name */
            final class AnonymousClass6 extends SuspendLambda implements Function2 {
                final /* synthetic */ ShadeInteractor $shadeInteractor;
                final /* synthetic */ ViewGroup $view;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass6(ShadeInteractor shadeInteractor, ViewGroup viewGroup, Continuation continuation) {
                    super(2, continuation);
                    this.$shadeInteractor = shadeInteractor;
                    this.$view = viewGroup;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass6(this.$shadeInteractor, this.$view, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass6) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    int i2 = 1;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        StateFlow stateFlowIsAnyFullyExpanded = this.$shadeInteractor.isAnyFullyExpanded();
                        ViewGroup viewGroup = this.$view;
                        AnonymousClass2.AnonymousClass1.AnonymousClass6.C02841 c02841 = new AnonymousClass2.AnonymousClass1.AnonymousClass6.C02841(i2);
                        c02841.$view = viewGroup;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (stateFlowIsAnyFullyExpanded.collect(c02841, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardRootViewBinder$bind$3$1$7, reason: invalid class name */
            final class AnonymousClass7 extends SuspendLambda implements Function2 {
                final /* synthetic */ MutableStateFlow $burnInParams;
                final /* synthetic */ KeyguardRootViewModel $viewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass7(MutableStateFlow mutableStateFlow, KeyguardRootViewModel keyguardRootViewModel, Continuation continuation) {
                    super(2, continuation);
                    this.$burnInParams = mutableStateFlow;
                    this.$viewModel = keyguardRootViewModel;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass7(this.$burnInParams, this.$viewModel, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass7) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        MutableStateFlow mutableStateFlow = this.$burnInParams;
                        KeyguardRootViewModel keyguardRootViewModel = this.$viewModel;
                        AnonymousClass2.AnonymousClass1.C02791.C02801 c02801 = new AnonymousClass2.AnonymousClass1.C02791.C02801(2);
                        c02801.$msdlPlayer = keyguardRootViewModel;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (mutableStateFlow.collect(c02801, this) == coroutine_suspended) {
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
            public AnonymousClass1(ViewGroup viewGroup, LifecycleOwner lifecycleOwner, KeyguardRootViewModel keyguardRootViewModel, Map map, KeyguardBlueprintViewModel keyguardBlueprintViewModel, ConfigurationState configurationState, ShadeInteractor shadeInteractor, MutableStateFlow mutableStateFlow, Continuation continuation) {
                super(2, continuation);
                this.$view = viewGroup;
                this.$$this$repeatWhenAttached = lifecycleOwner;
                this.$viewModel = keyguardRootViewModel;
                this.$childViews = map;
                this.$blueprintViewModel = keyguardBlueprintViewModel;
                this.$configuration = configurationState;
                this.$shadeInteractor = shadeInteractor;
                this.$burnInParams = mutableStateFlow;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$view, this.$$this$repeatWhenAttached, this.$viewModel, this.$childViews, this.$blueprintViewModel, this.$configuration, this.$shadeInteractor, this.$burnInParams, continuation);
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
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C02851(this.$viewModel, this.$childViews, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass2(this.$viewModel, this.$childViews, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C02863(this.$blueprintViewModel, this.$viewModel, this.$childViews, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass4(this.$configuration, this.$viewModel, this.$blueprintViewModel, this.$childViews, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass5(this.$blueprintViewModel, this.$viewModel, this.$childViews, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass6(this.$shadeInteractor, this.$view, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass7(this.$burnInParams, this.$viewModel, null), 7);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(ViewGroup viewGroup, KeyguardRootViewModel keyguardRootViewModel, Map map, KeyguardBlueprintViewModel keyguardBlueprintViewModel, ConfigurationState configurationState, ShadeInteractor shadeInteractor, MutableStateFlow mutableStateFlow, Continuation continuation) {
            super(3, continuation);
            this.$view = viewGroup;
            this.$viewModel = keyguardRootViewModel;
            this.$childViews = map;
            this.$blueprintViewModel = keyguardBlueprintViewModel;
            this.$configuration = configurationState;
            this.$shadeInteractor = shadeInteractor;
            this.$burnInParams = mutableStateFlow;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$view, this.$viewModel, this.$childViews, this.$blueprintViewModel, this.$configuration, this.$shadeInteractor, this.$burnInParams, (Continuation) obj3);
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
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$view, lifecycleOwner, this.$viewModel, this.$childViews, this.$blueprintViewModel, this.$configuration, this.$shadeInteractor, this.$burnInParams, null);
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
    /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardRootViewBinder$bind$5, reason: invalid class name */
    public final class AnonymousClass5 implements ViewGroup.OnHierarchyChangeListener {
        public /* synthetic */ Map $childViews;
        public /* synthetic */ KeyguardRootViewModel $viewModel;

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public final void onChildViewAdded(View view, View view2) {
            this.$childViews.put(Integer.valueOf(view2.getId()), view2);
            KeyguardRootViewModel keyguardRootViewModel = this.$viewModel;
            int id = view2.getId();
            if (id == KeyguardRootViewBinder.aodPromotedNotificationId) {
                KeyguardRootViewBinder keyguardRootViewBinder = KeyguardRootViewBinder.INSTANCE;
                AnimatedValue animatedValue = (AnimatedValue) keyguardRootViewModel.isAodPromotedNotifVisible().getValue();
                keyguardRootViewBinder.getClass();
                KeyguardRootViewBinder.setAodPromotedNotifIsVisible(view2, animatedValue);
                return;
            }
            if (id == KeyguardRootViewBinder.aodNotificationIconContainerId) {
                KeyguardRootViewBinder keyguardRootViewBinder2 = KeyguardRootViewBinder.INSTANCE;
                AnimatedValue animatedValue2 = (AnimatedValue) keyguardRootViewModel.isNotifIconContainerVisible().getValue();
                keyguardRootViewBinder2.getClass();
                KeyguardRootViewBinder.setAodNotifIconContainerIsVisible(view2, animatedValue2);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public final void onChildViewRemoved(View view, View view2) {
            this.$childViews.remove(Integer.valueOf(view2.getId()));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardRootViewBinder$bind$6, reason: invalid class name */
    public final class AnonymousClass6 implements DisposableHandle {
        public /* synthetic */ Map $childViews;
        public /* synthetic */ ViewGroup $view;

        @Override // kotlinx.coroutines.DisposableHandle
        public final void dispose() {
            this.$view.setOnHierarchyChangeListener(null);
            this.$childViews.clear();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardRootViewBinder$bind$7, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass7 implements View.OnApplyWindowInsetsListener {
        public /* synthetic */ MutableStateFlow $burnInParams;

        @Override // android.view.View.OnApplyWindowInsetsListener
        public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
            Object value;
            KeyguardRootViewBinder$OnLayoutChange$$ExternalSyntheticLambda0 keyguardRootViewBinder$OnLayoutChange$$ExternalSyntheticLambda0;
            int i = windowInsets.getInsetsIgnoringVisibility(WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout()).top;
            if (((Number) ((BurnInParameters) this.$burnInParams.getValue()).getTopInset().invoke()).intValue() != i) {
                MutableStateFlow mutableStateFlow = this.$burnInParams;
                do {
                    value = mutableStateFlow.getValue();
                    keyguardRootViewBinder$OnLayoutChange$$ExternalSyntheticLambda0 = new KeyguardRootViewBinder$OnLayoutChange$$ExternalSyntheticLambda0();
                    keyguardRootViewBinder$OnLayoutChange$$ExternalSyntheticLambda0.f$0 = i;
                    VarHandle.storeStoreFence();
                } while (!((StateFlowImpl) mutableStateFlow).compareAndSet(value, BurnInParameters.copy$default((BurnInParameters) value, keyguardRootViewBinder$OnLayoutChange$$ExternalSyntheticLambda0, null, null, null, 14)));
            }
            return windowInsets;
        }
    }

    static {
        ClockViewIds clockViewIds = ClockViewIds.INSTANCE;
        largeClockId = clockViewIds.getLOCKSCREEN_CLOCK_VIEW_LARGE();
        largeClockDateId = R.id.date_smartspace_view_large;
        bcSmartspaceId = R.id.bc_smartspace_view;
        clockViewIds.getLOCKSCREEN_CLOCK_VIEW_SMALL();
        indicationArea = R.id.keyguard_indication_area;
        startButton = R.id.start_button;
        endButton = R.id.end_button;
        deviceEntryIcon = R.id.device_entry_icon_view;
        nsslPlaceholderId = R.id.nssl_placeholder;
        authInteractionProperties = new AuthInteractionProperties();
        authUiIds = SetsKt__SetsKt.setOf((Object[]) new Integer[]{Integer.valueOf(R.id.device_entry_icon_view), Integer.valueOf(R.id.keyguard_indication_area)});
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public static final DisposableHandle bind(ViewGroup viewGroup, KeyguardRootViewModel keyguardRootViewModel, KeyguardBlueprintViewModel keyguardBlueprintViewModel, ConfigurationState configurationState, ShadeInteractor shadeInteractor, KeyguardSmartspaceViewModel keyguardSmartspaceViewModel, DeviceEntryHapticsInteractor deviceEntryHapticsInteractor, VibratorHelper vibratorHelper, FalsingManager falsingManager, StatusBarKeyguardViewManager statusBarKeyguardViewManager, CoroutineDispatcher coroutineDispatcher, MSDLPlayer mSDLPlayer, LogBuffer logBuffer, KeyguardUpdateMonitor keyguardUpdateMonitor) {
        Object value;
        KeyguardRootViewBinder$$ExternalSyntheticLambda1 keyguardRootViewBinder$$ExternalSyntheticLambda1;
        KeyguardRootViewBinder$$ExternalSyntheticLambda1 keyguardRootViewBinder$$ExternalSyntheticLambda12;
        DisposableHandles disposableHandles = new DisposableHandles();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$falsingManager = falsingManager;
        anonymousClass1.$viewModel = keyguardRootViewModel;
        VarHandle.storeStoreFence();
        disposableHandles.plusAssign(ViewExtKt.onTouchListener(viewGroup, anonymousClass1));
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(new BurnInParameters());
        KeyguardRootViewBinder$$ExternalSyntheticLambda1 keyguardRootViewBinder$$ExternalSyntheticLambda13 = new KeyguardRootViewBinder$$ExternalSyntheticLambda1(2);
        keyguardRootViewBinder$$ExternalSyntheticLambda13.f$0 = viewGroup;
        VarHandle.storeStoreFence();
        disposableHandles.plusAssign(RepeatWhenAttachedKt.repeatWhenAttached$default(viewGroup, coroutineDispatcher, new AnonymousClass2(deviceEntryHapticsInteractor, vibratorHelper, keyguardUpdateMonitor, mSDLPlayer, viewGroup, keyguardRootViewModel, new ViewStateAccessor(keyguardRootViewBinder$$ExternalSyntheticLambda13), linkedHashMap, null), 2));
        disposableHandles.plusAssign(RepeatWhenAttachedKt.repeatWhenAttached$default(viewGroup, null, new AnonymousClass3(viewGroup, keyguardRootViewModel, linkedHashMap, keyguardBlueprintViewModel, configurationState, shadeInteractor, MutableStateFlow, null), 3));
        do {
            value = MutableStateFlow.getValue();
            keyguardRootViewBinder$$ExternalSyntheticLambda1 = new KeyguardRootViewBinder$$ExternalSyntheticLambda1(0);
            keyguardRootViewBinder$$ExternalSyntheticLambda1.f$0 = linkedHashMap;
            VarHandle.storeStoreFence();
            keyguardRootViewBinder$$ExternalSyntheticLambda12 = new KeyguardRootViewBinder$$ExternalSyntheticLambda1(1);
            keyguardRootViewBinder$$ExternalSyntheticLambda12.f$0 = linkedHashMap;
            VarHandle.storeStoreFence();
        } while (!((StateFlowImpl) MutableStateFlow).compareAndSet(value, BurnInParameters.copy$default((BurnInParameters) value, null, null, keyguardRootViewBinder$$ExternalSyntheticLambda1, keyguardRootViewBinder$$ExternalSyntheticLambda12, 3)));
        disposableHandles.plusAssign(ViewExtKt.onLayoutChanged(viewGroup, new OnLayoutChange(keyguardRootViewModel, keyguardBlueprintViewModel, keyguardSmartspaceViewModel, linkedHashMap, MutableStateFlow, new Logger(logBuffer, TAG))));
        AnonymousClass5 anonymousClass5 = new AnonymousClass5();
        anonymousClass5.$childViews = linkedHashMap;
        anonymousClass5.$viewModel = keyguardRootViewModel;
        VarHandle.storeStoreFence();
        viewGroup.setOnHierarchyChangeListener(anonymousClass5);
        AnonymousClass6 anonymousClass6 = new AnonymousClass6();
        anonymousClass6.$view = viewGroup;
        anonymousClass6.$childViews = linkedHashMap;
        VarHandle.storeStoreFence();
        disposableHandles.plusAssign(anonymousClass6);
        AnonymousClass7 anonymousClass7 = new AnonymousClass7();
        anonymousClass7.$burnInParams = MutableStateFlow;
        VarHandle.storeStoreFence();
        disposableHandles.plusAssign(ViewExtKt.onApplyWindowInsets(viewGroup, anonymousClass7));
        return disposableHandles;
    }

    public static void setAodNotifIconContainerIsVisible(View view, AnimatedValue animatedValue) {
        Object value;
        int i;
        view.animate().cancel();
        KeyguardRootViewBinder$setAodPromotedNotifIsVisible$animatorListener$1 keyguardRootViewBinder$setAodPromotedNotifIsVisible$animatorListener$1 = new KeyguardRootViewBinder$setAodPromotedNotifIsVisible$animatorListener$1(animatedValue, 1);
        boolean z = animatedValue instanceof AnimatedValue.Animating;
        if (z) {
            if (((Boolean) ((AnimatedValue.Animating) animatedValue).getValue()).booleanValue()) {
                CrossFadeHelper.fadeIn(view, keyguardRootViewBinder$setAodPromotedNotifIsVisible$animatorListener$1);
                return;
            } else {
                CrossFadeHelper.fadeOut(view, keyguardRootViewBinder$setAodPromotedNotifIsVisible$animatorListener$1);
                return;
            }
        }
        if (z) {
            value = ((AnimatedValue.Animating) animatedValue).getValue();
        } else {
            if (!(animatedValue instanceof AnimatedValue.NotAnimating)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return;
            }
            value = ((AnimatedValue.NotAnimating) animatedValue).getValue();
        }
        if (((Boolean) value).booleanValue()) {
            view.setAlpha(1.0f);
            i = 0;
        } else {
            view.setAlpha(0.0f);
            i = 4;
        }
        view.setVisibility(i);
    }

    public static void setAodPromotedNotifIsVisible(View view, AnimatedValue animatedValue) {
        Object value;
        view.animate().cancel();
        KeyguardRootViewBinder$setAodPromotedNotifIsVisible$animatorListener$1 keyguardRootViewBinder$setAodPromotedNotifIsVisible$animatorListener$1 = new KeyguardRootViewBinder$setAodPromotedNotifIsVisible$animatorListener$1(animatedValue, 0);
        boolean z = animatedValue instanceof AnimatedValue.Animating;
        if (z) {
            if (!((Boolean) ((AnimatedValue.Animating) animatedValue).getValue()).booleanValue()) {
                CrossFadeHelper.fadeOut(view, keyguardRootViewBinder$setAodPromotedNotifIsVisible$animatorListener$1);
                return;
            }
            view.setAlpha(0.0f);
            view.setVisibility(0);
            CrossFadeHelper.fadeIn(view, keyguardRootViewBinder$setAodPromotedNotifIsVisible$animatorListener$1);
            return;
        }
        if (z) {
            value = ((AnimatedValue.Animating) animatedValue).getValue();
        } else {
            if (!(animatedValue instanceof AnimatedValue.NotAnimating)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return;
            }
            value = ((AnimatedValue.NotAnimating) animatedValue).getValue();
        }
        if (((Boolean) value).booleanValue()) {
            view.setAlpha(1.0f);
            view.setVisibility(0);
        } else {
            view.setAlpha(0.0f);
            view.setVisibility(8);
        }
    }
}
