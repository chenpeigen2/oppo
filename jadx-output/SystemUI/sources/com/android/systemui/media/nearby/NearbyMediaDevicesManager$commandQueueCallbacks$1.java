package com.android.systemui.media.nearby;

import android.hardware.biometrics.IBiometricContextListener;
import android.hardware.fingerprint.IUdfpsRefreshRateRequestCallback;
import android.media.INearbyMediaDevicesProvider;
import android.media.INearbyMediaDevicesUpdateCallback;
import android.os.RemoteException;
import com.android.systemui.statusbar.CommandQueue;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class NearbyMediaDevicesManager$commandQueueCallbacks$1 implements CommandQueue.Callbacks {
    public /* synthetic */ NearbyMediaDevicesManager this$0;

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void registerNearbyMediaDevicesProvider(INearbyMediaDevicesProvider iNearbyMediaDevicesProvider) throws RemoteException {
        NearbyMediaDevicesManager nearbyMediaDevicesManager = this.this$0;
        if (nearbyMediaDevicesManager.providers.contains(iNearbyMediaDevicesProvider)) {
            return;
        }
        Iterator it = nearbyMediaDevicesManager.activeCallbacks.iterator();
        while (it.hasNext()) {
            iNearbyMediaDevicesProvider.registerNearbyDevicesCallback((INearbyMediaDevicesUpdateCallback) it.next());
        }
        nearbyMediaDevicesManager.providers.add(iNearbyMediaDevicesProvider);
        nearbyMediaDevicesManager.logger.logProviderRegistered(nearbyMediaDevicesManager.providers.size());
        iNearbyMediaDevicesProvider.asBinder().linkToDeath(nearbyMediaDevicesManager.deathRecipient, 0);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setBiometricContextListener(IBiometricContextListener iBiometricContextListener) {
        super.setBiometricContextListener(iBiometricContextListener);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setQsTiles(String[] strArr) {
        super.setQsTiles(strArr);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setSplitscreenFocus(boolean z) {
        super.setSplitscreenFocus(z);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setTopAppHidesStatusBar(boolean z) {
        super.setTopAppHidesStatusBar(z);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setUdfpsRefreshRateCallback(IUdfpsRefreshRateRequestCallback iUdfpsRefreshRateRequestCallback) {
        super.setUdfpsRefreshRateCallback(iUdfpsRefreshRateRequestCallback);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void unregisterNearbyMediaDevicesProvider(INearbyMediaDevicesProvider iNearbyMediaDevicesProvider) {
        NearbyMediaDevicesManager nearbyMediaDevicesManager = this.this$0;
        if (nearbyMediaDevicesManager.providers.remove(iNearbyMediaDevicesProvider)) {
            nearbyMediaDevicesManager.logger.logProviderUnregistered(nearbyMediaDevicesManager.providers.size());
        }
    }
}
