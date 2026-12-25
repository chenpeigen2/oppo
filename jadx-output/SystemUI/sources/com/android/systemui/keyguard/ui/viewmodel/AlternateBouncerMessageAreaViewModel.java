package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.bouncer.domain.interactor.AlternateBouncerInteractor;
import com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor;
import com.android.systemui.util.time.SystemClock;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AlternateBouncerMessageAreaViewModel {
    private final Flow faceMessage;
    private final Flow fingerprintMessage;
    private final Flow fingerprintMessageWithTimestamp;
    private final Flow message;

    public AlternateBouncerMessageAreaViewModel(BiometricMessageInteractor biometricMessageInteractor, AlternateBouncerInteractor alternateBouncerInteractor, SystemClock systemClock) {
        Flow fingerprintMessage = biometricMessageInteractor.getFingerprintMessage();
        int i = 1;
        AlternateBouncerMessageAreaViewModel$special$$inlined$filter$1 alternateBouncerMessageAreaViewModel$special$$inlined$filter$1 = new AlternateBouncerMessageAreaViewModel$special$$inlined$filter$1(1);
        alternateBouncerMessageAreaViewModel$special$$inlined$filter$1.$this_unsafeTransform$inlined = fingerprintMessage;
        VarHandle.storeStoreFence();
        int i2 = 0;
        AlternateBouncerMessageAreaViewModel$special$$inlined$map$1 alternateBouncerMessageAreaViewModel$special$$inlined$map$1 = new AlternateBouncerMessageAreaViewModel$special$$inlined$map$1(i2);
        alternateBouncerMessageAreaViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = alternateBouncerMessageAreaViewModel$special$$inlined$filter$1;
        alternateBouncerMessageAreaViewModel$special$$inlined$map$1.$systemClock$inlined = systemClock;
        VarHandle.storeStoreFence();
        AlternateBouncerMessageAreaViewModel$special$$inlined$map$2 alternateBouncerMessageAreaViewModel$special$$inlined$map$2 = new AlternateBouncerMessageAreaViewModel$special$$inlined$map$2(i);
        alternateBouncerMessageAreaViewModel$special$$inlined$map$2.$this_unsafeTransform$inlined = alternateBouncerMessageAreaViewModel$special$$inlined$map$1;
        VarHandle.storeStoreFence();
        Flow flowOnStart = FlowKt.onStart(alternateBouncerMessageAreaViewModel$special$$inlined$map$2, new AlternateBouncerMessageAreaViewModel$fingerprintMessageWithTimestamp$3(2, null));
        this.fingerprintMessageWithTimestamp = flowOnStart;
        AlternateBouncerMessageAreaViewModel$special$$inlined$filter$1 alternateBouncerMessageAreaViewModel$special$$inlined$filter$12 = new AlternateBouncerMessageAreaViewModel$special$$inlined$filter$1(0);
        alternateBouncerMessageAreaViewModel$special$$inlined$filter$12.$this_unsafeTransform$inlined = flowOnStart;
        VarHandle.storeStoreFence();
        AlternateBouncerMessageAreaViewModel$special$$inlined$map$2 alternateBouncerMessageAreaViewModel$special$$inlined$map$22 = new AlternateBouncerMessageAreaViewModel$special$$inlined$map$2(i2);
        alternateBouncerMessageAreaViewModel$special$$inlined$map$22.$this_unsafeTransform$inlined = alternateBouncerMessageAreaViewModel$special$$inlined$filter$12;
        VarHandle.storeStoreFence();
        this.fingerprintMessage = alternateBouncerMessageAreaViewModel$special$$inlined$map$22;
        Flow faceMessage = biometricMessageInteractor.getFaceMessage();
        AlternateBouncerMessageAreaViewModel$special$$inlined$filter$1 alternateBouncerMessageAreaViewModel$special$$inlined$filter$13 = new AlternateBouncerMessageAreaViewModel$special$$inlined$filter$1(2);
        alternateBouncerMessageAreaViewModel$special$$inlined$filter$13.$this_unsafeTransform$inlined = faceMessage;
        VarHandle.storeStoreFence();
        Flow flowSample = com.android.systemui.util.kotlin.FlowKt.sample(alternateBouncerMessageAreaViewModel$special$$inlined$filter$13, flowOnStart, AlternateBouncerMessageAreaViewModel$faceMessage$4.INSTANCE);
        AlternateBouncerMessageAreaViewModel$special$$inlined$map$1 alternateBouncerMessageAreaViewModel$special$$inlined$map$12 = new AlternateBouncerMessageAreaViewModel$special$$inlined$map$1(i);
        alternateBouncerMessageAreaViewModel$special$$inlined$map$12.$this_unsafeTransform$inlined = flowSample;
        alternateBouncerMessageAreaViewModel$special$$inlined$map$12.$systemClock$inlined = systemClock;
        VarHandle.storeStoreFence();
        AlternateBouncerMessageAreaViewModel$special$$inlined$map$2 alternateBouncerMessageAreaViewModel$special$$inlined$map$23 = new AlternateBouncerMessageAreaViewModel$special$$inlined$map$2(2);
        alternateBouncerMessageAreaViewModel$special$$inlined$map$23.$this_unsafeTransform$inlined = alternateBouncerMessageAreaViewModel$special$$inlined$map$12;
        VarHandle.storeStoreFence();
        this.faceMessage = alternateBouncerMessageAreaViewModel$special$$inlined$map$23;
        this.message = FlowKt.transformLatest(alternateBouncerInteractor.isVisible(), new AlternateBouncerMessageAreaViewModel$special$$inlined$flatMapLatest$1(null, this));
    }

    public final Flow getMessage() {
        return this.message;
    }
}
