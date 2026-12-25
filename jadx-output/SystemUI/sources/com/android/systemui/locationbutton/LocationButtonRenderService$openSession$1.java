package com.android.systemui.locationbutton;

import android.app.permissionui.ILocationButtonClient;
import android.app.permissionui.LocationButtonRequest;
import android.app.permissionui.LocationButtonSessionResponse;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Slog;
import com.android.systemui.locationbutton.ui.session.LocationButtonSession;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LocationButtonRenderService$openSession$1 implements Runnable {
    public /* synthetic */ ILocationButtonClient $client;
    public /* synthetic */ int $displayId;
    public /* synthetic */ String $hostPackageName;
    public /* synthetic */ int $hostPackageUid;
    public /* synthetic */ IBinder $hostToken;
    public /* synthetic */ LocationButtonRequest $request;
    public /* synthetic */ LocationButtonRenderService this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.nextSessionId++;
        LocationButtonRenderService locationButtonRenderService = this.this$0;
        LocationButtonSession locationButtonSession = new LocationButtonSession(locationButtonRenderService, this.$hostToken, this.$displayId, this.$hostPackageName, this.$hostPackageUid, this.$request, this.$client, locationButtonRenderService.executor, this.this$0.interactor, this.this$0.viewModelFactory, this.this$0.nextSessionId);
        if (!locationButtonSession.isActive()) {
            this.this$0.latencyTracker.onActionCancel(36);
            return;
        }
        try {
            this.$client.onSessionOpened(new LocationButtonSessionResponse(locationButtonSession, locationButtonSession.getSurfacePackage()));
            locationButtonSession.setOnLocationButtonSessionCloseListener(this.this$0.onLocationButtonSessionCloseListener);
            this.this$0.activeLocationButtonSessions.add(locationButtonSession);
            this.this$0.latencyTracker.onActionEnd(36);
        } catch (RemoteException e) {
            Slog.e("LocationButtonService", "Client failed to respond, closing new session.", e);
            locationButtonSession.close();
            this.this$0.latencyTracker.onActionCancel(36);
        }
    }
}
