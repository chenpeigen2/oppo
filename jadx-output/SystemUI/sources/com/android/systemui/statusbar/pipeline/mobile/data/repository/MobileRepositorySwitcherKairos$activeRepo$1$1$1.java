package com.android.systemui.statusbar.pipeline.mobile.data.repository;

import com.android.systemui.KairosActivatable;
import com.android.systemui.KairosActivatableFactory;
import com.android.systemui.kairos.BuildScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MobileRepositorySwitcherKairos$activeRepo$1$1$1 implements KairosActivatableFactory {
    public /* synthetic */ MobileRepositorySwitcherKairos this$0;

    @Override // com.android.systemui.KairosActivatableFactory
    public final KairosActivatable create(BuildScope buildScope) {
        return this.this$0.demoRepositoryFactory.create();
    }
}
