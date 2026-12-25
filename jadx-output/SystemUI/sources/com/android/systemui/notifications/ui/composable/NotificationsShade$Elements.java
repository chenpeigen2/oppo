package com.android.systemui.notifications.ui.composable;

import com.android.compose.animation.scene.ElementKey;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class NotificationsShade$Elements {
    public static final NotificationsShade$Elements INSTANCE = new NotificationsShade$Elements();
    private static final ElementKey Panel = new ElementKey("NotificationsShadeOverlayPanel", null, null, false, 14, null);
    private static final ElementKey StatusBar = new ElementKey("NotificationsShadeOverlayStatusBar", null, null, false, 14, null);

    public final ElementKey getPanel() {
        return Panel;
    }

    public final ElementKey getStatusBar() {
        return StatusBar;
    }
}
