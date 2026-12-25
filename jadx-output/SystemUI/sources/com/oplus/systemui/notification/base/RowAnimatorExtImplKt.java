package com.oplus.systemui.notification.base;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.view.View;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.custom.CustomRowEntry;
import com.android.systemui.statusbar.NotificationShelf;
import com.android.systemui.statusbar.notification.NotificationUtilsKt;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer;
import com.oplus.systemui.statusbar.notification.customcard.OplusCustomRow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class RowAnimatorExtImplKt {
    public static final String tagId(View view) {
        if (view == null) {
            return null;
        }
        if (view instanceof ExpandableNotificationRow) {
            return FileProvider$$ExternalSyntheticOutline0.m("ExpandableNotificationRow:", NotificationUtilsKt.getLogKeyNonNull(((ExpandableNotificationRow) view).getEntry()));
        }
        if (view instanceof OplusCustomRow) {
            CustomRowEntry entry = ((OplusCustomRow) view).getEntry();
            return FileProvider$$ExternalSyntheticOutline0.m("OplusCustomRow:", entry != null ? entry.getKey() : null);
        }
        if (!(view instanceof NotificationChildrenContainer)) {
            return view instanceof NotificationShelf ? "NotificationShelf" : ChildHelper$$ExternalSyntheticOutline0.m(view, "View:");
        }
        ExpandableNotificationRow containingNotification = ((NotificationChildrenContainer) view).getContainingNotification();
        return FileProvider$$ExternalSyntheticOutline0.m("NotificationChildrenContainer:", NotificationUtilsKt.getLogKey(containingNotification != null ? containingNotification.getEntry() : null));
    }
}
