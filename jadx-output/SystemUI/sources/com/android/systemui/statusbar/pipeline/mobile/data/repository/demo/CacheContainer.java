package com.android.systemui.statusbar.pipeline.mobile.data.repository.demo;

import com.android.systemui.statusbar.pipeline.mobile.data.repository.demo.model.FakeNetworkEventModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class CacheContainer {
    private FakeNetworkEventModel.Mobile lastMobileState;
    private DemoMobileConnectionRepository repo;

    public CacheContainer(DemoMobileConnectionRepository demoMobileConnectionRepository, FakeNetworkEventModel.Mobile mobile) {
        this.repo = demoMobileConnectionRepository;
        this.lastMobileState = mobile;
    }

    public final FakeNetworkEventModel.Mobile getLastMobileState() {
        return this.lastMobileState;
    }

    public final DemoMobileConnectionRepository getRepo() {
        return this.repo;
    }

    public final void setLastMobileState(FakeNetworkEventModel.Mobile mobile) {
        this.lastMobileState = mobile;
    }

    public final void setRepo(DemoMobileConnectionRepository demoMobileConnectionRepository) {
        this.repo = demoMobileConnectionRepository;
    }
}
