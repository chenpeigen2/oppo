package com.oplusos.systemui.common.statistic;

import java.util.function.Supplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DailyStatisticProxyManager$mCurrentTime$1 implements Supplier {
    public static final DailyStatisticProxyManager$mCurrentTime$1 INSTANCE = new DailyStatisticProxyManager$mCurrentTime$1();

    @Override // java.util.function.Supplier
    public final Long get() {
        return Long.valueOf(System.currentTimeMillis());
    }
}
