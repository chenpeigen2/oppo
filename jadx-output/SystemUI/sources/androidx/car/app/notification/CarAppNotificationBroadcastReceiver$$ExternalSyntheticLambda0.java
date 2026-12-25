package androidx.car.app.notification;

import android.content.Intent;
import androidx.car.app.IStartCarApp;
import androidx.car.app.utils.RemoteUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class CarAppNotificationBroadcastReceiver$$ExternalSyntheticLambda0 implements RemoteUtils.RemoteCall {
    public /* synthetic */ IStartCarApp f$0;
    public /* synthetic */ Intent f$1;

    @Override // androidx.car.app.utils.RemoteUtils.RemoteCall
    public final void call() {
        IStartCarApp iStartCarApp = this.f$0;
        Intent intent = this.f$1;
        int i = CarAppNotificationBroadcastReceiver.$r8$clinit;
        iStartCarApp.startCarApp(intent);
    }
}
