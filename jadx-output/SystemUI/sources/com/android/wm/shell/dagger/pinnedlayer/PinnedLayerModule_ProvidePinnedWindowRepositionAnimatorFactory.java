package com.android.wm.shell.dagger.pinnedlayer;

import com.android.wm.shell.pinnedlayer.phone.PinnedWindowRepositionAnimator;
import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class PinnedLayerModule_ProvidePinnedWindowRepositionAnimatorFactory implements Factory {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    final class InstanceHolder {
        static final PinnedLayerModule_ProvidePinnedWindowRepositionAnimatorFactory INSTANCE = new PinnedLayerModule_ProvidePinnedWindowRepositionAnimatorFactory();

        private InstanceHolder() {
        }
    }

    public static PinnedLayerModule_ProvidePinnedWindowRepositionAnimatorFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static PinnedWindowRepositionAnimator providePinnedWindowRepositionAnimator() {
        PinnedWindowRepositionAnimator pinnedWindowRepositionAnimatorProvidePinnedWindowRepositionAnimator = PinnedLayerModule.INSTANCE.providePinnedWindowRepositionAnimator();
        pinnedWindowRepositionAnimatorProvidePinnedWindowRepositionAnimator.getClass();
        return pinnedWindowRepositionAnimatorProvidePinnedWindowRepositionAnimator;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public PinnedWindowRepositionAnimator get() {
        return providePinnedWindowRepositionAnimator();
    }
}
