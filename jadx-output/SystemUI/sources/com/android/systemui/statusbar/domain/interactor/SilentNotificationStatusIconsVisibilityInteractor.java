package com.android.systemui.statusbar.domain.interactor;

import com.android.systemui.statusbar.data.repository.NotificationListenerSettingsRepository;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SilentNotificationStatusIconsVisibilityInteractor {
    private final NotificationListenerSettingsRepository repository;

    public SilentNotificationStatusIconsVisibilityInteractor(NotificationListenerSettingsRepository notificationListenerSettingsRepository) {
        this.repository = notificationListenerSettingsRepository;
    }

    public final void setHideSilentStatusIcons(boolean z) {
        this.repository.getShowSilentStatusIcons().setValue(Boolean.valueOf(!z));
    }
}
