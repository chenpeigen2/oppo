package com.android.wm.shell.dagger;

import com.android.wm.shell.common.MultiDisplayDragMoveIndicatorSurface;
import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvidesMultiDisplayDragMoveIndicatorSurfaceFactoryFactory implements Factory {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    final class InstanceHolder {
        static final WMShellModule_ProvidesMultiDisplayDragMoveIndicatorSurfaceFactoryFactory INSTANCE = new WMShellModule_ProvidesMultiDisplayDragMoveIndicatorSurfaceFactoryFactory();

        private InstanceHolder() {
        }
    }

    public static WMShellModule_ProvidesMultiDisplayDragMoveIndicatorSurfaceFactoryFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static MultiDisplayDragMoveIndicatorSurface.Factory providesMultiDisplayDragMoveIndicatorSurfaceFactory() {
        MultiDisplayDragMoveIndicatorSurface.Factory factoryProvidesMultiDisplayDragMoveIndicatorSurfaceFactory = WMShellModule.providesMultiDisplayDragMoveIndicatorSurfaceFactory();
        factoryProvidesMultiDisplayDragMoveIndicatorSurfaceFactory.getClass();
        return factoryProvidesMultiDisplayDragMoveIndicatorSurfaceFactory;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public MultiDisplayDragMoveIndicatorSurface.Factory get() {
        return providesMultiDisplayDragMoveIndicatorSurfaceFactory();
    }
}
