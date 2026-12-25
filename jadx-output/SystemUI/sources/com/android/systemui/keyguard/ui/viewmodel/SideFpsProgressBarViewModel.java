package com.android.systemui.keyguard.ui.viewmodel;

import android.animation.ValueAnimator;
import android.content.Context;
import com.android.systemui.R;
import com.android.systemui.biometrics.domain.interactor.BiometricStatusInteractor;
import com.android.systemui.biometrics.domain.interactor.SideFpsSensorInteractor;
import com.android.systemui.biometrics.shared.model.AuthenticationReason;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryFingerprintAuthInteractor;
import com.android.systemui.display.domain.interactor.DisplayStateInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.statusbar.phone.DozeServiceHost;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SideFpsProgressBarViewModel {
    private ValueAnimator _animator;
    private final MutableStateFlow _progress;
    private final MutableStateFlow _visible;
    private Job animatorJob;
    private final CoroutineScope applicationScope;
    private final Context context;
    private final DozeServiceHost dozeServiceHost;
    private final Flow isFingerprintAuthRunning;
    private final Flow isProlongedTouchRequiredForAuthentication;
    private final Flow isVisible;
    private final KeyguardInteractor keyguardInteractor;
    private final CoroutineDispatcher mainDispatcher;
    private final Flow mergedFingerprintAuthenticationStatus;
    private final PowerInteractor powerInteractor;
    private final Flow progress;
    private final Flow progressBarLength;
    private final Flow progressBarLocation;
    public final int progressBarThickness;
    private final Flow rotation;
    private final SideFpsSensorInteractor sfpsSensorInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.ui.viewmodel.SideFpsProgressBarViewModel$isFingerprintAuthRunning$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        /* synthetic */ boolean Z$0;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(3, (Continuation) obj3);
            anonymousClass1.Z$0 = zBooleanValue;
            anonymousClass1.L$0 = (AuthenticationReason) obj2;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            AuthenticationReason authenticationReason = (AuthenticationReason) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(z || Intrinsics.areEqual(authenticationReason, AuthenticationReason.BiometricPromptAuthentication.INSTANCE));
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    public SideFpsProgressBarViewModel(Context context, BiometricStatusInteractor biometricStatusInteractor, DeviceEntryFingerprintAuthInteractor deviceEntryFingerprintAuthInteractor, SideFpsSensorInteractor sideFpsSensorInteractor, DozeServiceHost dozeServiceHost, KeyguardInteractor keyguardInteractor, DisplayStateInteractor displayStateInteractor, CoroutineDispatcher coroutineDispatcher, CoroutineScope coroutineScope, PowerInteractor powerInteractor) {
        this.context = context;
        this.sfpsSensorInteractor = sideFpsSensorInteractor;
        this.dozeServiceHost = dozeServiceHost;
        this.keyguardInteractor = keyguardInteractor;
        this.mainDispatcher = coroutineDispatcher;
        this.applicationScope = coroutineScope;
        this.powerInteractor = powerInteractor;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(Float.valueOf(0.0f));
        this._progress = MutableStateFlow;
        MutableStateFlow MutableStateFlow2 = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this._visible = MutableStateFlow2;
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.merge(biometricStatusInteractor.getFingerprintAcquiredStatus(), deviceEntryFingerprintAuthInteractor.getAuthenticationStatus()));
        SideFpsProgressBarViewModel$special$$inlined$map$1 sideFpsProgressBarViewModel$special$$inlined$map$1 = new SideFpsProgressBarViewModel$special$$inlined$map$1(1);
        sideFpsProgressBarViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = flowDistinctUntilChanged;
        VarHandle.storeStoreFence();
        this.mergedFingerprintAuthenticationStatus = sideFpsProgressBarViewModel$special$$inlined$map$1;
        this.isVisible = FlowKt.asStateFlow(MutableStateFlow2);
        this.progress = FlowKt.asStateFlow(MutableStateFlow);
        Flow sensorLocation = sideFpsSensorInteractor.getSensorLocation();
        SideFpsProgressBarViewModel$special$$inlined$map$1 sideFpsProgressBarViewModel$special$$inlined$map$12 = new SideFpsProgressBarViewModel$special$$inlined$map$1(0);
        sideFpsProgressBarViewModel$special$$inlined$map$12.$this_unsafeTransform$inlined = sensorLocation;
        VarHandle.storeStoreFence();
        this.progressBarLength = FlowKt.distinctUntilChanged(sideFpsProgressBarViewModel$special$$inlined$map$12);
        this.progressBarThickness = (int) context.getResources().getDimension(R.dimen.sfps_progress_bar_thickness);
        Flow flowCombine = FlowKt.combine(displayStateInteractor.getCurrentRotation(), sideFpsSensorInteractor.getSensorLocation(), SideFpsProgressBarViewModel$progressBarLocation$3.INSTANCE);
        SideFpsProgressBarViewModel$special$$inlined$map$2 sideFpsProgressBarViewModel$special$$inlined$map$2 = new SideFpsProgressBarViewModel$special$$inlined$map$2();
        sideFpsProgressBarViewModel$special$$inlined$map$2.$this_unsafeTransform$inlined = flowCombine;
        sideFpsProgressBarViewModel$special$$inlined$map$2.this$0 = this;
        VarHandle.storeStoreFence();
        this.progressBarLocation = sideFpsProgressBarViewModel$special$$inlined$map$2;
        this.isFingerprintAuthRunning = FlowKt.combine(deviceEntryFingerprintAuthInteractor.isRunning(), biometricStatusInteractor.getSfpsAuthenticationReason(), new AnonymousClass1(3, null));
        Flow flowCombine2 = FlowKt.combine(displayStateInteractor.getCurrentRotation(), sideFpsSensorInteractor.getSensorLocation(), SideFpsProgressBarViewModel$rotation$3.INSTANCE);
        SideFpsProgressBarViewModel$special$$inlined$map$1 sideFpsProgressBarViewModel$special$$inlined$map$13 = new SideFpsProgressBarViewModel$special$$inlined$map$1(2);
        sideFpsProgressBarViewModel$special$$inlined$map$13.$this_unsafeTransform$inlined = flowCombine2;
        VarHandle.storeStoreFence();
        this.rotation = sideFpsProgressBarViewModel$special$$inlined$map$13;
        this.isProlongedTouchRequiredForAuthentication = sideFpsSensorInteractor.isProlongedTouchRequiredForAuthentication();
    }

    public final Flow getProgress() {
        return this.progress;
    }

    public final Flow getProgressBarLength() {
        return this.progressBarLength;
    }

    public final Flow getProgressBarLocation() {
        return this.progressBarLocation;
    }

    public final int getProgressBarThickness() {
        return this.progressBarThickness;
    }

    public final Flow getRotation() {
        return this.rotation;
    }

    public final Flow isFingerprintAuthRunning() {
        return this.isFingerprintAuthRunning;
    }

    public final Flow isProlongedTouchRequiredForAuthentication() {
        return this.isProlongedTouchRequiredForAuthentication;
    }

    public final Flow isVisible() {
        return this.isVisible;
    }

    public final void setVisible(boolean z) {
        this._visible.setValue(Boolean.valueOf(z));
    }
}
