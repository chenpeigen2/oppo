package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.foundation.internal.InlineClassHelperKt$$ExternalSyntheticOutline0;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class MeasuredPage implements PageInfo {
    public final int crossAxisSize;
    private final Alignment.Horizontal horizontalAlignment;
    public final int index;
    public final boolean isVertical;
    private final Object key;
    private final LayoutDirection layoutDirection;
    public int mainAxisLayoutSize;
    public int offset;
    private final int[] placeableOffsets;
    private final List<Placeable> placeables;
    public final boolean reverseLayout;
    public final int size;
    private final Alignment.Vertical verticalAlignment;
    public final long visualOffset;

    public MeasuredPage(int i, int i2, List list, long j, Object obj, Orientation orientation, Alignment.Horizontal horizontal, Alignment.Vertical vertical, LayoutDirection layoutDirection, boolean z) {
        this.index = i;
        this.size = i2;
        this.placeables = list;
        this.visualOffset = j;
        this.key = obj;
        this.horizontalAlignment = horizontal;
        this.verticalAlignment = vertical;
        this.layoutDirection = layoutDirection;
        this.reverseLayout = z;
        this.isVertical = orientation == Orientation.Vertical;
        int size = list.size();
        int iMax = 0;
        for (int i3 = 0; i3 < size; i3++) {
            Placeable placeable = (Placeable) list.get(i3);
            iMax = Math.max(iMax, !this.isVertical ? placeable.getHeight() : placeable.getWidth());
        }
        this.crossAxisSize = iMax;
        this.placeableOffsets = new int[this.placeables.size() * 2];
        this.mainAxisLayoutSize = Integer.MIN_VALUE;
    }

    public final void applyScrollDelta(int i) {
        this.offset = getOffset() + i;
        int length = this.placeableOffsets.length;
        for (int i2 = 0; i2 < length; i2++) {
            boolean z = this.isVertical;
            if ((z && i2 % 2 == 1) || (!z && i2 % 2 == 0)) {
                int[] iArr = this.placeableOffsets;
                iArr[i2] = iArr[i2] + i;
            }
        }
    }

    public final int getCrossAxisSize() {
        return this.crossAxisSize;
    }

    @Override // androidx.compose.foundation.pager.PageInfo
    public int getIndex() {
        return this.index;
    }

    @Override // androidx.compose.foundation.pager.PageInfo
    public Object getKey() {
        return this.key;
    }

    @Override // androidx.compose.foundation.pager.PageInfo
    public int getOffset() {
        return this.offset;
    }

    public final int getSize() {
        return this.size;
    }

    public final void place(Placeable.PlacementScope placementScope) {
        Placeable.PlacementScope placementScope2;
        int height;
        int height2;
        if (this.mainAxisLayoutSize == Integer.MIN_VALUE) {
            InlineClassHelperKt.throwIllegalArgumentException("position() should be called first");
        }
        int size = this.placeables.size();
        int i = 0;
        while (i < size) {
            Placeable placeable = this.placeables.get(i);
            int[] iArr = this.placeableOffsets;
            int i2 = i * 2;
            long j = (iArr[i2] << 32) | (iArr[i2 + 1] & 4294967295L);
            boolean z = this.reverseLayout;
            boolean z2 = this.isVertical;
            if (z) {
                if (z2) {
                    height = (int) (j >> 32);
                } else {
                    height = (this.mainAxisLayoutSize - ((int) (j >> 32))) - (z2 ? placeable.getHeight() : placeable.getWidth());
                }
                if (z2) {
                    height2 = (this.mainAxisLayoutSize - ((int) (j & 4294967295L))) - (z2 ? placeable.getHeight() : placeable.getWidth());
                } else {
                    height2 = (int) (j & 4294967295L);
                }
                j = (height2 & 4294967295L) | (height << 32);
            }
            long jM4551plusqkQi6aY = IntOffset.m4551plusqkQi6aY(j, this.visualOffset);
            if (z2) {
                placementScope2 = placementScope;
                Placeable.PlacementScope.m3853placeWithLayeraW9wM$default(placementScope2, placeable, jM4551plusqkQi6aY, null, 6);
            } else {
                placementScope2 = placementScope;
                Placeable.PlacementScope.m3851placeRelativeWithLayeraW9wM$default(placementScope2, placeable, jM4551plusqkQi6aY, 0.0f, (Function1) null, 6, (Object) null);
            }
            i++;
            placementScope = placementScope2;
        }
    }

    public final void position(int i, int i2, int i3) {
        int width;
        this.offset = i;
        boolean z = this.isVertical;
        this.mainAxisLayoutSize = z ? i3 : i2;
        List<Placeable> list = this.placeables;
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            Placeable placeable = list.get(i4);
            int i5 = i4 * 2;
            int[] iArr = this.placeableOffsets;
            if (z) {
                Alignment.Horizontal horizontal = this.horizontalAlignment;
                if (horizontal == null) {
                    throw InlineClassHelperKt$$ExternalSyntheticOutline0.m("null horizontalAlignment");
                }
                iArr[i5] = horizontal.align(placeable.getWidth(), i2, this.layoutDirection);
                this.placeableOffsets[i5 + 1] = i;
                width = placeable.getHeight();
            } else {
                iArr[i5] = i;
                int i6 = i5 + 1;
                Alignment.Vertical vertical = this.verticalAlignment;
                if (vertical == null) {
                    throw InlineClassHelperKt$$ExternalSyntheticOutline0.m("null verticalAlignment");
                }
                iArr[i6] = vertical.align(placeable.getHeight(), i3);
                width = placeable.getWidth();
            }
            i = width + i;
        }
    }
}
