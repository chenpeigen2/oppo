package com.android.systemui.statusbar.notification.row.ui.viewmodel;

import com.android.systemui.accessibility.domain.interactor.AccessibilityInteractor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ActivatableNotificationViewModelModule {
    public static final ActivatableNotificationViewModelModule INSTANCE = new ActivatableNotificationViewModelModule();

    public final ActivatableNotificationViewModel provideViewModel(AccessibilityInteractor accessibilityInteractor) {
        return ActivatableNotificationViewModel.Companion.invoke(accessibilityInteractor);
    }
}
