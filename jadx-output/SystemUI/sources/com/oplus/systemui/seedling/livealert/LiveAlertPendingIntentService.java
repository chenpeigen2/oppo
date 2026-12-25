package com.oplus.systemui.seedling.livealert;

import android.app.Service;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import com.oplus.systemui.seedling.livealert.LiveAlertPendingIntentService;
import com.oplus.systemui.seedlingservice.utils.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LiveAlertPendingIntentService extends Service {
    public static final String EVENT_TYPE = "EventType";
    private static final String TAG = "LiveAlertPendingIntentService";
    public static final Companion Companion = new Companion();
    private static ConcurrentHashMap<String, Function1> serverEventMap = new ConcurrentHashMap<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        public final void registerServerEvent(String str, Function1 function1) {
            LiveAlertPendingIntentService$Companion$$ExternalSyntheticLambda0 liveAlertPendingIntentService$Companion$$ExternalSyntheticLambda0 = new LiveAlertPendingIntentService$Companion$$ExternalSyntheticLambda0();
            liveAlertPendingIntentService$Companion$$ExternalSyntheticLambda0.f$0 = str;
            VarHandle.storeStoreFence();
            LogUtil.d(LiveAlertPendingIntentService.TAG, liveAlertPendingIntentService$Companion$$ExternalSyntheticLambda0);
            if (function1 != null) {
                LiveAlertPendingIntentService.serverEventMap.put(str, function1);
            }
        }
    }

    public static String $r8$lambda$sjQbiaOnwXwAt2xVwXxHTbHY21s() {
        return "onStartCommand, serverEventMap:" + serverEventMap + "  ++++";
    }

    public static final void registerServerEvent(String str, Function1 function1) {
        Companion.registerServerEvent(str, function1);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        Bundle extras;
        LogUtil.i(TAG, "onStartCommand, intent:" + intent + ", flags:" + i + ", startId:" + i2);
        final int i3 = 1;
        if (intent != null && (extras = intent.getExtras()) != null) {
            Bundle bundle = new Bundle(extras);
            final int i4 = 0;
            LogUtil.d(TAG, new Function0() { // from class: com.oplus.systemui.seedling.livealert.LiveAlertPendingIntentService$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    switch (i4) {
                        case 0:
                            return LiveAlertPendingIntentService.$r8$lambda$sjQbiaOnwXwAt2xVwXxHTbHY21s();
                        default:
                            LiveAlertPendingIntentService.Companion companion = LiveAlertPendingIntentService.Companion;
                            return "onStartCommand, serverEventMap   ----";
                    }
                }
            });
            Set<String> setKeySet = bundle.keySet();
            if (setKeySet != null) {
                for (String str : setKeySet) {
                    Object obj = bundle.get(str);
                    LiveAlertPendingIntentService$$ExternalSyntheticLambda1 liveAlertPendingIntentService$$ExternalSyntheticLambda1 = new LiveAlertPendingIntentService$$ExternalSyntheticLambda1();
                    liveAlertPendingIntentService$$ExternalSyntheticLambda1.f$0 = str;
                    liveAlertPendingIntentService$$ExternalSyntheticLambda1.f$1 = obj;
                    VarHandle.storeStoreFence();
                    LogUtil.d(TAG, liveAlertPendingIntentService$$ExternalSyntheticLambda1);
                }
            }
            LogUtil.d(TAG, new Function0() { // from class: com.oplus.systemui.seedling.livealert.LiveAlertPendingIntentService$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    switch (i3) {
                        case 0:
                            return LiveAlertPendingIntentService.$r8$lambda$sjQbiaOnwXwAt2xVwXxHTbHY21s();
                        default:
                            LiveAlertPendingIntentService.Companion companion = LiveAlertPendingIntentService.Companion;
                            return "onStartCommand, serverEventMap   ----";
                    }
                }
            });
            Function1 function1 = serverEventMap.get(bundle.getString("EventType"));
            if (function1 != null) {
                function1.invoke(bundle);
            }
        }
        return 1;
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        return super.onUnbind(intent);
    }
}
