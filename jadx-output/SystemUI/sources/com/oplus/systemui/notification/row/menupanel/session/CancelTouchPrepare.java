package com.oplus.systemui.notification.row.menupanel.session;

import android.view.View;
import android.view.ViewGroup;
import com.oplus.systemui.util.NotificationUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class CancelTouchPrepare implements OverlayMenuPrepare {
    private final String reason;
    private final View target;

    public CancelTouchPrepare(View view, String str) {
        this.target = view;
        this.reason = str;
    }

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPrepare
    public final void cancel() {
    }

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPrepare
    public void start(OverlayMenuPrepareCallback overlayMenuPrepareCallback) {
        View view = this.target;
        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        if (viewGroup != null) {
            NotificationUtil.sendCancelMotionEvent(viewGroup, this.reason);
        }
        overlayMenuPrepareCallback.onReady();
    }
}
