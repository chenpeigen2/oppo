package com.android.systemui.biometrics.ui.binder;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.airbnb.lottie.LottieAnimationView;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.CoreStartable;
import com.android.systemui.R;
import com.android.systemui.biometrics.OplusSideFpsControllerEx;
import com.android.systemui.biometrics.domain.interactor.BiometricStatusInteractor;
import com.android.systemui.biometrics.domain.interactor.SideFpsSensorInteractor;
import com.android.systemui.biometrics.shared.model.AuthenticationReason;
import com.android.systemui.biometrics.ui.viewmodel.SideFpsOverlayViewModel;
import com.android.systemui.display.domain.interactor.DisplayStateInteractor;
import com.android.systemui.keyguard.domain.interactor.DeviceEntrySideFpsOverlayInteractor;
import com.android.systemui.keyguard.ui.viewmodel.SideFpsProgressBarViewModel;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.oplus.systemui.biometrics.finger.sidefps.OplusSideFpsControllerExImpl;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SideFpsOverlayViewBinder implements CoreStartable {
    public static final Companion Companion = new Companion();
    private static final String TAG = "SideFpsOverlayViewBinder";
    private final Context applicationContext;
    private final CoroutineScope applicationScope;
    private final Lazy biometricStatusInteractor;
    private final Lazy deviceEntrySideFpsOverlayInteractor;
    private final Lazy displayStateInteractor;
    private final Lazy layoutInflater;
    private final OplusSideFpsControllerEx oplusSideFpsController;
    private View overlayView;
    private final AccessibilityDelegateCompat pauseDelegate;
    private final Lazy powerInteractor;
    private final AccessibilityDelegateCompat resumeDelegate;
    private final Lazy sfpsSensorInteractor;
    private final Lazy sideFpsProgressBarViewModel;
    private final Lazy windowManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final void bind(View view, SideFpsOverlayViewModel sideFpsOverlayViewModel, WindowManager windowManager) {
            RepeatWhenAttachedKt.repeatWhenAttached$default(view, null, new SideFpsOverlayViewBinder$Companion$bind$1(view, sideFpsOverlayViewModel, windowManager, null), 3);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.ui.binder.SideFpsOverlayViewBinder$start$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.biometrics.ui.binder.SideFpsOverlayViewBinder$start$1$1, reason: invalid class name and collision with other inner class name */
        public final class C01211 implements FlowCollector {
            public final /* synthetic */ int $r8$classId;
            public /* synthetic */ Object this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.biometrics.ui.binder.SideFpsOverlayViewBinder$start$1$1$1, reason: invalid class name and collision with other inner class name */
            /* loaded from: classes6.dex */
            final class C01221 extends SuspendLambda implements Function6 {
                /* synthetic */ Object L$0;
                /* synthetic */ boolean Z$0;
                /* synthetic */ boolean Z$1;
                /* synthetic */ boolean Z$2;
                /* synthetic */ boolean Z$3;
                int label;
                final /* synthetic */ SideFpsOverlayViewBinder this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C01221(SideFpsOverlayViewBinder sideFpsOverlayViewBinder, Continuation continuation) {
                    super(6, continuation);
                    this.this$0 = sideFpsOverlayViewBinder;
                }

                @Override // kotlin.jvm.functions.Function6
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
                    boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                    boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
                    boolean zBooleanValue3 = ((Boolean) obj4).booleanValue();
                    boolean zBooleanValue4 = ((Boolean) obj5).booleanValue();
                    C01221 c01221 = new C01221(this.this$0, (Continuation) obj6);
                    c01221.L$0 = (AuthenticationReason) obj;
                    c01221.Z$0 = zBooleanValue;
                    c01221.Z$1 = zBooleanValue2;
                    c01221.Z$2 = zBooleanValue3;
                    c01221.Z$3 = zBooleanValue4;
                    return c01221.invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    AuthenticationReason authenticationReason = (AuthenticationReason) this.L$0;
                    boolean z = this.Z$0;
                    boolean z2 = this.Z$1;
                    boolean z3 = this.Z$2;
                    boolean z4 = this.Z$3;
                    IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    StringBuilder sb = new StringBuilder("systemServerAuthReason = ");
                    sb.append(authenticationReason);
                    sb.append(", showIndicatorForDeviceEntry = ");
                    sb.append(z);
                    OplusLockIconView$$ExternalSyntheticOutline0.m(", progressBarIsVisible = ", ", isInRearDisplayMode = ", sb, z2, z3);
                    sb.append(" isAsleep = ");
                    sb.append(z4);
                    Log.d(SideFpsOverlayViewBinder.TAG, sb.toString());
                    if (z3 || z2) {
                        SideFpsOverlayViewBinder.access$hide(this.this$0);
                    } else if (Intrinsics.areEqual(authenticationReason, AuthenticationReason.NotRunning.INSTANCE)) {
                        if (!z) {
                            SideFpsOverlayViewBinder.access$hide(this.this$0);
                        } else if (z4) {
                            Log.e(SideFpsOverlayViewBinder.TAG, "requesting SideFpsIndicator for DeviceEntry while asleep.");
                            SideFpsOverlayViewBinder.access$hide(this.this$0);
                        } else {
                            SideFpsOverlayViewBinder.access$show(this.this$0);
                        }
                    } else if (z4) {
                        Log.e(SideFpsOverlayViewBinder.TAG, "requesting SideFpsIndicator for " + authenticationReason + " while asleep.");
                        SideFpsOverlayViewBinder.access$hide(this.this$0);
                    } else {
                        SideFpsOverlayViewBinder.access$show(this.this$0);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.biometrics.ui.binder.SideFpsOverlayViewBinder$start$1$1$2, reason: invalid class name */
            /* loaded from: classes6.dex */
            public final class AnonymousClass2 implements FlowCollector {
                public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    return Unit.INSTANCE;
                }
            }

            public /* synthetic */ C01211(int i) {
                this.$r8$classId = i;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                switch (this.$r8$classId) {
                    case 0:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        SideFpsOverlayViewBinder sideFpsOverlayViewBinder = (SideFpsOverlayViewBinder) this.this$0;
                        OplusSideFpsControllerEx oplusSideFpsControllerEx = sideFpsOverlayViewBinder.oplusSideFpsController;
                        oplusSideFpsControllerEx.getClass();
                        if (!(oplusSideFpsControllerEx instanceof OplusSideFpsControllerExImpl) && zBooleanValue) {
                            Object objCollect = FlowKt.combine(((BiometricStatusInteractor) sideFpsOverlayViewBinder.biometricStatusInteractor.get()).getSfpsAuthenticationReason(), ((DeviceEntrySideFpsOverlayInteractor) sideFpsOverlayViewBinder.deviceEntrySideFpsOverlayInteractor.get()).getShowIndicatorForDeviceEntry(), ((SideFpsProgressBarViewModel) sideFpsOverlayViewBinder.sideFpsProgressBarViewModel.get()).isVisible(), ((DisplayStateInteractor) sideFpsOverlayViewBinder.displayStateInteractor.get()).isInRearDisplayMode(), ((PowerInteractor) sideFpsOverlayViewBinder.powerInteractor.get()).isAsleep(), new C01221(sideFpsOverlayViewBinder, null)).collect(AnonymousClass2.INSTANCE, continuation);
                            if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                break;
                            }
                        } else {
                            break;
                        }
                        break;
                    default:
                        LottieAnimationView lottieAnimationView = (LottieAnimationView) this.this$0;
                        SideFpsOverlayViewBinderKt$addOverlayDynamicColor$1 sideFpsOverlayViewBinderKt$addOverlayDynamicColor$1 = new SideFpsOverlayViewBinderKt$addOverlayDynamicColor$1();
                        sideFpsOverlayViewBinderKt$addOverlayDynamicColor$1.$colorCallbacks = (List) obj;
                        sideFpsOverlayViewBinderKt$addOverlayDynamicColor$1.$this_addOverlayDynamicColor = lottieAnimationView;
                        VarHandle.storeStoreFence();
                        lottieAnimationView.addLottieOnCompositionLoadedListener(sideFpsOverlayViewBinderKt$addOverlayDynamicColor$1);
                        break;
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SideFpsOverlayViewBinder.this.new AnonymousClass1(continuation);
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
                Flow flowIsAvailable = ((SideFpsSensorInteractor) SideFpsOverlayViewBinder.this.sfpsSensorInteractor.get()).isAvailable();
                SideFpsOverlayViewBinder sideFpsOverlayViewBinder = SideFpsOverlayViewBinder.this;
                C01211 c01211 = new C01211(0);
                c01211.this$0 = sideFpsOverlayViewBinder;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flowIsAvailable.collect(c01211, this) == coroutine_suspended) {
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

    public SideFpsOverlayViewBinder(CoroutineScope coroutineScope, Context context, Lazy lazy, Lazy lazy2, Lazy lazy3, Lazy lazy4, Lazy lazy5, Lazy lazy6, Lazy lazy7, Lazy lazy8, OplusSideFpsControllerEx oplusSideFpsControllerEx) {
        this.applicationScope = coroutineScope;
        this.applicationContext = context;
        this.biometricStatusInteractor = lazy;
        this.displayStateInteractor = lazy2;
        this.deviceEntrySideFpsOverlayInteractor = lazy3;
        this.layoutInflater = lazy4;
        this.sideFpsProgressBarViewModel = lazy5;
        this.sfpsSensorInteractor = lazy6;
        this.windowManager = lazy7;
        this.powerInteractor = lazy8;
        this.oplusSideFpsController = oplusSideFpsControllerEx;
        final int i = 0;
        this.pauseDelegate = new AccessibilityDelegateCompat() { // from class: com.android.systemui.biometrics.ui.binder.SideFpsOverlayViewBinder$pauseDelegate$1
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
                switch (i) {
                    case 0:
                        if (accessibilityEvent.getEventType() != 32) {
                            break;
                        }
                        break;
                    default:
                        if (accessibilityEvent.getEventType() != 32) {
                            break;
                        }
                        break;
                }
                return super.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
            }

            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                switch (i) {
                    case 0:
                        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
                        accessibilityNodeInfoCompat.addAction(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(16, view.getContext().getString(R.string.pause_animation)));
                        break;
                    default:
                        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
                        accessibilityNodeInfoCompat.addAction(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(16, view.getContext().getString(R.string.resume_animation)));
                        break;
                }
            }
        };
        final int i2 = 1;
        this.resumeDelegate = new AccessibilityDelegateCompat() { // from class: com.android.systemui.biometrics.ui.binder.SideFpsOverlayViewBinder$pauseDelegate$1
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
                switch (i2) {
                    case 0:
                        if (accessibilityEvent.getEventType() != 32) {
                            break;
                        }
                        break;
                    default:
                        if (accessibilityEvent.getEventType() != 32) {
                            break;
                        }
                        break;
                }
                return super.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
            }

            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                switch (i2) {
                    case 0:
                        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
                        accessibilityNodeInfoCompat.addAction(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(16, view.getContext().getString(R.string.pause_animation)));
                        break;
                    default:
                        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
                        accessibilityNodeInfoCompat.addAction(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(16, view.getContext().getString(R.string.resume_animation)));
                        break;
                }
            }
        };
    }

    public static final void access$hide(SideFpsOverlayViewBinder sideFpsOverlayViewBinder) {
        View view = sideFpsOverlayViewBinder.overlayView;
        if (view != null) {
            LottieAnimationView lottieAnimationView = (LottieAnimationView) view.requireViewById(R.id.sidefps_animation);
            lottieAnimationView.removeAllLottieOnCompositionLoadedListener();
            lottieAnimationView.pauseAnimation();
            Log.d(TAG, "hide(): removing overlayView " + sideFpsOverlayViewBinder.overlayView + ", setting to null");
            ((WindowManager) sideFpsOverlayViewBinder.windowManager.get()).removeView(sideFpsOverlayViewBinder.overlayView);
            sideFpsOverlayViewBinder.overlayView = null;
        }
    }

    public static final void access$show(SideFpsOverlayViewBinder sideFpsOverlayViewBinder) {
        View view = sideFpsOverlayViewBinder.overlayView;
        if (view != null && view.isAttachedToWindow()) {
            Log.d(TAG, "show(): overlayView " + sideFpsOverlayViewBinder.overlayView + " isAttachedToWindow already, ignoring show request");
            return;
        }
        sideFpsOverlayViewBinder.overlayView = ((LayoutInflater) sideFpsOverlayViewBinder.layoutInflater.get()).inflate(R.layout.sidefps_view, (ViewGroup) null, false);
        SideFpsOverlayViewModel sideFpsOverlayViewModel = new SideFpsOverlayViewModel(sideFpsOverlayViewBinder.applicationContext, (DeviceEntrySideFpsOverlayInteractor) sideFpsOverlayViewBinder.deviceEntrySideFpsOverlayInteractor.get(), (DisplayStateInteractor) sideFpsOverlayViewBinder.displayStateInteractor.get(), (SideFpsSensorInteractor) sideFpsOverlayViewBinder.sfpsSensorInteractor.get());
        Companion companion = Companion;
        View view2 = sideFpsOverlayViewBinder.overlayView;
        view2.getClass();
        companion.bind(view2, sideFpsOverlayViewModel, (WindowManager) sideFpsOverlayViewBinder.windowManager.get());
        View view3 = sideFpsOverlayViewBinder.overlayView;
        view3.getClass();
        view3.setVisibility(4);
        View view4 = sideFpsOverlayViewBinder.overlayView;
        view4.getClass();
        SideFpsOverlayViewBinder$show$1 sideFpsOverlayViewBinder$show$1 = new SideFpsOverlayViewBinder$show$1();
        sideFpsOverlayViewBinder$show$1.this$0 = sideFpsOverlayViewBinder;
        VarHandle.storeStoreFence();
        view4.setOnClickListener(sideFpsOverlayViewBinder$show$1);
        View view5 = sideFpsOverlayViewBinder.overlayView;
        view5.getClass();
        ViewCompat.setAccessibilityDelegate(view5, sideFpsOverlayViewBinder.pauseDelegate);
        Log.d(TAG, "show(): adding overlayView " + sideFpsOverlayViewBinder.overlayView);
        ((WindowManager) sideFpsOverlayViewBinder.windowManager.get()).addView(sideFpsOverlayViewBinder.overlayView, sideFpsOverlayViewModel.getDefaultOverlayViewParams());
    }

    public static final void access$toggleAnimation(SideFpsOverlayViewBinder sideFpsOverlayViewBinder, LottieAnimationView lottieAnimationView) {
        sideFpsOverlayViewBinder.getClass();
        if (lottieAnimationView.isAnimating()) {
            lottieAnimationView.pauseAnimation();
            ViewCompat.setAccessibilityDelegate(lottieAnimationView, sideFpsOverlayViewBinder.resumeDelegate);
        } else {
            lottieAnimationView.resumeAnimation();
            ViewCompat.setAccessibilityDelegate(lottieAnimationView, sideFpsOverlayViewBinder.pauseDelegate);
        }
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        CoroutineTracingKt.launchTraced$default(this.applicationScope, null, null, null, new AnonymousClass1(null), 7);
    }
}
