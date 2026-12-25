package com.android.systemui.notifications.ui.composable.row;

import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.LowestZIndexContentPicker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class NotificationRowPrimitives$Elements {
    public static final NotificationRowPrimitives$Elements INSTANCE = new NotificationRowPrimitives$Elements();
    private static final ElementKey PillBackground = new ElementKey("PillBackground", null, LowestZIndexContentPicker.INSTANCE, false, 10, null);
    private static final ElementKey NotificationIconBackground = new ElementKey("NotificationIconBackground", null, null, false, 14, null);
    private static final ElementKey Chevron = new ElementKey("Chevron", null, null, false, 14, null);
    private static final ElementKey ExpandedNumber = new ElementKey("ExpandedNumber", null, null, false, 14, null);

    public final ElementKey getChevron() {
        return Chevron;
    }

    public final ElementKey getExpandedNumber() {
        return ExpandedNumber;
    }

    public final ElementKey getNotificationIconBackground() {
        return NotificationIconBackground;
    }

    public final ElementKey getPillBackground() {
        return PillBackground;
    }
}
