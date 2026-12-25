package com.android.systemui.biometrics.ui.viewmodel;

import com.android.systemui.biometrics.shared.model.BiometricModality;
import java.util.LinkedHashSet;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PromptHistoryImpl implements PromptHistory {
    private Set<BiometricModality> failures = new LinkedHashSet();

    public final void failure(BiometricModality biometricModality) {
        if (biometricModality != BiometricModality.None) {
            this.failures.add(biometricModality);
        }
    }

    @Override // com.android.systemui.biometrics.ui.viewmodel.PromptHistory
    public boolean getFaceFailed() {
        return this.failures.contains(BiometricModality.Face);
    }

    @Override // com.android.systemui.biometrics.ui.viewmodel.PromptHistory
    public boolean getFingerprintFailed() {
        return this.failures.contains(BiometricModality.Fingerprint);
    }
}
