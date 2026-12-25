package com.android.wifitrackerlib;

import android.net.wifi.ScanResult;
import java.util.Map;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ScanResultUpdater$$ExternalSyntheticLambda0 implements Predicate {
    public /* synthetic */ ScanResultUpdater f$0;
    public /* synthetic */ long f$1;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        return this.f$0.mClock.millis() - (((ScanResult) ((Map.Entry) obj).getValue()).timestamp / 1000) > this.f$1;
    }
}
