package com.android.systemui.plugins.statusbar;

import android.graphics.drawable.Drawable;
import androidx.annotation.Keep;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@Keep
/* loaded from: classes6.dex */
public final class BackgroundBlurDrawable {
    public static final int $stable = 8;
    private final Drawable backgroundBlurDrawable;

    public BackgroundBlurDrawable(Drawable drawable) {
        this.backgroundBlurDrawable = drawable;
    }

    public final void setBlurRadius(int i) {
        com.android.internal.graphics.drawable.BackgroundBlurDrawable backgroundBlurDrawable = this.backgroundBlurDrawable;
        if (backgroundBlurDrawable instanceof com.android.internal.graphics.drawable.BackgroundBlurDrawable) {
            backgroundBlurDrawable.setBlurRadius(i);
        }
    }

    public final void setColor(int i) {
        com.android.internal.graphics.drawable.BackgroundBlurDrawable backgroundBlurDrawable = this.backgroundBlurDrawable;
        if (backgroundBlurDrawable instanceof com.android.internal.graphics.drawable.BackgroundBlurDrawable) {
            backgroundBlurDrawable.setColor(i);
        }
    }

    public final void setCornerRadius(float f) {
        com.android.internal.graphics.drawable.BackgroundBlurDrawable backgroundBlurDrawable = this.backgroundBlurDrawable;
        if (backgroundBlurDrawable instanceof com.android.internal.graphics.drawable.BackgroundBlurDrawable) {
            backgroundBlurDrawable.setCornerRadius(f);
        }
    }
}
