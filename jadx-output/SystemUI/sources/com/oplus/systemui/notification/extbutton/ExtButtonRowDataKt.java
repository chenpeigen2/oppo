package com.oplus.systemui.notification.extbutton;

import androidx.room.BaseRoomConnectionManager$$ExternalSyntheticBUOutline0;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx;
import com.oplus.systemui.notification.extbutton.ui.NotificationExtButtonView;
import com.oplus.systemui.statusbar.notification.row.OplusExpandableNotificationRowExImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class ExtButtonRowDataKt {
    public static final ExtButtonRowData extButtonRowData(ExpandableNotificationRow expandableNotificationRow) {
        OplusExpandableNotificationRowEx oplusExpandableNotificationRowEx = expandableNotificationRow.mRowEx;
        OplusExpandableNotificationRowExImpl oplusExpandableNotificationRowExImpl = oplusExpandableNotificationRowEx instanceof OplusExpandableNotificationRowExImpl ? (OplusExpandableNotificationRowExImpl) oplusExpandableNotificationRowEx : null;
        if (oplusExpandableNotificationRowExImpl != null) {
            return oplusExpandableNotificationRowExImpl.getExtButtonRowData();
        }
        BaseRoomConnectionManager$$ExternalSyntheticBUOutline0.m(expandableNotificationRow.getKey(), "extButtonRowData requires OplusExpandableNotificationRowExImpl, key=");
        return null;
    }

    public static final NotificationExtButtonView getAttachedNotificationExtButtonView(ExpandableNotificationRow expandableNotificationRow) {
        return extButtonRowData(expandableNotificationRow).getNotificationExtButtonView();
    }
}
