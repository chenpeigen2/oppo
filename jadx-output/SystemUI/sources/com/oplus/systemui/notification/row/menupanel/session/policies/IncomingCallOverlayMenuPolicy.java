package com.oplus.systemui.notification.row.menupanel.session.policies;

import android.service.notification.StatusBarNotification;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.Log;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener;
import com.oplus.systemui.common.receiver.SystemDialogReceiver;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuGateResult;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuInterruptSink;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPolicy;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuSessionContext;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuSessionController$startWatching$sink$1;
import com.oplus.systemui.statusbar.notification.helper.HeadsUpHelper;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class IncomingCallOverlayMenuPolicy implements OverlayMenuPolicy, NotifCollectionListener {
    private static final Companion Companion = new Companion();
    private static final String TAG = "IncomingCallOverlayMenuPolicy";
    private final HeadsUpHelper headsUpHelper;
    private final String id = "incoming_call";
    public boolean listening;
    private final NotifPipeline pipeline;
    private OverlayMenuInterruptSink sink;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public IncomingCallOverlayMenuPolicy(NotifPipeline notifPipeline, HeadsUpHelper headsUpHelper) {
        this.pipeline = notifPipeline;
        this.headsUpHelper = headsUpHelper;
    }

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPolicy
    public boolean appliesTo(OverlayMenuSessionContext overlayMenuSessionContext) {
        return true;
    }

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPolicy
    public OverlayMenuGateResult canAllowShow(OverlayMenuSessionContext overlayMenuSessionContext) {
        return OverlayMenuGateResult.Allow.INSTANCE;
    }

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPolicy
    public String getId() {
        return this.id;
    }

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
    public void onEntryAdded(NotificationEntry notificationEntry) {
        HeadsUpHelper headsUpHelper = this.headsUpHelper;
        StatusBarNotification sbn = notificationEntry.getSbn();
        headsUpHelper.getClass();
        if (sbn == null || sbn.getNotification().fullScreenIntent == null || !SystemDialogReceiver.REASON_CALL.equals(sbn.getNotification().category)) {
            return;
        }
        if ("com.android.incallui".equals(sbn.getPackageName()) || "com.google.android.dialer".equals(sbn.getPackageName())) {
            LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, FileProvider$$ExternalSyntheticOutline0.m("original incoming call ", notificationEntry.getKey()), null, 8);
            OverlayMenuInterruptSink overlayMenuInterruptSink = this.sink;
            if (overlayMenuInterruptSink != null) {
                ((OverlayMenuSessionController$startWatching$sink$1) overlayMenuInterruptSink).interrupt(getId());
            }
        }
    }

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPolicy
    public void startWatching(OverlayMenuSessionContext overlayMenuSessionContext, OverlayMenuInterruptSink overlayMenuInterruptSink) {
        if (this.listening) {
            return;
        }
        this.sink = overlayMenuInterruptSink;
        this.pipeline.addCollectionListener(this);
        this.listening = true;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "IncomingCallOverlayMenuPolicy-->start listen pipeline");
        }
    }

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPolicy
    public final void stopWatching() {
        if (this.listening) {
            this.pipeline.removeCollectionListener(this);
            this.sink = null;
            this.listening = false;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "IncomingCallOverlayMenuPolicy-->stop listen pipeline");
            }
        }
    }
}
