package com.oplus.systemui.opthreekey.widget;

import android.content.Context;
import com.oplus.systemui.opthreekey.utils.StealthModeStatisticUtil;
import com.oplusos.systemui.common.statistic.AbsDailyStatisticProxy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class StealthModeDailyStatisticProxy extends AbsDailyStatisticProxy {
    @Override // com.oplusos.systemui.common.statistic.AbsDailyStatisticProxy
    public void onStatistic(Context context) {
        StealthModeStatisticUtil.uploadStealthModeStatus(context);
    }
}
