package com.android.wm.shell.shared.bubbles;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.widget.FrameLayout;
import android.widget.ImageView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class DismissCircleView extends FrameLayout {
    int mBackgroundResId;
    int mIconSizeResId;
    private final ImageView mIconView;

    public DismissCircleView(Context context) {
        super(context);
        ImageView imageView = new ImageView(getContext());
        this.mIconView = imageView;
        addView(imageView);
    }

    private void setViewSizes() throws Resources.NotFoundException {
        int dimensionPixelSize = getResources().getDimensionPixelSize(this.mIconSizeResId);
        this.mIconView.setLayoutParams(new FrameLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize, 17));
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) throws Resources.NotFoundException {
        super.onConfigurationChanged(configuration);
        setBackground(getContext().getDrawable(this.mBackgroundResId));
        setViewSizes();
    }

    public void setup(int i, int i2, int i3) throws Resources.NotFoundException {
        this.mBackgroundResId = i;
        this.mIconSizeResId = i3;
        setBackground(getContext().getDrawable(i));
        this.mIconView.setImageDrawable(getContext().getDrawable(i2));
        setViewSizes();
    }
}
