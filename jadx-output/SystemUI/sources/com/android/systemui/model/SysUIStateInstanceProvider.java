package com.android.systemui.model;

import com.android.app.displaylib.PerDisplayInstanceProviderWithTeardown;
import com.android.systemui.model.SysUIStateOverride;
import com.android.systemui.model.SysUiStateImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SysUIStateInstanceProvider implements PerDisplayInstanceProviderWithTeardown {
    private final SysUiStateImpl.Factory factory;
    private final SysUIStateOverride.Factory overrideFactory;

    public SysUIStateInstanceProvider(SysUiStateImpl.Factory factory, SysUIStateOverride.Factory factory2) {
        this.factory = factory;
        this.overrideFactory = factory2;
    }

    @Override // com.android.app.displaylib.PerDisplayInstanceProviderWithTeardown, com.android.app.displaylib.PerDisplayInstanceProvider
    public SysUiState createInstance(int i) {
        SysUiStateImpl sysUiStateImplCreate = i == 0 ? this.factory.create(i) : this.overrideFactory.create(i);
        sysUiStateImplCreate.start();
        return sysUiStateImplCreate;
    }

    @Override // com.android.app.displaylib.PerDisplayInstanceProviderWithTeardown
    public void destroyInstance(SysUiState sysUiState) {
        sysUiState.destroy();
    }
}
