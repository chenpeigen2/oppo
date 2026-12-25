package com.android.systemui.screenrecord.data.repository;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ProducingConnection implements ServiceConnection {
    private final Function2 mapServiceBinder;
    private final ProducerScope scope;

    public ProducingConnection(ProducerScope producerScope, Function2 function2) {
        this.scope = producerScope;
        this.mapServiceBinder = function2;
    }

    @Override // android.content.ServiceConnection
    public void onBindingDied(ComponentName componentName) {
        this.scope.mo11133trySendJP2dKIU(null);
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.scope.mo11133trySendJP2dKIU(this.mapServiceBinder.invoke(componentName, iBinder));
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        this.scope.mo11133trySendJP2dKIU(null);
    }
}
