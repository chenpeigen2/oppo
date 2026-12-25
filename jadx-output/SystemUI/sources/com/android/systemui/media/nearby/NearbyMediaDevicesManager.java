package com.android.systemui.media.nearby;

import android.media.INearbyMediaDevicesProvider;
import android.media.INearbyMediaDevicesUpdateCallback;
import com.android.systemui.CoreStartable;
import com.android.systemui.statusbar.CommandQueue;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class NearbyMediaDevicesManager implements CoreStartable {
    private final CommandQueue commandQueue;
    private final NearbyMediaDevicesManager$commandQueueCallbacks$1 commandQueueCallbacks;
    private final NearbyMediaDevicesManager$deathRecipient$1 deathRecipient;
    private final NearbyMediaDevicesLogger logger;
    private List<INearbyMediaDevicesProvider> providers = new ArrayList();
    private List<INearbyMediaDevicesUpdateCallback> activeCallbacks = new ArrayList();

    public NearbyMediaDevicesManager(CommandQueue commandQueue, NearbyMediaDevicesLogger nearbyMediaDevicesLogger) {
        this.commandQueue = commandQueue;
        this.logger = nearbyMediaDevicesLogger;
        NearbyMediaDevicesManager$commandQueueCallbacks$1 nearbyMediaDevicesManager$commandQueueCallbacks$1 = new NearbyMediaDevicesManager$commandQueueCallbacks$1();
        nearbyMediaDevicesManager$commandQueueCallbacks$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.commandQueueCallbacks = nearbyMediaDevicesManager$commandQueueCallbacks$1;
        NearbyMediaDevicesManager$deathRecipient$1 nearbyMediaDevicesManager$deathRecipient$1 = new NearbyMediaDevicesManager$deathRecipient$1();
        nearbyMediaDevicesManager$deathRecipient$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.deathRecipient = nearbyMediaDevicesManager$deathRecipient$1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0020, code lost:
    
        r3.providers.remove(r1);
        r3.logger.logProviderBinderDied(r3.providers.size());
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void access$binderDiedInternal(com.android.systemui.media.nearby.NearbyMediaDevicesManager r3, android.os.IBinder r4) {
        /*
            java.util.List<android.media.INearbyMediaDevicesProvider> r0 = r3.providers
            monitor-enter(r0)
            java.util.List<android.media.INearbyMediaDevicesProvider> r1 = r3.providers     // Catch: java.lang.Throwable -> L31
            int r1 = r1.size()     // Catch: java.lang.Throwable -> L31
            int r1 = r1 + (-1)
        Lb:
            r2 = -1
            if (r2 >= r1) goto L36
            java.util.List<android.media.INearbyMediaDevicesProvider> r2 = r3.providers     // Catch: java.lang.Throwable -> L31
            java.lang.Object r2 = r2.get(r1)     // Catch: java.lang.Throwable -> L31
            android.media.INearbyMediaDevicesProvider r2 = (android.media.INearbyMediaDevicesProvider) r2     // Catch: java.lang.Throwable -> L31
            android.os.IBinder r2 = r2.asBinder()     // Catch: java.lang.Throwable -> L31
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r4)     // Catch: java.lang.Throwable -> L31
            if (r2 == 0) goto L33
            java.util.List<android.media.INearbyMediaDevicesProvider> r4 = r3.providers     // Catch: java.lang.Throwable -> L31
            r4.remove(r1)     // Catch: java.lang.Throwable -> L31
            com.android.systemui.media.nearby.NearbyMediaDevicesLogger r4 = r3.logger     // Catch: java.lang.Throwable -> L31
            java.util.List<android.media.INearbyMediaDevicesProvider> r3 = r3.providers     // Catch: java.lang.Throwable -> L31
            int r3 = r3.size()     // Catch: java.lang.Throwable -> L31
            r4.logProviderBinderDied(r3)     // Catch: java.lang.Throwable -> L31
            goto L36
        L31:
            r3 = move-exception
            goto L38
        L33:
            int r1 = r1 + (-1)
            goto Lb
        L36:
            monitor-exit(r0)
            return
        L38:
            monitor-exit(r0)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.nearby.NearbyMediaDevicesManager.access$binderDiedInternal(com.android.systemui.media.nearby.NearbyMediaDevicesManager, android.os.IBinder):void");
    }

    public final void registerNearbyDevicesCallback(INearbyMediaDevicesUpdateCallback iNearbyMediaDevicesUpdateCallback) {
        Iterator<T> it = this.providers.iterator();
        while (it.hasNext()) {
            ((INearbyMediaDevicesProvider) it.next()).registerNearbyDevicesCallback(iNearbyMediaDevicesUpdateCallback);
        }
        this.activeCallbacks.add(iNearbyMediaDevicesUpdateCallback);
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        this.commandQueue.addCallback((CommandQueue.Callbacks) this.commandQueueCallbacks);
    }

    public final void unregisterNearbyDevicesCallback(INearbyMediaDevicesUpdateCallback iNearbyMediaDevicesUpdateCallback) {
        this.activeCallbacks.remove(iNearbyMediaDevicesUpdateCallback);
        Iterator<T> it = this.providers.iterator();
        while (it.hasNext()) {
            ((INearbyMediaDevicesProvider) it.next()).unregisterNearbyDevicesCallback(iNearbyMediaDevicesUpdateCallback);
        }
    }
}
