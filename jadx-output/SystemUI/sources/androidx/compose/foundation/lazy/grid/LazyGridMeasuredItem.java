package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class LazyGridMeasuredItem implements LazyGridItemInfo, LazyLayoutMeasuredItem {
    public final int afterContentPadding;
    private final LazyLayoutItemAnimator animator;
    public final int beforeContentPadding;
    public int column;
    public final long constraints;
    private final Object contentType;
    public final int crossAxisSize;
    public final int index;
    public final boolean isVertical;
    private final Object key;
    public final int lane;
    private final LayoutDirection layoutDirection;
    public int mainAxisLayoutSize = Integer.MIN_VALUE;
    public final int mainAxisSize;
    public final int mainAxisSizeWithSpacings;
    public int maxMainAxisOffset;
    public int minMainAxisOffset;
    public boolean nonScrollableItem;
    public long offset;
    private final List<Placeable> placeables;
    public final boolean reverseLayout;
    public int row;
    public final long size;
    public final int span;
    public final long visualOffset;

    public LazyGridMeasuredItem(int i, Object obj, boolean z, int i2, int i3, boolean z2, LayoutDirection layoutDirection, int i4, int i5, List list, long j, Object obj2, LazyLayoutItemAnimator lazyLayoutItemAnimator, long j2, int i6, int i7) {
        this.index = i;
        this.key = obj;
        this.isVertical = z;
        this.crossAxisSize = i2;
        this.reverseLayout = z2;
        this.layoutDirection = layoutDirection;
        this.beforeContentPadding = i4;
        this.afterContentPadding = i5;
        this.placeables = list;
        this.visualOffset = j;
        this.contentType = obj2;
        this.animator = lazyLayoutItemAnimator;
        this.constraints = j2;
        this.lane = i6;
        this.span = i7;
        int size = list.size();
        int iMax = 0;
        for (int i8 = 0; i8 < size; i8++) {
            Placeable placeable = (Placeable) list.get(i8);
            iMax = Math.max(iMax, this.isVertical ? placeable.getHeight() : placeable.getWidth());
        }
        this.mainAxisSize = iMax;
        int i9 = i3 + iMax;
        this.mainAxisSizeWithSpacings = i9 >= 0 ? i9 : 0;
        boolean z3 = this.isVertical;
        int i10 = this.crossAxisSize;
        this.size = z3 ? (i10 << 32) | (iMax & 4294967295L) : (i10 & 4294967295L) | (iMax << 32);
        this.offset = IntOffset.Companion.m4554getZeronOccac();
        this.row = -1;
        this.column = -1;
    }

    public final void applyScrollDelta(int i, boolean z) {
        if (getNonScrollableItem()) {
            return;
        }
        long jMo560getOffsetnOccac = mo560getOffsetnOccac();
        boolean z2 = this.isVertical;
        this.offset = ((z2 ? ((int) (jMo560getOffsetnOccac & 4294967295L)) + i : (int) (jMo560getOffsetnOccac & 4294967295L)) & 4294967295L) | ((z2 ? (int) (jMo560getOffsetnOccac >> 32) : ((int) (jMo560getOffsetnOccac >> 32)) + i) << 32);
        if (z) {
            int placeablesCount = getPlaceablesCount();
            for (int i2 = 0; i2 < placeablesCount; i2++) {
                LazyLayoutItemAnimation animation = this.animator.getAnimation(getKey(), i2);
                if (animation != null) {
                    long jM580getRawOffsetnOccac = animation.m580getRawOffsetnOccac();
                    animation.m583setRawOffsetgyyYBs(((z2 ? (int) (jM580getRawOffsetnOccac >> 32) : ((int) (jM580getRawOffsetnOccac >> 32)) + i) << 32) | ((z2 ? ((int) (jM580getRawOffsetnOccac & 4294967295L)) + i : (int) (jM580getRawOffsetnOccac & 4294967295L)) & 4294967295L));
                }
            }
        }
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridItemInfo
    public int getColumn() {
        return this.column;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    /* renamed from: getConstraints-msEJaDk */
    public long mo548getConstraintsmsEJaDk() {
        return this.constraints;
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridItemInfo
    public Object getContentType() {
        return this.contentType;
    }

    public final int getCrossAxisSize() {
        return this.crossAxisSize;
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridItemInfo, androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public int getIndex() {
        return this.index;
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridItemInfo, androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public Object getKey() {
        return this.key;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public int getLane() {
        return this.lane;
    }

    /* renamed from: getMainAxis--gyyYBs$1, reason: not valid java name */
    public final int m565getMainAxisgyyYBs$1(long j) {
        return (int) (this.isVertical ? j & 4294967295L : j >> 32);
    }

    public final int getMainAxisSize() {
        return this.mainAxisSize;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public int getMainAxisSizeWithSpacings() {
        return this.mainAxisSizeWithSpacings;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public boolean getNonScrollableItem() {
        return this.nonScrollableItem;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    /* renamed from: getOffset-Bjo55l4 */
    public final long mo550getOffsetBjo55l4(int i) {
        return mo560getOffsetnOccac();
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridItemInfo
    /* renamed from: getOffset-nOcc-ac */
    public long mo560getOffsetnOccac() {
        return this.offset;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public Object getParentData(int i) {
        return this.placeables.get(i).getParentData();
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public int getPlaceablesCount() {
        return this.placeables.size();
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridItemInfo
    public int getRow() {
        return this.row;
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridItemInfo
    /* renamed from: getSize-YbymL2g */
    public long mo561getSizeYbymL2g() {
        return this.size;
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridItemInfo, androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public int getSpan() {
        return this.span;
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
            long jMo560getOffsetnOccac = mo560getOffsetnOccac();
            LazyLayoutItemAnimation animation = this.animator.getAnimation(getKey(), i);
            if (animation != null) {
                if (z) {
                    animation.m582setLookaheadOffsetgyyYBs(jMo560getOffsetnOccac);
                } else {
                    long jM4551plusqkQi6aY = IntOffset.m4551plusqkQi6aY(!IntOffset.m4549equalsimpl0(animation.m578getLookaheadOffsetnOccac(), LazyLayoutItemAnimation.Companion.m584getNotInitializednOccac()) ? animation.m578getLookaheadOffsetnOccac() : jMo560getOffsetnOccac, animation.m579getPlacementDeltanOccac());
                    if ((m565getMainAxisgyyYBs$1(jMo560getOffsetnOccac) <= height && m565getMainAxisgyyYBs$1(jM4551plusqkQi6aY) <= height) || (m565getMainAxisgyyYBs$1(jMo560getOffsetnOccac) >= i3 && m565getMainAxisgyyYBs$1(jM4551plusqkQi6aY) >= i3)) {
                        animation.cancelPlacementAnimation();
                    }
                    jMo560getOffsetnOccac = jM4551plusqkQi6aY;
                }
                layer = animation.getLayer();
            } else {
                layer = null;
            }
            long height2 = jMo560getOffsetnOccac;
            GraphicsLayer graphicsLayer = layer;
            if (this.reverseLayout) {
                int height3 = z2 ? (int) (height2 >> 32) : (this.mainAxisLayoutSize - ((int) (height2 >> 32))) - (z2 ? placeable.getHeight() : placeable.getWidth());
                height2 = ((z2 ? (this.mainAxisLayoutSize - ((int) (height2 & 4294967295L))) - (z2 ? placeable.getHeight() : placeable.getWidth()) : (int) (height2 & 4294967295L)) & 4294967295L) | (height3 << 32);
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

    public final void position(int i, int i2, int i3, int i4, int i5, int i6) {
        long j;
        long j2;
        boolean z = this.isVertical;
        int i7 = z ? i4 : i3;
        this.mainAxisLayoutSize = i7;
        if (!z) {
            i3 = i4;
        }
        if (z && this.layoutDirection == LayoutDirection.Rtl) {
            i2 = (i3 - i2) - this.crossAxisSize;
        }
        if (z) {
            j = i2 << 32;
            j2 = i;
        } else {
            j = i << 32;
            j2 = i2;
        }
        this.offset = (j2 & 4294967295L) | j;
        this.row = i5;
        this.column = i6;
        this.minMainAxisOffset = -this.beforeContentPadding;
        this.maxMainAxisOffset = i7 + this.afterContentPadding;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public void setNonScrollableItem(boolean z) {
        this.nonScrollableItem = z;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public final void position(int i, int i2, int i3, int i4) {
        position(i, i2, i3, i4, -1, -1);
    }
}
