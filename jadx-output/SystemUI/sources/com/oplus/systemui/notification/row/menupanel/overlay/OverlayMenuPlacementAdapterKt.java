package com.oplus.systemui.notification.row.menupanel.overlay;

import android.content.Context;
import com.android.systemui.R;
import com.oplusos.systemui.common.blurability.motion.BlurUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class OverlayMenuPlacementAdapterKt {
    public static final int overlayMenuPanelBackgroundColor(Context context, boolean z) {
        int color = context.getColor(R.color.notification_popup_menu_panel_background_color);
        BlurUtils.Companion.getClass();
        if (BlurUtils.Companion.supportsBlursOnWindows()) {
            return color;
        }
        return context.getColor(z ? R.color.notification_popup_menu_panel_background_color_no_blur_heads_up : R.color.notification_popup_menu_panel_background_color_no_blur);
    }
}
