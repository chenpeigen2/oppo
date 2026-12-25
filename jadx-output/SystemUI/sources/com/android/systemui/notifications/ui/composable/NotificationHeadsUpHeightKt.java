package com.android.systemui.notifications.ui.composable;

import androidx.compose.ui.Modifier;
import com.android.systemui.statusbar.notification.stack.ui.view.NotificationScrollView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class NotificationHeadsUpHeightKt {
    public static final Modifier notificationHeadsUpHeight(Modifier modifier, NotificationScrollView notificationScrollView) {
        return modifier.then(new HeadsUpLayoutElement(notificationScrollView));
    }
}
