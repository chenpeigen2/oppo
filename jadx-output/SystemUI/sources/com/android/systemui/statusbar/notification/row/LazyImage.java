package com.android.systemui.statusbar.notification.row;

import android.graphics.drawable.Drawable;
import com.android.systemui.statusbar.notification.row.ImageResult;
import com.android.systemui.statusbar.notification.row.shared.IconData;
import com.android.systemui.statusbar.notification.row.shared.ImageModel;
import com.android.systemui.statusbar.notification.row.shared.ImageModelProvider;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class LazyImage implements ImageModel {
    private final IconData icon;
    private ImageResult result;
    private final ImageModelProvider.ImageSizeClass sizeClass;
    private final ImageModelProvider.ImageTransform transform;

    public LazyImage(IconData iconData, ImageModelProvider.ImageSizeClass imageSizeClass, ImageModelProvider.ImageTransform imageTransform, ImageResult imageResult) {
        this.icon = iconData;
        this.sizeClass = imageSizeClass;
        this.transform = imageTransform;
        this.result = imageResult;
    }

    public final IconData component1() {
        return this.icon;
    }

    public final ImageModelProvider.ImageSizeClass component2() {
        return this.sizeClass;
    }

    public final ImageModelProvider.ImageTransform component3() {
        return this.transform;
    }

    public final ImageResult component4() {
        return this.result;
    }

    public final LazyImage copy(IconData iconData, ImageModelProvider.ImageSizeClass imageSizeClass, ImageModelProvider.ImageTransform imageTransform, ImageResult imageResult) {
        return new LazyImage(iconData, imageSizeClass, imageTransform, imageResult);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LazyImage)) {
            return false;
        }
        LazyImage lazyImage = (LazyImage) obj;
        return Intrinsics.areEqual(this.icon, lazyImage.icon) && this.sizeClass == lazyImage.sizeClass && Intrinsics.areEqual(this.transform, lazyImage.transform) && Intrinsics.areEqual(this.result, lazyImage.result);
    }

    @Override // com.android.systemui.statusbar.notification.row.shared.ImageModel
    public Drawable getDrawable() {
        ImageResult imageResult = this.result;
        ImageResult.Image image = imageResult instanceof ImageResult.Image ? (ImageResult.Image) imageResult : null;
        if (image != null) {
            return image.getDrawable();
        }
        return null;
    }

    public final IconData getIcon() {
        return this.icon;
    }

    public final ImageResult getResult() {
        return this.result;
    }

    public final ImageModelProvider.ImageSizeClass getSizeClass() {
        return this.sizeClass;
    }

    public final ImageModelProvider.ImageTransform getTransform() {
        return this.transform;
    }

    public final int hashCode() {
        int iHashCode = (this.transform.hashCode() + ((this.sizeClass.hashCode() + (this.icon.hashCode() * 31)) * 31)) * 31;
        ImageResult imageResult = this.result;
        return iHashCode + (imageResult == null ? 0 : imageResult.hashCode());
    }

    public final void setResult(ImageResult imageResult) {
        this.result = imageResult;
    }

    public String toString() {
        return "LazyImage(icon=" + this.icon + ", sizeClass=" + this.sizeClass + ", transform=" + this.transform + ", result=" + this.result + ")";
    }
}
