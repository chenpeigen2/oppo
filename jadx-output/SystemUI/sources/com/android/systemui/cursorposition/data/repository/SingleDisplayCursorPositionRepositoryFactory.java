package com.android.systemui.cursorposition.data.repository;

import com.android.app.displaylib.PerDisplayInstanceProviderWithTeardown;
import com.android.systemui.cursorposition.data.repository.SingleDisplayCursorPositionRepositoryImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SingleDisplayCursorPositionRepositoryFactory implements PerDisplayInstanceProviderWithTeardown {
    private final SingleDisplayCursorPositionRepositoryImpl.Factory factory;

    public SingleDisplayCursorPositionRepositoryFactory(SingleDisplayCursorPositionRepositoryImpl.Factory factory) {
        this.factory = factory;
    }

    @Override // com.android.app.displaylib.PerDisplayInstanceProviderWithTeardown, com.android.app.displaylib.PerDisplayInstanceProvider
    public SingleDisplayCursorPositionRepository createInstance(int i) {
        return this.factory.create(i, SingleDisplayCursorPositionRepositoryImpl.Companion.getDefaultInputEventListenerBuilder(), SingleDisplayCursorPositionRepositoryImpl.defaultInputMonitorBuilder);
    }

    @Override // com.android.app.displaylib.PerDisplayInstanceProviderWithTeardown
    public void destroyInstance(SingleDisplayCursorPositionRepository singleDisplayCursorPositionRepository) {
        ((SingleDisplayCursorPositionRepositoryImpl) singleDisplayCursorPositionRepository).destroy();
    }
}
