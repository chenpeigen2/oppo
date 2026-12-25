package com.oplus.systemui.notification.row;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NotificationMenuRowExtImpl$onConfigChange$$inlined$doOnLayout$1 implements View.OnLayoutChangeListener {
    public /* synthetic */ NotificationMenuRowExtImpl this$0;

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        view.removeOnLayoutChangeListener(this);
        NotificationMenuRowMetaBallController notificationMenuRowMetaBallController = this.this$0.metaBallController;
        if (notificationMenuRowMetaBallController != null) {
            NotificationMenuRowMetaBallController notificationMenuRowMetaBallController2 = this.this$0.metaBallController;
            notificationMenuRowMetaBallController.updateMetaBallPosition(notificationMenuRowMetaBallController2 != null ? notificationMenuRowMetaBallController2.getLastTranslationX() : 0.0f);
        }
    }
}
