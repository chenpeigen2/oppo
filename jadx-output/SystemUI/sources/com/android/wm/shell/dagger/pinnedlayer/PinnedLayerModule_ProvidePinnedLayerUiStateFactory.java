package com.android.wm.shell.dagger.pinnedlayer;

import com.android.wm.shell.pinnedlayer.phone.PinnedLayerUiState;
import dagger.internal.Factory;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class PinnedLayerModule_ProvidePinnedLayerUiStateFactory implements Factory {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    final class InstanceHolder {
        static final PinnedLayerModule_ProvidePinnedLayerUiStateFactory INSTANCE = new PinnedLayerModule_ProvidePinnedLayerUiStateFactory();

        private InstanceHolder() {
        }
    }

    public static PinnedLayerModule_ProvidePinnedLayerUiStateFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static Optional<PinnedLayerUiState> providePinnedLayerUiState() {
        Optional<PinnedLayerUiState> optionalProvidePinnedLayerUiState = PinnedLayerModule.INSTANCE.providePinnedLayerUiState();
        optionalProvidePinnedLayerUiState.getClass();
        return optionalProvidePinnedLayerUiState;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Optional<PinnedLayerUiState> get() {
        return providePinnedLayerUiState();
    }
}
