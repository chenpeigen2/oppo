package com.android.wm.shell.dagger;

import com.android.wm.shell.desktopmode.WindowDecorCaptionRepository;
import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideAppHandleRepositoryFactory implements Factory {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    final class InstanceHolder {
        static final WMShellModule_ProvideAppHandleRepositoryFactory INSTANCE = new WMShellModule_ProvideAppHandleRepositoryFactory();

        private InstanceHolder() {
        }
    }

    public static WMShellModule_ProvideAppHandleRepositoryFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static WindowDecorCaptionRepository provideAppHandleRepository() {
        WindowDecorCaptionRepository windowDecorCaptionRepositoryProvideAppHandleRepository = WMShellModule.provideAppHandleRepository();
        windowDecorCaptionRepositoryProvideAppHandleRepository.getClass();
        return windowDecorCaptionRepositoryProvideAppHandleRepository;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public WindowDecorCaptionRepository get() {
        return provideAppHandleRepository();
    }
}
