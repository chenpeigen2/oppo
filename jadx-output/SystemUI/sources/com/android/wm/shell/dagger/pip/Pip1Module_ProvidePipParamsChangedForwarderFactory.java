package com.android.wm.shell.dagger.pip;

import com.android.wm.shell.pip.PipParamsChangedForwarder;
import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class Pip1Module_ProvidePipParamsChangedForwarderFactory implements Factory {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    final class InstanceHolder {
        static final Pip1Module_ProvidePipParamsChangedForwarderFactory INSTANCE = new Pip1Module_ProvidePipParamsChangedForwarderFactory();

        private InstanceHolder() {
        }
    }

    public static Pip1Module_ProvidePipParamsChangedForwarderFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static PipParamsChangedForwarder providePipParamsChangedForwarder() {
        PipParamsChangedForwarder pipParamsChangedForwarderProvidePipParamsChangedForwarder = Pip1Module.providePipParamsChangedForwarder();
        pipParamsChangedForwarderProvidePipParamsChangedForwarder.getClass();
        return pipParamsChangedForwarderProvidePipParamsChangedForwarder;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public PipParamsChangedForwarder get() {
        return providePipParamsChangedForwarder();
    }
}
