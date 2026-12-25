package com.android.systemui.util.service;

import com.android.systemui.util.service.ObservableServiceConnection;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class ObservableServiceConnection$$ExternalSyntheticLambda2 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ObservableServiceConnection f$0;

    public /* synthetic */ ObservableServiceConnection$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        ObservableServiceConnection observableServiceConnection = this.f$0;
        ObservableServiceConnection.Callback callback = (ObservableServiceConnection.Callback) obj;
        switch (i) {
            case 0:
                observableServiceConnection.lambda$onServiceConnected$5(callback);
                break;
            default:
                observableServiceConnection.lambda$onDisconnected$4(callback);
                break;
        }
    }
}
