package com.android.systemui.locationbutton.ui.session;

import android.os.Bundle;
import android.os.RemoteCallback;
import android.os.RemoteException;
import android.util.Slog;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LocationButtonSession$handleLocationButtonClick$remoteCallback$1 implements RemoteCallback.OnResultListener {
    public /* synthetic */ LocationButtonSession this$0;

    public final void onResult(Bundle bundle) {
        boolean z = bundle != null ? bundle.getBoolean("android.app.permissionui.extra.PERMISSION_RESULT") : false;
        this.this$0.logAtom(3, z ? 4 : 5);
        try {
            this.this$0.getLocationButtonClient().onPermissionsResult(z);
        } catch (RemoteException e) {
            Slog.e("LocationButtonSession", "Client died or failed to send permission result, close session.", e);
            this.this$0.close();
        }
    }
}
