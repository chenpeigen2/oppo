package com.oplus.systemui.statusbar.phone;

import android.view.View;
import com.android.systemui.statusbar.phone.NotificationIconContainer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class StartSideContainerController$layoutListener$1 implements View.OnLayoutChangeListener {
    public /* synthetic */ StartSideContainerController this$0;

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        NotificationIconContainer notificationIconContainer;
        int iAccess$endSideContainerRealWidth = StartSideContainerController.access$endSideContainerRealWidth(this.this$0);
        int width = this.this$0.endSideContent.getWidth();
        StartSideContainerController startSideContainerController = this.this$0;
        if (iAccess$endSideContainerRealWidth != width) {
            if (iAccess$endSideContainerRealWidth <= startSideContainerController.endSideContent.getWidth() || this.this$0.endSideContent.getVisibility() == 8 || (notificationIconContainer = this.this$0.notificationIconContainer) == null) {
                return;
            }
            StartSideContainerController startSideContainerController2 = this.this$0;
            int width2 = (notificationIconContainer.getWidth() + (iAccess$endSideContainerRealWidth - startSideContainerController2.endSideContent.getWidth())) / startSideContainerController2.iconSize;
            StartSideContainerController.access$updateNotificationsWidth(startSideContainerController2, width2 <= 6 ? width2 < 3 ? 3 : width2 : 6);
            return;
        }
        NotificationIconContainer notificationIconContainer2 = startSideContainerController.notificationIconContainer;
        if (notificationIconContainer2 != null) {
            StartSideContainerController startSideContainerController3 = this.this$0;
            int width3 = (notificationIconContainer2.getWidth() - startSideContainerController3.getNotVisibleSystemIconWidth()) / startSideContainerController3.iconSize;
            if (width3 <= 3) {
                i = 3;
            } else if (width3 <= 6) {
                i = width3;
            }
            StartSideContainerController.access$updateNotificationsWidth(startSideContainerController3, i);
        }
    }
}
