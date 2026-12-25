package com.oplus.synergynotificationsdk;

import com.oplus.pantaconnect.sdk.PlatformInitialization;
import com.oplus.pantaconnect.sdk.ipc.ServerDeathRecipient;
import com.oplus.synergynotificationsdk.dbs.DataBusManager;
import com.oplus.synergynotificationsdk.dbs.DataBusManager$$ExternalSyntheticLambda4;
import com.oplus.synergynotificationsdk.util.LogUtil;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class PTCConnection {
    public static final PTCConnection INSTANCE = new PTCConnection();
    public static final String TAG = "PTCConnection";
    private static final Function0 deathRecipient;
    private static CopyOnWriteArraySet<ErrorCallback> listeners;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface ErrorCallback {
    }

    public static Unit $r8$lambda$6c34BYFGsgWQfC1iOByDX3DxZ2I() {
        LogUtil.d(TAG, "PTC Connection Death");
        INSTANCE.getClass();
        Iterator<T> it = listeners.iterator();
        while (it.hasNext()) {
            DataBusManager dataBusManager = ((DataBusManager$$ExternalSyntheticLambda4) ((ErrorCallback) it.next())).f$0;
            LogUtil.d("DataBusManager", "onProcessDied");
            dataBusManager.clearPublishQueue("ptc process died");
            dataBusManager.mPublisherStatusMap.clear();
            ((ConcurrentHashMap.KeySetView) dataBusManager.mCreatingTopics).clear();
            dataBusManager.mSubscriberAvailability.clear();
        }
        return Unit.INSTANCE;
    }

    static {
        PTCConnection$$ExternalSyntheticLambda0 pTCConnection$$ExternalSyntheticLambda0 = new PTCConnection$$ExternalSyntheticLambda0();
        deathRecipient = pTCConnection$$ExternalSyntheticLambda0;
        listeners = new CopyOnWriteArraySet<>();
        LogUtil.d(TAG, "PTCConnection init");
        PlatformInitialization.init$default(SynergyNotificationManager.Companion.getInstance().getMAppContext(), null, 2, null);
        ServerDeathRecipient.INSTANCE.registerDeathRecipientCallback(pTCConnection$$ExternalSyntheticLambda0);
    }

    public final void registerErrorListener(ErrorCallback errorCallback) {
        if (listeners.contains(errorCallback)) {
            return;
        }
        listeners.add(errorCallback);
    }
}
