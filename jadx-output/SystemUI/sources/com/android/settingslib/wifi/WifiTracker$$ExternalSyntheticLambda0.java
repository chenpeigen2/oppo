package com.android.settingslib.wifi;

import android.net.wifi.WifiConfiguration;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class WifiTracker$$ExternalSyntheticLambda0 implements Predicate {
    public /* synthetic */ AccessPoint f$0;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        return this.f$0.matches((WifiConfiguration) obj);
    }
}
