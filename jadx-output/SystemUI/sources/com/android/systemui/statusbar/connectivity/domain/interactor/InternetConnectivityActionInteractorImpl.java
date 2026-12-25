package com.android.systemui.statusbar.connectivity.domain.interactor;

import com.android.systemui.statusbar.connectivity.data.repository.InternetConnectivityActionRepository;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class InternetConnectivityActionInteractorImpl implements InternetConnectivityActionInteractor {
    private final Flow internetConnectivityActionEvent;

    public InternetConnectivityActionInteractorImpl(InternetConnectivityActionRepository internetConnectivityActionRepository) {
        this.internetConnectivityActionEvent = internetConnectivityActionRepository.getInternetConnectivityActionEvent();
    }

    @Override // com.android.systemui.statusbar.connectivity.domain.interactor.InternetConnectivityActionInteractor
    public Flow getInternetConnectivityActionEvent() {
        return this.internetConnectivityActionEvent;
    }
}
