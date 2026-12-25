package com.android.wm.shell.dagger;

import com.android.internal.logging.InstanceIdSequence;
import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class BubbleModule_ProvideBubbleInstanceIdSequenceFactory implements Factory {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    final class InstanceHolder {
        static final BubbleModule_ProvideBubbleInstanceIdSequenceFactory INSTANCE = new BubbleModule_ProvideBubbleInstanceIdSequenceFactory();

        private InstanceHolder() {
        }
    }

    public static BubbleModule_ProvideBubbleInstanceIdSequenceFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static InstanceIdSequence provideBubbleInstanceIdSequence() {
        InstanceIdSequence instanceIdSequenceProvideBubbleInstanceIdSequence = BubbleModule.provideBubbleInstanceIdSequence();
        instanceIdSequenceProvideBubbleInstanceIdSequence.getClass();
        return instanceIdSequenceProvideBubbleInstanceIdSequence;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public InstanceIdSequence get() {
        return provideBubbleInstanceIdSequence();
    }
}
