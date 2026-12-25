package com.android.systemui.qs.pipeline.domain.autoaddable;

import com.android.internal.accessibility.AccessibilityShortcutController;
import com.android.systemui.qs.pipeline.domain.autoaddable.A11yShortcutAutoAddable;
import com.android.systemui.qs.pipeline.domain.model.AutoAddable;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class A11yShortcutAutoAddableList {
    public static final A11yShortcutAutoAddableList INSTANCE = new A11yShortcutAutoAddableList();

    public final Set<AutoAddable> getA11yShortcutAutoAddables(A11yShortcutAutoAddable.Factory factory) {
        TileSpec.Companion companion = TileSpec.Companion;
        return SetsKt__SetsKt.setOf((Object[]) new A11yShortcutAutoAddable[]{factory.create(companion.create("color_correction"), AccessibilityShortcutController.DALTONIZER_COMPONENT_NAME), factory.create(companion.create("inversion"), AccessibilityShortcutController.COLOR_INVERSION_COMPONENT_NAME), factory.create(companion.create("onehanded"), AccessibilityShortcutController.ONE_HANDED_COMPONENT_NAME), factory.create(companion.create("reduce_brightness"), AccessibilityShortcutController.REDUCE_BRIGHT_COLORS_COMPONENT_NAME), factory.create(companion.create("hearing_devices"), AccessibilityShortcutController.ACCESSIBILITY_HEARING_AIDS_COMPONENT_NAME)});
    }
}
