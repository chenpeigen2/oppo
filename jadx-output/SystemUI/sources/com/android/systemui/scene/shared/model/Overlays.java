package com.android.systemui.scene.shared.model;

import com.android.compose.animation.scene.OverlayKey;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenMovableParentKeys;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class Overlays {
    public static final Overlays INSTANCE = new Overlays();
    public static final OverlayKey Bouncer = new OverlayKey("bouncer");
    public static final OverlayKey NotificationsShade = LockscreenMovableParentKeys.INSTANCE.getNotificationsShade();
    public static final OverlayKey QuickActions = new OverlayKey("quick_actions");
    public static final OverlayKey QuickSettingsShade = new OverlayKey("quick_settings_shade");
}
