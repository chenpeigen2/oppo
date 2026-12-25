package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import com.android.systemui.KairosActivatable;
import com.android.systemui.KairosActivatableFactory;
import com.android.systemui.kairos.BuildScope;
import com.android.systemui.log.table.TableLogBuffer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MobileConnectionRepositoryKairosFactoryImpl$create$1$1$1$1 implements KairosActivatableFactory {
    public /* synthetic */ TableLogBuffer $mobileLogger;
    public /* synthetic */ MobileConnectionRepositoryKairosImpl $mobileRepo;
    public /* synthetic */ int $subId;
    public /* synthetic */ MobileConnectionRepositoryKairosFactoryImpl this$0;

    @Override // com.android.systemui.KairosActivatableFactory
    public final KairosActivatable create(BuildScope buildScope) {
        return this.this$0.mergedRepoFactory.build(this.$subId, this.$mobileLogger, this.$mobileRepo);
    }
}
