package com.android.systemui.biometrics.domain.interactor;

import android.content.Context;
import android.hardware.fingerprint.FingerprintManager;
import android.hardware.fingerprint.FingerprintSensorPropertiesInternal;
import android.util.Log;
import android.view.MotionEvent;
import com.android.systemui.R;
import com.android.systemui.biometrics.AuthController;
import com.android.systemui.biometrics.shared.model.UdfpsOverlayParams;
import com.android.systemui.biometrics.ui.viewmodel.UdfpsTouchOverlayViewModel;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class UdfpsOverlayInteractor {
    public static final Companion Companion = new Companion();
    private static final String TAG = "UdfpsOverlayInteractor";
    private MutableStateFlow _requestId;
    private MutableStateFlow _shouldHandleTouches;
    private final AuthController authController;
    private final Context context;
    private final FingerprintManager fingerprintManager;
    private final Flow iconPadding;
    public final int iconSize;
    private Job isUpdatingSetHandleTouchesJob;
    private final StateFlow requestId;
    private final CoroutineScope scope;
    private final SelectedUserInteractor selectedUserInteractor;
    private final StateFlow shouldHandleTouches;
    private final StateFlow udfpsOverlayParams;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.domain.interactor.UdfpsOverlayInteractor$setTouchHandlingViewModel$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ UdfpsTouchOverlayViewModel $touchOverlayViewModel;
        int label;
        final /* synthetic */ UdfpsOverlayInteractor this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.biometrics.domain.interactor.UdfpsOverlayInteractor$setTouchHandlingViewModel$1$1, reason: invalid class name and collision with other inner class name */
        public final class C00871 implements FlowCollector {
            public /* synthetic */ UdfpsTouchOverlayViewModel $touchOverlayViewModel;
            public /* synthetic */ UdfpsOverlayInteractor this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                Log.d(UdfpsOverlayInteractor.TAG, this.$touchOverlayViewModel + " update shouldHandleTouches=" + zBooleanValue);
                this.this$0.setHandleTouches(zBooleanValue);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(UdfpsTouchOverlayViewModel udfpsTouchOverlayViewModel, UdfpsOverlayInteractor udfpsOverlayInteractor, Continuation continuation) {
            super(2, continuation);
            this.$touchOverlayViewModel = udfpsTouchOverlayViewModel;
            this.this$0 = udfpsOverlayInteractor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$touchOverlayViewModel, this.this$0, continuation);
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
                Flow shouldHandleTouches = this.$touchOverlayViewModel.getShouldHandleTouches();
                UdfpsTouchOverlayViewModel udfpsTouchOverlayViewModel = this.$touchOverlayViewModel;
                UdfpsOverlayInteractor udfpsOverlayInteractor = this.this$0;
                C00871 c00871 = new C00871();
                c00871.$touchOverlayViewModel = udfpsTouchOverlayViewModel;
                c00871.this$0 = udfpsOverlayInteractor;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (shouldHandleTouches.collect(c00871, this) == coroutine_suspended) {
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

    public UdfpsOverlayInteractor(Context context, AuthController authController, SelectedUserInteractor selectedUserInteractor, FingerprintManager fingerprintManager, CoroutineScope coroutineScope) {
        this.context = context;
        this.authController = authController;
        this.selectedUserInteractor = selectedUserInteractor;
        this.fingerprintManager = fingerprintManager;
        this.scope = coroutineScope;
        float f = context.getResources().getFloat(R.dimen.pixel_pitch);
        if (f <= 0.0f) {
            Log.e(TAG, "invalid pixelPitch: " + f + ". Pixel pitch must be updated per device.");
        }
        this.iconSize = (int) (context.getResources().getFloat(R.dimen.udfps_icon_size) / f);
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(0L);
        this._requestId = MutableStateFlow;
        this.requestId = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow MutableStateFlow2 = StateFlowKt.MutableStateFlow(Boolean.TRUE);
        this._shouldHandleTouches = MutableStateFlow2;
        this.shouldHandleTouches = FlowKt.asStateFlow(MutableStateFlow2);
        StateFlow stateFlowStateIn = FlowKt.stateIn(FlowConflatedKt.conflatedCallbackFlow(new UdfpsOverlayInteractor$udfpsOverlayParams$1(this, null)), coroutineScope, SharingStarted.Companion.getEagerly(), new UdfpsOverlayParams());
        this.udfpsOverlayParams = stateFlowStateIn;
        UdfpsOverlayInteractor$special$$inlined$map$1 udfpsOverlayInteractor$special$$inlined$map$1 = new UdfpsOverlayInteractor$special$$inlined$map$1();
        udfpsOverlayInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = stateFlowStateIn;
        udfpsOverlayInteractor$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.iconPadding = FlowKt.distinctUntilChanged(udfpsOverlayInteractor$special$$inlined$map$1);
    }

    public final Flow getIconPadding() {
        return this.iconPadding;
    }

    public final StateFlow getRequestId() {
        return this.requestId;
    }

    public final StateFlow getShouldHandleTouches() {
        return this.shouldHandleTouches;
    }

    public final StateFlow getUdfpsOverlayParams() {
        return this.udfpsOverlayParams;
    }

    public final boolean isTouchWithinUdfpsArea(MotionEvent motionEvent) {
        return this.authController.isUdfpsEnrolled(this.selectedUserInteractor.getSelectedUserId()) && ((UdfpsOverlayParams) this.udfpsOverlayParams.getValue()).getOverlayBounds().contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
    }

    public final void setHandleTouches(boolean z) {
        if (this.authController.isUdfpsSupported()) {
            FingerprintManager fingerprintManager = this.fingerprintManager;
            if (fingerprintManager != null) {
                long jLongValue = ((Number) this.requestId.getValue()).longValue();
                List<FingerprintSensorPropertiesInternal> udfpsProps = this.authController.getUdfpsProps();
                udfpsProps.getClass();
                fingerprintManager.setIgnoreDisplayTouches(jLongValue, udfpsProps.get(0).sensorId, !z);
            }
        } else {
            Log.d(TAG, "setIgnoreDisplayTouches not set, UDFPS not supported");
        }
        this._shouldHandleTouches.setValue(Boolean.valueOf(z));
    }

    public final void setRequestId(long j) {
        this._requestId.setValue(Long.valueOf(j));
    }

    public final void setTouchHandlingViewModel(UdfpsTouchOverlayViewModel udfpsTouchOverlayViewModel) {
        if (this.isUpdatingSetHandleTouchesJob != null) {
            Log.w(TAG, udfpsTouchOverlayViewModel + " setTouchHandlingViewModel is called when there's already an existing viewModel handling touches. This shouldn't occur.");
            stopHandlingTouches();
        }
        Job jobLaunch$default = BuildersKt.launch$default(this.scope, null, null, new AnonymousClass1(udfpsTouchOverlayViewModel, this, null), 3);
        this.isUpdatingSetHandleTouchesJob = jobLaunch$default;
        if (jobLaunch$default != null) {
            UdfpsOverlayInteractor$$ExternalSyntheticLambda0 udfpsOverlayInteractor$$ExternalSyntheticLambda0 = new UdfpsOverlayInteractor$$ExternalSyntheticLambda0();
            udfpsOverlayInteractor$$ExternalSyntheticLambda0.f$0 = udfpsTouchOverlayViewModel;
            udfpsOverlayInteractor$$ExternalSyntheticLambda0.f$1 = this;
            VarHandle.storeStoreFence();
            jobLaunch$default.invokeOnCompletion(udfpsOverlayInteractor$$ExternalSyntheticLambda0);
        }
    }

    public final void stopHandlingTouches() {
        Job job = this.isUpdatingSetHandleTouchesJob;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        this.isUpdatingSetHandleTouchesJob = null;
    }
}
