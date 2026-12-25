package com.oplus.systemui.statusbar.notification.row.wrapper;

import android.R;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.android.internal.widget.MessagingLinearLayout;
import com.android.systemui.statusbar.notification.row.wrapper.NotificationTemplateViewWrapper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusNotificationTemplateViewWrapperExImpl$resolveNotificationMainContainer$1$1 implements Runnable {
    public /* synthetic */ boolean $imageMessageContainerVisible;
    public /* synthetic */ ViewGroup $it;
    public /* synthetic */ boolean $rightIconVisible;
    public /* synthetic */ OplusNotificationTemplateViewWrapperExImpl this$0;

    @Override // java.lang.Runnable
    public final void run() {
        ImageView mRightIcon;
        View view;
        NotificationTemplateViewWrapper notificationTemplateViewWrapper = (NotificationTemplateViewWrapper) this.this$0.getBase();
        MessagingLinearLayout messagingLinearLayout = (notificationTemplateViewWrapper == null || (view = notificationTemplateViewWrapper.mView) == null) ? null : (MessagingLinearLayout) view.findViewById(R.id.readOrWrite);
        int measuredWidth = 0;
        if (this.$imageMessageContainerVisible) {
            MessagingLinearLayout imageMessageContainer = this.this$0.getImageMessageContainer();
            if (imageMessageContainer != null) {
                measuredWidth = imageMessageContainer.getMeasuredWidth();
            }
        } else if (this.$rightIconVisible && (mRightIcon = this.this$0.getMRightIcon()) != null) {
            measuredWidth = mRightIcon.getMeasuredWidth();
        }
        if (messagingLinearLayout != null) {
            messagingLinearLayout.setPaddingRelative(this.$it.getPaddingStart(), this.$it.getPaddingTop(), measuredWidth, this.$it.getPaddingBottom());
        }
    }
}
