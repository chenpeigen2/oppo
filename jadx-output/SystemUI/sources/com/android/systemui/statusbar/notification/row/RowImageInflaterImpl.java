package com.android.systemui.statusbar.notification.row;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.os.Trace;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import com.android.app.tracing.TraceUtilsKt;
import com.android.systemui.statusbar.notification.row.ImageResult;
import com.android.systemui.statusbar.notification.row.shared.IconData;
import com.android.systemui.statusbar.notification.row.shared.ImageModel;
import com.android.systemui.statusbar.notification.row.shared.ImageModelProvider;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class RowImageInflaterImpl implements RowImageInflater {
    private final ImageModelIndex previousIndex;
    public final boolean reinflating;
    public boolean wasUsed;
    private final List<LazyImage> providedImages = new ArrayList();
    private final Stats stats = new Stats(0, 0, 0, 0, 0, 0, 0);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Stats {
        public int numDrawablesLoaded;
        public int numDrawablesNull;
        public int numModelsCreated;
        public int numModelsDuped;
        public int numModelsRequested;
        public int numTransformsNull;
        public int numTransformsProduced;

        public Stats(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
            this.numModelsRequested = i;
            this.numModelsDuped = i2;
            this.numModelsCreated = i3;
            this.numDrawablesLoaded = i4;
            this.numDrawablesNull = i5;
            this.numTransformsProduced = i6;
            this.numTransformsNull = i7;
        }

        public final Stats copy(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
            return new Stats(i, i2, i3, i4, i5, i6, i7);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Stats)) {
                return false;
            }
            Stats stats = (Stats) obj;
            return this.numModelsRequested == stats.numModelsRequested && this.numModelsDuped == stats.numModelsDuped && this.numModelsCreated == stats.numModelsCreated && this.numDrawablesLoaded == stats.numDrawablesLoaded && this.numDrawablesNull == stats.numDrawablesNull && this.numTransformsProduced == stats.numTransformsProduced && this.numTransformsNull == stats.numTransformsNull;
        }

        public final int getNumDrawablesLoaded() {
            return this.numDrawablesLoaded;
        }

        public final int getNumDrawablesNull() {
            return this.numDrawablesNull;
        }

        public final int getNumModelsCreated() {
            return this.numModelsCreated;
        }

        public final int getNumModelsDuped() {
            return this.numModelsDuped;
        }

        public final int getNumModelsRequested() {
            return this.numModelsRequested;
        }

        public final int getNumTransformsNull() {
            return this.numTransformsNull;
        }

        public final int getNumTransformsProduced() {
            return this.numTransformsProduced;
        }

        public final int hashCode() {
            return Integer.hashCode(this.numTransformsNull) + MonoSpline$$ExternalSyntheticOutline0.m(this.numTransformsProduced, MonoSpline$$ExternalSyntheticOutline0.m(this.numDrawablesNull, MonoSpline$$ExternalSyntheticOutline0.m(this.numDrawablesLoaded, MonoSpline$$ExternalSyntheticOutline0.m(this.numModelsCreated, MonoSpline$$ExternalSyntheticOutline0.m(this.numModelsDuped, Integer.hashCode(this.numModelsRequested) * 31, 31), 31), 31), 31), 31);
        }

        public final void setNumDrawablesLoaded(int i) {
            this.numDrawablesLoaded = i;
        }

        public final void setNumDrawablesNull(int i) {
            this.numDrawablesNull = i;
        }

        public final void setNumModelsCreated(int i) {
            this.numModelsCreated = i;
        }

        public final void setNumModelsDuped(int i) {
            this.numModelsDuped = i;
        }

        public final void setNumModelsRequested(int i) {
            this.numModelsRequested = i;
        }

        public final void setNumTransformsNull(int i) {
            this.numTransformsNull = i;
        }

        public final void setNumTransformsProduced(int i) {
            this.numTransformsProduced = i;
        }

        public String toString() {
            int i = this.numModelsRequested;
            int i2 = this.numModelsDuped;
            int i3 = this.numModelsCreated;
            int i4 = this.numDrawablesLoaded;
            int i5 = this.numDrawablesNull;
            int i6 = this.numTransformsProduced;
            int i7 = this.numTransformsNull;
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("Stats(numModelsRequested=", i, i2, ", numModelsDuped=", ", numModelsCreated=");
            RectList$$ExternalSyntheticOutline0.m(i3, i4, ", numDrawablesLoaded=", ", numDrawablesNull=", sbM);
            RectList$$ExternalSyntheticOutline0.m(i5, i6, ", numTransformsProduced=", ", numTransformsNull=", sbM);
            return SurfaceContainer$$ExternalSyntheticOutline0.m(i7, ")", sbM);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.row.RowImageInflaterImpl$useForContentModel$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements ImageModelProvider {
        public /* synthetic */ RowImageInflaterImpl this$0;

        @Override // com.android.systemui.statusbar.notification.row.shared.ImageModelProvider
        public final ImageModel getImageModel(Icon icon, ImageModelProvider.ImageSizeClass imageSizeClass, ImageModelProvider.ImageTransform imageTransform) {
            ImageResult imageResultFindImage;
            RowImageInflaterImpl rowImageInflaterImpl = this.this$0;
            Stats stats = rowImageInflaterImpl.stats;
            stats.setNumModelsRequested(stats.getNumModelsRequested() + 1);
            IconData iconDataFromIcon = IconData.Companion.fromIcon(icon);
            if (iconDataFromIcon == null) {
                return null;
            }
            LazyImage lazyImageAccess$firstOrNull = RowImageInflaterKt.access$firstOrNull(rowImageInflaterImpl.providedImages, iconDataFromIcon, imageSizeClass, imageTransform);
            if (lazyImageAccess$firstOrNull != null) {
                Stats stats2 = rowImageInflaterImpl.stats;
                stats2.setNumModelsDuped(stats2.getNumModelsDuped() + 1);
                return lazyImageAccess$firstOrNull;
            }
            Stats stats3 = rowImageInflaterImpl.stats;
            stats3.setNumModelsCreated(stats3.getNumModelsCreated() + 1);
            LazyImage lazyImage = new LazyImage(iconDataFromIcon, imageSizeClass, imageTransform, null);
            rowImageInflaterImpl.providedImages.add(lazyImage);
            ImageModelIndex imageModelIndex = rowImageInflaterImpl.previousIndex;
            if (imageModelIndex != null) {
                ImageModelIndex imageModelIndex2 = rowImageInflaterImpl.getReinflating() ? null : imageModelIndex;
                if (imageModelIndex2 != null && (imageResultFindImage = imageModelIndex2.findImage(iconDataFromIcon, imageSizeClass, imageTransform)) != null) {
                    lazyImage.setResult(imageResultFindImage);
                }
            }
            return lazyImage;
        }
    }

    public RowImageInflaterImpl(ImageModelIndex imageModelIndex, boolean z) {
        this.previousIndex = imageModelIndex;
        this.reinflating = z;
    }

    @Override // com.android.systemui.statusbar.notification.row.RowImageInflater
    public ImageModelIndex getNewImageIndex() {
        return this.wasUsed ? new ImageModelIndex(this.providedImages) : this.previousIndex;
    }

    public final boolean getReinflating() {
        return this.reinflating;
    }

    public final ImageResult load(LazyImage lazyImage, Context context) {
        String str = Trace.isTagEnabled(4096L) ? "LazyImage.load" : null;
        boolean z = str != null;
        if (z) {
            TraceUtilsKt.beginSlice(4096L, str);
        }
        try {
            Drawable drawableLoadDrawable = lazyImage.getIcon().toIcon().loadDrawable(context);
            Stats stats = this.stats;
            stats.setNumDrawablesLoaded(stats.getNumDrawablesLoaded() + 1);
            if (drawableLoadDrawable == null) {
                ImageResult.Empty empty = new ImageResult.Empty("Icon.loadDrawable() returned null for " + lazyImage.getIcon());
                Stats stats2 = this.stats;
                stats2.setNumDrawablesNull(stats2.getNumDrawablesNull() + 1);
                return empty;
            }
            Drawable drawableTransformDrawable = lazyImage.getTransform().transformDrawable(drawableLoadDrawable);
            if (drawableTransformDrawable != null) {
                ImageResult.Image image = new ImageResult.Image(drawableTransformDrawable);
                Stats stats3 = this.stats;
                stats3.setNumTransformsProduced(stats3.getNumTransformsProduced() + 1);
                if (z) {
                    Trace.traceEnd(4096L);
                }
                return image;
            }
            ImageResult.Empty empty2 = new ImageResult.Empty("Transform " + lazyImage.getTransform().getKey() + " returned null");
            Stats stats4 = this.stats;
            stats4.setNumTransformsNull(stats4.getNumTransformsNull() + 1);
            if (z) {
                Trace.traceEnd(4096L);
            }
            return empty2;
        } finally {
            if (z) {
                Trace.traceEnd(4096L);
            }
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.RowImageInflater
    public void loadImagesSynchronously(Context context) {
        String str = Trace.isTagEnabled(4096L) ? "RowImageInflater.loadImageDrawablesSync" : null;
        boolean z = str != null;
        if (z) {
            TraceUtilsKt.beginSlice(4096L, str);
        }
        try {
            for (LazyImage lazyImage : this.providedImages) {
                if (lazyImage.getResult() == null) {
                    lazyImage.setResult(load(lazyImage, context));
                }
            }
        } finally {
            if (z) {
                Trace.traceEnd(4096L);
            }
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.RowImageInflater
    public String toDebugString() {
        StringBuilder sb = new StringBuilder("RowImageInflater(reinflating=");
        sb.append(this.reinflating);
        sb.append(", wasUsed=");
        sb.append(this.wasUsed);
        sb.append(", results=");
        ImageModelIndex newImageIndex = getNewImageIndex();
        sb.append(newImageIndex != null ? newImageIndex.toDebugString() : null);
        sb.append(", stats=");
        sb.append(this.stats);
        sb.append(")");
        return sb.toString();
    }

    @Override // com.android.systemui.statusbar.notification.row.RowImageInflater
    public ImageModelProvider useForContentModel() {
        this.wasUsed = true;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }
}
