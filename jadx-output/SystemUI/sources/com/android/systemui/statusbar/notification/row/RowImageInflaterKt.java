package com.android.systemui.statusbar.notification.row;

import com.android.systemui.statusbar.notification.row.shared.IconData;
import com.android.systemui.statusbar.notification.row.shared.ImageModelProvider;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class RowImageInflaterKt {
    public static final LazyImage access$firstOrNull(Collection collection, IconData iconData, ImageModelProvider.ImageSizeClass imageSizeClass, ImageModelProvider.ImageTransform imageTransform) {
        Object next;
        Iterator it = collection.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            LazyImage lazyImage = (LazyImage) next;
            if (lazyImage.getSizeClass() == imageSizeClass && Intrinsics.areEqual(lazyImage.getIcon(), iconData) && Intrinsics.areEqual(lazyImage.getTransform(), imageTransform)) {
                break;
            }
        }
        return (LazyImage) next;
    }
}
