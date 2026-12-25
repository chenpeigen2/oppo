package com.android.settingslib.wifi;

import java.util.Iterator;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AccessPoint$$ExternalSyntheticLambda1 implements Consumer {
    public /* synthetic */ long f$0;
    public /* synthetic */ Iterator f$1;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        long j = this.f$0;
        Iterator it = this.f$1;
        if (((TimestampedScoredNetwork) obj).getUpdatedTimestampMillis() < j) {
            it.remove();
        }
    }
}
