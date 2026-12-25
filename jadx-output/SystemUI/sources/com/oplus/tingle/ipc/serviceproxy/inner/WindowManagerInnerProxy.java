package com.oplus.tingle.ipc.serviceproxy.inner;

import android.content.Context;
import android.view.IWindowManager;
import android.view.WindowManagerGlobal;
import com.oplus.tingle.ipc.SlaveBinder;
import com.oplus.tingle.ipc.serviceproxy.SystemServiceProxy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WindowManagerInnerProxy extends SystemServiceProxy {
    @Override // com.oplus.tingle.ipc.serviceproxy.SystemServiceProxy
    public final void init(Context context) {
        SlaveBinder slaveBinder = new SlaveBinder(WindowManagerGlobal.getWindowManagerService().asBinder());
        int i = mirror.android.view.WindowManagerGlobal.$r8$clinit;
        IWindowManager.Stub.asInterface(slaveBinder);
        throw null;
    }

    @Override // com.oplus.tingle.ipc.serviceproxy.SystemServiceProxy
    public final void resetCacheInternal(Context context, Object obj) {
        int i = mirror.android.view.WindowManagerGlobal.$r8$clinit;
        throw null;
    }
}
