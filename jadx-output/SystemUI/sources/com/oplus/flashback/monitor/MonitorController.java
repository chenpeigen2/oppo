package com.oplus.flashback.monitor;

import android.os.Bundle;
import android.os.Message;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import com.android.internal.os.SomeArgs;
import com.oplus.dispatch.OCDHandler;
import com.oplus.flashbackmsgsdk.IMonitorListener;
import com.oplus.flashbackmsgsdk.MessageStub;
import java.util.HashMap;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class MonitorController {
    public MainHandler mHandler;
    public static final RemoteCallbackList REMOTE_CALLBACK_LIST = new RemoteCallbackList();
    public static final HashMap MONITOR_OPTIONS_LIST = new HashMap();
    public static final HashMap TAG_REMOTE_CALLBACK_MAP = new HashMap();
    public static final HashMap PACKAGE_REMOTE_CALLBACK_MAP = new HashMap();
    public static final MonitorController$$ExternalSyntheticLambda1 NOTIFY_ON_CHANGED = new MonitorController$$ExternalSyntheticLambda1();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class MainHandler extends OCDHandler {
        public final void handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                MonitorController$$ExternalSyntheticLambda1 monitorController$$ExternalSyntheticLambda1 = MonitorController.NOTIFY_ON_CHANGED;
                RemoteCallbackList remoteCallbackList = MonitorController.REMOTE_CALLBACK_LIST;
                synchronized (remoteCallbackList) {
                    try {
                        if (message.obj instanceof MessageStub) {
                            for (int iBeginBroadcast = remoteCallbackList.beginBroadcast() - 1; iBeginBroadcast >= 0; iBeginBroadcast--) {
                                try {
                                    IMonitorListener iMonitorListener = (IMonitorListener) MonitorController.REMOTE_CALLBACK_LIST.getBroadcastItem(iBeginBroadcast);
                                    monitorController$$ExternalSyntheticLambda1.getClass();
                                    MonitorController$$ExternalSyntheticLambda1.accept(iMonitorListener, message);
                                } catch (RemoteException e) {
                                    e.printStackTrace();
                                }
                            }
                            MonitorController.REMOTE_CALLBACK_LIST.finishBroadcast();
                        }
                    } finally {
                    }
                }
            } else if (i == 2) {
                MonitorController$$ExternalSyntheticLambda1 monitorController$$ExternalSyntheticLambda12 = MonitorController.NOTIFY_ON_CHANGED;
                HashMap map = MonitorController.TAG_REMOTE_CALLBACK_MAP;
                synchronized (map) {
                    try {
                        if (message.obj instanceof MessageStub) {
                            RemoteCallbackList remoteCallbackList2 = (RemoteCallbackList) map.get(Integer.valueOf(message.arg1));
                            if (remoteCallbackList2 != null) {
                                for (int iBeginBroadcast2 = remoteCallbackList2.beginBroadcast() - 1; iBeginBroadcast2 >= 0; iBeginBroadcast2--) {
                                    try {
                                        IMonitorListener iMonitorListener2 = (IMonitorListener) remoteCallbackList2.getBroadcastItem(iBeginBroadcast2);
                                        monitorController$$ExternalSyntheticLambda12.getClass();
                                        MonitorController$$ExternalSyntheticLambda1.accept(iMonitorListener2, message);
                                    } catch (RemoteException e2) {
                                        e2.printStackTrace();
                                    }
                                }
                                remoteCallbackList2.finishBroadcast();
                            }
                        }
                    } finally {
                    }
                }
            } else if (i == 3) {
                MonitorController$$ExternalSyntheticLambda1 monitorController$$ExternalSyntheticLambda13 = MonitorController.NOTIFY_ON_CHANGED;
                HashMap map2 = MonitorController.PACKAGE_REMOTE_CALLBACK_MAP;
                synchronized (map2) {
                    try {
                        if (message.obj instanceof MessageStub) {
                            Bundle data = message.getData();
                            if (data != null) {
                                String string = data.getString("package", "");
                                if (string != null && !string.isEmpty()) {
                                    RemoteCallbackList remoteCallbackList3 = (RemoteCallbackList) map2.get(string);
                                    if (remoteCallbackList3 != null) {
                                        for (int iBeginBroadcast3 = remoteCallbackList3.beginBroadcast() - 1; iBeginBroadcast3 >= 0; iBeginBroadcast3--) {
                                            try {
                                                IMonitorListener iMonitorListener3 = (IMonitorListener) remoteCallbackList3.getBroadcastItem(iBeginBroadcast3);
                                                monitorController$$ExternalSyntheticLambda13.getClass();
                                                MonitorController$$ExternalSyntheticLambda1.accept(iMonitorListener3, message);
                                            } catch (RemoteException e3) {
                                                e3.printStackTrace();
                                            }
                                        }
                                        remoteCallbackList3.finishBroadcast();
                                    }
                                }
                            }
                        }
                    } finally {
                    }
                }
            }
            Object obj = message.obj;
            if (obj instanceof SomeArgs) {
                ((SomeArgs) obj).recycle();
            }
        }
    }

    public static void checkCallbackIfEmpty() {
        final int i = 1;
        PACKAGE_REMOTE_CALLBACK_MAP.values().removeIf(new Predicate() { // from class: com.oplus.flashback.monitor.MonitorController$$ExternalSyntheticLambda0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                RemoteCallbackList remoteCallbackList = (RemoteCallbackList) obj;
                switch (i) {
                    case 0:
                        if (remoteCallbackList.getRegisteredCallbackCount() <= 0) {
                        }
                        break;
                    default:
                        if (remoteCallbackList.getRegisteredCallbackCount() <= 0) {
                        }
                        break;
                }
                return false;
            }
        });
        final int i2 = 0;
        TAG_REMOTE_CALLBACK_MAP.values().removeIf(new Predicate() { // from class: com.oplus.flashback.monitor.MonitorController$$ExternalSyntheticLambda0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                RemoteCallbackList remoteCallbackList = (RemoteCallbackList) obj;
                switch (i2) {
                    case 0:
                        if (remoteCallbackList.getRegisteredCallbackCount() <= 0) {
                        }
                        break;
                    default:
                        if (remoteCallbackList.getRegisteredCallbackCount() <= 0) {
                        }
                        break;
                }
                return false;
            }
        });
    }

    public static boolean hasRegister() {
        boolean z;
        RemoteCallbackList remoteCallbackList = REMOTE_CALLBACK_LIST;
        synchronized (remoteCallbackList) {
            z = remoteCallbackList.getRegisteredCallbackCount() > 0;
        }
        return z || TAG_REMOTE_CALLBACK_MAP.size() > 0 || !PACKAGE_REMOTE_CALLBACK_MAP.isEmpty();
    }

    public HashMap<String, RemoteCallbackList<IMonitorListener>> getPackageRemoteCallbackMap() {
        return PACKAGE_REMOTE_CALLBACK_MAP;
    }

    public RemoteCallbackList<IMonitorListener> getRemoteCallbackList() {
        RemoteCallbackList<IMonitorListener> remoteCallbackList = REMOTE_CALLBACK_LIST;
        synchronized (remoteCallbackList) {
        }
        return remoteCallbackList;
    }

    public HashMap<Integer, RemoteCallbackList<IMonitorListener>> getTagRemoteCallbackMap() {
        return TAG_REMOTE_CALLBACK_MAP;
    }
}
