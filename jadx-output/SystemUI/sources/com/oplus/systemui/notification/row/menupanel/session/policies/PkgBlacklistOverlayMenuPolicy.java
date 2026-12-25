package com.oplus.systemui.notification.row.menupanel.session.policies;

import android.content.Context;
import android.service.notification.StatusBarNotification;
import android.view.View;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuGateResult;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuInterruptSink;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPolicy;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuSessionContext;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuTrack;
import com.oplus.systemui.statusbar.notification.helper.NotificationCenterHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class PkgBlacklistOverlayMenuPolicy implements OverlayMenuPolicy {
    private final Context context;
    private final String id = "pkg_blacklist";
    private final NotificationCenterHelper notificationCenterHelper;

    public PkgBlacklistOverlayMenuPolicy(Context context, NotificationCenterHelper notificationCenterHelper) {
        this.context = context;
        this.notificationCenterHelper = notificationCenterHelper;
    }

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPolicy
    public boolean appliesTo(OverlayMenuSessionContext overlayMenuSessionContext) {
        return overlayMenuSessionContext.getTrack() == OverlayMenuTrack.NOTIFICATION;
    }

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPolicy
    public OverlayMenuGateResult canAllowShow(OverlayMenuSessionContext overlayMenuSessionContext) {
        StatusBarNotification sbn;
        View originView = overlayMenuSessionContext.getOriginView();
        String packageName = null;
        ExpandableNotificationRow expandableNotificationRow = originView instanceof ExpandableNotificationRow ? (ExpandableNotificationRow) originView : null;
        if (expandableNotificationRow == null) {
            return OverlayMenuGateResult.Allow.INSTANCE;
        }
        NotificationCenterHelper notificationCenterHelper = this.notificationCenterHelper;
        Context context = this.context;
        NotificationEntry entry = expandableNotificationRow.getEntry();
        if (entry != null && (sbn = entry.getSbn()) != null) {
            packageName = sbn.getPackageName();
        }
        return notificationCenterHelper.isNoPopmenuByPkg(context, packageName) ? new OverlayMenuGateResult.Deny(getId()) : OverlayMenuGateResult.Allow.INSTANCE;
    }

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPolicy
    public String getId() {
        return this.id;
    }

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPolicy
    public /* bridge */ /* synthetic */ void startWatching(OverlayMenuSessionContext overlayMenuSessionContext, OverlayMenuInterruptSink overlayMenuInterruptSink) {
        super.startWatching(overlayMenuSessionContext, overlayMenuInterruptSink);
    }
}
