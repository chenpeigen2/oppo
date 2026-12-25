package com.android.wm.shell.dagger.pip;

import com.android.wm.shell.pip.PipTransitionState;
import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class Pip1Module_ProvidePipTransitionStateFactory implements Factory {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    final class InstanceHolder {
        static final Pip1Module_ProvidePipTransitionStateFactory INSTANCE = new Pip1Module_ProvidePipTransitionStateFactory();

        private InstanceHolder() {
        }
    }

    public static Pip1Module_ProvidePipTransitionStateFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static PipTransitionState providePipTransitionState() {
        PipTransitionState pipTransitionStateProvidePipTransitionState = Pip1Module.providePipTransitionState();
        pipTransitionStateProvidePipTransitionState.getClass();
        return pipTransitionStateProvidePipTransitionState;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public PipTransitionState get() {
        return providePipTransitionState();
    }
}
