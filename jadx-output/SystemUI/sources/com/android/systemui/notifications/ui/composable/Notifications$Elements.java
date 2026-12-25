package com.android.systemui.notifications.ui.composable;

import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.HeadsUpContentPicker;
import com.android.systemui.scene.shared.model.Scenes;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class Notifications$Elements {
    public static final Notifications$Elements INSTANCE = new Notifications$Elements();
    private static final ElementKey NotificationScrim = new ElementKey("NotificationScrim", null, null, false, 14, null);
    private static final ElementKey StackPlaceholder = new ElementKey("StackPlaceholder", null, null, false, 14, null);
    private static final ElementKey HeadsUpNotificationPlaceholder = new ElementKey("HeadsUpNotificationPlaceholder", null, new HeadsUpContentPicker(Scenes.Lockscreen, Scenes.Shade), false, 10, null);

    public final ElementKey getHeadsUpNotificationPlaceholder() {
        return HeadsUpNotificationPlaceholder;
    }

    public final ElementKey getNotificationScrim() {
        return NotificationScrim;
    }

    public final ElementKey getStackPlaceholder() {
        return StackPlaceholder;
    }
}
