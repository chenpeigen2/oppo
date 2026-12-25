package com.oplus.systemui.statusbar.notification.stack;

import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx;
import java.util.function.BiConsumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusExpandableViewStateExImpl$Companion$GROUP_EXPAND_CONTENT_ALPHA_PROPERTY$1 implements BiConsumer {
    public static final OplusExpandableViewStateExImpl$Companion$GROUP_EXPAND_CONTENT_ALPHA_PROPERTY$1 INSTANCE = new OplusExpandableViewStateExImpl$Companion$GROUP_EXPAND_CONTENT_ALPHA_PROPERTY$1();

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        OplusExpandableNotificationRowEx oplusExpandableNotificationRowEx;
        ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) obj;
        float fFloatValue = ((Number) obj2).floatValue();
        if (expandableNotificationRow == null || (oplusExpandableNotificationRowEx = expandableNotificationRow.mRowEx) == null) {
            return;
        }
        oplusExpandableNotificationRowEx.setGroupExpandContentAlpha(fFloatValue);
    }
}
