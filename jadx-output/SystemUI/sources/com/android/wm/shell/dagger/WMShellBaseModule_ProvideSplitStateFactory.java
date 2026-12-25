package com.android.wm.shell.dagger;

import com.android.wm.shell.common.split.SplitState;
import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvideSplitStateFactory implements Factory {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    final class InstanceHolder {
        static final WMShellBaseModule_ProvideSplitStateFactory INSTANCE = new WMShellBaseModule_ProvideSplitStateFactory();

        private InstanceHolder() {
        }
    }

    public static WMShellBaseModule_ProvideSplitStateFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SplitState provideSplitState() {
        SplitState splitStateProvideSplitState = WMShellBaseModule.provideSplitState();
        splitStateProvideSplitState.getClass();
        return splitStateProvideSplitState;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public SplitState get() {
        return provideSplitState();
    }
}
