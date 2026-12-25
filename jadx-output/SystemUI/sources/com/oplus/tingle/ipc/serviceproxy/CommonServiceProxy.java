package com.oplus.tingle.ipc.serviceproxy;

import android.content.Context;
import mirror.android.app.SystemServiceRegistry$StaticServiceFetcher$RefInfo;
import mirror.android.os.ServiceManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class CommonServiceProxy extends SystemServiceProxy {
    private static void setStaticApplicationFetcher(Object obj) {
        int i = SystemServiceRegistry$StaticServiceFetcher$RefInfo.$r8$clinit;
        throw null;
    }

    private static void setStaticApplicationFetcherCompat(Object obj) {
    }

    private static void setStaticServiceFetcher(Object obj) {
        int i = SystemServiceRegistry$StaticServiceFetcher$RefInfo.$r8$clinit;
        throw null;
    }

    private static void setStaticServiceFetcherCompat(Object obj) {
    }

    @Override // com.oplus.tingle.ipc.serviceproxy.SystemServiceProxy
    public final void init(Context context) {
        int i = ServiceManager.$r8$clinit;
        throw null;
    }

    @Override // com.oplus.tingle.ipc.serviceproxy.SystemServiceProxy
    public final void resetCacheInternal(Context context, Object obj) {
        int i = ServiceManager.$r8$clinit;
        throw null;
    }
}
