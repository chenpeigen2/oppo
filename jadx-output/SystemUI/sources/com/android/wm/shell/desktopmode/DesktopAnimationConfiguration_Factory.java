package com.android.wm.shell.desktopmode;

import android.content.Context;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DesktopAnimationConfiguration_Factory implements Factory {
    private final Provider contextProvider;

    private DesktopAnimationConfiguration_Factory(Provider provider) {
        this.contextProvider = provider;
    }

    public static DesktopAnimationConfiguration_Factory create(Provider provider) {
        return new DesktopAnimationConfiguration_Factory(provider);
    }

    public static DesktopAnimationConfiguration newInstance(Context context) {
        return new DesktopAnimationConfiguration(context);
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public DesktopAnimationConfiguration get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
