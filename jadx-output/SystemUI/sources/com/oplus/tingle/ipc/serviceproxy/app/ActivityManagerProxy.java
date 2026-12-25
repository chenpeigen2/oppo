package com.oplus.tingle.ipc.serviceproxy.app;

import android.app.ActivityManager;
import android.app.IActivityManager;
import android.content.Context;
import com.oplus.tingle.ipc.SlaveBinder;
import com.oplus.tingle.ipc.serviceproxy.SystemServiceProxy;
import mirror.android.util.Singleton;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ActivityManagerProxy extends SystemServiceProxy {
    @Override // com.oplus.tingle.ipc.serviceproxy.SystemServiceProxy
    public final void init(Context context) {
        IActivityManager service = ActivityManager.getService();
        this.mOriginalService = service;
        this.mSlaveBinder = new SlaveBinder(service.asBinder());
        int i = mirror.android.app.ActivityManager.$r8$clinit;
        throw null;
    }

    @Override // com.oplus.tingle.ipc.serviceproxy.SystemServiceProxy
    public final void resetCacheInternal(Context context, Object obj) {
        int i = Singleton.$r8$clinit;
        throw null;
    }
}
