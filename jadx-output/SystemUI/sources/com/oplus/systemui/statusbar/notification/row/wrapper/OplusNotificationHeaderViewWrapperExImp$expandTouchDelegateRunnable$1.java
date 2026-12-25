package com.oplus.systemui.statusbar.notification.row.wrapper;

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.TouchDelegate;
import android.view.View;
import com.android.systemui.R;
import com.android.systemui.statusbar.notification.row.wrapper.NotificationHeaderViewWrapper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusNotificationHeaderViewWrapperExImp$expandTouchDelegateRunnable$1 implements Runnable {
    public /* synthetic */ OplusNotificationHeaderViewWrapperExImp this$0;

    @Override // java.lang.Runnable
    public final void run() {
        View view;
        View view2 = this.this$0.expandTouchDelegateParent;
        if (view2 == null || (view = this.this$0.expandTouchDelegateChild) == null) {
            return;
        }
        NotificationHeaderViewWrapper notificationHeaderViewWrapper = (NotificationHeaderViewWrapper) this.this$0.getBase();
        if ((notificationHeaderViewWrapper != null ? notificationHeaderViewWrapper.mNotificationHeader : null) == null) {
            return;
        }
        Rect rect = new Rect();
        view.getHitRect(rect);
        int i = rect.top;
        Resources resources = this.this$0.getContext().getResources();
        rect.top = i - (resources != null ? resources.getDimensionPixelOffset(R.dimen.notification_group_collapsed_top_padding) : 0);
        int i2 = rect.right;
        Resources resources2 = this.this$0.getContext().getResources();
        rect.right = i2 + (resources2 != null ? resources2.getDimensionPixelOffset(R.dimen.notification_group_collapsed_content_margin_end) : 0);
        view2.setTouchDelegate(new TouchDelegate(rect, view));
    }
}
