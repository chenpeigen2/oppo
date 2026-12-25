package com.android.systemui.deviceentry.domain.interactor;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.biometrics.FaceHelpMessageDeferral;
import com.android.systemui.biometrics.FaceHelpMessageDeferralFactory;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class FaceHelpMessageDeferralInteractor {
    private final DeviceEntryBiometricSettingsInteractor biometricSettingsInteractor;
    private final Flow faceAcquired;
    private final Flow faceHelp;
    private final FaceHelpMessageDeferral faceHelpMessageDeferral;
    private final CoroutineScope scope;

    public FaceHelpMessageDeferralInteractor(CoroutineScope coroutineScope, DeviceEntryFaceAuthInteractor deviceEntryFaceAuthInteractor, DeviceEntryBiometricSettingsInteractor deviceEntryBiometricSettingsInteractor, FaceHelpMessageDeferralFactory faceHelpMessageDeferralFactory) {
        this.scope = coroutineScope;
        this.biometricSettingsInteractor = deviceEntryBiometricSettingsInteractor;
        this.faceHelpMessageDeferral = faceHelpMessageDeferralFactory.create();
        Flow flowMo5710getAuthenticationStatus = deviceEntryFaceAuthInteractor.mo5710getAuthenticationStatus();
        FaceHelpMessageDeferralInteractor$special$$inlined$filterIsInstance$1 faceHelpMessageDeferralInteractor$special$$inlined$filterIsInstance$1 = new FaceHelpMessageDeferralInteractor$special$$inlined$filterIsInstance$1(0);
        faceHelpMessageDeferralInteractor$special$$inlined$filterIsInstance$1.$this_unsafeTransform$inlined = flowMo5710getAuthenticationStatus;
        VarHandle.storeStoreFence();
        this.faceAcquired = faceHelpMessageDeferralInteractor$special$$inlined$filterIsInstance$1;
        Flow flowMo5710getAuthenticationStatus2 = deviceEntryFaceAuthInteractor.mo5710getAuthenticationStatus();
        FaceHelpMessageDeferralInteractor$special$$inlined$filterIsInstance$1 faceHelpMessageDeferralInteractor$special$$inlined$filterIsInstance$12 = new FaceHelpMessageDeferralInteractor$special$$inlined$filterIsInstance$1(1);
        faceHelpMessageDeferralInteractor$special$$inlined$filterIsInstance$12.$this_unsafeTransform$inlined = flowMo5710getAuthenticationStatus2;
        VarHandle.storeStoreFence();
        this.faceHelp = faceHelpMessageDeferralInteractor$special$$inlined$filterIsInstance$12;
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new FaceHelpMessageDeferralInteractor$startUpdatingFaceHelpMessageDeferral$1(this, null), 7);
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new FaceHelpMessageDeferralInteractor$startUpdatingFaceHelpMessageDeferral$2(this, null), 7);
    }

    public final CharSequence getDeferredMessage() {
        return this.faceHelpMessageDeferral.getDeferredMessage();
    }

    public final boolean shouldDefer(int i) {
        return this.faceHelpMessageDeferral.shouldDefer(i);
    }
}
