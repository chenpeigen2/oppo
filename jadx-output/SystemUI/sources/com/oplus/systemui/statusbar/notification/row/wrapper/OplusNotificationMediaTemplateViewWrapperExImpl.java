package com.oplus.systemui.statusbar.notification.row.wrapper;

import android.view.NotificationTopLineView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.OplusNotificationDateTimeView;
import android.widget.TextView;
import com.android.systemui.statusbar.notification.row.wrapper.NotificationMediaTemplateViewWrapper;
import com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationMediaTemplateViewWrapperEx;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class OplusNotificationMediaTemplateViewWrapperExImpl extends OplusNotificationTemplateViewWrapperExImpl implements OplusNotificationMediaTemplateViewWrapperEx {
    public final void updateMediaLayout() {
        NotificationTopLineView notificationTopLineView;
        View view;
        NotificationMediaTemplateViewWrapper notificationMediaTemplateViewWrapper = (NotificationMediaTemplateViewWrapper) getBase();
        if ("media".equals((notificationMediaTemplateViewWrapper == null || (view = notificationMediaTemplateViewWrapper.mView) == null) ? null : view.getTag())) {
            OplusNotificationDateTimeView dateView = getDateView();
            if (dateView != null) {
                dateView.setVisibility(8);
            }
            TextView timeDivider = getTimeDivider();
            if (timeDivider != null) {
                timeDivider.setVisibility(8);
            }
            NotificationMediaTemplateViewWrapper notificationMediaTemplateViewWrapper2 = (NotificationMediaTemplateViewWrapper) getBase();
            if (notificationMediaTemplateViewWrapper2 == null || (notificationTopLineView = notificationMediaTemplateViewWrapper2.mNotificationTopLine) == null) {
                return;
            }
            ViewGroup.LayoutParams layoutParams = notificationTopLineView.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.setMarginEnd(0);
                notificationTopLineView.setLayoutParams(marginLayoutParams);
            }
        }
    }
}
