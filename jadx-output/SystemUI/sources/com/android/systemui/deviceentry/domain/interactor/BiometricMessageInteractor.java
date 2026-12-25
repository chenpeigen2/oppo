package com.android.systemui.deviceentry.domain.interactor;

import android.content.res.Resources;
import com.android.systemui.R;
import com.android.systemui.accessibility.domain.interactor.AccessibilityInteractor;
import com.android.systemui.biometrics.domain.interactor.FingerprintPropertyInteractor;
import com.android.systemui.keyguard.domain.interactor.DevicePostureInteractor;
import com.android.systemui.util.kotlin.FlowKt;
import java.lang.invoke.VarHandle;
import java.util.Set;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class BiometricMessageInteractor {
    private final AccessibilityInteractor accessibilityInteractor;
    private final DeviceEntryBiometricSettingsInteractor biometricSettingsInteractor;
    private final Flow coExFaceAcquisitionMsgIdsToShow;
    private final Set<Integer> coExFaceAcquisitionMsgIdsToShowDefault;
    private final Set<Integer> coExFaceAcquisitionMsgIdsToShowUnfolded;
    private final Flow faceError;
    private final Flow faceErrorMessage;
    private final Flow faceFailure;
    private final Flow faceFailureMessage;
    private final Flow faceHelp;
    private final Flow faceHelpMessage;
    private final Flow faceMessage;
    private final Flow filterConditionForFaceHelpMessages;
    private final Flow fingerprintA11yMessage;
    private final Flow fingerprintErrorMessage;
    private final Flow fingerprintFailMessage;
    private final Flow fingerprintHelpMessage;
    private final Flow fingerprintMessage;
    private final Resources resources;

    public BiometricMessageInteractor(Resources resources, DeviceEntryFingerprintAuthInteractor deviceEntryFingerprintAuthInteractor, FingerprintPropertyInteractor fingerprintPropertyInteractor, DeviceEntryFaceAuthInteractor deviceEntryFaceAuthInteractor, DeviceEntryBiometricSettingsInteractor deviceEntryBiometricSettingsInteractor, FaceHelpMessageDeferralInteractor faceHelpMessageDeferralInteractor, DevicePostureInteractor devicePostureInteractor, AccessibilityInteractor accessibilityInteractor) {
        this.resources = resources;
        this.biometricSettingsInteractor = deviceEntryBiometricSettingsInteractor;
        this.accessibilityInteractor = accessibilityInteractor;
        Flow flowMo5710getAuthenticationStatus = deviceEntryFaceAuthInteractor.mo5710getAuthenticationStatus();
        BiometricMessageInteractor$special$$inlined$filter$1 biometricMessageInteractor$special$$inlined$filter$1 = new BiometricMessageInteractor$special$$inlined$filter$1(8);
        biometricMessageInteractor$special$$inlined$filter$1.$this_unsafeTransform$inlined = flowMo5710getAuthenticationStatus;
        VarHandle.storeStoreFence();
        this.faceHelp = biometricMessageInteractor$special$$inlined$filter$1;
        Flow flowMo5710getAuthenticationStatus2 = deviceEntryFaceAuthInteractor.mo5710getAuthenticationStatus();
        BiometricMessageInteractor$special$$inlined$filter$1 biometricMessageInteractor$special$$inlined$filter$12 = new BiometricMessageInteractor$special$$inlined$filter$1(9);
        biometricMessageInteractor$special$$inlined$filter$12.$this_unsafeTransform$inlined = flowMo5710getAuthenticationStatus2;
        VarHandle.storeStoreFence();
        this.faceError = biometricMessageInteractor$special$$inlined$filter$12;
        Flow flowMo5710getAuthenticationStatus3 = deviceEntryFaceAuthInteractor.mo5710getAuthenticationStatus();
        BiometricMessageInteractor$special$$inlined$filter$1 biometricMessageInteractor$special$$inlined$filter$13 = new BiometricMessageInteractor$special$$inlined$filter$1(10);
        biometricMessageInteractor$special$$inlined$filter$13.$this_unsafeTransform$inlined = flowMo5710getAuthenticationStatus3;
        VarHandle.storeStoreFence();
        this.faceFailure = biometricMessageInteractor$special$$inlined$filter$13;
        this.coExFaceAcquisitionMsgIdsToShowDefault = ArraysKt___ArraysKt.toSet(resources.getIntArray(R.array.config_face_help_msgs_when_fingerprint_enrolled));
        this.coExFaceAcquisitionMsgIdsToShowUnfolded = ArraysKt___ArraysKt.toSet(resources.getIntArray(R.array.config_face_help_msgs_when_fingerprint_enrolled_unfolded));
        Flow fingerprintError = deviceEntryFingerprintAuthInteractor.getFingerprintError();
        int i = 1;
        BiometricMessageInteractor$special$$inlined$map$4 biometricMessageInteractor$special$$inlined$map$4 = new BiometricMessageInteractor$special$$inlined$map$4(i);
        biometricMessageInteractor$special$$inlined$map$4.$this_unsafeTransform$inlined = fingerprintError;
        biometricMessageInteractor$special$$inlined$map$4.this$0 = this;
        VarHandle.storeStoreFence();
        Flow flowSample = FlowKt.sample(biometricMessageInteractor$special$$inlined$map$4, deviceEntryBiometricSettingsInteractor.getFingerprintAuthCurrentlyAllowed(), BiometricMessageInteractor$fingerprintErrorMessage$4.INSTANCE);
        int i2 = 0;
        BiometricMessageInteractor$special$$inlined$filter$1 biometricMessageInteractor$special$$inlined$filter$14 = new BiometricMessageInteractor$special$$inlined$filter$1(i2);
        biometricMessageInteractor$special$$inlined$filter$14.$this_unsafeTransform$inlined = flowSample;
        VarHandle.storeStoreFence();
        BiometricMessageInteractor$special$$inlined$map$1 biometricMessageInteractor$special$$inlined$map$1 = new BiometricMessageInteractor$special$$inlined$map$1(i2);
        biometricMessageInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = biometricMessageInteractor$special$$inlined$filter$14;
        VarHandle.storeStoreFence();
        this.fingerprintErrorMessage = biometricMessageInteractor$special$$inlined$map$1;
        Flow flowSample2 = FlowKt.sample(deviceEntryFingerprintAuthInteractor.getFingerprintHelp(), deviceEntryBiometricSettingsInteractor.getFingerprintAuthCurrentlyAllowed(), BiometricMessageInteractor$fingerprintHelpMessage$3.INSTANCE);
        int i3 = 3;
        BiometricMessageInteractor$special$$inlined$filter$1 biometricMessageInteractor$special$$inlined$filter$15 = new BiometricMessageInteractor$special$$inlined$filter$1(i3);
        biometricMessageInteractor$special$$inlined$filter$15.$this_unsafeTransform$inlined = flowSample2;
        VarHandle.storeStoreFence();
        BiometricMessageInteractor$special$$inlined$map$1 biometricMessageInteractor$special$$inlined$map$12 = new BiometricMessageInteractor$special$$inlined$map$1(2);
        biometricMessageInteractor$special$$inlined$map$12.$this_unsafeTransform$inlined = biometricMessageInteractor$special$$inlined$filter$15;
        VarHandle.storeStoreFence();
        this.fingerprintHelpMessage = biometricMessageInteractor$special$$inlined$map$12;
        Flow flowTransformLatest = kotlinx.coroutines.flow.FlowKt.transformLatest(fingerprintPropertyInteractor.isUdfps(), new BiometricMessageInteractor$special$$inlined$flatMapLatest$1(null, deviceEntryFingerprintAuthInteractor, this));
        this.fingerprintFailMessage = flowTransformLatest;
        Flow flowSample3 = FlowKt.sample(accessibilityInteractor.isTouchExplorationEnabled(), deviceEntryBiometricSettingsInteractor.getFingerprintAuthCurrentlyAllowed(), BiometricMessageInteractor$fingerprintA11yMessage$3.INSTANCE);
        BiometricMessageInteractor$special$$inlined$filter$1 biometricMessageInteractor$special$$inlined$filter$16 = new BiometricMessageInteractor$special$$inlined$filter$1(4);
        biometricMessageInteractor$special$$inlined$filter$16.$this_unsafeTransform$inlined = flowSample3;
        VarHandle.storeStoreFence();
        BiometricMessageInteractor$special$$inlined$map$1 biometricMessageInteractor$special$$inlined$map$13 = new BiometricMessageInteractor$special$$inlined$map$1(i);
        biometricMessageInteractor$special$$inlined$map$13.$this_unsafeTransform$inlined = biometricMessageInteractor$special$$inlined$filter$16;
        VarHandle.storeStoreFence();
        BiometricMessageInteractor$special$$inlined$map$3 biometricMessageInteractor$special$$inlined$map$3 = new BiometricMessageInteractor$special$$inlined$map$3(i2);
        biometricMessageInteractor$special$$inlined$map$3.$this_unsafeTransform$inlined = biometricMessageInteractor$special$$inlined$map$13;
        biometricMessageInteractor$special$$inlined$map$3.this$0 = this;
        VarHandle.storeStoreFence();
        this.fingerprintA11yMessage = biometricMessageInteractor$special$$inlined$map$3;
        Flow posture = devicePostureInteractor.getPosture();
        BiometricMessageInteractor$special$$inlined$map$4 biometricMessageInteractor$special$$inlined$map$42 = new BiometricMessageInteractor$special$$inlined$map$4(i2);
        biometricMessageInteractor$special$$inlined$map$42.$this_unsafeTransform$inlined = posture;
        biometricMessageInteractor$special$$inlined$map$42.this$0 = this;
        VarHandle.storeStoreFence();
        this.coExFaceAcquisitionMsgIdsToShow = biometricMessageInteractor$special$$inlined$map$42;
        this.fingerprintMessage = kotlinx.coroutines.flow.FlowKt.merge(biometricMessageInteractor$special$$inlined$map$1, flowTransformLatest, biometricMessageInteractor$special$$inlined$map$12, biometricMessageInteractor$special$$inlined$map$3);
        Flow flowTransformLatest2 = kotlinx.coroutines.flow.FlowKt.transformLatest(kotlinx.coroutines.flow.FlowKt.combine(deviceEntryBiometricSettingsInteractor.isFingerprintAuthEnrolledAndEnabled(), deviceEntryBiometricSettingsInteractor.getFaceAuthCurrentlyAllowed(), BiometricMessageInteractor$filterConditionForFaceHelpMessages$3.INSTANCE), new BiometricMessageInteractor$special$$inlined$flatMapLatest$2(null, this));
        this.filterConditionForFaceHelpMessages = flowTransformLatest2;
        BiometricMessageInteractor$special$$inlined$map$3 biometricMessageInteractor$special$$inlined$map$32 = new BiometricMessageInteractor$special$$inlined$map$3(i);
        biometricMessageInteractor$special$$inlined$map$32.$this_unsafeTransform$inlined = biometricMessageInteractor$special$$inlined$filter$1;
        biometricMessageInteractor$special$$inlined$map$32.this$0 = faceHelpMessageDeferralInteractor;
        VarHandle.storeStoreFence();
        Flow flowSample4 = FlowKt.sample(biometricMessageInteractor$special$$inlined$map$32, flowTransformLatest2, BiometricMessageInteractor$faceHelpMessage$4.INSTANCE);
        BiometricMessageInteractor$special$$inlined$filter$1 biometricMessageInteractor$special$$inlined$filter$17 = new BiometricMessageInteractor$special$$inlined$filter$1(5);
        biometricMessageInteractor$special$$inlined$filter$17.$this_unsafeTransform$inlined = flowSample4;
        VarHandle.storeStoreFence();
        BiometricMessageInteractor$special$$inlined$map$1 biometricMessageInteractor$special$$inlined$map$14 = new BiometricMessageInteractor$special$$inlined$map$1(i3);
        biometricMessageInteractor$special$$inlined$map$14.$this_unsafeTransform$inlined = biometricMessageInteractor$special$$inlined$filter$17;
        VarHandle.storeStoreFence();
        this.faceHelpMessage = biometricMessageInteractor$special$$inlined$map$14;
        Flow flowSample5 = FlowKt.sample(biometricMessageInteractor$special$$inlined$filter$13, deviceEntryBiometricSettingsInteractor.getFaceAuthCurrentlyAllowed());
        BiometricMessageInteractor$special$$inlined$filter$1 biometricMessageInteractor$special$$inlined$filter$18 = new BiometricMessageInteractor$special$$inlined$filter$1(6);
        biometricMessageInteractor$special$$inlined$filter$18.$this_unsafeTransform$inlined = flowSample5;
        VarHandle.storeStoreFence();
        BiometricMessageInteractor$special$$inlined$map$3 biometricMessageInteractor$special$$inlined$map$33 = new BiometricMessageInteractor$special$$inlined$map$3(i3);
        biometricMessageInteractor$special$$inlined$map$33.$this_unsafeTransform$inlined = biometricMessageInteractor$special$$inlined$filter$18;
        biometricMessageInteractor$special$$inlined$map$33.this$0 = this;
        VarHandle.storeStoreFence();
        this.faceFailureMessage = biometricMessageInteractor$special$$inlined$map$33;
        BiometricMessageInteractor$special$$inlined$map$3 biometricMessageInteractor$special$$inlined$map$34 = new BiometricMessageInteractor$special$$inlined$map$3(2);
        biometricMessageInteractor$special$$inlined$map$34.$this_unsafeTransform$inlined = biometricMessageInteractor$special$$inlined$filter$12;
        biometricMessageInteractor$special$$inlined$map$34.this$0 = this;
        VarHandle.storeStoreFence();
        Flow flowSample6 = FlowKt.sample(biometricMessageInteractor$special$$inlined$map$34, deviceEntryBiometricSettingsInteractor.getFaceAuthCurrentlyAllowed(), BiometricMessageInteractor$faceErrorMessage$4.INSTANCE);
        BiometricMessageInteractor$special$$inlined$filter$1 biometricMessageInteractor$special$$inlined$filter$19 = new BiometricMessageInteractor$special$$inlined$filter$1(7);
        biometricMessageInteractor$special$$inlined$filter$19.$this_unsafeTransform$inlined = flowSample6;
        VarHandle.storeStoreFence();
        BiometricMessageInteractor$special$$inlined$map$7 biometricMessageInteractor$special$$inlined$map$7 = new BiometricMessageInteractor$special$$inlined$map$7();
        biometricMessageInteractor$special$$inlined$map$7.$this_unsafeTransform$inlined = biometricMessageInteractor$special$$inlined$filter$19;
        biometricMessageInteractor$special$$inlined$map$7.$faceHelpMessageDeferralInteractor$inlined = faceHelpMessageDeferralInteractor;
        biometricMessageInteractor$special$$inlined$map$7.$faceAuthInteractor$inlined = deviceEntryFaceAuthInteractor;
        biometricMessageInteractor$special$$inlined$map$7.this$0 = this;
        VarHandle.storeStoreFence();
        this.faceErrorMessage = biometricMessageInteractor$special$$inlined$map$7;
        this.faceMessage = kotlinx.coroutines.flow.FlowKt.merge(biometricMessageInteractor$special$$inlined$map$14, biometricMessageInteractor$special$$inlined$map$33, biometricMessageInteractor$special$$inlined$map$7);
    }

    public final Flow getCoExFaceAcquisitionMsgIdsToShow() {
        return this.coExFaceAcquisitionMsgIdsToShow;
    }

    public final Flow getFaceErrorMessage() {
        return this.faceErrorMessage;
    }

    public final Flow getFaceFailureMessage() {
        return this.faceFailureMessage;
    }

    public final Flow getFaceHelpMessage() {
        return this.faceHelpMessage;
    }

    public final Flow getFaceMessage() {
        return this.faceMessage;
    }

    public final Flow getFingerprintErrorMessage() {
        return this.fingerprintErrorMessage;
    }

    public final Flow getFingerprintFailMessage() {
        return this.fingerprintFailMessage;
    }

    public final Flow getFingerprintHelpMessage() {
        return this.fingerprintHelpMessage;
    }

    public final Flow getFingerprintMessage() {
        return this.fingerprintMessage;
    }
}
