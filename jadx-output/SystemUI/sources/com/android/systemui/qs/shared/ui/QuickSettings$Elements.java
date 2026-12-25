package com.android.systemui.qs.shared.ui;

import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.ElementMatcher;
import com.android.systemui.qs.pipeline.shared.TileSpec;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class QuickSettings$Elements {
    public static final QuickSettings$Elements INSTANCE = new QuickSettings$Elements();
    private static final ElementKey QuickSettingsContent = new ElementKey("QuickSettingsContent", null, null, false, 14, null);
    private static final ElementKey QuickSettingsTiles = new ElementKey("QuickSettingsTiles", null, null, false, 14, null);
    private static final ElementKey GridAnchor = new ElementKey("QuickSettingsGridAnchor", null, null, false, 14, null);
    private static final ElementKey FooterActions = new ElementKey("QuickSettingsFooterActions", null, null, false, 14, null);
    private static final ElementKey BrightnessSlider = new ElementKey("BrightnessSlider", null, null, false, 14, null);
    private static final ElementMatcher TileElementMatcher = ElementKey.Companion.withIdentity(new QuickSettings$Elements$$ExternalSyntheticLambda0());
    private static final ElementKey QuickQuickSettingsAndMedia = new ElementKey("QuickQuickSettingsAndMedia", null, null, false, 14, null);
    private static final ElementKey SplitShadeQuickSettings = new ElementKey("SplitShadeQuickSettings", null, null, false, 14, null);

    public final ElementKey getBrightnessSlider() {
        return BrightnessSlider;
    }

    public final ElementKey getFooterActions() {
        return FooterActions;
    }

    public final ElementKey getGridAnchor() {
        return GridAnchor;
    }

    public final ElementKey getQuickQuickSettingsAndMedia() {
        return QuickQuickSettingsAndMedia;
    }

    public final ElementKey getQuickSettingsContent() {
        return QuickSettingsContent;
    }

    public final ElementKey getQuickSettingsTiles() {
        return QuickSettingsTiles;
    }

    public final ElementKey getSplitShadeQuickSettings() {
        return SplitShadeQuickSettings;
    }

    public final ElementMatcher getTileElementMatcher() {
        return TileElementMatcher;
    }

    public final ElementKey toElementKey(TileSpec tileSpec) {
        return new ElementKey(tileSpec.getSpec(), new TileIdentity(tileSpec), QuickSettings$SharedQsTileContentPicker.INSTANCE, false, 8, null);
    }
}
