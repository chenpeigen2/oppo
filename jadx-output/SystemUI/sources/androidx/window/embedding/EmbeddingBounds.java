package androidx.window.embedding;

import android.graphics.Rect;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.core.view.insets.Protection$$ExternalSyntheticOutline0;
import androidx.window.core.Bounds;
import androidx.window.layout.DisplayFeature;
import androidx.window.layout.FoldingFeature;
import androidx.window.layout.WindowLayoutInfo;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class EmbeddingBounds {
    public static final EmbeddingBounds BOUNDS_EXPANDED;
    public static final EmbeddingBounds BOUNDS_HINGE_BOTTOM;
    public static final EmbeddingBounds BOUNDS_HINGE_LEFT;
    public static final EmbeddingBounds BOUNDS_HINGE_RIGHT;
    public static final EmbeddingBounds BOUNDS_HINGE_TOP;
    public static final Companion Companion = new Companion(0);
    private final Alignment alignment;
    private final Dimension height;
    private final Dimension width;

    static {
        Alignment alignment = Alignment.ALIGN_TOP;
        Dimension dimension = Dimension.DIMENSION_EXPANDED;
        BOUNDS_EXPANDED = new EmbeddingBounds(alignment, dimension, dimension);
        Dimension dimension2 = Dimension.DIMENSION_HINGE;
        BOUNDS_HINGE_TOP = new EmbeddingBounds(alignment, dimension, dimension2);
        BOUNDS_HINGE_LEFT = new EmbeddingBounds(Alignment.ALIGN_LEFT, dimension2, dimension);
        BOUNDS_HINGE_BOTTOM = new EmbeddingBounds(Alignment.ALIGN_BOTTOM, dimension, dimension2);
        BOUNDS_HINGE_RIGHT = new EmbeddingBounds(Alignment.ALIGN_RIGHT, dimension2, dimension);
    }

    public EmbeddingBounds(Alignment alignment, Dimension dimension, Dimension dimension2) {
        this.alignment = alignment;
        this.width = dimension;
        this.height = dimension2;
    }

    public static FoldingFeature getOnlyFoldingFeatureOrNull(WindowLayoutInfo windowLayoutInfo) {
        List<DisplayFeature> displayFeatures = windowLayoutInfo.getDisplayFeatures();
        ArrayList arrayList = new ArrayList();
        for (Object obj : displayFeatures) {
            if (obj instanceof FoldingFeature) {
                arrayList.add(obj);
            }
        }
        if (arrayList.size() == 1) {
            return (FoldingFeature) arrayList.get(0);
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EmbeddingBounds)) {
            return false;
        }
        EmbeddingBounds embeddingBounds = (EmbeddingBounds) obj;
        return Intrinsics.areEqual(this.alignment, embeddingBounds.alignment) && Intrinsics.areEqual(this.width, embeddingBounds.width) && Intrinsics.areEqual(this.height, embeddingBounds.height);
    }

    public final Alignment getAlignment() {
        return this.alignment;
    }

    public final Dimension getHeight() {
        return this.height;
    }

    public final int getHeightInPixel$window(Bounds bounds, WindowLayoutInfo windowLayoutInfo) {
        int height = bounds.getHeight();
        Dimension dimensionRatio = shouldUseFallbackDimensionForHeight$window(windowLayoutInfo) ? Dimension.Companion.ratio(0.5f) : this.height;
        if (dimensionRatio instanceof Dimension.Ratio) {
            return (int) (((Dimension.Ratio) dimensionRatio).value * height);
        }
        if (dimensionRatio instanceof Dimension.Pixel) {
            return Math.min(height, ((Dimension.Pixel) dimensionRatio).getValue$window());
        }
        if (!Intrinsics.areEqual(dimensionRatio, Dimension.DIMENSION_HINGE)) {
            Regex$$ExternalSyntheticBUOutline0.m(this.width, "Unhandled width dimension=");
            return 0;
        }
        FoldingFeature onlyFoldingFeatureOrNull = getOnlyFoldingFeatureOrNull(windowLayoutInfo);
        onlyFoldingFeatureOrNull.getClass();
        Rect bounds2 = onlyFoldingFeatureOrNull.getBounds();
        Alignment alignment = this.alignment;
        if (Intrinsics.areEqual(alignment, Alignment.ALIGN_TOP)) {
            return bounds2.top - bounds.getTop();
        }
        if (Intrinsics.areEqual(alignment, Alignment.ALIGN_BOTTOM)) {
            return bounds.getBottom() - bounds2.bottom;
        }
        EmbeddingBounds$$ExternalSyntheticBUOutline0.m("Unhandled condition to get height in pixel! embeddingBounds=", this, " taskBounds=", bounds, " windowLayoutInfo=", windowLayoutInfo);
        return 0;
    }

    public final Dimension getWidth() {
        return this.width;
    }

    public final int getWidthInPixel$window(Bounds bounds, WindowLayoutInfo windowLayoutInfo) {
        int width = bounds.getWidth();
        Dimension dimensionRatio = shouldUseFallbackDimensionForWidth$window(windowLayoutInfo) ? Dimension.Companion.ratio(0.5f) : this.width;
        if (dimensionRatio instanceof Dimension.Ratio) {
            return (int) (((Dimension.Ratio) dimensionRatio).value * width);
        }
        if (dimensionRatio instanceof Dimension.Pixel) {
            return Math.min(width, ((Dimension.Pixel) dimensionRatio).getValue$window());
        }
        if (!Intrinsics.areEqual(dimensionRatio, Dimension.DIMENSION_HINGE)) {
            Regex$$ExternalSyntheticBUOutline0.m(this.width, "Unhandled width dimension=");
            return 0;
        }
        FoldingFeature onlyFoldingFeatureOrNull = getOnlyFoldingFeatureOrNull(windowLayoutInfo);
        onlyFoldingFeatureOrNull.getClass();
        Rect bounds2 = onlyFoldingFeatureOrNull.getBounds();
        Alignment alignment = this.alignment;
        if (Intrinsics.areEqual(alignment, Alignment.ALIGN_LEFT)) {
            return bounds2.left - bounds.getLeft();
        }
        if (Intrinsics.areEqual(alignment, Alignment.ALIGN_RIGHT)) {
            return bounds.getRight() - bounds2.right;
        }
        EmbeddingBounds$$ExternalSyntheticBUOutline0.m("Unhandled condition to get height in pixel! embeddingBounds=", this, " taskBounds=", bounds, " windowLayoutInfo=", windowLayoutInfo);
        return 0;
    }

    public final int hashCode() {
        return this.height.hashCode() + ((this.width.hashCode() + (this.alignment.value * 31)) * 31);
    }

    public final boolean shouldUseFallbackDimensionForHeight$window(WindowLayoutInfo windowLayoutInfo) {
        if (Intrinsics.areEqual(this.height, Dimension.DIMENSION_HINGE)) {
            FoldingFeature onlyFoldingFeatureOrNull = getOnlyFoldingFeatureOrNull(windowLayoutInfo);
            if (!(onlyFoldingFeatureOrNull == null ? false : Intrinsics.areEqual(onlyFoldingFeatureOrNull.getOrientation(), FoldingFeature.Orientation.HORIZONTAL)) || CollectionsKt__CollectionsKt.listOf((Object[]) new Alignment[]{Alignment.ALIGN_LEFT, Alignment.ALIGN_RIGHT}).contains(this.alignment)) {
                return true;
            }
        }
        return false;
    }

    public final boolean shouldUseFallbackDimensionForWidth$window(WindowLayoutInfo windowLayoutInfo) {
        if (Intrinsics.areEqual(this.width, Dimension.DIMENSION_HINGE)) {
            FoldingFeature onlyFoldingFeatureOrNull = getOnlyFoldingFeatureOrNull(windowLayoutInfo);
            if (!(onlyFoldingFeatureOrNull == null ? false : Intrinsics.areEqual(onlyFoldingFeatureOrNull.getOrientation(), FoldingFeature.Orientation.VERTICAL)) || CollectionsKt__CollectionsKt.listOf((Object[]) new Alignment[]{Alignment.ALIGN_TOP, Alignment.ALIGN_BOTTOM}).contains(this.alignment)) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        return "Bounds:{alignment=" + this.alignment + ", width=" + this.width + ", height=" + this.height + '}';
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Alignment {
        public final int value;
        public static final Companion Companion = new Companion(0);
        public static final Alignment ALIGN_LEFT = new Alignment(0);
        public static final Alignment ALIGN_TOP = new Alignment(1);
        public static final Alignment ALIGN_RIGHT = new Alignment(2);
        public static final Alignment ALIGN_BOTTOM = new Alignment(3);

        public Alignment(int i) {
            this.value = i;
            if (i < 0 || i >= 4) {
                Path$$ExternalSyntheticBUOutline0.m("Failed requirement.");
                throw null;
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Alignment) {
                return this.value == ((Alignment) obj).value;
            }
            return false;
        }

        public final int getValue$window() {
            return this.value;
        }

        public final int hashCode() {
            return this.value;
        }

        public String toString() {
            int i = this.value;
            if (i == 0) {
                return "left";
            }
            if (i == 1) {
                return "top";
            }
            if (i == 2) {
                return "right";
            }
            if (i == 3) {
                return "bottom";
            }
            return "unknown position:" + i;
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
            public /* synthetic */ Companion(int i) {
                this();
            }

            private Companion() {
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Dimension {
        public static final Companion Companion = new Companion(0);
        public static final Dimension DIMENSION_EXPANDED = new Ratio(1.0f);
        public static final Dimension DIMENSION_HINGE = new Dimension() { // from class: androidx.window.embedding.EmbeddingBounds$Dimension$Companion$DIMENSION_HINGE$1
        };
        private final String description;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Pixel extends Dimension {
            public int value;

            public final int getValue$window() {
                return this.value;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Ratio extends Dimension {
            public final float value;

            public Ratio(float f) {
                super(Protection$$ExternalSyntheticOutline0.m(f, "dimension in ratio:"));
                this.value = f;
                if (f <= 0.0d || f > 1.0d) {
                    Path$$ExternalSyntheticBUOutline0.m("Ratio must be in range (0.0, 1.0]");
                    throw null;
                }
            }

            public final float getValue$window() {
                return this.value;
            }
        }

        public Dimension(String str) {
            this.description = str;
        }

        public static final Dimension pixel(int i) {
            return Companion.pixel(i);
        }

        public static final Dimension ratio(float f) {
            return Companion.ratio(f);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Dimension) {
                return Intrinsics.areEqual(this.description, ((Dimension) obj).description);
            }
            return false;
        }

        public final String getDescription$window() {
            return this.description;
        }

        public final int hashCode() {
            return this.description.hashCode();
        }

        public String toString() {
            return this.description;
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
            public /* synthetic */ Companion(int i) {
                this();
            }

            public final Dimension pixel(int i) {
                Pixel pixel = new Pixel(ListPopupWindow$$ExternalSyntheticOutline0.m(i, "dimension in pixel:"));
                pixel.value = i;
                if (i >= 1) {
                    VarHandle.storeStoreFence();
                    return pixel;
                }
                Path$$ExternalSyntheticBUOutline0.m("Pixel value must be a positive integer.");
                return null;
            }

            public final Dimension ratio(float f) {
                return new Ratio(f);
            }

            private Companion() {
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public static Bounds offset(Bounds bounds, int i, int i2) {
            return new Bounds(bounds.getLeft() + i, bounds.getTop() + i2, bounds.getRight() + i, bounds.getBottom() + i2);
        }

        public final Bounds translateEmbeddingBounds$window(EmbeddingBounds embeddingBounds, Bounds bounds, WindowLayoutInfo windowLayoutInfo) {
            Dimension width = embeddingBounds.getWidth();
            Dimension dimension = Dimension.DIMENSION_EXPANDED;
            if (Intrinsics.areEqual(width, dimension) && Intrinsics.areEqual(embeddingBounds.getHeight(), dimension)) {
                return Bounds.Companion.getEMPTY_BOUNDS();
            }
            EmbeddingBounds embeddingBounds2 = new EmbeddingBounds(embeddingBounds.getAlignment(), embeddingBounds.shouldUseFallbackDimensionForWidth$window(windowLayoutInfo) ? Dimension.Companion.ratio(0.5f) : embeddingBounds.getWidth(), embeddingBounds.shouldUseFallbackDimensionForHeight$window(windowLayoutInfo) ? Dimension.Companion.ratio(0.5f) : embeddingBounds.getHeight());
            int widthInPixel$window = embeddingBounds2.getWidthInPixel$window(bounds, windowLayoutInfo);
            int heightInPixel$window = embeddingBounds2.getHeightInPixel$window(bounds, windowLayoutInfo);
            int width2 = bounds.getWidth();
            int height = bounds.getHeight();
            if (widthInPixel$window == width2 && heightInPixel$window == height) {
                return Bounds.Companion.getEMPTY_BOUNDS();
            }
            Bounds bounds2 = new Bounds(0, 0, widthInPixel$window, heightInPixel$window);
            Alignment alignment = embeddingBounds.getAlignment();
            if (Intrinsics.areEqual(alignment, Alignment.ALIGN_TOP)) {
                EmbeddingBounds.Companion.getClass();
                return offset(bounds2, (width2 - widthInPixel$window) / 2, 0);
            }
            if (Intrinsics.areEqual(alignment, Alignment.ALIGN_LEFT)) {
                EmbeddingBounds.Companion.getClass();
                return offset(bounds2, 0, (height - heightInPixel$window) / 2);
            }
            if (Intrinsics.areEqual(alignment, Alignment.ALIGN_BOTTOM)) {
                EmbeddingBounds.Companion.getClass();
                return offset(bounds2, (width2 - widthInPixel$window) / 2, height - heightInPixel$window);
            }
            if (Intrinsics.areEqual(alignment, Alignment.ALIGN_RIGHT)) {
                EmbeddingBounds.Companion.getClass();
                return offset(bounds2, width2 - widthInPixel$window, (height - heightInPixel$window) / 2);
            }
            Regex$$ExternalSyntheticBUOutline0.m(embeddingBounds.getAlignment(), "Unknown alignment: ");
            return null;
        }

        private Companion() {
        }

        public final Bounds translateEmbeddingBounds$window(EmbeddingBounds embeddingBounds, ParentContainerInfo parentContainerInfo) {
            return translateEmbeddingBounds$window(embeddingBounds, parentContainerInfo.getWindowBounds(), parentContainerInfo.getWindowLayoutInfo());
        }
    }
}
