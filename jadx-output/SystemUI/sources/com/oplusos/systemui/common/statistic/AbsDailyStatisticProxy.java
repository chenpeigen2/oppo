package com.oplusos.systemui.common.statistic;

import android.content.Context;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class AbsDailyStatisticProxy {
    public final String TAG = getClass().getSimpleName();

    public final String getTAG() {
        return this.TAG;
    }

    public abstract void onStatistic(Context context);
}
