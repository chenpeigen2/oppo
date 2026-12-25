package com.android.systemui.biometrics;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.hardware.fingerprint.IUdfpsOverlayControllerCallback;
import android.os.Build;
import android.os.RemoteException;
import android.os.Trace;
import android.util.Log;
import android.util.RotationUtils;
import android.view.LayoutInflater;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.biometrics.domain.interactor.UdfpsOverlayInteractor;
import com.android.systemui.biometrics.shared.model.UdfpsOverlayParams;
import com.android.systemui.biometrics.ui.binder.UdfpsTouchOverlayBinder;
import com.android.systemui.biometrics.ui.view.UdfpsTouchOverlay;
import com.android.systemui.biometrics.ui.viewmodel.UdfpsTouchOverlayViewModel;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.power.shared.model.WakefulnessModel;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class UdfpsControllerOverlay {
    private final AccessibilityManager accessibilityManager;
    private Runnable addViewRunnable;
    private final IUdfpsOverlayControllerCallback controllerCallback;
    private final WindowManager.LayoutParams coreLayoutParams;
    private final Flow currentStateUpdatedToOffAodDozingOrDreaming;
    private final Lazy defaultUdfpsTouchOverlayViewModel;
    private final Lazy deviceEntryUdfpsTouchOverlayViewModel;
    private final LayoutInflater inflater;
    private final KeyguardStateController keyguardStateController;
    private final KeyguardUpdateMonitor keyguardUpdateMonitor;
    private Job listenForCurrentKeyguardState;
    private final Function2 onTouch;
    private View.OnAttachStateChangeListener overlayAttachStateListener;
    private UdfpsOverlayParams overlayParams;
    private AccessibilityManager.TouchExplorationStateChangeListener overlayTouchListener;
    private UdfpsTouchOverlay overlayTouchView;
    private final PowerInteractor powerInteractor;
    private final Lazy promptUdfpsTouchOverlayViewModel;
    public final long requestId;
    public final int requestReason;
    private final CoroutineScope scope;
    private Rect sensorBounds;
    private UdfpsDisplayModeProvider udfpsDisplayModeProvider;
    private final UdfpsOverlayInteractor udfpsOverlayInteractor;
    private final WindowManager windowManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.UdfpsControllerOverlay$addViewNowOrLater$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ View $view;
        public /* synthetic */ UdfpsControllerOverlay this$0;

        @Override // java.lang.Runnable
        public final void run() {
            Trace.setCounter("UdfpsAddView", 1L);
            if (Build.IS_DEBUGGABLE) {
                Log.d("UdfpsControllerOverlay", "adding view=" + this.$view);
            }
            WindowManager windowManager = this.this$0.windowManager;
            View view = this.$view;
            UdfpsControllerOverlay udfpsControllerOverlay = this.this$0;
            WindowManager.LayoutParams layoutParams = udfpsControllerOverlay.coreLayoutParams;
            udfpsControllerOverlay.updateDimensions(layoutParams);
            windowManager.addView(view, layoutParams);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.UdfpsControllerOverlay$addViewNowOrLater$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.biometrics.UdfpsControllerOverlay$addViewNowOrLater$2$1, reason: invalid class name */
        public final class AnonymousClass1 implements FlowCollector {
            public /* synthetic */ UdfpsControllerOverlay this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                this.this$0.addViewIfPending();
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return UdfpsControllerOverlay.this.new AnonymousClass2(continuation);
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
                Flow flow = UdfpsControllerOverlay.this.currentStateUpdatedToOffAodDozingOrDreaming;
                UdfpsControllerOverlay udfpsControllerOverlay = UdfpsControllerOverlay.this;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                anonymousClass1.this$0 = udfpsControllerOverlay;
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

    public UdfpsControllerOverlay(LayoutInflater layoutInflater, WindowManager windowManager, AccessibilityManager accessibilityManager, KeyguardUpdateMonitor keyguardUpdateMonitor, KeyguardStateController keyguardStateController, UdfpsDisplayModeProvider udfpsDisplayModeProvider, long j, int i, IUdfpsOverlayControllerCallback iUdfpsOverlayControllerCallback, Function2 function2, KeyguardTransitionInteractor keyguardTransitionInteractor, Lazy lazy, Lazy lazy2, Lazy lazy3, UdfpsOverlayInteractor udfpsOverlayInteractor, PowerInteractor powerInteractor, CoroutineScope coroutineScope, Lazy lazy4) {
        this.inflater = layoutInflater;
        this.windowManager = windowManager;
        this.accessibilityManager = accessibilityManager;
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        this.keyguardStateController = keyguardStateController;
        this.udfpsDisplayModeProvider = udfpsDisplayModeProvider;
        this.requestId = j;
        this.requestReason = i;
        this.controllerCallback = iUdfpsOverlayControllerCallback;
        this.onTouch = function2;
        this.deviceEntryUdfpsTouchOverlayViewModel = lazy;
        this.defaultUdfpsTouchOverlayViewModel = lazy2;
        this.promptUdfpsTouchOverlayViewModel = lazy3;
        this.udfpsOverlayInteractor = udfpsOverlayInteractor;
        this.powerInteractor = powerInteractor;
        this.scope = coroutineScope;
        StateFlow currentKeyguardState = keyguardTransitionInteractor.getCurrentKeyguardState();
        UdfpsControllerOverlay$special$$inlined$map$1 udfpsControllerOverlay$special$$inlined$map$1 = new UdfpsControllerOverlay$special$$inlined$map$1(1);
        udfpsControllerOverlay$special$$inlined$map$1.$this_unsafeTransform$inlined = currentKeyguardState;
        VarHandle.storeStoreFence();
        UdfpsControllerOverlay$special$$inlined$map$1 udfpsControllerOverlay$special$$inlined$map$12 = new UdfpsControllerOverlay$special$$inlined$map$1(0);
        udfpsControllerOverlay$special$$inlined$map$12.$this_unsafeTransform$inlined = udfpsControllerOverlay$special$$inlined$map$1;
        VarHandle.storeStoreFence();
        this.currentStateUpdatedToOffAodDozingOrDreaming = FlowKt.merge(udfpsControllerOverlay$special$$inlined$map$12, FlowKt.emptyFlow());
        this.overlayParams = new UdfpsOverlayParams();
        this.sensorBounds = new Rect();
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(2024, 0, -3);
        layoutParams.setTitle("UdfpsControllerOverlay");
        layoutParams.setFitInsetsTypes(0);
        layoutParams.gravity = 51;
        layoutParams.layoutInDisplayCutoutMode = 3;
        layoutParams.flags = 16777512;
        layoutParams.privateFlags = 538968064;
        layoutParams.accessibilityTitle = " ";
        layoutParams.inputFeatures = 4;
        this.coreLayoutParams = layoutParams;
    }

    public final void addViewIfPending() {
        Runnable runnable = this.addViewRunnable;
        if (runnable != null) {
            Job job = this.listenForCurrentKeyguardState;
            if (job != null) {
                Job.Key key = Job.Key;
                job.cancel(null);
            }
            runnable.run();
        }
        this.addViewRunnable = null;
    }

    public final void addViewNowOrLater(UdfpsTouchOverlay udfpsTouchOverlay) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$view = udfpsTouchOverlay;
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.addViewRunnable = anonymousClass1;
        if (((WakefulnessModel) this.powerInteractor.getDetailedWakefulness().getValue()).isAwake()) {
            addViewIfPending();
            return;
        }
        Job job = this.listenForCurrentKeyguardState;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        this.listenForCurrentKeyguardState = CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new AnonymousClass2(null), 7);
    }

    public final void cancel() {
        try {
            this.controllerCallback.onUserCanceled();
        } catch (RemoteException e) {
            Log.e("UdfpsControllerOverlay", "Remote exception", e);
        }
    }

    public final long getRequestId() {
        return this.requestId;
    }

    public final int getRequestReason() {
        return this.requestReason;
    }

    public final View getTouchOverlay() {
        return this.overlayTouchView;
    }

    public final void hide() {
        BluetoothUtils$$ExternalSyntheticOutline0.m("hideUdfpsControllerOverlay wasShowing=", "UdfpsControllerOverlay", getTouchOverlay() != null);
        this.udfpsOverlayInteractor.stopHandlingTouches();
        this.udfpsDisplayModeProvider.disable(null);
        View touchOverlay = getTouchOverlay();
        if (touchOverlay != null) {
            if (touchOverlay.getParent() != null) {
                if (Build.IS_DEBUGGABLE) {
                    Log.d("UdfpsControllerOverlay", "removing view=" + touchOverlay);
                }
                this.windowManager.removeView(touchOverlay);
            }
            Trace.setCounter("UdfpsAddView", 0L);
            touchOverlay.setOnTouchListener(null);
            touchOverlay.setOnHoverListener(null);
            View.OnAttachStateChangeListener onAttachStateChangeListener = this.overlayAttachStateListener;
            if (onAttachStateChangeListener != null) {
                touchOverlay.removeOnAttachStateChangeListener(onAttachStateChangeListener);
            }
            AccessibilityManager.TouchExplorationStateChangeListener touchExplorationStateChangeListener = this.overlayTouchListener;
            if (touchExplorationStateChangeListener != null) {
                this.accessibilityManager.removeTouchExplorationStateChangeListener(touchExplorationStateChangeListener);
            }
        }
        this.overlayTouchView = null;
        this.overlayTouchListener = null;
        Job job = this.listenForCurrentKeyguardState;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final boolean show(UdfpsOverlayParams udfpsOverlayParams, View.OnAttachStateChangeListener onAttachStateChangeListener) {
        if (getTouchOverlay() != null) {
            Log.d("UdfpsControllerOverlay", "showUdfpsOverlay | the overlay is already showing");
            return false;
        }
        this.overlayParams = udfpsOverlayParams;
        this.overlayAttachStateListener = onAttachStateChangeListener;
        this.sensorBounds = new Rect(udfpsOverlayParams.getSensorBounds());
        UdfpsOverlayInteractor udfpsOverlayInteractor = this.udfpsOverlayInteractor;
        int sensorType = this.overlayParams.getSensorType();
        int i = this.requestReason;
        if (sensorType == 2) {
            UdfpsOverlayInteractor udfpsOverlayInteractor2 = this.udfpsOverlayInteractor;
            if (i == 3) {
                udfpsOverlayInteractor2.setTouchHandlingViewModel((UdfpsTouchOverlayViewModel) this.promptUdfpsTouchOverlayViewModel.get());
            } else if (i != 4) {
                udfpsOverlayInteractor2.setTouchHandlingViewModel((UdfpsTouchOverlayViewModel) this.defaultUdfpsTouchOverlayViewModel.get());
            } else {
                udfpsOverlayInteractor2.setTouchHandlingViewModel((UdfpsTouchOverlayViewModel) this.deviceEntryUdfpsTouchOverlayViewModel.get());
            }
            udfpsOverlayInteractor = null;
        }
        try {
            UdfpsTouchOverlay udfpsTouchOverlay = (UdfpsTouchOverlay) this.inflater.inflate(R.layout.udfps_touch_overlay, (ViewGroup) null, false);
            if (i == 1 || i == 2 || i == 3) {
                udfpsTouchOverlay.setImportantForAccessibility(2);
            }
            View.OnAttachStateChangeListener onAttachStateChangeListener2 = this.overlayAttachStateListener;
            if (onAttachStateChangeListener2 != null) {
                udfpsTouchOverlay.addOnAttachStateChangeListener(onAttachStateChangeListener2);
            }
            addViewNowOrLater(udfpsTouchOverlay);
            if (i == 3) {
                UdfpsTouchOverlayBinder.bind(udfpsTouchOverlay, (UdfpsTouchOverlayViewModel) this.promptUdfpsTouchOverlayViewModel.get(), udfpsOverlayInteractor);
            } else if (i != 4) {
                UdfpsTouchOverlayBinder.bind(udfpsTouchOverlay, (UdfpsTouchOverlayViewModel) this.defaultUdfpsTouchOverlayViewModel.get(), udfpsOverlayInteractor);
            } else {
                UdfpsTouchOverlayBinder.bind(udfpsTouchOverlay, (UdfpsTouchOverlayViewModel) this.deviceEntryUdfpsTouchOverlayViewModel.get(), udfpsOverlayInteractor);
            }
            this.overlayTouchView = udfpsTouchOverlay;
            View touchOverlay = getTouchOverlay();
            if (touchOverlay != null) {
                this.accessibilityManager.isTouchExplorationEnabled();
                UdfpsControllerOverlay$show$2$1 udfpsControllerOverlay$show$2$1 = new UdfpsControllerOverlay$show$2$1();
                udfpsControllerOverlay$show$2$1.this$0 = this;
                udfpsControllerOverlay$show$2$1.$this_apply = touchOverlay;
                VarHandle.storeStoreFence();
                this.overlayTouchListener = udfpsControllerOverlay$show$2$1;
                this.accessibilityManager.addTouchExplorationStateChangeListener(udfpsControllerOverlay$show$2$1);
                AccessibilityManager.TouchExplorationStateChangeListener touchExplorationStateChangeListener = this.overlayTouchListener;
                if (touchExplorationStateChangeListener != null) {
                    touchExplorationStateChangeListener.onTouchExplorationStateChanged(true);
                }
            }
            return true;
        } catch (RuntimeException e) {
            Log.e("UdfpsControllerOverlay", "showUdfpsOverlay | failed to add window", e);
            return true;
        }
    }

    public final void updateDimensions(WindowManager.LayoutParams layoutParams) {
        int i = this.requestReason;
        Rect rect = (this.accessibilityManager.isTouchExplorationEnabled() && (i == 1 || i == 2)) ? new Rect(this.overlayParams.getSensorBounds()) : new Rect(0, 0, this.overlayParams.getNaturalDisplayWidth(), this.overlayParams.getNaturalDisplayHeight());
        int rotation = this.overlayParams.getRotation();
        if (rotation == 1 || rotation == 3) {
            if (((KeyguardStateControllerImpl) this.keyguardStateController).mShowing && (this.keyguardUpdateMonitor.mGoingToSleep || !((KeyguardStateControllerImpl) this.keyguardStateController).mOccluded)) {
                Surface.rotationToString(rotation);
                boolean z = this.keyguardUpdateMonitor.mGoingToSleep;
                boolean z2 = ((KeyguardStateControllerImpl) this.keyguardStateController).mOccluded;
            } else {
                Surface.rotationToString(rotation);
                RotationUtils.rotateBounds(rect, this.overlayParams.getNaturalDisplayWidth(), this.overlayParams.getNaturalDisplayHeight(), rotation);
                RotationUtils.rotateBounds(this.sensorBounds, this.overlayParams.getNaturalDisplayWidth(), this.overlayParams.getNaturalDisplayHeight(), rotation);
            }
        }
        layoutParams.x = rect.left;
        layoutParams.y = rect.top;
        layoutParams.height = rect.height();
        layoutParams.width = rect.width();
    }

    public final void updateOverlayParams(UdfpsOverlayParams udfpsOverlayParams) {
        this.overlayParams = udfpsOverlayParams;
        this.sensorBounds = udfpsOverlayParams.getSensorBounds();
        View touchOverlay = getTouchOverlay();
        if (touchOverlay == null || this.addViewRunnable != null) {
            return;
        }
        WindowManager windowManager = this.windowManager;
        WindowManager.LayoutParams layoutParams = this.coreLayoutParams;
        updateDimensions(layoutParams);
        windowManager.updateViewLayout(touchOverlay, layoutParams);
    }

    public final boolean show(UdfpsOverlayParams udfpsOverlayParams) {
        return show(udfpsOverlayParams, null);
    }
}
