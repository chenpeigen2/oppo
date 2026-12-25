package com.google.android.setupcompat.internal;

import com.google.android.setupcompat.internal.ClockProvider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class ClockProvider$$ExternalSyntheticLambda1 implements Ticker {
    public /* synthetic */ ClockProvider.Supplier f$0;

    @Override // com.google.android.setupcompat.internal.Ticker
    public final long read() {
        return ((Long) this.f$0.get()).longValue();
    }
}
