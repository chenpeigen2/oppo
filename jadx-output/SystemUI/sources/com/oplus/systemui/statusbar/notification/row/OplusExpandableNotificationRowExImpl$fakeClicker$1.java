package com.oplus.systemui.statusbar.notification.row;

import android.view.View;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.oplus.systemui.notification.row.click.NotificationClickEffectControllerImpl;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusExpandableNotificationRowExImpl$fakeClicker$1 implements View.OnClickListener {
    public /* synthetic */ OplusExpandableNotificationRowExImpl this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        View.OnClickListener clickerListener;
        NotificationEntry entry;
        ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) this.this$0.getView();
        OplusNotificationLogger.logNotificationClickEffect("ExpandableNotificationRow", "fake click call, row = " + ((expandableNotificationRow == null || (entry = expandableNotificationRow.getEntry()) == null) ? null : entry.getKey()));
        if (((NotificationClickEffectControllerImpl) this.this$0.mNotificationClickEffectController.get()).getTalkBackState()) {
            OplusNotificationLogger.logNotificationClickEffect("ExpandableNotificationRow", "talkBack have open and start intent");
            ExpandableNotificationRow expandableNotificationRow2 = (ExpandableNotificationRow) this.this$0.getView();
            if (expandableNotificationRow2 == null || (clickerListener = expandableNotificationRow2.getClickerListener()) == null) {
                return;
            }
            clickerListener.onClick(this.this$0.getView());
        }
    }
}
