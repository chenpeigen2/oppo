package com.oplus.systemui.keyguard.domain.quickaffordance.util;

import android.content.Context;
import com.oplusos.systemui.common.statistic.AbsDailyStatisticProxy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AffordanceDailyStatisticProxy extends AbsDailyStatisticProxy {
    @Override // com.oplusos.systemui.common.statistic.AbsDailyStatisticProxy
    public void onStatistic(Context context) {
        AffordanceStatistic.uploadShortcutStatistic(context);
    }
}
