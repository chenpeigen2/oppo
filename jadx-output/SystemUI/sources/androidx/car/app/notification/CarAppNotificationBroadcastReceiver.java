package androidx.car.app.notification;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;
import androidx.car.app.IStartCarApp;
import androidx.car.app.utils.RemoteUtils;
import java.lang.invoke.VarHandle;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class CarAppNotificationBroadcastReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int $r8$clinit = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        IBinder binder;
        ComponentName componentName = (ComponentName) intent.getParcelableExtra("androidx.car.app.notification.COMPONENT_EXTRA_KEY");
        intent.removeExtra("androidx.car.app.notification.COMPONENT_EXTRA_KEY");
        intent.setComponent(componentName);
        Bundle extras = intent.getExtras();
        if (extras != null) {
            binder = extras.getBinder("androidx.car.app.extra.START_CAR_APP_BINDER_KEY");
            extras.remove("androidx.car.app.extra.START_CAR_APP_BINDER_KEY");
        } else {
            binder = null;
        }
        if (binder == null) {
            Log.e("CarApp.NBR", "Notification intent missing expected extra: " + intent);
            return;
        }
        IStartCarApp iStartCarAppAsInterface = IStartCarApp.Stub.asInterface(binder);
        Objects.requireNonNull(iStartCarAppAsInterface);
        CarAppNotificationBroadcastReceiver$$ExternalSyntheticLambda0 carAppNotificationBroadcastReceiver$$ExternalSyntheticLambda0 = new CarAppNotificationBroadcastReceiver$$ExternalSyntheticLambda0();
        carAppNotificationBroadcastReceiver$$ExternalSyntheticLambda0.f$0 = iStartCarAppAsInterface;
        carAppNotificationBroadcastReceiver$$ExternalSyntheticLambda0.f$1 = intent;
        VarHandle.storeStoreFence();
        RemoteUtils.dispatchCallToHost("startCarApp from notification", carAppNotificationBroadcastReceiver$$ExternalSyntheticLambda0);
    }
}
