package com.android.systemui.biometrics.domain.interactor;

import android.content.Context;
import android.content.res.Resources;
import android.view.WindowManager;
import com.android.systemui.R;
import com.android.systemui.display.domain.interactor.DisplayStateInteractor;
import com.android.systemui.keyguard.data.repository.BiometricSettingsRepository;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.log.SideFpsLogger;
import java.lang.invoke.VarHandle;
import java.util.Optional;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SideFpsSensorInteractor {
    private final Flow authenticationDuration;
    private final Context context;
    private final Flow isAvailable;
    private final Flow isProlongedTouchRequiredForAuthentication;
    private final Flow isSettingEnabled;
    private final SideFpsLogger logger;
    private final Flow sensorLocation;
    private final Flow sensorLocationForCurrentDisplay;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.domain.interactor.SideFpsSensorInteractor$isProlongedTouchRequiredForAuthentication$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(3, (Continuation) obj3);
            anonymousClass1.Z$0 = zBooleanValue;
            anonymousClass1.Z$1 = zBooleanValue2;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(z && z2);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    public SideFpsSensorInteractor(Context context, FingerprintPropertyInteractor fingerprintPropertyInteractor, WindowManager windowManager, DisplayStateInteractor displayStateInteractor, Optional<Object> optional, BiometricSettingsRepository biometricSettingsRepository, KeyguardTransitionInteractor keyguardTransitionInteractor, SideFpsLogger sideFpsLogger) throws Resources.NotFoundException {
        this.context = context;
        this.logger = sideFpsLogger;
        boolean z = context.getResources().getBoolean(R.bool.config_restToUnlockSupported);
        Flow flowCombine = FlowKt.combine(displayStateInteractor.getDisplayChanges(), fingerprintPropertyInteractor.getSensorLocations(), SideFpsSensorInteractor$sensorLocationForCurrentDisplay$3.INSTANCE);
        SideFpsSensorInteractor$special$$inlined$map$1 sideFpsSensorInteractor$special$$inlined$map$1 = new SideFpsSensorInteractor$special$$inlined$map$1(0);
        sideFpsSensorInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = flowCombine;
        sideFpsSensorInteractor$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        Flow flowFilterNotNull = FlowKt.filterNotNull(sideFpsSensorInteractor$special$$inlined$map$1);
        this.sensorLocationForCurrentDisplay = flowFilterNotNull;
        Flow flowIsSideFps = fingerprintPropertyInteractor.isSideFps();
        this.isAvailable = flowIsSideFps;
        Flow flowIsFinishedInStateWhere = keyguardTransitionInteractor.isFinishedInStateWhere(new SideFpsSensorInteractor$$ExternalSyntheticLambda0());
        SideFpsSensorInteractor$special$$inlined$map$1 sideFpsSensorInteractor$special$$inlined$map$12 = new SideFpsSensorInteractor$special$$inlined$map$1(1);
        sideFpsSensorInteractor$special$$inlined$map$12.$this_unsafeTransform$inlined = flowIsFinishedInStateWhere;
        sideFpsSensorInteractor$special$$inlined$map$12.this$0 = this;
        VarHandle.storeStoreFence();
        SideFpsSensorInteractor$special$$inlined$map$3 sideFpsSensorInteractor$special$$inlined$map$3 = new SideFpsSensorInteractor$special$$inlined$map$3();
        sideFpsSensorInteractor$special$$inlined$map$3.$this_unsafeTransform$inlined = sideFpsSensorInteractor$special$$inlined$map$12;
        VarHandle.storeStoreFence();
        this.authenticationDuration = FlowKt.onEach(sideFpsSensorInteractor$special$$inlined$map$3, new SideFpsSensorInteractor$authenticationDuration$4(this, null));
        Flow flowOnEach = FlowKt.onEach(FlowKt.transformLatest(biometricSettingsRepository.isFingerprintEnrolledAndEnabled(), new SideFpsSensorInteractor$special$$inlined$flatMapLatest$1(null, optional)), new SideFpsSensorInteractor$isSettingEnabled$2(this, null));
        this.isSettingEnabled = flowOnEach;
        this.isProlongedTouchRequiredForAuthentication = !z ? FlowKt.flowOf(Boolean.FALSE) : FlowKt.combine(flowIsSideFps, flowOnEach, new AnonymousClass1(3, null));
        Flow flowCombine2 = FlowKt.combine(displayStateInteractor.getCurrentRotation(), flowFilterNotNull, SideFpsSensorInteractor$sensorLocation$3.INSTANCE);
        SideFpsSensorInteractor$special$$inlined$map$1 sideFpsSensorInteractor$special$$inlined$map$13 = new SideFpsSensorInteractor$special$$inlined$map$1(2);
        sideFpsSensorInteractor$special$$inlined$map$13.$this_unsafeTransform$inlined = flowCombine2;
        sideFpsSensorInteractor$special$$inlined$map$13.this$0 = windowManager;
        VarHandle.storeStoreFence();
        this.sensorLocation = FlowKt.onEach(FlowKt.distinctUntilChanged(sideFpsSensorInteractor$special$$inlined$map$13, new SideFpsSensorInteractor$$ExternalSyntheticLambda1()), new SideFpsSensorInteractor$sensorLocation$6(this, null));
    }

    public final Flow getAuthenticationDuration() {
        return this.authenticationDuration;
    }

    public final Flow getSensorLocation() {
        return this.sensorLocation;
    }

    public final Flow isAvailable() {
        return this.isAvailable;
    }

    public final Flow isProlongedTouchRequiredForAuthentication() {
        return this.isProlongedTouchRequiredForAuthentication;
    }
}
