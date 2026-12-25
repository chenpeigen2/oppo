package com.oplus.keyguard.plugin;

import android.os.Bundle;
import android.view.View;
import com.oplus.keyguard.IOplusStyleBase;
import com.oplus.keyguard.IOplusStyleBaseCallback;
import java.lang.invoke.VarHandle;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.TypeIntrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class AbstractSubPlugin {
    private final CopyOnWriteArrayList<IOplusStyleBaseCallback> callbacks = new CopyOnWriteArrayList<>();
    private final PluginCommandDispatcher dispatcher = new PluginCommandDispatcher(getClass().getSimpleName());
    private final AbstractSubPlugin$pluginCallback$1 pluginCallback;
    private IOplusStyleBase pluginInstance;

    public AbstractSubPlugin() {
        AbstractSubPlugin$pluginCallback$1 abstractSubPlugin$pluginCallback$1 = new AbstractSubPlugin$pluginCallback$1();
        abstractSubPlugin$pluginCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.pluginCallback = abstractSubPlugin$pluginCallback$1;
    }

    public final IOplusStyleBase getPluginInstance() {
        return this.pluginInstance;
    }

    public View getView(int i) {
        IOplusStyleBase iOplusStyleBase = this.pluginInstance;
        if (iOplusStyleBase != null) {
            return iOplusStyleBase.getView(i);
        }
        return null;
    }

    public Bundle interceptPluginCallback(String str, Bundle bundle) {
        return null;
    }

    public Bundle onCall(String str, Bundle bundle) {
        return sendCommand(str, bundle);
    }

    public void registerCallback(IOplusStyleBaseCallback iOplusStyleBaseCallback) {
        if (CollectionsKt___CollectionsKt.contains(this.callbacks, iOplusStyleBaseCallback)) {
            return;
        }
        if (iOplusStyleBaseCallback != null) {
            this.callbacks.add(iOplusStyleBaseCallback);
        } else {
            Path$$ExternalSyntheticBUOutline0.m("callback type mismatch plugin");
        }
    }

    public final void release$keyguardPluginLibrary_release() {
        IOplusStyleBase iOplusStyleBase = this.pluginInstance;
        if (iOplusStyleBase != null) {
            iOplusStyleBase.unregisterCallback(this.pluginCallback);
        }
        this.pluginInstance = null;
        this.dispatcher.onPluginReleased();
    }

    public final Bundle sendCommand(String str, Bundle bundle) {
        return this.dispatcher.send(str, bundle, this.pluginInstance);
    }

    public final void setPluginInstance(IOplusStyleBase iOplusStyleBase) {
        this.pluginInstance = iOplusStyleBase;
    }

    public void setUp$keyguardPluginLibrary_release(IOplusStyleBase iOplusStyleBase) {
        if (iOplusStyleBase == null) {
            return;
        }
        this.pluginInstance = iOplusStyleBase;
        iOplusStyleBase.registerCallback(this.pluginCallback);
        this.dispatcher.flushOnPluginLoaded(iOplusStyleBase);
    }

    public void unregisterCallback(IOplusStyleBaseCallback iOplusStyleBaseCallback) {
        if (CollectionsKt___CollectionsKt.contains(this.callbacks, iOplusStyleBaseCallback)) {
            TypeIntrinsics.asMutableCollection(this.callbacks).remove(iOplusStyleBaseCallback);
        }
    }
}
