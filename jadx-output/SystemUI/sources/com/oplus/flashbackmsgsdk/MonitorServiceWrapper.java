package com.oplus.flashbackmsgsdk;

import android.os.Bundle;
import android.os.IBinder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
class MonitorServiceWrapper implements IMonitorService {
    private final IMonitorService mMonitorService;

    public MonitorServiceWrapper(IMonitorService iMonitorService) {
        this.mMonitorService = iMonitorService;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.mMonitorService.asBinder();
    }

    @Override // com.oplus.flashbackmsgsdk.IMonitorService
    public boolean isSupported() {
        return this.mMonitorService.isSupported();
    }

    @Override // com.oplus.flashbackmsgsdk.IMonitorService
    public void registerListener(IMonitorListener iMonitorListener) {
        this.mMonitorService.registerListener(iMonitorListener);
    }

    @Override // com.oplus.flashbackmsgsdk.IMonitorService
    public void registerListenerWithOption(IMonitorListener iMonitorListener, Bundle bundle) {
        this.mMonitorService.registerListenerWithOption(iMonitorListener, bundle);
    }

    @Override // com.oplus.flashbackmsgsdk.IMonitorService
    public void registerPackageListener(String str, IMonitorListener iMonitorListener) {
        this.mMonitorService.registerPackageListener(str, iMonitorListener);
    }

    @Override // com.oplus.flashbackmsgsdk.IMonitorService
    public void registerTagListener(int i, IMonitorListener iMonitorListener) {
        this.mMonitorService.registerTagListener(i, iMonitorListener);
    }

    @Override // com.oplus.flashbackmsgsdk.IMonitorService
    public void send(MessageStub messageStub, int i, ISendCallback iSendCallback) {
        this.mMonitorService.send(messageStub, i, iSendCallback);
    }

    @Override // com.oplus.flashbackmsgsdk.IMonitorService
    public void unregisterListener(IMonitorListener iMonitorListener) {
        this.mMonitorService.unregisterListener(iMonitorListener);
    }

    @Override // com.oplus.flashbackmsgsdk.IMonitorService
    public void unregisterPackageListener(String str, IMonitorListener iMonitorListener) {
        this.mMonitorService.unregisterPackageListener(str, iMonitorListener);
    }

    @Override // com.oplus.flashbackmsgsdk.IMonitorService
    public void unregisterTagListener(int i, IMonitorListener iMonitorListener) {
        this.mMonitorService.unregisterTagListener(i, iMonitorListener);
    }
}
