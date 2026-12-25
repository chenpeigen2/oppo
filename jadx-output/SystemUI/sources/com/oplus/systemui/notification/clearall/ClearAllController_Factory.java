package com.oplus.systemui.notification.clearall;

import android.content.Context;
import com.android.systemui.panelanimation.PanelAnimationEx;
import com.android.systemui.qs.pipeline.data.repository.SuperPowerSaveRepository;
import com.android.systemui.statusbar.SysuiStatusBarStateController;
import com.android.systemui.statusbar.notification.domain.interactor.ActiveNotificationsInteractor;
import com.oplus.systemui.notification.base.OplusNotificationQsInteractor;
import com.oplus.systemui.notification.blur.ViewBlurManager;
import com.oplus.systemui.notification.color.MaterialColorManager;
import com.oplus.systemui.separate.OplusSeparateNotificationAndQSState;
import dagger.Lazy;
import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class ClearAllController_Factory implements Factory {
    public static ClearAllController newInstance(Context context, SysuiStatusBarStateController sysuiStatusBarStateController, PanelAnimationEx panelAnimationEx, OplusNotificationQsInteractor oplusNotificationQsInteractor, ViewBlurManager viewBlurManager, MaterialColorManager materialColorManager, ActiveNotificationsInteractor activeNotificationsInteractor, Lazy lazy, SuperPowerSaveRepository superPowerSaveRepository, Lazy lazy2, OplusSeparateNotificationAndQSState oplusSeparateNotificationAndQSState) {
        return new ClearAllController(context, sysuiStatusBarStateController, panelAnimationEx, oplusNotificationQsInteractor, viewBlurManager, materialColorManager, activeNotificationsInteractor, lazy, superPowerSaveRepository, lazy2, oplusSeparateNotificationAndQSState);
    }
}
