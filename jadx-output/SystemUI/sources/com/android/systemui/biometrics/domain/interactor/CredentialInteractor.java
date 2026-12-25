package com.android.systemui.biometrics.domain.interactor;

import com.android.internal.widget.LockscreenCredential;
import com.android.systemui.biometrics.domain.model.BiometricPromptRequest;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface CredentialInteractor {
    Flow checkTimeOut(BiometricPromptRequest.Credential credential);

    Flow verifyCredential(BiometricPromptRequest.Credential credential, LockscreenCredential lockscreenCredential);
}
