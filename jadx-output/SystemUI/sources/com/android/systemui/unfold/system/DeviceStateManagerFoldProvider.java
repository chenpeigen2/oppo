package com.android.systemui.unfold.system;

import android.content.Context;
import android.hardware.devicestate.DeviceStateManager;
import com.android.systemui.unfold.updates.FoldProvider;
import java.lang.invoke.VarHandle;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DeviceStateManagerFoldProvider implements FoldProvider {
    private final ConcurrentHashMap<FoldProvider.FoldCallback, DeviceStateManager.DeviceStateCallback> callbacks = new ConcurrentHashMap<>();
    private final Context context;
    private final DeviceStateManager deviceStateManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class FoldStateListener extends DeviceStateManager.FoldStateListener {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.unfold.system.DeviceStateManagerFoldProvider$FoldStateListener$1, reason: invalid class name */
        public final class AnonymousClass1 implements Consumer {
            public /* synthetic */ FoldProvider.FoldCallback $listener;

            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                Boolean bool = (Boolean) obj;
                FoldProvider.FoldCallback foldCallback = this.$listener;
                bool.getClass();
                foldCallback.onFoldUpdated(bool.booleanValue());
            }
        }

        public FoldStateListener(DeviceStateManagerFoldProvider deviceStateManagerFoldProvider, Context context, FoldProvider.FoldCallback foldCallback) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.$listener = foldCallback;
            VarHandle.storeStoreFence();
            super(context, anonymousClass1);
        }
    }

    public DeviceStateManagerFoldProvider(DeviceStateManager deviceStateManager, Context context) {
        this.deviceStateManager = deviceStateManager;
        this.context = context;
    }

    @Override // com.android.systemui.unfold.updates.FoldProvider
    public void registerCallback(FoldProvider.FoldCallback foldCallback, Executor executor) {
        DeviceStateManager.DeviceStateCallback foldStateListener = new FoldStateListener(this, this.context, foldCallback);
        this.deviceStateManager.registerCallback(executor, foldStateListener);
        this.callbacks.put(foldCallback, foldStateListener);
    }

    @Override // com.android.systemui.unfold.updates.FoldProvider
    public void unregisterCallback(FoldProvider.FoldCallback foldCallback) {
        DeviceStateManager.DeviceStateCallback deviceStateCallbackRemove = this.callbacks.remove(foldCallback);
        if (deviceStateCallbackRemove != null) {
            this.deviceStateManager.unregisterCallback(deviceStateCallbackRemove);
        }
    }
}
