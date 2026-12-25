package androidx.compose.ui.layout;

import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.node.MotionReferencePlacementDelegate;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DpRect;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import com.coe.expr.Expressions$28$$ExternalSyntheticBUOutline0;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class Placeable implements Measured {
    public int height;
    public int width;
    public long measuredSize = 0;
    public long measurementConstraints = PlaceableKt.DefaultConstraints;
    public long apparentToRealOffset = IntOffset.Companion.m4554getZeronOccac();

    @Override // androidx.compose.ui.layout.Measured
    public abstract /* synthetic */ int get(AlignmentLine alignmentLine);

    /* renamed from: getApparentToRealOffset-nOcc-ac, reason: not valid java name */
    public final long m3843getApparentToRealOffsetnOccac() {
        return this.apparentToRealOffset;
    }

    public final int getHeight() {
        return this.height;
    }

    @Override // androidx.compose.ui.layout.Measured
    public int getMeasuredHeight() {
        return (int) (this.measuredSize & 4294967295L);
    }

    /* renamed from: getMeasuredSize-YbymL2g, reason: not valid java name */
    public final long m3844getMeasuredSizeYbymL2g() {
        return this.measuredSize;
    }

    @Override // androidx.compose.ui.layout.Measured
    public int getMeasuredWidth() {
        return (int) (this.measuredSize >> 32);
    }

    /* renamed from: getMeasurementConstraints-msEJaDk, reason: not valid java name */
    public final long m3845getMeasurementConstraintsmsEJaDk() {
        return this.measurementConstraints;
    }

    @Override // androidx.compose.ui.layout.Measured
    public /* bridge */ /* synthetic */ Object getParentData() {
        return super.getParentData();
    }

    public final int getWidth() {
        return this.width;
    }

    public final void onMeasuredSizeChanged() {
        this.width = RangesKt___RangesKt.coerceIn((int) (this.measuredSize >> 32), Constraints.m4500getMinWidthimpl(this.measurementConstraints), Constraints.m4498getMaxWidthimpl(this.measurementConstraints));
        this.height = RangesKt___RangesKt.coerceIn((int) (this.measuredSize & 4294967295L), Constraints.m4499getMinHeightimpl(this.measurementConstraints), Constraints.m4497getMaxHeightimpl(this.measurementConstraints));
        int i = this.width;
        long j = this.measuredSize;
        this.apparentToRealOffset = (((i - ((int) (j >> 32))) / 2) << 32) | (4294967295L & ((r0 - ((int) (j & 4294967295L))) / 2));
    }

    /* renamed from: placeAt-f8xVGno, reason: not valid java name */
    public void mo3846placeAtf8xVGno(long j, float f, GraphicsLayer graphicsLayer) {
        mo3826placeAtf8xVGno(j, f, (Function1) null);
    }

    /* renamed from: placeAt-f8xVGno */
    public abstract void mo3826placeAtf8xVGno(long j, float f, Function1 function1);

    /* renamed from: setMeasuredSize-ozmzZPI, reason: not valid java name */
    public final void m3847setMeasuredSizeozmzZPI(long j) {
        if (IntSize.m4575equalsimpl0(this.measuredSize, j)) {
            return;
        }
        this.measuredSize = j;
        onMeasuredSizeChanged();
    }

    /* renamed from: setMeasurementConstraints-BRTryo0, reason: not valid java name */
    public final void m3848setMeasurementConstraintsBRTryo0(long j) {
        if (Constraints.m4492equalsimpl0(this.measurementConstraints, j)) {
            return;
        }
        this.measurementConstraints = j;
        onMeasuredSizeChanged();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public abstract class PlacementScope implements Density {
        public boolean motionFrameOfReferencePlacement;

        /* JADX WARN: Multi-variable type inference failed */
        public static final void access$handleMotionFrameOfReferencePlacement(PlacementScope placementScope, Placeable placeable) {
            if (placeable instanceof MotionReferencePlacementDelegate) {
                ((MotionReferencePlacementDelegate) placeable).updatePlacedUnderMotionFrameOfReference(placementScope.motionFrameOfReferencePlacement);
            }
        }

        public static /* synthetic */ void placeRelative$default(PlacementScope placementScope, Placeable placeable, int i, int i2, float f, int i3, Object obj) {
            if (obj != null) {
                Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: placeRelative");
                return;
            }
            if ((i3 & 4) != 0) {
                f = 0.0f;
            }
            placementScope.placeRelative(placeable, i, i2, f);
        }

        /* renamed from: placeRelative-70tqf50$default, reason: not valid java name */
        public static /* synthetic */ void m3850placeRelative70tqf50$default(PlacementScope placementScope, Placeable placeable, long j, float f, int i, Object obj) {
            if (obj != null) {
                Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: placeRelative-70tqf50");
                return;
            }
            if ((i & 2) != 0) {
                f = 0.0f;
            }
            placementScope.m3859placeRelative70tqf50(placeable, j, f);
        }

        public static /* synthetic */ void placeRelativeWithLayer$default(PlacementScope placementScope, Placeable placeable, int i, int i2, float f, Function1 function1, int i3, Object obj) {
            if (obj != null) {
                Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: placeRelativeWithLayer");
                return;
            }
            if ((i3 & 4) != 0) {
                f = 0.0f;
            }
            float f2 = f;
            if ((i3 & 8) != 0) {
                function1 = PlaceableKt.DefaultLayerBlock;
            }
            placementScope.placeRelativeWithLayer(placeable, i, i2, f2, function1);
        }

        /* renamed from: placeRelativeWithLayer-aW-9-wM$default, reason: not valid java name */
        public static /* synthetic */ void m3851placeRelativeWithLayeraW9wM$default(PlacementScope placementScope, Placeable placeable, long j, float f, Function1 function1, int i, Object obj) {
            if (obj != null) {
                Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: placeRelativeWithLayer-aW-9-wM");
                return;
            }
            if ((i & 2) != 0) {
                f = 0.0f;
            }
            float f2 = f;
            if ((i & 4) != 0) {
                function1 = PlaceableKt.DefaultLayerBlock;
            }
            placementScope.m3860placeRelativeWithLayeraW9wM(placeable, j, f2, function1);
        }

        public static /* synthetic */ void placeWithLayer$default(PlacementScope placementScope, Placeable placeable, int i, int i2, Function1 function1, int i3) {
            if ((i3 & 8) != 0) {
                function1 = PlaceableKt.DefaultLayerBlock;
            }
            placementScope.placeWithLayer(placeable, i, i2, 0.0f, function1);
        }

        /* renamed from: placeWithLayer-aW-9-wM$default, reason: not valid java name */
        public static /* synthetic */ void m3853placeWithLayeraW9wM$default(PlacementScope placementScope, Placeable placeable, long j, Function1 function1, int i) {
            if ((i & 4) != 0) {
                function1 = PlaceableKt.DefaultLayerBlock;
            }
            placementScope.m3862placeWithLayeraW9wM(placeable, j, 0.0f, function1);
        }

        public float current(Ruler ruler, float f) {
            return f;
        }

        public LayoutCoordinates getCoordinates() {
            return null;
        }

        @Override // androidx.compose.ui.unit.Density
        public float getDensity() {
            return 1.0f;
        }

        @Override // androidx.compose.ui.unit.Density, androidx.compose.ui.unit.FontScaling
        public float getFontScale() {
            return 1.0f;
        }

        public abstract LayoutDirection getParentLayoutDirection();

        public abstract int getParentWidth();

        public final void place(Placeable placeable, int i, int i2, float f) {
            access$handleMotionFrameOfReferencePlacement(this, placeable);
            placeable.mo3826placeAtf8xVGno(IntOffset.m4551plusqkQi6aY((i2 & 4294967295L) | (i << 32), placeable.apparentToRealOffset), f, (Function1) null);
        }

        /* renamed from: place-70tqf50, reason: not valid java name */
        public final void m3854place70tqf50(Placeable placeable, long j, float f) {
            access$handleMotionFrameOfReferencePlacement(this, placeable);
            placeable.mo3826placeAtf8xVGno(IntOffset.m4551plusqkQi6aY(j, placeable.apparentToRealOffset), f, (Function1) null);
        }

        /* renamed from: placeApparentToRealOffset-aW-9-wM$ui, reason: not valid java name */
        public final void m3856placeApparentToRealOffsetaW9wM$ui(Placeable placeable, long j, float f, Function1 function1) {
            access$handleMotionFrameOfReferencePlacement(this, placeable);
            placeable.mo3826placeAtf8xVGno(IntOffset.m4551plusqkQi6aY(j, placeable.apparentToRealOffset), f, function1);
        }

        /* renamed from: placeAutoMirrored-aW-9-wM$ui, reason: not valid java name */
        public final void m3857placeAutoMirroredaW9wM$ui(Placeable placeable, long j, float f, GraphicsLayer graphicsLayer) {
            if (getParentLayoutDirection() == LayoutDirection.Ltr || getParentWidth() == 0) {
                access$handleMotionFrameOfReferencePlacement(this, placeable);
                placeable.mo3846placeAtf8xVGno(IntOffset.m4551plusqkQi6aY(j, placeable.apparentToRealOffset), f, graphicsLayer);
            } else {
                int parentWidth = (getParentWidth() - placeable.getWidth()) - ((int) (j >> 32));
                access$handleMotionFrameOfReferencePlacement(this, placeable);
                placeable.mo3846placeAtf8xVGno(IntOffset.m4551plusqkQi6aY((((int) (j & 4294967295L)) & 4294967295L) | (parentWidth << 32), placeable.apparentToRealOffset), f, graphicsLayer);
            }
        }

        public final void placeRelative(Placeable placeable, int i, int i2, float f) {
            long j = (i << 32) | (i2 & 4294967295L);
            if (getParentLayoutDirection() == LayoutDirection.Ltr || getParentWidth() == 0) {
                access$handleMotionFrameOfReferencePlacement(this, placeable);
                placeable.mo3826placeAtf8xVGno(IntOffset.m4551plusqkQi6aY(j, placeable.apparentToRealOffset), f, (Function1) null);
            } else {
                int parentWidth = (getParentWidth() - placeable.getWidth()) - ((int) (j >> 32));
                access$handleMotionFrameOfReferencePlacement(this, placeable);
                placeable.mo3826placeAtf8xVGno(IntOffset.m4551plusqkQi6aY((parentWidth << 32) | (((int) (j & 4294967295L)) & 4294967295L), placeable.apparentToRealOffset), f, (Function1) null);
            }
        }

        /* renamed from: placeRelative-70tqf50, reason: not valid java name */
        public final void m3859placeRelative70tqf50(Placeable placeable, long j, float f) {
            if (getParentLayoutDirection() == LayoutDirection.Ltr || getParentWidth() == 0) {
                access$handleMotionFrameOfReferencePlacement(this, placeable);
                placeable.mo3826placeAtf8xVGno(IntOffset.m4551plusqkQi6aY(j, placeable.apparentToRealOffset), f, (Function1) null);
            } else {
                int parentWidth = (getParentWidth() - placeable.getWidth()) - ((int) (j >> 32));
                access$handleMotionFrameOfReferencePlacement(this, placeable);
                placeable.mo3826placeAtf8xVGno(IntOffset.m4551plusqkQi6aY((((int) (j & 4294967295L)) & 4294967295L) | (parentWidth << 32), placeable.apparentToRealOffset), f, (Function1) null);
            }
        }

        public final void placeRelativeWithLayer(Placeable placeable, int i, int i2, float f, Function1 function1) {
            long j = (i << 32) | (i2 & 4294967295L);
            if (getParentLayoutDirection() == LayoutDirection.Ltr || getParentWidth() == 0) {
                access$handleMotionFrameOfReferencePlacement(this, placeable);
                placeable.mo3826placeAtf8xVGno(IntOffset.m4551plusqkQi6aY(j, placeable.apparentToRealOffset), f, function1);
            } else {
                int parentWidth = (getParentWidth() - placeable.getWidth()) - ((int) (j >> 32));
                access$handleMotionFrameOfReferencePlacement(this, placeable);
                placeable.mo3826placeAtf8xVGno(IntOffset.m4551plusqkQi6aY((parentWidth << 32) | (((int) (j & 4294967295L)) & 4294967295L), placeable.apparentToRealOffset), f, function1);
            }
        }

        /* renamed from: placeRelativeWithLayer-aW-9-wM, reason: not valid java name */
        public final void m3860placeRelativeWithLayeraW9wM(Placeable placeable, long j, float f, Function1 function1) {
            if (getParentLayoutDirection() == LayoutDirection.Ltr || getParentWidth() == 0) {
                access$handleMotionFrameOfReferencePlacement(this, placeable);
                placeable.mo3826placeAtf8xVGno(IntOffset.m4551plusqkQi6aY(j, placeable.apparentToRealOffset), f, function1);
            } else {
                int parentWidth = (getParentWidth() - placeable.getWidth()) - ((int) (j >> 32));
                access$handleMotionFrameOfReferencePlacement(this, placeable);
                placeable.mo3826placeAtf8xVGno(IntOffset.m4551plusqkQi6aY((((int) (j & 4294967295L)) & 4294967295L) | (parentWidth << 32), placeable.apparentToRealOffset), f, function1);
            }
        }

        public final void placeWithLayer(Placeable placeable, int i, int i2, float f, Function1 function1) {
            access$handleMotionFrameOfReferencePlacement(this, placeable);
            placeable.mo3826placeAtf8xVGno(IntOffset.m4551plusqkQi6aY((i2 & 4294967295L) | (i << 32), placeable.apparentToRealOffset), f, function1);
        }

        /* renamed from: placeWithLayer-aW-9-wM, reason: not valid java name */
        public final void m3862placeWithLayeraW9wM(Placeable placeable, long j, float f, Function1 function1) {
            access$handleMotionFrameOfReferencePlacement(this, placeable);
            placeable.mo3826placeAtf8xVGno(IntOffset.m4551plusqkQi6aY(j, placeable.apparentToRealOffset), f, function1);
        }

        @Override // androidx.compose.ui.unit.Density
        public /* bridge */ /* synthetic */ Rect toRect(DpRect dpRect) {
            return super.toRect(dpRect);
        }

        public final void withMotionFrameOfReferencePlacement(Function1 function1) {
            this.motionFrameOfReferencePlacement = true;
            function1.invoke(this);
            this.motionFrameOfReferencePlacement = false;
        }

        /* renamed from: placeApparentToRealOffset-aW-9-wM$ui, reason: not valid java name */
        public final void m3855placeApparentToRealOffsetaW9wM$ui(Placeable placeable, long j, float f, GraphicsLayer graphicsLayer) {
            access$handleMotionFrameOfReferencePlacement(this, placeable);
            placeable.mo3846placeAtf8xVGno(IntOffset.m4551plusqkQi6aY(j, placeable.apparentToRealOffset), f, graphicsLayer);
        }

        /* renamed from: placeWithLayer-aW-9-wM, reason: not valid java name */
        public final void m3863placeWithLayeraW9wM(Placeable placeable, long j, GraphicsLayer graphicsLayer, float f) {
            access$handleMotionFrameOfReferencePlacement(this, placeable);
            placeable.mo3846placeAtf8xVGno(IntOffset.m4551plusqkQi6aY(j, placeable.apparentToRealOffset), f, graphicsLayer);
        }

        public final void placeWithLayer(Placeable placeable, int i, int i2, GraphicsLayer graphicsLayer, float f) {
            access$handleMotionFrameOfReferencePlacement(this, placeable);
            placeable.mo3846placeAtf8xVGno(IntOffset.m4551plusqkQi6aY((i2 & 4294967295L) | (i << 32), placeable.apparentToRealOffset), f, graphicsLayer);
        }

        /* renamed from: placeRelativeWithLayer-aW-9-wM$default, reason: not valid java name */
        public static /* synthetic */ void m3852placeRelativeWithLayeraW9wM$default(PlacementScope placementScope, Placeable placeable, long j, GraphicsLayer graphicsLayer, float f, int i, Object obj) {
            if (obj != null) {
                Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: placeRelativeWithLayer-aW-9-wM");
                return;
            }
            if ((i & 4) != 0) {
                f = 0.0f;
            }
            placementScope.m3861placeRelativeWithLayeraW9wM(placeable, j, graphicsLayer, f);
        }

        public static /* synthetic */ void placeRelativeWithLayer$default(PlacementScope placementScope, Placeable placeable, int i, int i2, GraphicsLayer graphicsLayer, float f, int i3, Object obj) {
            if (obj != null) {
                Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: placeRelativeWithLayer");
                return;
            }
            if ((i3 & 8) != 0) {
                f = 0.0f;
            }
            placementScope.placeRelativeWithLayer(placeable, i, i2, graphicsLayer, f);
        }

        /* renamed from: placeAutoMirrored-aW-9-wM$ui, reason: not valid java name */
        public final void m3858placeAutoMirroredaW9wM$ui(Placeable placeable, long j, float f, Function1 function1) {
            if (getParentLayoutDirection() != LayoutDirection.Ltr && getParentWidth() != 0) {
                int parentWidth = (getParentWidth() - placeable.getWidth()) - ((int) (j >> 32));
                access$handleMotionFrameOfReferencePlacement(this, placeable);
                placeable.mo3826placeAtf8xVGno(IntOffset.m4551plusqkQi6aY((((int) (j & 4294967295L)) & 4294967295L) | (parentWidth << 32), placeable.apparentToRealOffset), f, function1);
                return;
            }
            access$handleMotionFrameOfReferencePlacement(this, placeable);
            placeable.mo3826placeAtf8xVGno(IntOffset.m4551plusqkQi6aY(j, placeable.apparentToRealOffset), f, function1);
        }

        /* renamed from: placeRelativeWithLayer-aW-9-wM, reason: not valid java name */
        public final void m3861placeRelativeWithLayeraW9wM(Placeable placeable, long j, GraphicsLayer graphicsLayer, float f) {
            if (getParentLayoutDirection() != LayoutDirection.Ltr && getParentWidth() != 0) {
                int parentWidth = (getParentWidth() - placeable.getWidth()) - ((int) (j >> 32));
                access$handleMotionFrameOfReferencePlacement(this, placeable);
                placeable.mo3846placeAtf8xVGno(IntOffset.m4551plusqkQi6aY((((int) (j & 4294967295L)) & 4294967295L) | (parentWidth << 32), placeable.apparentToRealOffset), f, graphicsLayer);
                return;
            }
            access$handleMotionFrameOfReferencePlacement(this, placeable);
            placeable.mo3846placeAtf8xVGno(IntOffset.m4551plusqkQi6aY(j, placeable.apparentToRealOffset), f, graphicsLayer);
        }

        public final void placeRelativeWithLayer(Placeable placeable, int i, int i2, GraphicsLayer graphicsLayer, float f) {
            long j = (i << 32) | (i2 & 4294967295L);
            if (getParentLayoutDirection() != LayoutDirection.Ltr && getParentWidth() != 0) {
                int parentWidth = (getParentWidth() - placeable.getWidth()) - ((int) (j >> 32));
                access$handleMotionFrameOfReferencePlacement(this, placeable);
                placeable.mo3846placeAtf8xVGno(IntOffset.m4551plusqkQi6aY((parentWidth << 32) | (((int) (j & 4294967295L)) & 4294967295L), placeable.apparentToRealOffset), f, graphicsLayer);
            } else {
                access$handleMotionFrameOfReferencePlacement(this, placeable);
                placeable.mo3846placeAtf8xVGno(IntOffset.m4551plusqkQi6aY(j, placeable.apparentToRealOffset), f, graphicsLayer);
            }
        }
    }
}
