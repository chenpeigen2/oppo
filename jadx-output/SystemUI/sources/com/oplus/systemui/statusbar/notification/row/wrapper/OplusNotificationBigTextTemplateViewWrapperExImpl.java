package com.oplus.systemui.statusbar.notification.row.wrapper;

import android.R;
import android.app.Notification;
import android.content.res.Resources;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.wrapper.NotificationBigTextTemplateViewWrapper;
import com.android.systemui.statusbar.notification.row.wrapper.NotificationDecoratedCustomViewWrapper;
import com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationBigTextTemplateViewWrapperEx;
import com.oplus.systemui.notification.utlils.NotificationColorUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class OplusNotificationBigTextTemplateViewWrapperExImpl extends OplusNotificationTemplateViewWrapperExImpl implements OplusNotificationBigTextTemplateViewWrapperEx {
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
    }

    @Override // com.oplus.systemui.statusbar.notification.row.wrapper.OplusNotificationTemplateViewWrapperExImpl
    public final void resolveTitleAndText() {
        ExpandableNotificationRow expandableNotificationRow;
        NotificationEntry entry;
        StatusBarNotification sbn;
        Notification notification;
        NotificationBigTextTemplateViewWrapper notificationBigTextTemplateViewWrapper;
        View view;
        TextView textView;
        CharSequence text;
        super.resolveTitleAndText();
        NotificationBigTextTemplateViewWrapper notificationBigTextTemplateViewWrapper2 = (NotificationBigTextTemplateViewWrapper) getBase();
        if (notificationBigTextTemplateViewWrapper2 == null || (expandableNotificationRow = notificationBigTextTemplateViewWrapper2.mRow) == null || (entry = expandableNotificationRow.getEntry()) == null || (sbn = entry.getSbn()) == null || (notification = sbn.getNotification()) == null || (notificationBigTextTemplateViewWrapper = (NotificationBigTextTemplateViewWrapper) getBase()) == null || (view = notificationBigTextTemplateViewWrapper.mView) == null || (textView = (TextView) view.findViewById(R.id.content_preview_image_2_large)) == null) {
            return;
        }
        textView.setMaxLines(10);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (notification.isColorized() || (text = textView.getText()) == null) {
            return;
        }
        textView.setText(text.toString());
        textView.setTextColor(NotificationColorUtil.getCouiColorSecondaryNeutral(getContext()));
    }

    @Override // com.oplus.systemui.statusbar.notification.row.wrapper.OplusNotificationTemplateViewWrapperExImpl, com.oplus.systemui.statusbar.notification.row.wrapper.OplusNotificationHeaderViewWrapperExImp, com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationHeaderViewWrapperEx
    public void setIsChildInGroup(boolean z) throws Resources.NotFoundException {
        NotificationBigTextTemplateViewWrapper notificationBigTextTemplateViewWrapper = (NotificationBigTextTemplateViewWrapper) getBase();
        if (NotificationDecoratedCustomViewWrapper.hasCustomView(notificationBigTextTemplateViewWrapper != null ? notificationBigTextTemplateViewWrapper.mView : null)) {
            return;
        }
        resolveChildInGroup(z);
    }
}
