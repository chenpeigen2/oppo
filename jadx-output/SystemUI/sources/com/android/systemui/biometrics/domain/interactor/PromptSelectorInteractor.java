package com.android.systemui.biometrics.domain.interactor;

import android.hardware.biometrics.PromptInfo;
import com.android.systemui.biometrics.shared.model.BiometricModalities;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface PromptSelectorInteractor {
    Flow getClearIdentityCheckFallback();

    Flow getCredentialKind();

    Flow getCurrentView();

    Flow getFallbackOptions();

    Flow getFingerprintSensorType();

    Flow getModalities();

    Flow getPrompt();

    StateFlow getPromptKind();

    Flow getWatchRangingState();

    Flow isConfirmationRequired();

    Flow isCredentialAllowed();

    Flow isIdentityCheckActive();

    void setPrompt(PromptInfo promptInfo, int i, long j, BiometricModalities biometricModalities, long j2, String str, boolean z, boolean z2, boolean z3);
}
