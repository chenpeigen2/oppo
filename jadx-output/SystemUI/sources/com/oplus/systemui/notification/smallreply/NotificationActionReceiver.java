package com.oplus.systemui.notification.smallreply;

import android.util.Log;
import android.widget.Toast;
import com.oplusos.systemui.common.receiver.AbstractReceiver;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NotificationActionReceiver extends AbstractReceiver {
    public static volatile NotificationActionReceiver sInstance;
    public Toast mToast;

    public static NotificationActionReceiver getInstance() {
        if (sInstance == null) {
            synchronized (NotificationActionReceiver.class) {
                try {
                    if (sInstance == null) {
                        NotificationActionReceiver notificationActionReceiver = new NotificationActionReceiver();
                        Log.i("NotificationActionReceiver", "NotificationActionReceiver: addListener");
                        NotificationActionReceiver$$ExternalSyntheticLambda0 notificationActionReceiver$$ExternalSyntheticLambda0 = new NotificationActionReceiver$$ExternalSyntheticLambda0();
                        notificationActionReceiver$$ExternalSyntheticLambda0.f$0 = notificationActionReceiver;
                        VarHandle.storeStoreFence();
                        notificationActionReceiver.addListener(notificationActionReceiver$$ExternalSyntheticLambda0);
                        sInstance = notificationActionReceiver;
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    @Override // com.oplusos.systemui.common.receiver.AbstractReceiver
    public String[] getActions() {
        return new String[]{"oppo.intent.action.NOTIFICATION_ACTION_CLICK"};
    }
}
