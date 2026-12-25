package androidx.compose.material3;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.window.PopupPositionProvider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TooltipDefaults$rememberPlainTooltipPositionProvider$1$1 implements PopupPositionProvider {
    public /* synthetic */ int $tooltipAnchorSpacing;

    @Override // androidx.compose.ui.window.PopupPositionProvider
    /* renamed from: calculatePosition-llwVHH4 */
    public final long mo212calculatePositionllwVHH4(IntRect intRect, long j, LayoutDirection layoutDirection, long j2) {
        int iM = ListPopupWindow$$ExternalSyntheticOutline0.m(intRect.getWidth(), (int) (j2 >> 32), 2, intRect.getLeft());
        int top = intRect.getTop() - ((int) (j2 & 4294967295L));
        int i = this.$tooltipAnchorSpacing;
        int bottom = top - i;
        if (bottom < 0) {
            bottom = intRect.getBottom() + i;
        }
        return (iM << 32) | (bottom & 4294967295L);
    }
}
