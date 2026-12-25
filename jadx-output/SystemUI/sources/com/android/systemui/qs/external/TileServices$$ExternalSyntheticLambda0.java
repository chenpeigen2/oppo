package com.android.systemui.qs.external;

import android.content.ComponentName;
import com.android.systemui.qs.external.TileServices;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class TileServices$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ TileServices$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((TileServices) this.f$0).lambda$freeService$0((String) this.f$1);
                break;
            default:
                TileServices.AnonymousClass2 anonymousClass2 = (TileServices.AnonymousClass2) this.f$0;
                anonymousClass2.this$0.requestListening((ComponentName) this.f$1);
                break;
        }
    }
}
