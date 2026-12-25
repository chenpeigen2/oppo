package com.android.systemui.statusbar.notification.row;

import com.android.personalcontext.ace.visualizer.templates.message.MessageTemplateData$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.row.shared.IconData;
import com.android.systemui.statusbar.notification.row.shared.ImageModelProvider;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ImageModelIndex {
    private final List<LazyImage> images;

    public ImageModelIndex(Collection<LazyImage> collection) {
        this.images = CollectionsKt___CollectionsKt.toMutableList((Collection) collection);
    }

    public static /* synthetic */ void getContentsForTesting$annotations() {
    }

    public final ImageResult findImage(IconData iconData, ImageModelProvider.ImageSizeClass imageSizeClass, ImageModelProvider.ImageTransform imageTransform) {
        LazyImage lazyImageAccess$firstOrNull = RowImageInflaterKt.access$firstOrNull(this.images, iconData, imageSizeClass, imageTransform);
        if (lazyImageAccess$firstOrNull != null) {
            return lazyImageAccess$firstOrNull.getResult();
        }
        return null;
    }

    public final List<LazyImage> getContentsForTesting() {
        return this.images;
    }

    public final String toDebugString() {
        return MessageTemplateData$$ExternalSyntheticOutline0.m("ImageModelIndex(images=", this.images, ")");
    }
}
