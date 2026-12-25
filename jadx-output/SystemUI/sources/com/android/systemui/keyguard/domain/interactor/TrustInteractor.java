package com.android.systemui.keyguard.domain.interactor;

import com.android.systemui.keyguard.data.repository.TrustRepository;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class TrustInteractor {
    private final CoroutineScope applicationScope;
    private final Flow isCurrentUserActiveUnlockEnabled;
    private final StateFlow isEnrolledAndEnabled;
    private final StateFlow isTrustAgentCurrentlyAllowed;
    private final StateFlow isTrusted;
    private final TrustRepository repository;

    public TrustInteractor(CoroutineScope coroutineScope, TrustRepository trustRepository) {
        this.applicationScope = coroutineScope;
        this.repository = trustRepository;
        this.isEnrolledAndEnabled = trustRepository.isCurrentUserTrustUsuallyManaged();
        this.isTrustAgentCurrentlyAllowed = trustRepository.isCurrentUserTrustManaged();
        this.isTrusted = trustRepository.isCurrentUserTrusted();
        this.isCurrentUserActiveUnlockEnabled = trustRepository.isCurrentUserActiveUnlockEnabled();
    }

    public final Flow isCurrentUserActiveUnlockEnabled() {
        return this.isCurrentUserActiveUnlockEnabled;
    }

    public final StateFlow isEnrolledAndEnabled() {
        return this.isEnrolledAndEnabled;
    }

    public final StateFlow isTrustAgentCurrentlyAllowed() {
        return this.isTrustAgentCurrentlyAllowed;
    }

    public final StateFlow isTrusted() {
        return this.isTrusted;
    }
}
