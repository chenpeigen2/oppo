package com.oplus.systemui.common;

import android.content.Context;
import com.oplus.app.OplusAppEnterInfo;
import com.oplus.app.OplusAppExitInfo;
import com.oplus.app.OplusAppSwitchConfig;
import com.oplus.app.OplusAppSwitchManager;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusAppSwitchDispatcher {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusAppSwitchDispatcher";
    private final OplusAppSwitchManager.OnAppSwitchObserver appSwitchObserver;
    private final Context context;
    private final CopyOnWriteArrayList<AppSwitchObserver> listeners = new CopyOnWriteArrayList<>();
    private final AtomicBoolean appSwitchObserverRegistered = new AtomicBoolean(false);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface AppSwitchObserver {
        default void onAppEnter(OplusAppEnterInfo oplusAppEnterInfo) {
        }

        default void onAppExit(OplusAppExitInfo oplusAppExitInfo) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusAppSwitchDispatcher(Context context) {
        this.context = context;
        OplusAppSwitchDispatcher$appSwitchObserver$1 oplusAppSwitchDispatcher$appSwitchObserver$1 = new OplusAppSwitchDispatcher$appSwitchObserver$1();
        oplusAppSwitchDispatcher$appSwitchObserver$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.appSwitchObserver = oplusAppSwitchDispatcher$appSwitchObserver$1;
    }

    public final void addAppSwitchObserver(AppSwitchObserver appSwitchObserver) {
        if (this.listeners.addIfAbsent(appSwitchObserver) && this.listeners.size() == 1 && this.appSwitchObserverRegistered.compareAndSet(false, true)) {
            OplusAppSwitchManager.getInstance().registerAppSwitchObserver(this.context, this.appSwitchObserver, (OplusAppSwitchConfig) null);
            OplusAppSwitchDispatcher$ensureAppSwitchObserverRegistered$1 oplusAppSwitchDispatcher$ensureAppSwitchObserverRegistered$1 = new OplusAppSwitchDispatcher$ensureAppSwitchObserverRegistered$1();
            oplusAppSwitchDispatcher$ensureAppSwitchObserverRegistered$1.this$0 = this;
            VarHandle.storeStoreFence();
            LogUtil.i$default(LogUtil.TAG_COMMON, TAG, null, oplusAppSwitchDispatcher$ensureAppSwitchObserverRegistered$1, 4);
        }
    }

    public final void removeAppSwitchObserver(AppSwitchObserver appSwitchObserver) {
        if (this.listeners.remove(appSwitchObserver) && this.listeners.isEmpty() && this.appSwitchObserverRegistered.compareAndSet(true, false)) {
            OplusAppSwitchManager.getInstance().unregisterAppSwitchObserver(this.context, this.appSwitchObserver);
            LogUtil.i$default(LogUtil.TAG_COMMON, TAG, null, OplusAppSwitchDispatcher$ensureAppSwitchObserverUnregistered$1.INSTANCE, 4);
        }
    }
}
