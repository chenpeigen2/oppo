package com.android.systemui.shade;

import com.android.systemui.CoreStartable;
import com.android.systemui.shade.domain.interactor.ShadeDisplaysInteractor;
import com.android.systemui.shade.domain.interactor.ShadeDisplaysInteractorImpl;
import com.android.systemui.statusbar.notification.stack.NotificationStackRebindingHider;
import com.android.systemui.statusbar.notification.stack.NotificationStackRebindingHiderImpl;
import com.android.systemui.statusbar.phone.domain.interactor.ShadeDarkIconInteractor;
import com.android.systemui.statusbar.phone.domain.interactor.ShadeDarkIconInteractorImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ShadeDisplayAwareWithShadeWindowModule {
    public static final ShadeDisplayAwareWithShadeWindowModule INSTANCE = new ShadeDisplayAwareWithShadeWindowModule();

    public final NotificationStackRebindingHider bindNotificationStackRebindingHider(NotificationStackRebindingHiderImpl notificationStackRebindingHiderImpl) {
        return notificationStackRebindingHiderImpl;
    }

    public final ShadeDarkIconInteractor bindShadeDarkIconInteractor(ShadeDarkIconInteractorImpl shadeDarkIconInteractorImpl) {
        return shadeDarkIconInteractorImpl;
    }

    public final ShadeDisplaysInteractor bindShadeDisplaysInteractor(ShadeDisplaysInteractorImpl shadeDisplaysInteractorImpl) {
        return shadeDisplaysInteractorImpl;
    }

    public final CoreStartable provideShadeDisplaysInteractorCoreStartable(ShadeDisplaysInteractorImpl shadeDisplaysInteractorImpl) {
        return shadeDisplaysInteractorImpl;
    }
}
