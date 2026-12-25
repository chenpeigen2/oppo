package com.oplus.systemui.statusbar.notification.row.menupanel.notificationtop;

import android.content.Context;
import java.util.List;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface NotificationTopDialogItemCreator {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final NotificationTopDialogItemCreator newInstance() {
            return new NotificationTopDialogItemCreatorImpl();
        }
    }

    Object createDialogItems(Context context, List<String> list, Integer num, Continuation continuation);
}
