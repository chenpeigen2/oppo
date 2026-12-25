package androidx.window.embedding;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.content.TransferableContent$Source$$ExternalSyntheticOutline0;
import androidx.window.RequiresWindowSdkExtension;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class DividerAttributes {
    public static final Companion Companion = new Companion(0);
    public static final DividerAttributes NO_DIVIDER = new DividerAttributes() { // from class: androidx.window.embedding.DividerAttributes$Companion$NO_DIVIDER$1
        public final int hashCode() {
            return "NO_DIVIDER".hashCode();
        }

        @Override // androidx.window.embedding.DividerAttributes
        public final String toString() {
            return "NO_DIVIDER";
        }
    };
    public final int color;
    public final int widthDp;

    public DividerAttributes(int i, int i2) {
        this.widthDp = i;
        this.color = i2;
    }

    public final int getColor() {
        return this.color;
    }

    public final int getWidthDp() {
        return this.widthDp;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("DividerAttributes{width=");
        sb.append(this.widthDp);
        sb.append(", color=");
        return FloatList$$ExternalSyntheticOutline0.m(sb, this.color, '}');
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class DragRange {
        public static final Companion Companion = new Companion(0);
        public static final DragRange DRAG_RANGE_SYSTEM_DEFAULT = new DragRange() { // from class: androidx.window.embedding.DividerAttributes$DragRange$Companion$DRAG_RANGE_SYSTEM_DEFAULT$1
            public final String toString() {
                return "DRAG_RANGE_SYSTEM_DEFAULT";
            }
        };

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class SplitRatioDragRange extends DragRange {
            public final float maxRatio;
            public final float minRatio;

            public SplitRatioDragRange(float f, float f2) {
                super(0);
                this.minRatio = f;
                this.maxRatio = f2;
                double d = f;
                if (d <= 0.0d || d >= 1.0d) {
                    Path$$ExternalSyntheticBUOutline0.m("minRatio must be in the interval (0.0, 1.0)");
                    throw null;
                }
                double d2 = f2;
                if (d2 <= 0.0d || d2 >= 1.0d) {
                    Path$$ExternalSyntheticBUOutline0.m("maxRatio must be in the interval (0.0, 1.0)");
                    throw null;
                }
                if (f <= f2) {
                    return;
                }
                Path$$ExternalSyntheticBUOutline0.m("minRatio must be less than or equal to maxRatio");
                throw null;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof SplitRatioDragRange)) {
                    return false;
                }
                SplitRatioDragRange splitRatioDragRange = (SplitRatioDragRange) obj;
                return this.minRatio == splitRatioDragRange.minRatio && this.maxRatio == splitRatioDragRange.maxRatio;
            }

            public final float getMaxRatio() {
                return this.maxRatio;
            }

            public final float getMinRatio() {
                return this.minRatio;
            }

            public final int hashCode() {
                return Float.hashCode(this.maxRatio) + (Float.hashCode(this.minRatio) * 31);
            }

            public String toString() {
                StringBuilder sb = new StringBuilder("SplitRatioDragRange[");
                sb.append(this.minRatio);
                sb.append(", ");
                return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.maxRatio, ']');
            }
        }

        public /* synthetic */ DragRange(int i) {
            this();
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
            public /* synthetic */ Companion(int i) {
                this();
            }

            private Companion() {
            }
        }

        private DragRange() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public static final void access$validateColor(Companion companion, int i) {
            companion.getClass();
            if ((i >>> 24) == 255) {
                return;
            }
            Path$$ExternalSyntheticBUOutline0.m((Object) Integer.toHexString(i), "Divider color must be opaque. Got: ");
        }

        public static final void access$validateWidth(Companion companion, int i) {
            companion.getClass();
            if (i == -1 || i >= 0) {
                return;
            }
            Path$$ExternalSyntheticBUOutline0.m$1((Object) ListPopupWindow$$ExternalSyntheticOutline0.m(i, "widthDp must be greater than or equal to 0 or WIDTH_SYSTEM_DEFAULT. Got: "));
        }

        public final DividerAttributes createDividerAttributes$window(int i, int i2, int i3, float f, float f2, boolean z) {
            if (i == 0) {
                return new FixedDividerAttributes.Builder().setWidthDp(i2).setColor(i3).build();
            }
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m(TransferableContent$Source$$ExternalSyntheticOutline0.m("Got unknown divider type ", i, '!'));
                return null;
            }
            DraggableDividerAttributes.Builder draggingToFullscreenAllowed = new DraggableDividerAttributes.Builder().setWidthDp(i2).setColor(i3).setDraggingToFullscreenAllowed(z);
            if (f == -1.0f || f2 == -1.0f) {
                draggingToFullscreenAllowed.setDragRange(DragRange.DRAG_RANGE_SYSTEM_DEFAULT);
            } else {
                draggingToFullscreenAllowed.setDragRange(new DragRange.SplitRatioDragRange(f, f2));
            }
            return draggingToFullscreenAllowed.build();
        }

        private Companion() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class FixedDividerAttributes extends DividerAttributes {
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FixedDividerAttributes)) {
                return false;
            }
            FixedDividerAttributes fixedDividerAttributes = (FixedDividerAttributes) obj;
            return getWidthDp() == fixedDividerAttributes.getWidthDp() && getColor() == fixedDividerAttributes.getColor();
        }

        public final int hashCode() {
            return getColor() + (getWidthDp() * 31);
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        @RequiresWindowSdkExtension
        public final class Builder {
            public int color;
            public int widthDp;

            @RequiresWindowSdkExtension
            public Builder(FixedDividerAttributes fixedDividerAttributes) {
                this();
                this.widthDp = fixedDividerAttributes.getWidthDp();
                this.color = fixedDividerAttributes.getColor();
            }

            @RequiresWindowSdkExtension
            public final FixedDividerAttributes build() {
                return new FixedDividerAttributes(this.widthDp, this.color);
            }

            @RequiresWindowSdkExtension
            public final Builder setColor(int i) {
                Companion.access$validateColor(DividerAttributes.Companion, i);
                this.color = i;
                return this;
            }

            @RequiresWindowSdkExtension
            public final Builder setWidthDp(int i) {
                Companion.access$validateWidth(DividerAttributes.Companion, i);
                this.widthDp = i;
                return this;
            }

            public Builder() {
                this.widthDp = -1;
                this.color = -16777216;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DraggableDividerAttributes extends DividerAttributes {
        private final DragRange dragRange;
        public final boolean isDraggingToFullscreenAllowed;

        public DraggableDividerAttributes(int i, int i2, DragRange dragRange, boolean z) {
            super(i, i2);
            this.dragRange = dragRange;
            this.isDraggingToFullscreenAllowed = z;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DraggableDividerAttributes)) {
                return false;
            }
            DraggableDividerAttributes draggableDividerAttributes = (DraggableDividerAttributes) obj;
            return getWidthDp() == draggableDividerAttributes.getWidthDp() && getColor() == draggableDividerAttributes.getColor() && Intrinsics.areEqual(this.dragRange, draggableDividerAttributes.dragRange) && this.isDraggingToFullscreenAllowed == draggableDividerAttributes.isDraggingToFullscreenAllowed;
        }

        public final DragRange getDragRange() {
            return this.dragRange;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.isDraggingToFullscreenAllowed) + ((this.dragRange.hashCode() + ((getColor() + (getWidthDp() * 31)) * 31)) * 31);
        }

        @Override // androidx.window.embedding.DividerAttributes
        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(DraggableDividerAttributes.class.getSimpleName());
            sb.append("{width=");
            sb.append(getWidthDp());
            sb.append(", color=");
            sb.append(getColor());
            sb.append(", primaryContainerDragRange=");
            sb.append(this.dragRange);
            sb.append(", isDraggingToFullscreenAllowed=");
            return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.isDraggingToFullscreenAllowed, '}');
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        @RequiresWindowSdkExtension
        public final class Builder {
            public int color;
            private DragRange dragRange;
            public boolean isDraggingToFullscreenAllowed;
            public int widthDp;

            @RequiresWindowSdkExtension
            public Builder(DraggableDividerAttributes draggableDividerAttributes) {
                this();
                this.widthDp = draggableDividerAttributes.getWidthDp();
                this.dragRange = draggableDividerAttributes.getDragRange();
                this.color = draggableDividerAttributes.getColor();
                this.isDraggingToFullscreenAllowed = draggableDividerAttributes.isDraggingToFullscreenAllowed;
            }

            @RequiresWindowSdkExtension
            public final DraggableDividerAttributes build() {
                return new DraggableDividerAttributes(this.widthDp, this.color, this.dragRange, this.isDraggingToFullscreenAllowed);
            }

            @RequiresWindowSdkExtension
            public final Builder setColor(int i) {
                Companion.access$validateColor(DividerAttributes.Companion, i);
                this.color = i;
                return this;
            }

            @RequiresWindowSdkExtension
            public final Builder setDragRange(DragRange dragRange) {
                this.dragRange = dragRange;
                return this;
            }

            @RequiresWindowSdkExtension
            public final Builder setDraggingToFullscreenAllowed(boolean z) {
                this.isDraggingToFullscreenAllowed = z;
                return this;
            }

            @RequiresWindowSdkExtension
            public final Builder setWidthDp(int i) {
                Companion.access$validateWidth(DividerAttributes.Companion, i);
                this.widthDp = i;
                return this;
            }

            public Builder() {
                this.widthDp = -1;
                this.color = -16777216;
                this.dragRange = DragRange.DRAG_RANGE_SYSTEM_DEFAULT;
            }
        }
    }
}
