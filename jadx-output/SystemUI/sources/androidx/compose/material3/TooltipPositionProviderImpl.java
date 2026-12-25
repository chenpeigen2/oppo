package androidx.compose.material3;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.material3.TooltipAnchorPosition;
import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.window.PopupPositionProvider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TooltipPositionProviderImpl implements PopupPositionProvider {
    public int tooltipAnchorSpacing;
    public int type;
    public long windowContainerSize;

    /* renamed from: abovePositioning-uHY26d4, reason: not valid java name */
    public final long m1858abovePositioninguHY26d4(IntRect intRect, long j, long j2) {
        int i = this.tooltipAnchorSpacing;
        int i2 = (int) (j >> 32);
        int iM = ListPopupWindow$$ExternalSyntheticOutline0.m(intRect.getWidth(), i2, 2, intRect.getLeft());
        if (iM < 0) {
            int left = (intRect.getLeft() + i2) - ((int) (j2 >> 32));
            iM = intRect.getLeft() - (left >= 0 ? left : 0);
        } else if (iM + i2 > ((int) (j2 >> 32))) {
            int right = intRect.getRight() - i2;
            iM = right < 0 ? 0 : right;
        }
        int top = (intRect.getTop() - ((int) (j & 4294967295L))) - i;
        if (top < 0) {
            top = intRect.getBottom() + i;
        }
        return (iM << 32) | (top & 4294967295L);
    }

    /* renamed from: belowPositioning-uHY26d4, reason: not valid java name */
    public final long m1859belowPositioninguHY26d4(IntRect intRect, long j, long j2) {
        int i = this.tooltipAnchorSpacing;
        int i2 = (int) (j >> 32);
        int iM = ListPopupWindow$$ExternalSyntheticOutline0.m(intRect.getWidth(), i2, 2, intRect.getLeft());
        if (iM < 0) {
            int left = (intRect.getLeft() + i2) - ((int) (j2 >> 32));
            iM = intRect.getLeft() - (left >= 0 ? left : 0);
        } else if (iM + i2 > ((int) (j2 >> 32)) && (iM = intRect.getRight() - i2) < 0) {
            iM = 0;
        }
        int bottom = intRect.getBottom() + i;
        int i3 = (int) (j & 4294967295L);
        if (bottom + i3 > ((int) (j2 & 4294967295L))) {
            bottom = (intRect.getTop() - i3) - i;
        }
        return (iM << 32) | (bottom & 4294967295L);
    }

    @Override // androidx.compose.ui.window.PopupPositionProvider
    /* renamed from: calculatePosition-llwVHH4 */
    public long mo212calculatePositionllwVHH4(IntRect intRect, long j, LayoutDirection layoutDirection, long j2) {
        int i = this.type;
        TooltipAnchorPosition.Companion companion = TooltipAnchorPosition.Companion;
        if (i == companion.m1844getLeftlOKsHw4()) {
            return m1863leftPositioninguHY26d4(intRect, j2, this.windowContainerSize);
        }
        if (i == companion.m1845getRightlOKsHw4()) {
            return m1864rightPositioninguHY26d4(intRect, j2, this.windowContainerSize);
        }
        if (i == companion.m1841getAbovelOKsHw4()) {
            return m1858abovePositioninguHY26d4(intRect, j2, this.windowContainerSize);
        }
        if (i == companion.m1842getBelowlOKsHw4()) {
            return m1859belowPositioninguHY26d4(intRect, j2, this.windowContainerSize);
        }
        if (i == companion.m1846getStartlOKsHw4()) {
            return m1865startPositioning_JLpSYE(layoutDirection, intRect, j2, this.windowContainerSize);
        }
        int iM1843getEndlOKsHw4 = companion.m1843getEndlOKsHw4();
        long j3 = this.windowContainerSize;
        return i == iM1843getEndlOKsHw4 ? m1860endPositioning_JLpSYE(layoutDirection, intRect, j2, j3) : m1858abovePositioninguHY26d4(intRect, j2, j3);
    }

    /* renamed from: endPositioning-_JLpSYE, reason: not valid java name */
    public final long m1860endPositioning_JLpSYE(LayoutDirection layoutDirection, IntRect intRect, long j, long j2) {
        return layoutDirection == LayoutDirection.Ltr ? m1864rightPositioninguHY26d4(intRect, j, j2) : m1863leftPositioninguHY26d4(intRect, j, j2);
    }

    public final int getTooltipAnchorSpacing() {
        return this.tooltipAnchorSpacing;
    }

    /* renamed from: getType-lOKsHw4, reason: not valid java name */
    public final int m1861getTypelOKsHw4() {
        return this.type;
    }

    /* renamed from: getWindowContainerSize-YbymL2g, reason: not valid java name */
    public final long m1862getWindowContainerSizeYbymL2g() {
        return this.windowContainerSize;
    }

    /* renamed from: leftPositioning-uHY26d4, reason: not valid java name */
    public final long m1863leftPositioninguHY26d4(IntRect intRect, long j, long j2) {
        int left = intRect.getLeft();
        int i = (int) (j >> 32);
        int i2 = this.tooltipAnchorSpacing;
        int right = left - (i + i2);
        if (right < 0) {
            int right2 = ((intRect.getRight() + i2) + i) - ((int) (j2 >> 32));
            if (right2 < 0) {
                right2 = 0;
            }
            right = (intRect.getRight() + i2) - right2;
        }
        return ((((intRect.getBottom() + intRect.getTop()) - ((int) (j & 4294967295L))) / 2) & 4294967295L) | (right << 32);
    }

    /* renamed from: rightPositioning-uHY26d4, reason: not valid java name */
    public final long m1864rightPositioninguHY26d4(IntRect intRect, long j, long j2) {
        int right = intRect.getRight();
        int i = this.tooltipAnchorSpacing;
        int i2 = right + i;
        int i3 = (int) (j >> 32);
        if (i2 + i3 > ((int) (j2 >> 32))) {
            int left = intRect.getLeft() - (i3 + i);
            i2 = left < 0 ? 0 : left;
        }
        return ((((intRect.getBottom() + intRect.getTop()) - ((int) (j & 4294967295L))) / 2) & 4294967295L) | (i2 << 32);
    }

    /* renamed from: startPositioning-_JLpSYE, reason: not valid java name */
    public final long m1865startPositioning_JLpSYE(LayoutDirection layoutDirection, IntRect intRect, long j, long j2) {
        return layoutDirection == LayoutDirection.Ltr ? m1863leftPositioninguHY26d4(intRect, j, j2) : m1864rightPositioninguHY26d4(intRect, j, j2);
    }
}
