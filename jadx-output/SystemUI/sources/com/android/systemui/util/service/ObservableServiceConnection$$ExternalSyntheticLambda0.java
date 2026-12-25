package com.android.systemui.util.service;

import android.os.IBinder;
import android.util.IndentingPrintWriter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class ObservableServiceConnection$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ObservableServiceConnection f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ ObservableServiceConnection$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.lambda$dump$7((IndentingPrintWriter) this.f$1);
                break;
            case 1:
                this.f$0.lambda$dump$8((IndentingPrintWriter) this.f$1);
                break;
            default:
                this.f$0.lambda$onServiceConnected$6((IBinder) this.f$1);
                break;
        }
    }
}
