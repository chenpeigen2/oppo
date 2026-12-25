package com.android.systemui.notifications.ui;

import com.android.compose.animation.scene.ContentKey;
import com.android.systemui.notifications.ui.composable.NotificationContentPicker;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class NotificationPlaceholderStateStorageKt {
    public static final Object access$pickValueFrom(NotificationContentPicker notificationContentPicker, Map map) {
        ContentKey contentKeyPickContentFrom = notificationContentPicker.pickContentFrom(map.keySet());
        if (contentKeyPickContentFrom != null) {
            return map.get(contentKeyPickContentFrom);
        }
        return null;
    }
}
