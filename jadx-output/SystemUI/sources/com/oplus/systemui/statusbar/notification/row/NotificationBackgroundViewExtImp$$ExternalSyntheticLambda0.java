package com.oplus.systemui.statusbar.notification.row;

import android.graphics.drawable.Drawable;
import android.view.ViewParent;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.oplus.systemui.statusbar.notification.row.NotificationBackgroundViewExtImp;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class NotificationBackgroundViewExtImp$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ NotificationBackgroundViewExtImp f$1;
    public /* synthetic */ Drawable f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean z = this.f$0;
        NotificationBackgroundViewExtImp notificationBackgroundViewExtImp = this.f$1;
        Drawable drawable = this.f$2;
        if (!z) {
            NotificationBackgroundViewExtImp.Companion companion = NotificationBackgroundViewExtImp.Companion;
        } else if (notificationBackgroundViewExtImp.oplusPanoramicAodRepository.getPanoramicAodProgress() != 0.0f) {
            ViewParent parent = notificationBackgroundViewExtImp.getBgView().getParent();
            ExpandableView expandableView = parent instanceof ExpandableView ? (ExpandableView) parent : null;
            if (expandableView != null && notificationBackgroundViewExtImp.oplusNotificationOverlayInteractor.isOverlayShowing(expandableView, true)) {
                drawable.getBounds().inset(1, 1);
            }
        }
        return Unit.INSTANCE;
    }
}
