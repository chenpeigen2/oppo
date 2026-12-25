package com.android.internal.graphics.drawable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class BackgroundBlurDrawableAddon {
    public static final BackgroundBlurDrawableAddon INSTANCE = new BackgroundBlurDrawableAddon();

    public static final IBackgroundBlurDrawableWrapper oplusWrapper(BackgroundBlurDrawable backgroundBlurDrawable) {
        return backgroundBlurDrawable.getWrapper();
    }
}
