package com.oplus.systemui.notification.row.menupanel;

import android.graphics.drawable.Drawable;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.NotificationBackgroundView;
import com.android.systemui.statusbar.notification.row.NotificationBackgroundViewExt;
import com.oplus.posteffect.drawable.MetaBallBlurDrawable;
import com.oplus.systemui.notification.row.NotificationMenuRowProviderKt;
import com.oplusos.systemui.common.blurability.ViewBlurProxy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusNotificationPopupMenuImpl$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ OplusNotificationPopupMenuImpl$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        NotificationBackgroundViewExt ext;
        ViewBlurProxy viewBlurProxy;
        MetaBallBlurDrawable metaBallBlurDrawableTryGetMetaBallBlurDrawable;
        switch (this.$r8$classId) {
            case 0:
                ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) this.f$1;
                NotificationBackgroundView notificationBackgroundView = expandableNotificationRow.mBackgroundNormal;
                if (notificationBackgroundView != null && (ext = notificationBackgroundView.getExt()) != null && (viewBlurProxy = ext.getViewBlurProxy()) != null) {
                    ViewBlurProxy.Companion companion = ViewBlurProxy.Companion;
                    Drawable blurDrawable = viewBlurProxy.getBlurDrawable(null);
                    if (blurDrawable != null && (metaBallBlurDrawableTryGetMetaBallBlurDrawable = NotificationMenuRowProviderKt.tryGetMetaBallBlurDrawable(blurDrawable)) != null) {
                        NotificationMenuRowProviderKt.setBlendRange(metaBallBlurDrawableTryGetMetaBallBlurDrawable, 0, "overlayMenuAborted", 1);
                    }
                }
                if (expandableNotificationRow.mIsHeadsUp && expandableNotificationRow.mPinnedStatus.isPinned()) {
                    expandableNotificationRow.mRowEx.setBoostFrameRate(false);
                }
                return Unit.INSTANCE;
            case 1:
                return OplusNotificationPopupMenuImpl.m10334$r8$lambda$S_lo1K5jyinArO5UwKGTJl4((OplusNotificationPopupMenuImpl) this.f$0, (OplusNotificationPopupMenuImpl$$ExternalSyntheticLambda0) this.f$1);
            default:
                OplusNotificationPopupMenuImpl$$ExternalSyntheticLambda1 oplusNotificationPopupMenuImpl$$ExternalSyntheticLambda1 = (OplusNotificationPopupMenuImpl$$ExternalSyntheticLambda1) this.f$0;
                OplusNotificationPopupMenuImpl$$ExternalSyntheticLambda3 oplusNotificationPopupMenuImpl$$ExternalSyntheticLambda3 = (OplusNotificationPopupMenuImpl$$ExternalSyntheticLambda3) this.f$1;
                oplusNotificationPopupMenuImpl$$ExternalSyntheticLambda1.invoke();
                oplusNotificationPopupMenuImpl$$ExternalSyntheticLambda3.invoke();
                return Unit.INSTANCE;
        }
    }
}
