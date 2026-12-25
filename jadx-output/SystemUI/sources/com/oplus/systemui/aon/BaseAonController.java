package com.oplus.systemui.aon;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.aiunit.aon.AON.AONEventCallback;
import com.aiunit.aon.common.AONUnit;
import com.oplus.systemui.aon.IAonController;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class BaseAonController implements IAonController {
    public static final Companion Companion = new Companion();
    private static final String TAG = "BaseAonController";
    private final AONEventCallback aonEventCallback;
    private final Context context;
    private final Handler mainHandler = new Handler(Looper.getMainLooper());
    private final CopyOnWriteArraySet<IAonController.EventCallback> eventCallbacks = new CopyOnWriteArraySet<>();
    private final ConcurrentHashMap<IAonController.EventCallback, Runnable> delayStartActionMap = new ConcurrentHashMap<>();
    private final AtomicBoolean isAvailable = new AtomicBoolean(false);
    private final AtomicBoolean isReady = new AtomicBoolean(false);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public BaseAonController(Context context) {
        this.context = context;
        BaseAonController$aonEventCallback$1 baseAonController$aonEventCallback$1 = new BaseAonController$aonEventCallback$1();
        baseAonController$aonEventCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.aonEventCallback = baseAonController$aonEventCallback$1;
    }

    public abstract AONUnit getAonUnit();

    public abstract String getTag();

    public abstract int getTargetEventType();

    public final boolean isAbandoned() {
        return this.eventCallbacks.isEmpty();
    }

    public final boolean isAvailable() {
        return this.isAvailable.get();
    }

    public final boolean isReady() {
        return this.isReady.get();
    }

    public final void onDestroy() {
        Set<IAonController.EventCallback> mutableSet = CollectionsKt___CollectionsKt.toMutableSet(this.eventCallbacks);
        this.eventCallbacks.clear();
        for (IAonController.EventCallback eventCallback : mutableSet) {
            eventCallback.onTryStop();
            eventCallback.onStop();
        }
        Map mutableMap = MapsKt__MapsKt.toMutableMap(this.delayStartActionMap);
        this.delayStartActionMap.clear();
        for (IAonController.EventCallback eventCallback2 : CollectionsKt___CollectionsKt.toMutableSet(mutableMap.keySet())) {
            Runnable runnable = (Runnable) mutableMap.get(eventCallback2);
            if (runnable != null && this.mainHandler.hasCallbacks(runnable)) {
                this.mainHandler.removeCallbacks(runnable);
            }
            eventCallback2.onClearDelay();
        }
    }

    public final void onReady() {
        try {
            AONUnit aonUnit = getAonUnit();
            boolean z = true;
            if (!(aonUnit != null && aonUnit.prepareService() == 0)) {
                if (LogUtil.getNormalDebug()) {
                    String tag = getTag();
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                        Log.d("SystemUi--Notification", tag + "-->onReady service not prepare");
                        return;
                    }
                    return;
                }
                return;
            }
            if (this.isReady.get()) {
                return;
            }
            int iRegister = register(this.aonEventCallback);
            AtomicBoolean atomicBoolean = this.isReady;
            if (iRegister != 0) {
                z = false;
            }
            atomicBoolean.set(z);
            if (LogUtil.getNormalDebug()) {
                String tag2 = getTag();
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(tag2);
                    sb.append(LogUtil.SEPARATOR);
                    sb.append("onReady registerResultCode: " + iRegister);
                    Log.d("SystemUi--Notification", sb.toString());
                }
            }
        } catch (Exception unused) {
            Log.e(getTag(), "onReady RemoteException");
        }
    }

    public final void onStart() {
        if (!this.isReady.get() || this.isAvailable.get()) {
            return;
        }
        try {
            int iStart = start();
            this.isAvailable.set(iStart == 0);
            if (LogUtil.getNormalDebug()) {
                String tag = getTag();
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(tag);
                    sb.append(LogUtil.SEPARATOR);
                    sb.append("onStart startResultCode: " + iStart);
                    Log.d("SystemUi--Notification", sb.toString());
                }
            }
        } catch (Exception unused) {
            Log.e(getTag(), "onStart RemoteException");
        }
    }

    public final void onStop() {
        if (this.isAvailable.get()) {
            try {
                try {
                    int iStop = stop();
                    if (LogUtil.getNormalDebug()) {
                        String tag = getTag();
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                            StringBuilder sb = new StringBuilder();
                            sb.append(tag);
                            sb.append(LogUtil.SEPARATOR);
                            sb.append("onStop stopResultCode: " + iStop);
                            Log.d("SystemUi--Notification", sb.toString());
                        }
                    }
                } catch (Exception unused) {
                    Log.e(getTag(), "onStop Exception");
                }
            } finally {
                this.isAvailable.set(false);
            }
        }
    }

    public final void onUnReady() {
        if (this.isReady.get()) {
            try {
                try {
                    int iUnRegister = unRegister();
                    if (LogUtil.getNormalDebug()) {
                        String tag = getTag();
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                            StringBuilder sb = new StringBuilder();
                            sb.append(tag);
                            sb.append(LogUtil.SEPARATOR);
                            sb.append("onUnReady unRegisterResultCode: " + iUnRegister);
                            Log.d("SystemUi--Notification", sb.toString());
                        }
                    }
                } catch (Exception unused) {
                    Log.e(getTag(), "onUnReady Exception");
                }
            } finally {
                this.isReady.set(false);
            }
        }
    }

    public abstract int register(AONEventCallback aONEventCallback);

    public abstract int start();

    @Override // com.oplus.systemui.aon.IAonController
    public void startAon(IAonController.EventCallback eventCallback, String str) {
        Runnable runnableRemove;
        if (eventCallback != null) {
            if (this.delayStartActionMap.containsKey(eventCallback) && (runnableRemove = this.delayStartActionMap.remove(eventCallback)) != null && this.mainHandler.hasCallbacks(runnableRemove)) {
                this.mainHandler.removeCallbacks(runnableRemove);
            }
            if (LogUtil.getNormalDebug()) {
                String tag = getTag();
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(tag, LogUtil.SEPARATOR);
                    sbM16m.append("startAon reason: " + str);
                    Log.d("SystemUi--Notification", sbM16m.toString());
                }
            }
            eventCallback.onTryStart();
            if (this.eventCallbacks.contains(eventCallback) || !this.eventCallbacks.add(eventCallback)) {
                return;
            }
            eventCallback.onStarting();
            AonManager.Companion.getInstance().startAon(this.context, this);
        }
    }

    public abstract int stop();

    @Override // com.oplus.systemui.aon.IAonController
    public void stopAon(IAonController.EventCallback eventCallback, String str) {
        Runnable runnableRemove;
        if (eventCallback != null) {
            if (this.delayStartActionMap.containsKey(eventCallback) && (runnableRemove = this.delayStartActionMap.remove(eventCallback)) != null && this.mainHandler.hasCallbacks(runnableRemove)) {
                this.mainHandler.removeCallbacks(runnableRemove);
            }
            if (LogUtil.getNormalDebug()) {
                String tag = getTag();
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(tag, LogUtil.SEPARATOR);
                    sbM16m.append("stopAon reason: " + str);
                    Log.d("SystemUi--Notification", sbM16m.toString());
                }
            }
            eventCallback.onTryStop();
            if (this.eventCallbacks.remove(eventCallback)) {
                eventCallback.onStop();
                if (this.eventCallbacks.isEmpty()) {
                    AonManager.Companion.getInstance().stopAon(this);
                }
            }
        }
    }

    public abstract int unRegister();

    @Override // com.oplus.systemui.aon.IAonController
    public void startAon(IAonController.EventCallback eventCallback, long j, String str) {
        Runnable runnable;
        if (eventCallback != null) {
            if (j > 0 && !this.eventCallbacks.contains(eventCallback)) {
                if (this.delayStartActionMap.containsKey(eventCallback) && (runnable = this.delayStartActionMap.get(eventCallback)) != null) {
                    if (this.mainHandler.hasCallbacks(runnable)) {
                        this.mainHandler.removeCallbacks(runnable);
                    }
                    this.mainHandler.postDelayed(runnable, j);
                    return;
                }
                BaseAonController$startAon$1$delayStartAction$1 baseAonController$startAon$1$delayStartAction$1 = new BaseAonController$startAon$1$delayStartAction$1();
                baseAonController$startAon$1$delayStartAction$1.this$0 = this;
                baseAonController$startAon$1$delayStartAction$1.$it = eventCallback;
                baseAonController$startAon$1$delayStartAction$1.$reason = str;
                VarHandle.storeStoreFence();
                this.delayStartActionMap.put(eventCallback, baseAonController$startAon$1$delayStartAction$1);
                this.mainHandler.postDelayed(baseAonController$startAon$1$delayStartAction$1, j);
                return;
            }
            startAon(eventCallback, str);
        }
    }
}
