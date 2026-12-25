package com.android.systemui.shade.ui.composable;

import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.LowestZIndexContentPicker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ShadeHeader$Elements {
    private static final ElementKey Clock;
    private static final ElementKey PrivacyChip;
    private static final ElementKey ShadeCarrierGroup;
    public static final ShadeHeader$Elements INSTANCE = new ShadeHeader$Elements();
    private static final ElementKey ExpandedContent = new ElementKey("ShadeHeaderExpandedContent", null, null, false, 14, null);
    private static final ElementKey CollapsedContentStart = new ElementKey("ShadeHeaderCollapsedContentStart", null, null, false, 14, null);
    private static final ElementKey CollapsedContentEnd = new ElementKey("ShadeHeaderCollapsedContentEnd", null, null, false, 14, null);

    static {
        LowestZIndexContentPicker lowestZIndexContentPicker = LowestZIndexContentPicker.INSTANCE;
        PrivacyChip = new ElementKey("PrivacyChip", null, lowestZIndexContentPicker, false, 10, null);
        Clock = new ElementKey("ShadeHeaderClock", null, lowestZIndexContentPicker, false, 10, null);
        ShadeCarrierGroup = new ElementKey("ShadeCarrierGroup", null, null, false, 14, null);
    }

    public final ElementKey getClock() {
        return Clock;
    }

    public final ElementKey getCollapsedContentEnd() {
        return CollapsedContentEnd;
    }

    public final ElementKey getCollapsedContentStart() {
        return CollapsedContentStart;
    }

    public final ElementKey getExpandedContent() {
        return ExpandedContent;
    }

    public final ElementKey getPrivacyChip() {
        return PrivacyChip;
    }

    public final ElementKey getShadeCarrierGroup() {
        return ShadeCarrierGroup;
    }
}
