package com.android.systemui.statusbar.notification.row.shared;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.android.internal.util.ContrastColorUtil;
import com.android.systemui.statusbar.notification.row.shared.ImageModelProvider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SkeletonImageTransform extends ImageModelProvider.ImageTransform {
    public final ContrastColorUtil contrastColorUtil;
    public final boolean requiresSoftwareBitmapInput;

    public SkeletonImageTransform(Context context) {
        super("Skeleton");
        this.requiresSoftwareBitmapInput = true;
        this.contrastColorUtil = ContrastColorUtil.getInstance(context);
    }

    @Override // com.android.systemui.statusbar.notification.row.shared.ImageModelProvider.ImageTransform
    public boolean getRequiresSoftwareBitmapInput() {
        return this.requiresSoftwareBitmapInput;
    }

    @Override // com.android.systemui.statusbar.notification.row.shared.ImageModelProvider.ImageTransform
    public Drawable transformDrawable(Drawable drawable) {
        Drawable drawableMutate;
        if (!this.contrastColorUtil.isGrayscaleIcon(drawable)) {
            drawable = null;
        }
        if (drawable == null || (drawableMutate = drawable.mutate()) == null) {
            return null;
        }
        drawableMutate.setTint(-1);
        return drawableMutate;
    }
}
