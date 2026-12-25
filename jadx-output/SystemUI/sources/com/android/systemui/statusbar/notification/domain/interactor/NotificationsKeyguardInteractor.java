package com.android.systemui.statusbar.notification.domain.interactor;

import com.android.systemui.statusbar.notification.data.repository.NotificationsKeyguardViewStateRepository;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NotificationsKeyguardInteractor {
    private final Flow areNotificationsFullyHidden;
    private final NotificationsKeyguardViewStateRepository repository;

    public NotificationsKeyguardInteractor(NotificationsKeyguardViewStateRepository notificationsKeyguardViewStateRepository) {
        this.repository = notificationsKeyguardViewStateRepository;
        this.areNotificationsFullyHidden = notificationsKeyguardViewStateRepository.getAreNotificationsFullyHidden();
    }

    public final Flow getAreNotificationsFullyHidden() {
        return this.areNotificationsFullyHidden;
    }

    public final void setNotificationsFullyHidden(boolean z) {
        this.repository.getAreNotificationsFullyHidden().setValue(Boolean.valueOf(z));
    }
}
