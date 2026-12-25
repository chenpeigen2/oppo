package com.android.systemui.notifications.ui.composable;

import androidx.compose.ui.Modifier;
import com.android.systemui.statusbar.notification.stack.ui.view.NotificationScrollView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class NotificationStackContentHeightKt {
    /* renamed from: notificationStackHeight-d8LSEHM, reason: not valid java name */
    public static final Modifier m6152notificationStackHeightd8LSEHM(Modifier modifier, NotificationScrollView notificationScrollView, float f, boolean z) {
        return modifier.then(new StackLayoutElement(notificationScrollView, f, z));
    }
}
