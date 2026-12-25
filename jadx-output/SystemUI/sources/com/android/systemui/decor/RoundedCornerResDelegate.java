package com.android.systemui.decor;

import android.graphics.drawable.Drawable;
import android.util.Size;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface RoundedCornerResDelegate {
    Drawable getBottomLeftRoundedDrawable();

    Drawable getBottomRightRoundedDrawable();

    Drawable getBottomRoundedDrawable();

    Size getBottomRoundedSize();

    Drawable getCutoutDrawable();

    boolean getHasBottom();

    boolean getHasTop();

    float getPhysicalPixelDisplaySizeRatio();

    Drawable getTopLeftRoundedDrawable();

    Drawable getTopRightRoundedDrawable();

    Drawable getTopRoundedDrawable();

    Size getTopRoundedSize();

    String getUniqueId();

    void setPhysicalPixelDisplaySizeRatio(float f);

    void updateDisplayUniqueId(String str, Integer num);
}
