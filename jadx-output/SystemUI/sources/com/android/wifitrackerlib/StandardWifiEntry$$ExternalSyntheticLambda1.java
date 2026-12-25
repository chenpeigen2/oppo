package com.android.wifitrackerlib;

import android.net.wifi.ScanResult;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class StandardWifiEntry$$ExternalSyntheticLambda1 implements Predicate {
    public /* synthetic */ int f$0;
    public /* synthetic */ int f$1;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i = this.f$0;
        int i2 = this.f$1;
        int i3 = ((ScanResult) obj).frequency;
        return i3 >= i && i3 <= i2;
    }
}
