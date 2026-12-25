package com.oplus.systemui.qs.base.springtransition;

import android.content.res.ColorStateList;
import android.widget.ImageView;
import java.lang.ref.WeakReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ImageViewTintTarget implements IIntTarget {
    private final WeakReference<ImageView> imageViewWeakRef;

    public ImageViewTintTarget(ImageView imageView) {
        this.imageViewWeakRef = new WeakReference<>(imageView);
    }

    @Override // com.oplus.systemui.qs.base.springtransition.IIntTarget
    public int get() {
        ColorStateList imageTintList;
        ImageView imageView = this.imageViewWeakRef.get();
        if (imageView == null || (imageTintList = imageView.getImageTintList()) == null) {
            return 0;
        }
        return imageTintList.getColorForState(imageView.getDrawableState(), imageTintList.getDefaultColor());
    }

    @Override // com.oplus.systemui.qs.base.springtransition.IIntTarget
    public void set(int i) {
        ImageView imageView = this.imageViewWeakRef.get();
        if (imageView != null) {
            imageView.setImageTintList(ColorStateList.valueOf(i));
        }
    }
}
