package com.android.systemui.controls.controller;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.service.controls.IControlsProvider;
import android.util.Log;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ControlsProviderLifecycleManager$serviceConnection$1 implements ServiceConnection {
    public AtomicBoolean connected;
    public /* synthetic */ ControlsProviderLifecycleManager this$0;

    public final AtomicBoolean getConnected() {
        return this.connected;
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        super.onBindingDied(componentName);
        Log.d(this.this$0.TAG, "onBindingDied " + componentName);
        DelayableExecutor delayableExecutor = this.this$0.executor;
        ControlsProviderLifecycleManager controlsProviderLifecycleManager = this.this$0;
        ControlsProviderLifecycleManager$ServiceMethod$run$1 controlsProviderLifecycleManager$ServiceMethod$run$1 = new ControlsProviderLifecycleManager$ServiceMethod$run$1(3);
        controlsProviderLifecycleManager$ServiceMethod$run$1.this$0 = controlsProviderLifecycleManager;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) delayableExecutor).execute(controlsProviderLifecycleManager$ServiceMethod$run$1);
    }

    @Override // android.content.ServiceConnection
    public final void onNullBinding(ComponentName componentName) {
        Log.d(this.this$0.TAG, "onNullBinding " + componentName);
        this.this$0.wrapper = null;
        DelayableExecutor delayableExecutor = this.this$0.executor;
        ControlsProviderLifecycleManager controlsProviderLifecycleManager = this.this$0;
        ControlsProviderLifecycleManager$ServiceMethod$run$1 controlsProviderLifecycleManager$ServiceMethod$run$1 = new ControlsProviderLifecycleManager$ServiceMethod$run$1(4);
        controlsProviderLifecycleManager$ServiceMethod$run$1.this$0 = controlsProviderLifecycleManager;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) delayableExecutor).execute(controlsProviderLifecycleManager$ServiceMethod$run$1);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        Log.d(this.this$0.TAG, "onServiceConnected " + componentName);
        this.this$0.wrapper = new ServiceWrapper(IControlsProvider.Stub.asInterface(iBinder));
        this.this$0.packageUpdateMonitor.startMonitoring();
        ControlsProviderLifecycleManager.access$handlePendingServiceMethods(this.this$0);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        Log.d(this.this$0.TAG, "onServiceDisconnected " + componentName);
        this.this$0.wrapper = null;
    }
}
