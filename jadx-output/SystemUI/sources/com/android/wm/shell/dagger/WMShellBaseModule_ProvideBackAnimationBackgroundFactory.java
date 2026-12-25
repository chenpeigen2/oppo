package com.android.wm.shell.dagger;

import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.back.BackAnimationBackground;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvideBackAnimationBackgroundFactory implements Factory {
    private final Provider rootTaskDisplayAreaOrganizerProvider;

    private WMShellBaseModule_ProvideBackAnimationBackgroundFactory(Provider provider) {
        this.rootTaskDisplayAreaOrganizerProvider = provider;
    }

    public static WMShellBaseModule_ProvideBackAnimationBackgroundFactory create(Provider provider) {
        return new WMShellBaseModule_ProvideBackAnimationBackgroundFactory(provider);
    }

    public static BackAnimationBackground provideBackAnimationBackground(RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer) {
        BackAnimationBackground backAnimationBackgroundProvideBackAnimationBackground = WMShellBaseModule.provideBackAnimationBackground(rootTaskDisplayAreaOrganizer);
        backAnimationBackgroundProvideBackAnimationBackground.getClass();
        return backAnimationBackgroundProvideBackAnimationBackground;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public BackAnimationBackground get() {
        return provideBackAnimationBackground((RootTaskDisplayAreaOrganizer) this.rootTaskDisplayAreaOrganizerProvider.get());
    }
}
