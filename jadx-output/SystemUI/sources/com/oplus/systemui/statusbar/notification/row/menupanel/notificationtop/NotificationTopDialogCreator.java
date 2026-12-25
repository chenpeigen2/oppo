package com.oplus.systemui.statusbar.notification.row.menupanel.notificationtop;

import android.content.Context;
import androidx.appcompat.app.AlertDialog;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface NotificationTopDialogCreator {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final NotificationTopDialogCreator newInstance() {
            return new NotificationTopDialogCreatorImpl();
        }
    }

    AlertDialog createAlertDialog(Context context, NotificationTopItemAdapter notificationTopItemAdapter, Function0 function0, Function0 function02, Function0 function03);
}
