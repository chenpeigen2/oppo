package com.android.systemui.scene.ui.viewmodel;

import androidx.compose.ui.unit.IntRect;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DualShadeEducationalTooltipsViewModel$quickSettingsTooltip$1 implements DualShadeEducationalTooltipViewModel {
    public IntRect anchorBounds;
    public Function0 onDismissed;
    public Function0 onShown;
    public String text;

    @Override // com.android.systemui.scene.ui.viewmodel.DualShadeEducationalTooltipViewModel
    public IntRect getAnchorBounds() {
        return this.anchorBounds;
    }

    @Override // com.android.systemui.scene.ui.viewmodel.DualShadeEducationalTooltipViewModel
    public Function0 getOnDismissed() {
        return this.onDismissed;
    }

    @Override // com.android.systemui.scene.ui.viewmodel.DualShadeEducationalTooltipViewModel
    public Function0 getOnShown() {
        return this.onShown;
    }

    @Override // com.android.systemui.scene.ui.viewmodel.DualShadeEducationalTooltipViewModel
    public String getText() {
        return this.text;
    }
}
