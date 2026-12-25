package com.oplus.systemui.notification.smallreply;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.android.systemui.statusbar.policy.FlashlightControllerImpl$2$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.receiver.IReceiverListener;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class NotificationActionReceiver$$ExternalSyntheticLambda0 implements IReceiverListener {
    public /* synthetic */ NotificationActionReceiver f$0;

    @Override // com.oplusos.systemui.common.receiver.IReceiverListener
    public final void onReceive(Context context, Intent intent) {
        NotificationActionReceiver notificationActionReceiver = this.f$0;
        notificationActionReceiver.getClass();
        String action = intent.getAction();
        Log.i("NotificationActionReceiver", "handleReceive: receive action: " + action);
        if (LogUtil.getNormalDebug()) {
            FlashlightControllerImpl$2$$ExternalSyntheticOutline0.m("receive action: ", action, LogUtil.TAG_NOTIFICATION, "NotificationActionReceiver");
        }
        if (!TextUtils.isEmpty(action) && "oppo.intent.action.NOTIFICATION_ACTION_CLICK".equals(intent.getAction())) {
            PendingIntent pendingIntent = (PendingIntent) intent.getParcelableExtra("pendingIntent");
            String stringExtra = intent.getStringExtra("packageName");
            int intExtra = intent.getIntExtra("userId", 0);
            String stringExtra2 = intent.getStringExtra("entryKey");
            Handler handler = new Handler(Looper.getMainLooper());
            NotificationActionReceiver$$ExternalSyntheticLambda1 notificationActionReceiver$$ExternalSyntheticLambda1 = new NotificationActionReceiver$$ExternalSyntheticLambda1();
            notificationActionReceiver$$ExternalSyntheticLambda1.f$0 = notificationActionReceiver;
            notificationActionReceiver$$ExternalSyntheticLambda1.f$1 = pendingIntent;
            notificationActionReceiver$$ExternalSyntheticLambda1.f$2 = context;
            notificationActionReceiver$$ExternalSyntheticLambda1.f$3 = stringExtra;
            notificationActionReceiver$$ExternalSyntheticLambda1.f$4 = intExtra;
            notificationActionReceiver$$ExternalSyntheticLambda1.f$5 = intent;
            notificationActionReceiver$$ExternalSyntheticLambda1.f$6 = stringExtra2;
            VarHandle.storeStoreFence();
            handler.post(notificationActionReceiver$$ExternalSyntheticLambda1);
        }
    }
}
