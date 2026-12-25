package com.android.settingslib.widget;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.widget.ImageView;
import androidx.core.graphics.drawable.RoundedBitmapDrawable21;
import androidx.core.graphics.drawable.RoundedBitmapDrawableFactory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class ListDialogIconUtilsKt {
    public static final void setCircularIcon(ImageView imageView, Drawable drawable) {
        if (drawable == null) {
            imageView.setVisibility(8);
            return;
        }
        imageView.setVisibility(0);
        if (drawable instanceof BitmapDrawable) {
            RoundedBitmapDrawable21 roundedBitmapDrawable21Create = RoundedBitmapDrawableFactory.create(imageView.getContext().getResources(), ((BitmapDrawable) drawable).getBitmap());
            roundedBitmapDrawable21Create.setCircular(true);
            imageView.setImageDrawable(roundedBitmapDrawable21Create);
            imageView.setBackground(null);
            imageView.setClipToOutline(false);
            return;
        }
        imageView.setImageDrawable(drawable);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(0);
        imageView.setBackground(gradientDrawable);
        imageView.setClipToOutline(true);
    }
}
