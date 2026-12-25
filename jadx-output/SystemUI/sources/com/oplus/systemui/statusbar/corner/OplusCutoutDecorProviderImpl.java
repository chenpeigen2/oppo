package com.oplus.systemui.statusbar.corner;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.Size;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.android.systemui.R;
import com.android.systemui.decor.BoundDecorProvider;
import com.android.systemui.decor.RoundedCornerResDelegate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusCutoutDecorProviderImpl extends BoundDecorProvider {
    public static final Companion Companion = new Companion();
    private static final float[] ROTATION = {0.0f, 270.0f, 180.0f, 90.0f};
    public final int alignedBound;
    private final RoundedCornerResDelegate roundedCornerResDelegate;
    public final int viewId = R.id.display_cutout;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusCutoutDecorProviderImpl(int i, RoundedCornerResDelegate roundedCornerResDelegate) {
        this.alignedBound = i;
        this.roundedCornerResDelegate = roundedCornerResDelegate;
    }

    @Override // com.android.systemui.decor.BoundDecorProvider
    public int getAlignedBound() {
        return this.alignedBound;
    }

    @Override // com.android.systemui.decor.DecorProvider
    public int getViewId() {
        return this.viewId;
    }

    @Override // com.android.systemui.decor.DecorProvider
    public View inflateView(Context context, ViewGroup viewGroup, int i, int i2) {
        ImageView imageView = new ImageView(context);
        imageView.setId(getViewId());
        imageView.setImageDrawable(this.roundedCornerResDelegate.getCutoutDrawable());
        imageView.setRotation(ROTATION[i]);
        imageView.setImageTintList(ColorStateList.valueOf(i2));
        Size topRoundedSize = this.roundedCornerResDelegate.getTopRoundedSize();
        viewGroup.addView(imageView, new FrameLayout.LayoutParams(topRoundedSize.getWidth(), topRoundedSize.getHeight(), OplusCutoutDecorProviderImplKt.access$toLayoutGravity(getAlignedBound(), i)));
        return imageView;
    }

    @Override // com.android.systemui.decor.DecorProvider
    public void onReloadResAndMeasure(View view, int i, int i2, int i3, String str) {
        this.roundedCornerResDelegate.updateDisplayUniqueId(str, Integer.valueOf(i));
        ImageView imageView = (ImageView) view;
        imageView.setImageDrawable(this.roundedCornerResDelegate.getCutoutDrawable());
        imageView.setRotation(ROTATION[i2]);
        imageView.setImageTintList(ColorStateList.valueOf(i3));
        Size topRoundedSize = this.roundedCornerResDelegate.getTopRoundedSize();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
        layoutParams.width = topRoundedSize.getWidth();
        layoutParams.height = topRoundedSize.getHeight();
        layoutParams.gravity = OplusCutoutDecorProviderImplKt.access$toLayoutGravity(getAlignedBound(), i2);
        view.setLayoutParams(layoutParams);
    }
}
