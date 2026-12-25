package com.oplus.systemui.separate;

import com.oplus.systemui.qs.pipeline.data.repository.SuperPowerSaveRepositoryImpl;
import com.oplusos.systemui.common.observer.IObserverListener;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusQSSimpleHeader$superPowerListener$1 implements IObserverListener {
    public /* synthetic */ OplusQSSimpleHeader this$0;

    @Override // com.oplusos.systemui.common.observer.IObserverListener
    public final void onChange(boolean z) {
        OplusQSSimpleHeader oplusQSSimpleHeader = this.this$0;
        boolean z2 = oplusQSSimpleHeader.isInSuperPowerSaveMode;
        SuperPowerSaveRepositoryImpl.Companion.getClass();
        if (z2 != SuperPowerSaveRepositoryImpl.Companion.isSuperPowerSaveModel()) {
            LogUtil.i$default(LogUtil.TAG_NOTIFICATION, OplusQSSimpleHeader.TAG, "superPower state changed", null, 8);
            oplusQSSimpleHeader.isInSuperPowerSaveMode = SuperPowerSaveRepositoryImpl.Companion.isSuperPowerSaveModel();
            oplusQSSimpleHeader.updateClickAbilities();
        }
    }
}
