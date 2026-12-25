package com.oplus.pantaconnect.sdk.ipc;

import android.os.IBinder;
import com.oplus.pantaconnect.sdk.carambola;
import com.oplus.pantaconnect.sdk.logger.SdkLogger;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ServerDeathRecipient implements IBinder.DeathRecipient {
    public static final ServerDeathRecipient INSTANCE = new ServerDeathRecipient();
    private static final SdkLogger logger = SdkLogger.Companion.getDefault$default(SdkLogger.Companion, "ServerDeathRecipient", null, 2, null);
    private static volatile CopyOnWriteArrayList<Function0> deathCallbackList = new CopyOnWriteArrayList<>();
    private static volatile CopyOnWriteArrayList<DeathCallback> deathCallbacks = new CopyOnWriteArrayList<>();

    private ServerDeathRecipient() {
    }

    @Override // android.os.IBinder.DeathRecipient
    public void binderDied() {
        logger.debug("on server binder died");
    }

    public final void handleServiceDisconnected() {
        SdkLogger sdkLogger = logger;
        StringBuilder sbCarambola = carambola.carambola("handleServiceDisconnected, deathCallbackListL: ");
        sbCarambola.append(deathCallbackList.size());
        sdkLogger.debug(sbCarambola.toString());
        Iterator<T> it = deathCallbackList.iterator();
        while (it.hasNext()) {
            ((Function0) it.next()).invoke();
        }
        SdkLogger sdkLogger2 = logger;
        StringBuilder sbCarambola2 = carambola.carambola("handleServiceDisconnected, deathCallbacks size: ");
        sbCarambola2.append(deathCallbacks.size());
        sdkLogger2.debug(sbCarambola2.toString());
        Iterator<T> it2 = deathCallbacks.iterator();
        while (it2.hasNext()) {
            ((DeathCallback) it2.next()).onServiceDeath();
        }
    }

    public final void registerDeathCallback(DeathCallback deathCallback) {
        if (deathCallbacks.contains(deathCallback)) {
            logger.error("already registerDeathRecipientCallback");
        } else {
            deathCallbacks.add(deathCallback);
        }
    }

    public final void registerDeathRecipientCallback(Function0 function0) {
        if (deathCallbackList.contains(function0)) {
            logger.error("already registerConnectionCloseCallback");
        } else {
            deathCallbackList.add(function0);
        }
    }

    public final void unRegisterDeathCallback(DeathCallback deathCallback) {
        if (deathCallbacks.contains(deathCallback)) {
            deathCallbacks.remove(deathCallback);
        } else {
            logger.error("unregister Death Callback, but not contains");
        }
    }

    public final void unRegisterDeathRecipientCallback(Function0 function0) {
        if (deathCallbackList.contains(function0)) {
            deathCallbackList.remove(function0);
        } else {
            logger.error("unregister Death Callback, but not contains");
        }
    }
}
