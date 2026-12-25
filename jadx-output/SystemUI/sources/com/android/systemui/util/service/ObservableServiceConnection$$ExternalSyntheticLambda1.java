package com.android.systemui.util.service;

import com.android.systemui.util.service.ObservableServiceConnection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class ObservableServiceConnection$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ObservableServiceConnection f$0;
    public /* synthetic */ ObservableServiceConnection.Callback f$1;

    public /* synthetic */ ObservableServiceConnection$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.lambda$removeCallback$3(this.f$1);
                break;
            default:
                this.f$0.lambda$addCallback$1(this.f$1);
                break;
        }
    }
}
