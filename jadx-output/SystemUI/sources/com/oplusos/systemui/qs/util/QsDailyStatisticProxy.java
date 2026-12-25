package com.oplusos.systemui.qs.util;

import android.content.Context;
import com.oplusos.systemui.common.statistic.AbsDailyStatisticProxy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class QsDailyStatisticProxy extends AbsDailyStatisticProxy {
    @Override // com.oplusos.systemui.common.statistic.AbsDailyStatisticProxy
    public final void onStatistic(Context context) {
        QsStatisticUtil.uploadQsExpandEvent(context);
        QsStatisticUtil.uploadCurrentQsMode(context);
        FlashlightUsageDailyStatisticHelper.INSTANCE.uploadFlashlightUsageEvents(context);
    }
}
