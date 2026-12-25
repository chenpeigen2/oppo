package com.android.systemui.screencapture.record.largescreen.ui.compose;

import androidx.compose.ui.geometry.Rect;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface ResizeZone {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Corner extends ResizeZone {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class BottomLeft implements Corner {
            public static final BottomLeft INSTANCE = new BottomLeft();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof BottomLeft);
            }

            public final int hashCode() {
                return 1001052482;
            }

            @Override // com.android.systemui.screencapture.record.largescreen.ui.compose.ResizeZone.Corner, com.android.systemui.screencapture.record.largescreen.ui.compose.ResizeZone
            /* renamed from: processResizeDrag-YqVAtuI */
            public Rect mo6599processResizeDragYqVAtuI(Rect rect, long j, float f, float f2, float f3) {
                return new Rect(RangesKt___RangesKt.coerceIn(Float.intBitsToFloat((int) (j >> 32)) + rect.getLeft(), 0.0f, rect.getRight() - f), rect.getTop(), rect.getRight(), RangesKt___RangesKt.coerceIn(Float.intBitsToFloat((int) (j & 4294967295L)) + rect.getBottom(), rect.getTop() + f, f3));
            }

            public String toString() {
                return "BottomLeft";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class BottomRight implements Corner {
            public static final BottomRight INSTANCE = new BottomRight();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof BottomRight);
            }

            public final int hashCode() {
                return 973516865;
            }

            @Override // com.android.systemui.screencapture.record.largescreen.ui.compose.ResizeZone.Corner, com.android.systemui.screencapture.record.largescreen.ui.compose.ResizeZone
            /* renamed from: processResizeDrag-YqVAtuI */
            public Rect mo6599processResizeDragYqVAtuI(Rect rect, long j, float f, float f2, float f3) {
                return new Rect(rect.getLeft(), rect.getTop(), RangesKt___RangesKt.coerceIn(Float.intBitsToFloat((int) (j >> 32)) + rect.getRight(), rect.getLeft() + f, f2), RangesKt___RangesKt.coerceIn(Float.intBitsToFloat((int) (j & 4294967295L)) + rect.getBottom(), rect.getTop() + f, f3));
            }

            public String toString() {
                return "BottomRight";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class TopLeft implements Corner {
            public static final TopLeft INSTANCE = new TopLeft();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof TopLeft);
            }

            public final int hashCode() {
                return 1988313228;
            }

            @Override // com.android.systemui.screencapture.record.largescreen.ui.compose.ResizeZone.Corner, com.android.systemui.screencapture.record.largescreen.ui.compose.ResizeZone
            /* renamed from: processResizeDrag-YqVAtuI */
            public Rect mo6599processResizeDragYqVAtuI(Rect rect, long j, float f, float f2, float f3) {
                return new Rect(RangesKt___RangesKt.coerceIn(Float.intBitsToFloat((int) (j >> 32)) + rect.getLeft(), 0.0f, rect.getRight() - f), RangesKt___RangesKt.coerceIn(Float.intBitsToFloat((int) (j & 4294967295L)) + rect.getTop(), 0.0f, rect.getBottom() - f), rect.getRight(), rect.getBottom());
            }

            public String toString() {
                return "TopLeft";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class TopRight implements Corner {
            public static final TopRight INSTANCE = new TopRight();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof TopRight);
            }

            public final int hashCode() {
                return 1513828919;
            }

            @Override // com.android.systemui.screencapture.record.largescreen.ui.compose.ResizeZone.Corner, com.android.systemui.screencapture.record.largescreen.ui.compose.ResizeZone
            /* renamed from: processResizeDrag-YqVAtuI */
            public Rect mo6599processResizeDragYqVAtuI(Rect rect, long j, float f, float f2, float f3) {
                float fCoerceIn = RangesKt___RangesKt.coerceIn(Float.intBitsToFloat((int) (j >> 32)) + rect.getRight(), rect.getLeft() + f, f2);
                return new Rect(rect.getLeft(), RangesKt___RangesKt.coerceIn(Float.intBitsToFloat((int) (j & 4294967295L)) + rect.getTop(), 0.0f, rect.getBottom() - f), fCoerceIn, rect.getBottom());
            }

            public String toString() {
                return "TopRight";
            }
        }

        @Override // com.android.systemui.screencapture.record.largescreen.ui.compose.ResizeZone
        /* renamed from: processResizeDrag-YqVAtuI */
        /* synthetic */ Rect mo6599processResizeDragYqVAtuI(Rect rect, long j, float f, float f2, float f3);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Edge extends ResizeZone {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Bottom implements Edge {
            public static final Bottom INSTANCE = new Bottom();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof Bottom);
            }

            public final int hashCode() {
                return 606544883;
            }

            @Override // com.android.systemui.screencapture.record.largescreen.ui.compose.ResizeZone.Edge, com.android.systemui.screencapture.record.largescreen.ui.compose.ResizeZone
            /* renamed from: processResizeDrag-YqVAtuI */
            public Rect mo6599processResizeDragYqVAtuI(Rect rect, long j, float f, float f2, float f3) {
                return new Rect(rect.getLeft(), rect.getTop(), rect.getRight(), RangesKt___RangesKt.coerceIn(Float.intBitsToFloat((int) (j & 4294967295L)) + rect.getBottom(), rect.getTop() + f, f3));
            }

            public String toString() {
                return "Bottom";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Left implements Edge {
            public static final Left INSTANCE = new Left();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof Left);
            }

            public final int hashCode() {
                return -776733745;
            }

            @Override // com.android.systemui.screencapture.record.largescreen.ui.compose.ResizeZone.Edge, com.android.systemui.screencapture.record.largescreen.ui.compose.ResizeZone
            /* renamed from: processResizeDrag-YqVAtuI */
            public Rect mo6599processResizeDragYqVAtuI(Rect rect, long j, float f, float f2, float f3) {
                return new Rect(RangesKt___RangesKt.coerceIn(Float.intBitsToFloat((int) (j >> 32)) + rect.getLeft(), 0.0f, rect.getRight() - f), rect.getTop(), rect.getRight(), rect.getBottom());
            }

            public String toString() {
                return "Left";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Right implements Edge {
            public static final Right INSTANCE = new Right();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof Right);
            }

            public final int hashCode() {
                return 1696718676;
            }

            @Override // com.android.systemui.screencapture.record.largescreen.ui.compose.ResizeZone.Edge, com.android.systemui.screencapture.record.largescreen.ui.compose.ResizeZone
            /* renamed from: processResizeDrag-YqVAtuI */
            public Rect mo6599processResizeDragYqVAtuI(Rect rect, long j, float f, float f2, float f3) {
                return new Rect(rect.getLeft(), rect.getTop(), RangesKt___RangesKt.coerceIn(Float.intBitsToFloat((int) (j >> 32)) + rect.getRight(), rect.getLeft() + f, f2), rect.getBottom());
            }

            public String toString() {
                return "Right";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Top implements Edge {
            public static final Top INSTANCE = new Top();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof Top);
            }

            public final int hashCode() {
                return -25047923;
            }

            @Override // com.android.systemui.screencapture.record.largescreen.ui.compose.ResizeZone.Edge, com.android.systemui.screencapture.record.largescreen.ui.compose.ResizeZone
            /* renamed from: processResizeDrag-YqVAtuI */
            public Rect mo6599processResizeDragYqVAtuI(Rect rect, long j, float f, float f2, float f3) {
                return new Rect(rect.getLeft(), RangesKt___RangesKt.coerceIn(Float.intBitsToFloat((int) (j & 4294967295L)) + rect.getTop(), 0.0f, rect.getBottom() - f), rect.getRight(), rect.getBottom());
            }

            public String toString() {
                return "Top";
            }
        }

        @Override // com.android.systemui.screencapture.record.largescreen.ui.compose.ResizeZone
        /* renamed from: processResizeDrag-YqVAtuI */
        /* synthetic */ Rect mo6599processResizeDragYqVAtuI(Rect rect, long j, float f, float f2, float f3);
    }

    /* renamed from: processResizeDrag-YqVAtuI, reason: not valid java name */
    Rect mo6599processResizeDragYqVAtuI(Rect rect, long j, float f, float f2, float f3);
}
