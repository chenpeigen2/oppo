package com.oplus.systemui.notification.aod.notification;

import com.android.systemui.R;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.NotificationBackgroundView;
import com.android.systemui.statusbar.notification.row.NotificationBackgroundViewExt;
import com.oplus.systemui.notification.blur.NotificationPlatFormBlurParamsManager;
import com.oplus.systemui.notification.blur.ViewBlurManager;
import com.oplus.systemui.notification.lockscreen.effect.NotificationEffectRepository;
import com.oplus.systemui.notification.row.material.NotificationBlurMode;
import com.oplus.systemui.notification.row.overlay.NotificationOverlayBackgroundView;
import com.oplus.systemui.notification.row.overlay.OplusNotificationOverlayInteractor;
import com.oplus.systemui.statusbar.notification.row.NotificationBackgroundViewExtImp;
import com.oplusos.systemui.common.blurability.ViewBlurProxy;
import com.oplusos.systemui.common.blurability.platformblur.MultiPlatformBlurHelper;
import java.lang.invoke.VarHandle;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class NotificationAodStrokeInnerShadowChanger {
    private final OplusNotificationOverlayInteractor overlayInteractor;

    public NotificationAodStrokeInnerShadowChanger(OplusNotificationOverlayInteractor oplusNotificationOverlayInteractor) {
        this.overlayInteractor = oplusNotificationOverlayInteractor;
    }

    public final void changeAodEffectAlpha(ExpandableNotificationRow expandableNotificationRow, float f, boolean z) {
        ViewBlurProxy viewBlurProxy;
        ViewBlurProxy currentBlurProxy;
        NotificationEffectRepository.Companion.getClass();
        if (NotificationEffectRepository.isSupportBlurStroke) {
            NotificationBackgroundView notificationBackgroundView = expandableNotificationRow.mBackgroundNormal;
            NotificationBackgroundViewExt ext = notificationBackgroundView != null ? notificationBackgroundView.getExt() : null;
            NotificationBackgroundViewExtImp notificationBackgroundViewExtImp = ext instanceof NotificationBackgroundViewExtImp ? (NotificationBackgroundViewExtImp) ext : null;
            if (notificationBackgroundViewExtImp == null || (viewBlurProxy = notificationBackgroundViewExtImp.getViewBlurProxy()) == null) {
                return;
            }
            int cardType = viewBlurProxy.getBlurConfig().getCardType();
            ViewBlurManager.CardType cardType2 = ViewBlurManager.CardType.NOTIFICATION;
            if (cardType != 0) {
                return;
            }
            NotificationBlurMode notificationBlurMode = expandableNotificationRow.mRowEx.getNotificationBlurMode();
            float fCoerceIn = RangesKt___RangesKt.coerceIn(f, 0.0f, 1.0f);
            NotificationPlatFormBlurParamsManager.INSTANCE.applyAodProgressToNotificationBlurParams(viewBlurProxy.getBlurConfig().getGradientStrokeLineParam(), viewBlurProxy.getBlurConfig().getInnerShadowParams(), fCoerceIn, notificationBlurMode);
            viewBlurProxy.applyBlurConfig();
            if (notificationBackgroundViewExtImp.getStackedNotificationMaskColor() != 0) {
                MultiPlatformBlurHelper multiPlatformBlurHelper = viewBlurProxy.getMultiPlatformBlurHelper();
                NotificationAodStrokeInnerShadowChanger$$ExternalSyntheticLambda0 notificationAodStrokeInnerShadowChanger$$ExternalSyntheticLambda0 = new NotificationAodStrokeInnerShadowChanger$$ExternalSyntheticLambda0(0);
                notificationAodStrokeInnerShadowChanger$$ExternalSyntheticLambda0.f$0 = this;
                notificationAodStrokeInnerShadowChanger$$ExternalSyntheticLambda0.f$1 = notificationBlurMode;
                notificationAodStrokeInnerShadowChanger$$ExternalSyntheticLambda0.f$2 = fCoerceIn;
                VarHandle.storeStoreFence();
                multiPlatformBlurHelper.forEachStackBlurConfig(notificationAodStrokeInnerShadowChanger$$ExternalSyntheticLambda0);
                viewBlurProxy.getMultiPlatformBlurHelper().applyBlurConfig();
            }
            NotificationOverlayBackgroundView notificationOverlayBackgroundView = this.overlayInteractor.isOverlayShowing(expandableNotificationRow, true) ? (NotificationOverlayBackgroundView) expandableNotificationRow.findViewById(R.id.oplus_notification_overlay_bg) : null;
            if (notificationOverlayBackgroundView == null || (currentBlurProxy = notificationOverlayBackgroundView.getCurrentBlurProxy()) == null) {
                return;
            }
            MultiPlatformBlurHelper multiPlatformBlurHelper2 = currentBlurProxy.getMultiPlatformBlurHelper();
            NotificationAodStrokeInnerShadowChanger$$ExternalSyntheticLambda0 notificationAodStrokeInnerShadowChanger$$ExternalSyntheticLambda02 = new NotificationAodStrokeInnerShadowChanger$$ExternalSyntheticLambda0(1);
            notificationAodStrokeInnerShadowChanger$$ExternalSyntheticLambda02.f$0 = this;
            notificationAodStrokeInnerShadowChanger$$ExternalSyntheticLambda02.f$1 = notificationBlurMode;
            notificationAodStrokeInnerShadowChanger$$ExternalSyntheticLambda02.f$2 = fCoerceIn;
            VarHandle.storeStoreFence();
            multiPlatformBlurHelper2.forEachStackBlurConfig(notificationAodStrokeInnerShadowChanger$$ExternalSyntheticLambda02);
            currentBlurProxy.getMultiPlatformBlurHelper().applyBlurConfig();
            notificationOverlayBackgroundView.invalidate();
        }
    }
}
