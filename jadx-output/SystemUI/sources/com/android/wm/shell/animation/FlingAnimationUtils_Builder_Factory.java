package com.android.wm.shell.animation;

import android.util.DisplayMetrics;
import com.android.wm.shell.animation.FlingAnimationUtils;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class FlingAnimationUtils_Builder_Factory implements Factory {
    private final Provider displayMetricsProvider;

    private FlingAnimationUtils_Builder_Factory(Provider provider) {
        this.displayMetricsProvider = provider;
    }

    public static FlingAnimationUtils_Builder_Factory create(Provider provider) {
        return new FlingAnimationUtils_Builder_Factory(provider);
    }

    public static FlingAnimationUtils.Builder newInstance(DisplayMetrics displayMetrics) {
        return new FlingAnimationUtils.Builder(displayMetrics);
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public FlingAnimationUtils.Builder get() {
        return newInstance((DisplayMetrics) this.displayMetricsProvider.get());
    }
}
