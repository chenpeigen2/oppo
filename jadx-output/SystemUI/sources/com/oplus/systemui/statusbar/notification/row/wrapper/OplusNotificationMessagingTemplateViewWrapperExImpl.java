package com.oplus.systemui.statusbar.notification.row.wrapper;

import android.app.Notification;
import android.content.res.Resources;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.NotificationContentView;
import com.android.systemui.statusbar.notification.row.wrapper.NotificationDecoratedCustomViewWrapper;
import com.android.systemui.statusbar.notification.row.wrapper.NotificationMessagingTemplateViewWrapper;
import com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationMessagingTemplateViewWrapperEx;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class OplusNotificationMessagingTemplateViewWrapperExImpl extends OplusNotificationTemplateViewWrapperExImpl implements OplusNotificationMessagingTemplateViewWrapperEx {
    @Override // com.oplus.systemui.statusbar.notification.row.wrapper.OplusNotificationTemplateViewWrapperExImpl, com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationTemplateViewWrapperEx
    public final void onFindViews() throws Resources.NotFoundException {
        ExpandableNotificationRow expandableNotificationRow;
        NotificationMessagingTemplateViewWrapper notificationMessagingTemplateViewWrapper;
        View view;
        NotificationContentView privateLayout;
        NotificationEntry entry;
        StatusBarNotification sbn;
        Notification notification;
        String appName;
        super.onFindViews();
        NotificationMessagingTemplateViewWrapper notificationMessagingTemplateViewWrapper2 = (NotificationMessagingTemplateViewWrapper) getBase();
        if (notificationMessagingTemplateViewWrapper2 == null || (expandableNotificationRow = notificationMessagingTemplateViewWrapper2.mRow) == null || (notificationMessagingTemplateViewWrapper = (NotificationMessagingTemplateViewWrapper) getBase()) == null || (view = notificationMessagingTemplateViewWrapper.mView) == null || (privateLayout = expandableNotificationRow.getPrivateLayout()) == null || Intrinsics.areEqual(privateLayout.getExpandedChild(), view) || (entry = expandableNotificationRow.getEntry()) == null || (sbn = entry.getSbn()) == null || (notification = sbn.getNotification()) == null || !TextUtils.isEmpty(notification.extras.getCharSequence("android.conversationTitle"))) {
            return;
        }
        View conversationText = getConversationText();
        if (conversationText == null || conversationText.getVisibility() != 0) {
            View conversationText2 = getConversationText();
            TextView textView = conversationText2 instanceof TextView ? (TextView) conversationText2 : null;
            if (textView == null || (appName = expandableNotificationRow.getAppName()) == null) {
                return;
            }
            String str = appName.length() > 0 ? appName : null;
            if (str == null) {
                return;
            }
            textView.setText(str);
            textView.setVisibility(0);
        }
    }

    @Override // com.oplus.systemui.statusbar.notification.row.wrapper.OplusNotificationTemplateViewWrapperExImpl, com.oplus.systemui.statusbar.notification.row.wrapper.OplusNotificationHeaderViewWrapperExImp, com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationHeaderViewWrapperEx
    public void setIsChildInGroup(boolean z) {
        super.setIsChildInGroup(z);
        NotificationMessagingTemplateViewWrapper notificationMessagingTemplateViewWrapper = (NotificationMessagingTemplateViewWrapper) getBase();
        NotificationDecoratedCustomViewWrapper.hasCustomView(notificationMessagingTemplateViewWrapper != null ? notificationMessagingTemplateViewWrapper.mView : null);
    }
}
