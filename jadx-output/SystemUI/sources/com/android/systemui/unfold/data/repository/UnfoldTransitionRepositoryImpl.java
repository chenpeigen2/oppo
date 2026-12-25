package com.android.systemui.unfold.data.repository;

import com.android.systemui.unfold.UnfoldTransitionProgressProvider;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.util.Optional;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class UnfoldTransitionRepositoryImpl implements UnfoldTransitionRepository {
    private final Optional<UnfoldTransitionProgressProvider> unfoldProgressProvider;

    public UnfoldTransitionRepositoryImpl(Optional<UnfoldTransitionProgressProvider> optional) {
        this.unfoldProgressProvider = optional;
    }

    @Override // com.android.systemui.unfold.data.repository.UnfoldTransitionRepository
    public Flow getTransitionStatus() {
        UnfoldTransitionProgressProvider unfoldTransitionProgressProviderOrElse = this.unfoldProgressProvider.orElse(null);
        return unfoldTransitionProgressProviderOrElse == null ? FlowKt.emptyFlow() : FlowConflatedKt.conflatedCallbackFlow(new UnfoldTransitionRepositoryImpl$transitionStatus$1(unfoldTransitionProgressProviderOrElse, null));
    }

    public final boolean isAvailable() {
        return this.unfoldProgressProvider.isPresent();
    }
}
