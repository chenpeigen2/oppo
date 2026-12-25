package androidx.compose.foundation.lazy;

import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.foundation.internal.InlineClassHelperKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class LazyListMeasuredItem implements LazyListItemInfo, LazyLayoutMeasuredItem {
    public final int afterContentPadding;
    private final LazyLayoutItemAnimator animator;
    public final int beforeContentPadding;
    public final long constraints;
    private final Object contentType;
    public final int crossAxisSize;
    private final Alignment.Horizontal horizontalAlignment;
    public final int index;
    public final boolean isVertical;
    private final Object key;
    private final LayoutDirection layoutDirection;
    public int mainAxisLayoutSize = Integer.MIN_VALUE;
    public final int mainAxisSizeWithSpacings;
    public int maxMainAxisOffset;
    public int minMainAxisOffset;
    public boolean nonScrollableItem;
    public int offset;
    private final int[] placeableOffsets;
    private final List<Placeable> placeables;
    public final boolean reverseLayout;
    public final int size;
    public final int spacing;
    private final Alignment.Vertical verticalAlignment;
    public final long visualOffset;

    public LazyListMeasuredItem(int i, List list, boolean z, Alignment.Horizontal horizontal, Alignment.Vertical vertical, LayoutDirection layoutDirection, boolean z2, int i2, int i3, int i4, long j, Object obj, Object obj2, LazyLayoutItemAnimator lazyLayoutItemAnimator, long j2) {
        this.index = i;
        this.placeables = list;
        this.isVertical = z;
        this.horizontalAlignment = horizontal;
        this.verticalAlignment = vertical;
        this.layoutDirection = layoutDirection;
        this.reverseLayout = z2;
        this.beforeContentPadding = i2;
        this.afterContentPadding = i3;
        this.spacing = i4;
        this.visualOffset = j;
        this.key = obj;
        this.contentType = obj2;
        this.animator = lazyLayoutItemAnimator;
        this.constraints = j2;
        int size = list.size();
        int height = 0;
        int iMax = 0;
        for (int i5 = 0; i5 < size; i5++) {
            Placeable placeable = (Placeable) list.get(i5);
            height += this.isVertical ? placeable.getHeight() : placeable.getWidth();
            iMax = Math.max(iMax, !this.isVertical ? placeable.getHeight() : placeable.getWidth());
        }
        this.size = height;
        int size2 = getSize() + this.spacing;
        this.mainAxisSizeWithSpacings = size2 >= 0 ? size2 : 0;
        this.crossAxisSize = iMax;
        this.placeableOffsets = new int[this.placeables.size() * 2];
    }

    public final void applyScrollDelta(int i, boolean z) {
        boolean z2;
        int i2;
        int i3;
        if (getNonScrollableItem()) {
            return;
        }
        this.offset = getOffset() + i;
        int length = this.placeableOffsets.length;
        int i4 = 0;
        while (true) {
            z2 = this.isVertical;
            if (i4 >= length) {
                break;
            }
            int i5 = i4 & 1;
            if ((z2 && i5 != 0) || (!z2 && i5 == 0)) {
                int[] iArr = this.placeableOffsets;
                iArr[i4] = iArr[i4] + i;
            }
            i4++;
        }
        if (z) {
            int placeablesCount = getPlaceablesCount();
            for (int i6 = 0; i6 < placeablesCount; i6++) {
                LazyLayoutItemAnimation animation = this.animator.getAnimation(getKey(), i6);
                if (animation != null) {
                    long jM580getRawOffsetnOccac = animation.m580getRawOffsetnOccac();
                    if (z2) {
                        i2 = (int) (jM580getRawOffsetnOccac >> 32);
                        i3 = ((int) (jM580getRawOffsetnOccac & 4294967295L)) + i;
                    } else {
                        i2 = ((int) (jM580getRawOffsetnOccac >> 32)) + i;
                        i3 = (int) (jM580getRawOffsetnOccac & 4294967295L);
                    }
                    animation.m583setRawOffsetgyyYBs((i3 & 4294967295L) | (i2 << 32));
                }
            }
        }
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    /* renamed from: getConstraints-msEJaDk, reason: not valid java name */
    public long mo548getConstraintsmsEJaDk() {
        return this.constraints;
    }

    @Override // androidx.compose.foundation.lazy.LazyListItemInfo
    public Object getContentType() {
        return this.contentType;
    }

    public final int getCrossAxisSize() {
        return this.crossAxisSize;
    }

    @Override // androidx.compose.foundation.lazy.LazyListItemInfo, androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public int getIndex() {
        return this.index;
    }

    @Override // androidx.compose.foundation.lazy.LazyListItemInfo, androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public Object getKey() {
        return this.key;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public int getLane() {
        return 0;
    }

    /* renamed from: getMainAxis--gyyYBs, reason: not valid java name */
    public final int m549getMainAxisgyyYBs(long j) {
        return (int) (this.isVertical ? j & 4294967295L : j >> 32);
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public int getMainAxisSizeWithSpacings() {
        return this.mainAxisSizeWithSpacings;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public boolean getNonScrollableItem() {
        return this.nonScrollableItem;
    }

    @Override // androidx.compose.foundation.lazy.LazyListItemInfo
    public int getOffset() {
        return this.offset;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    /* renamed from: getOffset-Bjo55l4, reason: not valid java name */
    public final long mo550getOffsetBjo55l4(int i) {
        if (i == 0 && getPlaceablesCount() == 0) {
            boolean z = this.isVertical;
            int offset = getOffset();
            return z ? offset & 4294967295L : offset << 32;
        }
        int[] iArr = this.placeableOffsets;
        int i2 = i * 2;
        return (iArr[i2 + 1] & 4294967295L) | (iArr[i2] << 32);
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public Object getParentData(int i) {
        return this.placeables.get(i).getParentData();
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public int getPlaceablesCount() {
        return this.placeables.size();
    }

    @Override // androidx.compose.foundation.lazy.LazyListItemInfo
    public int getSize() {
        return this.size;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public int getSpan() {
        return 1;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public final boolean isVertical() {
        return this.isVertical;
    }

    public final void place(Placeable.PlacementScope placementScope, boolean z) {
        GraphicsLayer layer;
        if (this.mainAxisLayoutSize == Integer.MIN_VALUE) {
            InlineClassHelperKt.throwIllegalArgumentException("position() should be called first");
        }
        int placeablesCount = getPlaceablesCount();
        for (int i = 0; i < placeablesCount; i++) {
            Placeable placeable = this.placeables.get(i);
            int i2 = this.minMainAxisOffset;
            boolean z2 = this.isVertical;
            int height = i2 - (z2 ? placeable.getHeight() : placeable.getWidth());
            int i3 = this.maxMainAxisOffset;
            long jMo550getOffsetBjo55l4 = mo550getOffsetBjo55l4(i);
            LazyLayoutItemAnimation animation = this.animator.getAnimation(getKey(), i);
            if (animation != null) {
                if (z) {
                    animation.m582setLookaheadOffsetgyyYBs(jMo550getOffsetBjo55l4);
                } else {
                    if (!IntOffset.m4549equalsimpl0(animation.m578getLookaheadOffsetnOccac(), LazyLayoutItemAnimation.Companion.m584getNotInitializednOccac())) {
                        jMo550getOffsetBjo55l4 = animation.m578getLookaheadOffsetnOccac();
                    }
                    long jM4551plusqkQi6aY = IntOffset.m4551plusqkQi6aY(jMo550getOffsetBjo55l4, animation.m579getPlacementDeltanOccac());
                    if ((m549getMainAxisgyyYBs(jMo550getOffsetBjo55l4) <= height && m549getMainAxisgyyYBs(jM4551plusqkQi6aY) <= height) || (m549getMainAxisgyyYBs(jMo550getOffsetBjo55l4) >= i3 && m549getMainAxisgyyYBs(jM4551plusqkQi6aY) >= i3)) {
                        animation.cancelPlacementAnimation();
                    }
                    jMo550getOffsetBjo55l4 = jM4551plusqkQi6aY;
                }
                layer = animation.getLayer();
            } else {
                layer = null;
            }
            long height2 = jMo550getOffsetBjo55l4;
            GraphicsLayer graphicsLayer = layer;
            if (this.reverseLayout) {
                int i4 = this.mainAxisLayoutSize;
                if (z2) {
                    height2 = (((int) (height2 >> 32)) << 32) | (4294967295L & ((i4 - ((int) (height2 & 4294967295L))) - (z2 ? placeable.getHeight() : placeable.getWidth())));
                } else {
                    height2 = (((int) (height2 & 4294967295L)) & 4294967295L) | (((i4 - ((int) (height2 >> 32))) - (z2 ? placeable.getHeight() : placeable.getWidth())) << 32);
                }
            }
            long jM4551plusqkQi6aY2 = IntOffset.m4551plusqkQi6aY(height2, this.visualOffset);
            if (!z && animation != null) {
                animation.m581setFinalOffsetgyyYBs(jM4551plusqkQi6aY2);
            }
            if (z2) {
                if (graphicsLayer != null) {
                    placementScope.m3863placeWithLayeraW9wM(placeable, jM4551plusqkQi6aY2, graphicsLayer, 0.0f);
                } else {
                    Placeable.PlacementScope.m3853placeWithLayeraW9wM$default(placementScope, placeable, jM4551plusqkQi6aY2, null, 6);
                }
            } else if (graphicsLayer != null) {
                Placeable.PlacementScope.m3852placeRelativeWithLayeraW9wM$default(placementScope, placeable, jM4551plusqkQi6aY2, graphicsLayer, 0.0f, 4, (Object) null);
            } else {
                Placeable.PlacementScope.m3851placeRelativeWithLayeraW9wM$default(placementScope, placeable, jM4551plusqkQi6aY2, 0.0f, (Function1) null, 6, (Object) null);
            }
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
                    throw InlineClassHelperKt$$ExternalSyntheticOutline0.m("null horizontalAlignment when isVertical == true");
                }
                iArr[i5] = horizontal.align(placeable.getWidth(), i2, this.layoutDirection);
                this.placeableOffsets[i5 + 1] = i;
                width = placeable.getHeight();
            } else {
                iArr[i5] = i;
                int i6 = i5 + 1;
                Alignment.Vertical vertical = this.verticalAlignment;
                if (vertical == null) {
                    throw InlineClassHelperKt$$ExternalSyntheticOutline0.m("null verticalAlignment when isVertical == false");
                }
                iArr[i6] = vertical.align(placeable.getHeight(), i3);
                width = placeable.getWidth();
            }
            i = width + i;
        }
        this.minMainAxisOffset = -this.beforeContentPadding;
        this.maxMainAxisOffset = this.mainAxisLayoutSize + this.afterContentPadding;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public void setNonScrollableItem(boolean z) {
        this.nonScrollableItem = z;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public final void position(int i, int i2, int i3, int i4) {
        position(i, i3, i4);
    }
}
