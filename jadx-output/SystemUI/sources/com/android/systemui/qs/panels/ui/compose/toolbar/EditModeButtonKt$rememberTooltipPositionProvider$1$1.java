package com.android.systemui.qs.panels.ui.compose.toolbar;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.window.PopupPositionProvider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class EditModeButtonKt$rememberTooltipPositionProvider$1$1 implements PopupPositionProvider {
    public /* synthetic */ int $tooltipAnchorSpacing;

    @Override // androidx.compose.ui.window.PopupPositionProvider
    /* renamed from: calculatePosition-llwVHH4 */
    public final long mo212calculatePositionllwVHH4(IntRect intRect, long j, LayoutDirection layoutDirection, long j2) {
        int i = this.$tooltipAnchorSpacing;
        int i2 = (int) (j2 >> 32);
        int iM = ListPopupWindow$$ExternalSyntheticOutline0.m(intRect.getWidth(), i2, 2, intRect.getLeft());
        if (iM < 0) {
            iM = intRect.getLeft();
        } else if (iM + i2 > ((int) (j >> 32))) {
            iM = intRect.getRight() - i2;
        }
        int bottom = intRect.getBottom() + i;
        int i3 = (int) (j2 & 4294967295L);
        if (bottom + i3 > ((int) (j & 4294967295L))) {
            bottom = (intRect.getTop() - i3) - i;
        }
        return (iM << 32) | (bottom & 4294967295L);
    }
}
