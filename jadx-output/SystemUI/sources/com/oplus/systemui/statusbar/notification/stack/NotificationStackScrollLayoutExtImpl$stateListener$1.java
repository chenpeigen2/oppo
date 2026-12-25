package com.oplus.systemui.statusbar.notification.stack;

import android.util.Log;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.oplus.systemui.statusbar.notification.stack.NotificationStackScrollLayoutExtImpl;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class NotificationStackScrollLayoutExtImpl$stateListener$1 implements StatusBarStateController.StateListener {
    public /* synthetic */ NotificationStackScrollLayoutExtImpl this$0;

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onStateChanged(int i) {
        NotificationStackScrollLayoutExtImpl notificationStackScrollLayoutExtImpl = this.this$0;
        if (i == 0) {
            NotificationStackScrollLayoutExtImpl.Companion companion = NotificationStackScrollLayoutExtImpl.Companion;
            notificationStackScrollLayoutExtImpl.ensureNsslHiddenWhenElementNotShowing();
        } else if (i == 1) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "NotificationStackScrollLayoutExtImpl-->KEYGUARD overScrollAnimator.cancel");
            }
            notificationStackScrollLayoutExtImpl.cancelScrollAnimator();
            notificationStackScrollLayoutExtImpl.resetOverDistance("onStateChanged");
            NotificationStackScrollLayoutExtImpl.access$cancelScrollScaleAnimator(notificationStackScrollLayoutExtImpl);
        }
        String strM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "onStateChanged-");
        NotificationStackScrollLayoutExtImpl.Companion companion2 = NotificationStackScrollLayoutExtImpl.Companion;
        notificationStackScrollLayoutExtImpl.tryRequestRenderBoosterAfterRenderList(strM);
    }
}
