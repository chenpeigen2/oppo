package com.android.systemui.statusbar.notification.stack.ui.viewmodel;

import javax.inject.Provider;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class HideListViewModel {
    private final Provider hideNotificationsInteractor;

    public HideListViewModel(Provider provider) {
        this.hideNotificationsInteractor = provider;
    }

    public final Flow getShouldHideListForPerformance() {
        return FlowKt.emptyFlow();
    }
}
