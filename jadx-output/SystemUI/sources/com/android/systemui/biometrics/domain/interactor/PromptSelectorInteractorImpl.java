package com.android.systemui.biometrics.domain.interactor;

import android.hardware.biometrics.BiometricManager;
import android.hardware.biometrics.PromptInfo;
import com.android.internal.widget.LockPatternUtils;
import com.android.systemui.biometrics.BiometricPromptLogger;
import com.android.systemui.biometrics.data.repository.FingerprintPropertyRepository;
import com.android.systemui.biometrics.data.repository.PromptRepository;
import com.android.systemui.biometrics.data.repository.PromptRepositoryImpl;
import com.android.systemui.biometrics.shared.model.BiometricModalities;
import com.android.systemui.biometrics.shared.model.PromptKind;
import com.android.systemui.display.domain.interactor.DisplayStateInteractor;
import com.android.systemui.display.shared.model.DisplayRotation;
import com.android.systemui.display.shared.model.DisplayRotationKt;
import com.android.systemui.log.SessionTracker;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PromptSelectorInteractorImpl implements PromptSelectorInteractor {
    public static final Companion Companion = new Companion();
    private static final String TAG = "PromptSelectorInteractor";
    private final MutableStateFlow _currentView;
    private final CoroutineScope bgScope;
    private final BiometricManager biometricManager;
    private final BiometricPromptLogger biometricPromptLogger;
    private final Flow clearIdentityCheckFallback;
    private final CredentialInteractor credentialInteractor;
    private final Flow credentialKind;
    private final Flow currentView;
    private final DisplayStateInteractor displayStateInteractor;
    private final Flow fallbackOptions;
    private final Flow fingerprintSensorType;
    private final Flow isConfirmationRequired;
    private final Flow isCredentialAllowed;
    private final Flow isIdentityCheckActive;
    private final LockPatternUtils lockPatternUtils;
    private final StateFlow modalities;
    private final Flow prompt;
    private final StateFlow promptKind;
    private final PromptRepository promptRepository;
    private final SessionTracker sessionTracker;
    private final Flow watchRangingState;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public PromptSelectorInteractorImpl(FingerprintPropertyRepository fingerprintPropertyRepository, DisplayStateInteractor displayStateInteractor, CredentialInteractor credentialInteractor, PromptRepository promptRepository, LockPatternUtils lockPatternUtils, BiometricManager biometricManager, CoroutineScope coroutineScope, SessionTracker sessionTracker, BiometricPromptLogger biometricPromptLogger) {
        this.displayStateInteractor = displayStateInteractor;
        this.credentialInteractor = credentialInteractor;
        this.promptRepository = promptRepository;
        this.lockPatternUtils = lockPatternUtils;
        this.biometricManager = biometricManager;
        this.bgScope = coroutineScope;
        this.sessionTracker = sessionTracker;
        this.biometricPromptLogger = biometricPromptLogger;
        Flow[] flowArr = {promptRepository.getPromptInfo(), promptRepository.getChallenge(), promptRepository.getUserId(), promptRepository.getPromptKind(), promptRepository.getOpPackageName(), promptRepository.getModalities()};
        int i = 1;
        PromptSelectorInteractorImpl$special$$inlined$map$4 promptSelectorInteractorImpl$special$$inlined$map$4 = new PromptSelectorInteractorImpl$special$$inlined$map$4(i);
        promptSelectorInteractorImpl$special$$inlined$map$4.$this_unsafeTransform$inlined = flowArr;
        promptSelectorInteractorImpl$special$$inlined$map$4.this$0 = this;
        VarHandle.storeStoreFence();
        this.prompt = promptSelectorInteractorImpl$special$$inlined$map$4;
        this.promptKind = promptRepository.getPromptKind();
        this.modalities = promptRepository.getModalities();
        this.isConfirmationRequired = FlowKt.distinctUntilChanged(promptRepository.isConfirmationRequired());
        StateFlow promptInfo = promptRepository.getPromptInfo();
        int i2 = 0;
        PromptSelectorInteractorImpl$special$$inlined$map$1 promptSelectorInteractorImpl$special$$inlined$map$1 = new PromptSelectorInteractorImpl$special$$inlined$map$1(i2);
        promptSelectorInteractorImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = promptInfo;
        VarHandle.storeStoreFence();
        this.isCredentialAllowed = FlowKt.distinctUntilChanged(promptSelectorInteractorImpl$special$$inlined$map$1);
        StateFlow promptInfo2 = promptRepository.getPromptInfo();
        PromptSelectorInteractorImpl$special$$inlined$map$1 promptSelectorInteractorImpl$special$$inlined$map$12 = new PromptSelectorInteractorImpl$special$$inlined$map$1(i);
        promptSelectorInteractorImpl$special$$inlined$map$12.$this_unsafeTransform$inlined = promptInfo2;
        VarHandle.storeStoreFence();
        this.isIdentityCheckActive = FlowKt.distinctUntilChanged(promptSelectorInteractorImpl$special$$inlined$map$12);
        StateFlow promptInfo3 = promptRepository.getPromptInfo();
        PromptSelectorInteractorImpl$special$$inlined$map$1 promptSelectorInteractorImpl$special$$inlined$map$13 = new PromptSelectorInteractorImpl$special$$inlined$map$1(2);
        promptSelectorInteractorImpl$special$$inlined$map$13.$this_unsafeTransform$inlined = promptInfo3;
        VarHandle.storeStoreFence();
        this.clearIdentityCheckFallback = FlowKt.distinctUntilChanged(promptSelectorInteractorImpl$special$$inlined$map$13);
        this.watchRangingState = FlowKt.shareIn(FlowKt.distinctUntilChanged(FlowKt.callbackFlow(new PromptSelectorInteractorImpl$watchRangingState$1(this, null))), coroutineScope, SharingStarted.Companion.getEagerly(), 1);
        this.fallbackOptions = promptRepository.getFallbackOptions();
        StateFlow userId = promptRepository.getUserId();
        PromptSelectorInteractorImpl$special$$inlined$map$4 promptSelectorInteractorImpl$special$$inlined$map$42 = new PromptSelectorInteractorImpl$special$$inlined$map$4(i2);
        promptSelectorInteractorImpl$special$$inlined$map$42.$this_unsafeTransform$inlined = userId;
        promptSelectorInteractorImpl$special$$inlined$map$42.this$0 = this;
        VarHandle.storeStoreFence();
        this.credentialKind = promptSelectorInteractorImpl$special$$inlined$map$42;
        this.fingerprintSensorType = fingerprintPropertyRepository.getSensorType();
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(BiometricPromptView.BIOMETRIC);
        this._currentView = MutableStateFlow;
        this.currentView = MutableStateFlow;
    }

    @Override // com.android.systemui.biometrics.domain.interactor.PromptSelectorInteractor
    public Flow getClearIdentityCheckFallback() {
        return this.clearIdentityCheckFallback;
    }

    @Override // com.android.systemui.biometrics.domain.interactor.PromptSelectorInteractor
    public Flow getCredentialKind() {
        return this.credentialKind;
    }

    @Override // com.android.systemui.biometrics.domain.interactor.PromptSelectorInteractor
    public Flow getCurrentView() {
        return this.currentView;
    }

    @Override // com.android.systemui.biometrics.domain.interactor.PromptSelectorInteractor
    public Flow getFallbackOptions() {
        return this.fallbackOptions;
    }

    @Override // com.android.systemui.biometrics.domain.interactor.PromptSelectorInteractor
    public Flow getFingerprintSensorType() {
        return this.fingerprintSensorType;
    }

    @Override // com.android.systemui.biometrics.domain.interactor.PromptSelectorInteractor
    public Flow getPrompt() {
        return this.prompt;
    }

    @Override // com.android.systemui.biometrics.domain.interactor.PromptSelectorInteractor
    public StateFlow getPromptKind() {
        return this.promptKind;
    }

    @Override // com.android.systemui.biometrics.domain.interactor.PromptSelectorInteractor
    public Flow getWatchRangingState() {
        return this.watchRangingState;
    }

    @Override // com.android.systemui.biometrics.domain.interactor.PromptSelectorInteractor
    public Flow isConfirmationRequired() {
        return this.isConfirmationRequired;
    }

    @Override // com.android.systemui.biometrics.domain.interactor.PromptSelectorInteractor
    public Flow isCredentialAllowed() {
        return this.isCredentialAllowed;
    }

    @Override // com.android.systemui.biometrics.domain.interactor.PromptSelectorInteractor
    public Flow isIdentityCheckActive() {
        return this.isIdentityCheckActive;
    }

    public final void logEvent(int i, int i2) {
        this.biometricPromptLogger.logPromptEvent(this.sessionTracker.getSessionId(2), i, i2);
    }

    public final void onSwitchToAuth() {
        this._currentView.setValue(BiometricPromptView.BIOMETRIC);
        Object value = this.promptRepository.getPromptInfo().getValue();
        value.getClass();
        PromptInfo promptInfo = (PromptInfo) value;
        Object value2 = this.promptRepository.getUserId().getValue();
        value2.getClass();
        int iIntValue = ((Number) value2).intValue();
        Object value3 = this.promptRepository.getRequestId().getValue();
        value3.getClass();
        long jLongValue = ((Number) value3).longValue();
        BiometricModalities biometricModalities = (BiometricModalities) this.promptRepository.getModalities().getValue();
        Object value4 = this.promptRepository.getChallenge().getValue();
        value4.getClass();
        long jLongValue2 = ((Number) value4).longValue();
        Object value5 = this.promptRepository.getOpPackageName().getValue();
        value5.getClass();
        setPrompt(promptInfo, iIntValue, jLongValue, biometricModalities, jLongValue2, (String) value5, false, !DisplayRotationKt.isDefaultOrientation((DisplayRotation) this.displayStateInteractor.getCurrentRotation().getValue()), true);
        logEvent(1, -1);
    }

    public final void onSwitchToCredential() {
        this._currentView.setValue(BiometricPromptView.CREDENTIAL);
        Object value = this.promptRepository.getPromptInfo().getValue();
        value.getClass();
        PromptInfo promptInfo = (PromptInfo) value;
        Object value2 = this.promptRepository.getUserId().getValue();
        value2.getClass();
        int iIntValue = ((Number) value2).intValue();
        Object value3 = this.promptRepository.getRequestId().getValue();
        value3.getClass();
        long jLongValue = ((Number) value3).longValue();
        BiometricModalities biometricModalities = (BiometricModalities) this.promptRepository.getModalities().getValue();
        Object value4 = this.promptRepository.getChallenge().getValue();
        value4.getClass();
        long jLongValue2 = ((Number) value4).longValue();
        Object value5 = this.promptRepository.getOpPackageName().getValue();
        value5.getClass();
        setPrompt(promptInfo, iIntValue, jLongValue, biometricModalities, jLongValue2, (String) value5, true, false, true);
        PromptKind promptKind = (PromptKind) getPromptKind().getValue();
        if (Intrinsics.areEqual(promptKind, PromptKind.Password.INSTANCE)) {
            logEvent(9, -1);
            return;
        }
        if (Intrinsics.areEqual(promptKind, PromptKind.Pattern.INSTANCE)) {
            logEvent(8, -1);
        } else if (Intrinsics.areEqual(promptKind, PromptKind.Pin.INSTANCE)) {
            logEvent(7, -1);
        } else {
            logEvent(2, -1);
        }
    }

    public final void onSwitchToFallback() {
        this._currentView.setValue(BiometricPromptView.FALLBACK);
        logEvent(3, -1);
    }

    public final void resetPrompt(long j) {
        Long l = (Long) this.promptRepository.getRequestId().getValue();
        if (l != null && l.longValue() == j) {
            this._currentView.setValue(BiometricPromptView.BIOMETRIC);
        }
        ((PromptRepositoryImpl) this.promptRepository).unsetPrompt(j);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0097  */
    @Override // com.android.systemui.biometrics.domain.interactor.PromptSelectorInteractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setPrompt(android.hardware.biometrics.PromptInfo r10, int r11, long r12, com.android.systemui.biometrics.shared.model.BiometricModalities r14, long r15, java.lang.String r17, boolean r18, boolean r19, boolean r20) {
        /*
            r9 = this;
            com.android.systemui.biometrics.domain.interactor.CredentialInteractor r1 = r9.credentialInteractor
            com.android.systemui.biometrics.domain.interactor.CredentialInteractorImpl r1 = (com.android.systemui.biometrics.domain.interactor.CredentialInteractorImpl) r1
            int r1 = r1.getCredentialOwnerOrSelfId(r11)
            kotlinx.coroutines.flow.StateFlow r4 = r9.getPromptKind()
            java.lang.Object r4 = r4.getValue()
            com.android.systemui.biometrics.shared.model.PromptKind r4 = (com.android.systemui.biometrics.shared.model.PromptKind) r4
            boolean r4 = r4.isCredential()
            boolean r5 = com.android.systemui.biometrics.Utils.isBiometricAllowed(r10)
            if (r5 != 0) goto L32
            boolean r5 = com.android.systemui.biometrics.Utils.isDeviceCredentialAllowed(r10)
            if (r5 == 0) goto L32
            android.hardware.biometrics.PromptContentView r5 = r10.getContentView()
            if (r5 == 0) goto L32
            boolean r5 = r10.isContentViewMoreOptionsButtonUsed()
            if (r5 != 0) goto L32
            if (r4 != 0) goto L32
            r4 = 1
            goto L33
        L32:
            r4 = 0
        L33:
            com.android.systemui.biometrics.shared.model.PromptKind$None r5 = com.android.systemui.biometrics.shared.model.PromptKind.None.INSTANCE
            if (r18 != 0) goto L97
            kotlinx.coroutines.flow.MutableStateFlow r6 = r9._currentView
            java.lang.Object r6 = r6.getValue()
            com.android.systemui.biometrics.domain.interactor.BiometricPromptView r7 = com.android.systemui.biometrics.domain.interactor.BiometricPromptView.CREDENTIAL
            if (r6 != r7) goto L42
            goto L97
        L42:
            boolean r6 = com.android.systemui.biometrics.Utils.isBiometricAllowed(r10)
            if (r6 != 0) goto L60
            if (r4 == 0) goto L4b
            goto L60
        L4b:
            boolean r4 = com.android.systemui.biometrics.Utils.isDeviceCredentialAllowed(r10)
            if (r4 == 0) goto L5e
            com.android.internal.widget.LockPatternUtils r4 = r9.lockPatternUtils
            com.android.systemui.biometrics.shared.model.PromptKind r5 = com.android.systemui.biometrics.Utils.getCredentialType(r4, r1)
            if (r20 == 0) goto L5e
            kotlinx.coroutines.flow.MutableStateFlow r1 = r9._currentView
            r1.setValue(r7)
        L5e:
            r7 = r5
            goto La7
        L60:
            if (r19 == 0) goto L85
            com.android.systemui.display.domain.interactor.DisplayStateInteractor r1 = r9.displayStateInteractor
            kotlinx.coroutines.flow.StateFlow r1 = r1.isLargeScreen()
            java.lang.Object r1 = r1.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L77
            com.android.systemui.biometrics.shared.model.PromptKind$Biometric$PaneType r1 = com.android.systemui.biometrics.shared.model.PromptKind.Biometric.PaneType.ONE_PANE_LARGE_SCREEN_LANDSCAPE
            goto L7e
        L77:
            if (r4 == 0) goto L7c
            com.android.systemui.biometrics.shared.model.PromptKind$Biometric$PaneType r1 = com.android.systemui.biometrics.shared.model.PromptKind.Biometric.PaneType.ONE_PANE_NO_SENSOR_LANDSCAPE
            goto L7e
        L7c:
            com.android.systemui.biometrics.shared.model.PromptKind$Biometric$PaneType r1 = com.android.systemui.biometrics.shared.model.PromptKind.Biometric.PaneType.TWO_PANE_LANDSCAPE
        L7e:
            com.android.systemui.biometrics.shared.model.PromptKind$Biometric r4 = new com.android.systemui.biometrics.shared.model.PromptKind$Biometric
            r4.<init>(r14, r1)
            r5 = r4
            goto L8d
        L85:
            com.android.systemui.biometrics.shared.model.PromptKind$Biometric r1 = new com.android.systemui.biometrics.shared.model.PromptKind$Biometric
            com.android.systemui.biometrics.shared.model.PromptKind$Biometric$PaneType r4 = com.android.systemui.biometrics.shared.model.PromptKind.Biometric.PaneType.ONE_PANE_PORTRAIT
            r1.<init>(r14, r4)
            r5 = r1
        L8d:
            if (r20 == 0) goto L5e
            kotlinx.coroutines.flow.MutableStateFlow r1 = r9._currentView
            com.android.systemui.biometrics.domain.interactor.BiometricPromptView r4 = com.android.systemui.biometrics.domain.interactor.BiometricPromptView.BIOMETRIC
            r1.setValue(r4)
            goto L5e
        L97:
            com.android.internal.widget.LockPatternUtils r4 = r9.lockPatternUtils
            com.android.systemui.biometrics.shared.model.PromptKind r5 = com.android.systemui.biometrics.Utils.getCredentialType(r4, r1)
            if (r20 == 0) goto L5e
            kotlinx.coroutines.flow.MutableStateFlow r1 = r9._currentView
            com.android.systemui.biometrics.domain.interactor.BiometricPromptView r4 = com.android.systemui.biometrics.domain.interactor.BiometricPromptView.CREDENTIAL
            r1.setValue(r4)
            goto L5e
        La7:
            com.android.systemui.biometrics.data.repository.PromptRepository r0 = r9.promptRepository
            java.lang.Long r6 = java.lang.Long.valueOf(r15)
            r1 = r10
            r2 = r11
            r4 = r12
            r3 = r14
            r8 = r17
            r0.setPrompt(r1, r2, r3, r4, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.domain.interactor.PromptSelectorInteractorImpl.setPrompt(android.hardware.biometrics.PromptInfo, int, long, com.android.systemui.biometrics.shared.model.BiometricModalities, long, java.lang.String, boolean, boolean, boolean):void");
    }

    @Override // com.android.systemui.biometrics.domain.interactor.PromptSelectorInteractor
    public StateFlow getModalities() {
        return this.modalities;
    }
}
