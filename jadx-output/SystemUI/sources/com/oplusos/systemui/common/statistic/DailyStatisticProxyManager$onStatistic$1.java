package com.oplusos.systemui.common.statistic;

import android.content.Context;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DailyStatisticProxyManager$onStatistic$1 implements Consumer {
    public /* synthetic */ Context $context;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ((AbsDailyStatisticProxy) obj).onStatistic(this.$context);
    }
}
