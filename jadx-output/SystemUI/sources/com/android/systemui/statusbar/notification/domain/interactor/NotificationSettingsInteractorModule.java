package com.android.systemui.statusbar.notification.domain.interactor;

import com.android.systemui.shared.notifications.data.repository.NotificationSettingsRepository;
import com.android.systemui.shared.notifications.domain.interactor.NotificationSettingsInteractor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NotificationSettingsInteractorModule {
    public static final NotificationSettingsInteractorModule INSTANCE = new NotificationSettingsInteractorModule();

    public final NotificationSettingsInteractor provideNotificationSettingsInteractor(NotificationSettingsRepository notificationSettingsRepository) {
        return new NotificationSettingsInteractor(notificationSettingsRepository);
    }
}
