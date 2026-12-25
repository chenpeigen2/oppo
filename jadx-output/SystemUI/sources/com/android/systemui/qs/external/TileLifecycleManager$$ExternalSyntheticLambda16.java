package com.android.systemui.qs.external;

import android.os.IBinder;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class TileLifecycleManager$$ExternalSyntheticLambda16 implements Predicate {
    public /* synthetic */ TileLifecycleManager f$0;
    public /* synthetic */ IBinder f$1;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        return this.f$0.lambda$onClick$7(this.f$1, (QSTileServiceWrapper) obj);
    }
}
