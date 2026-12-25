package com.oplus.flashback.monitor;

import android.os.Message;
import android.os.RemoteException;
import com.oplus.flashback.utils.LogUtils;
import com.oplus.flashbackmsgsdk.IMonitorListener;
import com.oplus.flashbackmsgsdk.MessageStub;
import com.oplus.flashbackmsgsdk.MonitorOptions;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class MonitorController$$ExternalSyntheticLambda1 {
    public static void accept(IMonitorListener iMonitorListener, Message message) {
        MonitorOptions monitorOptions;
        synchronized (MonitorController.REMOTE_CALLBACK_LIST) {
            monitorOptions = (MonitorOptions) MonitorController.MONITOR_OPTIONS_LIST.get(iMonitorListener);
        }
        MessageStub messageStub = (MessageStub) message.obj;
        LogUtils.d("MonitorController", "NOTIFY_ON_CHANGED message : " + message + " code : 0 options: " + monitorOptions);
        if (monitorOptions == null) {
            try {
                iMonitorListener.onChanged(messageStub, 0);
                return;
            } catch (RemoteException e) {
                LogUtils.d("MonitorController", "NOTIFY_ON_CHANGED get en exception : " + e.getMessage());
                return;
            }
        }
        if (LogUtils.DEBUG_ALL || LogUtils.DEBUG_MONITOR) {
            LogUtils.d("MonitorController", "notify change option: " + monitorOptions);
        }
        if (messageStub.getMessage().getPosition() >= monitorOptions.getMonitorSize() || (messageStub.getMessage().getTarget() & monitorOptions.getMonitorTarget()) == 0 || (messageStub.getMessage().getTag() & monitorOptions.getMonitorTag()) == 0) {
            return;
        }
        try {
            if (monitorOptions.getMonitorSize() == 1 && monitorOptions.getMonitorTarget() == Integer.MAX_VALUE) {
                int uid = messageStub.getMessage().getUid();
                int target = messageStub.getMessage().getTarget();
                messageStub.getMessage().setUid(messageStub.getMessage().getType());
                messageStub.getMessage().setTarget(messageStub.getMessage().getType());
                iMonitorListener.onChanged(messageStub, 0);
                messageStub.getMessage().setUid(uid);
                messageStub.getMessage().setTarget(target);
            } else {
                iMonitorListener.onChanged(messageStub, 0);
            }
        } catch (RemoteException e2) {
            LogUtils.d("MonitorController", "notifyChangeWithOptions get en exception : " + e2.getMessage());
        }
    }
}
