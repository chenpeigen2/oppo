package com.android.systemui.shade;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.oplusos.systemui.common.BaseViewBinder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class OplusNotificationShadeWindowViewEx implements BaseViewBinder {
    private final Context context;
    private NotificationShadeWindowView view;
    public long windowViewStartVisibleTime = Long.MAX_VALUE;

    public OplusNotificationShadeWindowViewEx(Context context) {
        this.context = context;
    }

    public boolean disableMargins() {
        return false;
    }

    public final Context getContext() {
        return this.context;
    }

    public final long getWindowViewStartVisibleTime() {
        return this.windowViewStartVisibleTime;
    }

    public boolean isKeyguardBouncerContainerVisible() {
        return false;
    }

    public void onCloseSystemDialogs(String str) {
    }

    public void onVisibilityChanged(View view, int i) {
    }

    public void onWindowVisibilityChanged(int i, NotificationShadeWindowView notificationShadeWindowView) {
    }

    public void resetClickAnimationIfNeed(boolean z, MotionEvent motionEvent) {
    }

    public void setEnableTraversalLast(boolean z) {
    }

    public void setWindowIsNeedDrawLast(View view, boolean z) {
    }

    public final void setWindowViewStartVisibleTime(long j) {
        this.windowViewStartVisibleTime = j;
    }

    public void timeoutNeedPauseBlur() {
    }

    @Override // com.oplusos.systemui.common.BaseViewBinder
    public NotificationShadeWindowView getView() {
        return this.view;
    }

    @Override // com.oplusos.systemui.common.BaseViewBinder
    public void bind(NotificationShadeWindowView notificationShadeWindowView) {
        super.bind((View) notificationShadeWindowView);
    }

    @Override // com.oplusos.systemui.common.BaseViewBinder
    public void setView(NotificationShadeWindowView notificationShadeWindowView) {
        this.view = notificationShadeWindowView;
    }
}
