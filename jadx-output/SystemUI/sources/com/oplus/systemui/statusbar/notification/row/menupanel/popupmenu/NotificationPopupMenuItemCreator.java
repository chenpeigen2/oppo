package com.oplus.systemui.statusbar.notification.row.menupanel.popupmenu;

import android.content.Context;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface NotificationPopupMenuItemCreator {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final NotificationPopupMenuItemCreator newInstance() {
            return new NotificationPopupMenuItemCreatorImpl();
        }
    }

    Object createMenuList(Context context, ExpandableNotificationRow expandableNotificationRow, Continuation continuation);
}
