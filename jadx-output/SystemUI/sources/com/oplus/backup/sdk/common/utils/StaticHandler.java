package com.oplus.backup.sdk.common.utils;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.oplus.backup.sdk.component.BRPluginService;
import java.lang.ref.WeakReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class StaticHandler extends Handler {
    public final WeakReference ref;

    public StaticHandler(BRPluginService bRPluginService, Looper looper) {
        super(looper);
        this.ref = new WeakReference(bRPluginService);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Object obj = this.ref.get();
        if (obj == null) {
            BRLog.w("StaticHandler", "ref.get is null.");
        } else {
            handleMessage(message, obj);
            super.handleMessage(message);
        }
    }

    public abstract void handleMessage(Message message, Object obj);
}
