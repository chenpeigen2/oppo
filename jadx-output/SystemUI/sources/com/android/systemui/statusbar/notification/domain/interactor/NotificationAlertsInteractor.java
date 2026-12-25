package com.android.systemui.statusbar.notification.domain.interactor;

import com.android.systemui.shade.domain.interactor.ShadeStatusBarComponentsInteractor;
import com.android.systemui.statusbar.disableflags.shared.model.DisableFlagsModel;
import com.oplus.transition.OplusAnimationController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NotificationAlertsInteractor {
    private final ShadeStatusBarComponentsInteractor shadeStatusBarComponentsInteractor;

    public NotificationAlertsInteractor(ShadeStatusBarComponentsInteractor shadeStatusBarComponentsInteractor) {
        this.shadeStatusBarComponentsInteractor = shadeStatusBarComponentsInteractor;
    }

    public final boolean areNotificationAlertsEnabled() {
        return (((DisableFlagsModel) this.shadeStatusBarComponentsInteractor.getDisableFlags().getValue()).disable1 & OplusAnimationController.FLAG_CANCEL_FIXED_ROTATION) == 0;
    }
}
