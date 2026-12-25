package com.android.systemui.statusbar.notification.row.wrapper;

import android.R;
import android.app.PendingIntent;
import android.widget.Button;
import com.android.internal.widget.NotificationActionListLayout;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class NotificationTemplateViewWrapper$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ NotificationTemplateViewWrapper f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        NotificationTemplateViewWrapper notificationTemplateViewWrapper = this.f$0;
        PendingIntent pendingIntent = (PendingIntent) obj;
        notificationTemplateViewWrapper.mCancelledPendingIntents.add(Integer.valueOf(System.identityHashCode(pendingIntent.getTarget().asBinder())));
        NotificationActionListLayout notificationActionListLayout = notificationTemplateViewWrapper.mActions;
        if (notificationActionListLayout != null) {
            int childCount = notificationActionListLayout.getChildCount();
            for (int i = 0; i < childCount; i++) {
                Button button = (Button) notificationTemplateViewWrapper.mActions.getChildAt(i);
                if (pendingIntent.equals((PendingIntent) button.getTag(R.id.rotate))) {
                    notificationTemplateViewWrapper.disableActionView(button);
                }
            }
        }
    }
}
