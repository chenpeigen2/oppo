package com.oplus.systemui.plugins.qs.dagger;

import com.oplus.systemui.plugins.qs.guide.OplusQsGuideSpiritualManager;
import dagger.internal.DoubleCheck;
import dagger.internal.InstanceFactory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DaggerSeparateQSComponent$SeparateQsGuideComponentImpl implements SeparateQsGuideComponent {
    public InstanceFactory injectProvider;
    public InstanceFactory injectProvider2;
    public DoubleCheck oplusQsGuideSpiritualManagerProvider;
    public DoubleCheck oplusQsGuideSpiritualViewControllerProvider;
    public DoubleCheck oplusQsGuideStateProvider;

    @Override // com.oplus.systemui.plugins.qs.dagger.SeparateQsGuideComponent
    public OplusQsGuideSpiritualManager getGuideManager() {
        return (OplusQsGuideSpiritualManager) this.oplusQsGuideSpiritualManagerProvider.get();
    }
}
