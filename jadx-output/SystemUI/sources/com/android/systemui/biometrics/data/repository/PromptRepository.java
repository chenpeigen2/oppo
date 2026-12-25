package com.android.systemui.biometrics.data.repository;

import android.hardware.biometrics.PromptInfo;
import com.android.systemui.biometrics.shared.model.BiometricModalities;
import com.android.systemui.biometrics.shared.model.PromptKind;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface PromptRepository {
    StateFlow getChallenge();

    Flow getFallbackOptions();

    StateFlow getModalities();

    StateFlow getOpPackageName();

    StateFlow getPromptInfo();

    StateFlow getPromptKind();

    StateFlow getRequestId();

    StateFlow getUserId();

    Flow isConfirmationRequired();

    Flow isShowing();

    void setPrompt(PromptInfo promptInfo, int i, BiometricModalities biometricModalities, long j, Long l, PromptKind promptKind, String str);
}
