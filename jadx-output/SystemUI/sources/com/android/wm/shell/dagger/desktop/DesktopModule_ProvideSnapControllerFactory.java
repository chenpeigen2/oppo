package com.android.wm.shell.dagger.desktop;

import com.android.wm.shell.desktopmode.SnapController;
import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DesktopModule_ProvideSnapControllerFactory implements Factory {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    final class InstanceHolder {
        static final DesktopModule_ProvideSnapControllerFactory INSTANCE = new DesktopModule_ProvideSnapControllerFactory();

        private InstanceHolder() {
        }
    }

    public static DesktopModule_ProvideSnapControllerFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SnapController provideSnapController() {
        SnapController snapControllerProvideSnapController = DesktopModule.provideSnapController();
        snapControllerProvideSnapController.getClass();
        return snapControllerProvideSnapController;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public SnapController get() {
        return provideSnapController();
    }
}
