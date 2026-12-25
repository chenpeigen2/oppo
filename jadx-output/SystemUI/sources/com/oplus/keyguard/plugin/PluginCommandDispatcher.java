package com.oplus.keyguard.plugin;

import android.os.Bundle;
import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import com.oplus.keyguard.IOplusStyleBase;
import com.oplus.keyguard.util.CallResultUtilsKt;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class PluginCommandDispatcher {
    public static final Companion Companion = new Companion();
    private final CopyOnWriteArrayList<PluginCommandParams> callMethods;
    private final String logTag;
    public final int maxPending;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public PluginCommandDispatcher(String str, int i) {
        this.logTag = str;
        this.maxPending = i;
        this.callMethods = new CopyOnWriteArrayList<>();
    }

    public final void flushOnPluginLoaded(IOplusStyleBase iOplusStyleBase) {
        for (PluginCommandParams pluginCommandParams : this.callMethods) {
            if (!pluginCommandParams.isSendFinished) {
                pluginCommandParams.setSendFinished(true);
                iOplusStyleBase.onCall(pluginCommandParams.getCommand(), pluginCommandParams.getArgs());
            }
        }
    }

    public final void onPluginReleased() {
        Iterator<T> it = this.callMethods.iterator();
        while (it.hasNext()) {
            ((PluginCommandParams) it.next()).setSendFinished(false);
        }
    }

    public final Bundle send(String str, Bundle bundle, IOplusStyleBase iOplusStyleBase) {
        if (iOplusStyleBase != null) {
            this.callMethods.clear();
            return iOplusStyleBase.onCall(str, bundle);
        }
        Boolean boolValueOf = bundle != null ? Boolean.valueOf(bundle.getBoolean("isCacheCommand", true)) : null;
        if (boolValueOf == null || boolValueOf.booleanValue()) {
            PluginCommandParams pluginCommandParams = new PluginCommandParams(str);
            pluginCommandParams.setArgs(bundle != null ? new Bundle(bundle) : null);
            this.callMethods.remove(pluginCommandParams);
            if (this.callMethods.size() >= this.maxPending && !this.callMethods.isEmpty()) {
                MotionLayout$$ExternalSyntheticOutline0.m("enqueue: drop oldest queued command=", this.callMethods.remove(0).getCommand(), this.logTag);
            }
            this.callMethods.add(pluginCommandParams);
        }
        return CallResultUtilsKt.markHandled(new Bundle());
    }

    public /* synthetic */ PluginCommandDispatcher(String str) {
        this(str, 20);
    }
}
