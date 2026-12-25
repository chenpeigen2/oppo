package com.android.systemui.util.service;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class ObservableServiceConnection$$ExternalSyntheticLambda3 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ObservableServiceConnection f$0;

    public /* synthetic */ ObservableServiceConnection$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        ObservableServiceConnection observableServiceConnection = this.f$0;
        switch (i) {
            case 0:
                observableServiceConnection.lambda$onServiceDisconnected$9();
                break;
            case 1:
                observableServiceConnection.bindInternal();
                break;
            case 2:
                observableServiceConnection.lambda$onNullBinding$11();
                break;
            case 3:
                observableServiceConnection.lambda$unbind$0();
                break;
            default:
                observableServiceConnection.lambda$onBindingDied$10();
                break;
        }
    }
}
