package com.oplus.systemui.notification.row.menupanel.session.policies;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.UserHandle;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuGateResult;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuInterruptSink;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPolicy;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuSessionContext;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuSessionController$startWatching$sink$1;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ScreenshotEditOverlayMenuPolicy implements OverlayMenuPolicy {
    private static final String ACTION_SHOT_EDIT = "com.oplus.screenshot.editor.ACTION_SHOT_EDIT";
    private static final String ACTION_SHOT_SHARE = "com.oplus.screenshot.intent.SHARE_SCREENSHOT";
    private static final Companion Companion = new Companion();
    private static final String PERMISSION = "oplus.permission.OPLUS_COMPONENT_SAFE";
    private static final String TAG = "ScreenshotEditOverlayMenuPolicy";
    private final BroadcastDispatcher broadcastDispatcher;
    public boolean listening;
    private OverlayMenuInterruptSink sink;
    private final String id = "screenShotEdit";
    private final ScreenshotEditOverlayMenuPolicy$receiver$1 receiver = new BroadcastReceiver() { // from class: com.oplus.systemui.notification.row.menupanel.session.policies.ScreenshotEditOverlayMenuPolicy$receiver$1
        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("onReceive Screenshot action=", intent.getAction(), "ScreenshotEditOverlayMenuPolicy-->", "SystemUi--Notification");
            }
            OverlayMenuInterruptSink overlayMenuInterruptSink = this.this$0.sink;
            if (overlayMenuInterruptSink != null) {
                ((OverlayMenuSessionController$startWatching$sink$1) overlayMenuInterruptSink).interrupt(this.this$0.getId());
            }
        }
    };

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [com.oplus.systemui.notification.row.menupanel.session.policies.ScreenshotEditOverlayMenuPolicy$receiver$1] */
    public ScreenshotEditOverlayMenuPolicy(BroadcastDispatcher broadcastDispatcher) {
        this.broadcastDispatcher = broadcastDispatcher;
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

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPolicy
    public void startWatching(OverlayMenuSessionContext overlayMenuSessionContext, OverlayMenuInterruptSink overlayMenuInterruptSink) {
        this.sink = overlayMenuInterruptSink;
        if (this.listening) {
            return;
        }
        BroadcastDispatcher broadcastDispatcher = this.broadcastDispatcher;
        ScreenshotEditOverlayMenuPolicy$receiver$1 screenshotEditOverlayMenuPolicy$receiver$1 = this.receiver;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(ACTION_SHOT_EDIT);
        intentFilter.addAction(ACTION_SHOT_SHARE);
        broadcastDispatcher.registerReceiver(screenshotEditOverlayMenuPolicy$receiver$1, intentFilter, null, UserHandle.ALL, 2, "oplus.permission.OPLUS_COMPONENT_SAFE");
        this.listening = true;
    }

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPolicy
    public final void stopWatching() {
        if (this.listening) {
            this.broadcastDispatcher.unregisterReceiver(this.receiver);
            this.sink = null;
            this.listening = false;
        }
    }
}
