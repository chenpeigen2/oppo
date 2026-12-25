package com.oplus.systemui.qs.base.springtransition;

import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.ImageView;
import java.lang.ref.WeakReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ImageViewColorFilterTarget implements IIntTarget {
    private final WeakReference<ImageView> imageViewWeakRef;
    private final PorterDuff.Mode porterDuffMode;

    public ImageViewColorFilterTarget(ImageView imageView, PorterDuff.Mode mode) {
        this.porterDuffMode = mode;
        this.imageViewWeakRef = new WeakReference<>(imageView);
    }

    @Override // com.oplus.systemui.qs.base.springtransition.IIntTarget
    public int get() {
        ImageView imageView = this.imageViewWeakRef.get();
        ColorFilter colorFilter = imageView != null ? imageView.getColorFilter() : null;
        PorterDuffColorFilter porterDuffColorFilter = colorFilter instanceof PorterDuffColorFilter ? (PorterDuffColorFilter) colorFilter : null;
        if (porterDuffColorFilter != null) {
            return porterDuffColorFilter.getColor();
        }
        return 0;
    }

    @Override // com.oplus.systemui.qs.base.springtransition.IIntTarget
    public void set(int i) {
        ImageView imageView = this.imageViewWeakRef.get();
        if (imageView != null) {
            imageView.setColorFilter(i, this.porterDuffMode);
        }
    }
}
